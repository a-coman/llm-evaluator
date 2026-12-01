package es.uma.JudgeAnalysis;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Stream;

import es.uma.ProjectPaths;
import es.uma.Utils;
import es.uma.Checks.General;
import es.uma.JudgeAnalysis.GeneralRealismAnalysis.Alignment;
import es.uma.JudgeAnalysis.GeneralRealismAnalysis.InstanceResult;
import es.uma.JudgeAnalysis.GeneralRealismAnalysis.JudgeLabel;
import es.uma.JudgeAnalysis.HumanEvalLoader.HumanEvalRecord;

/**
 * Test-retest robustness of the LLM judge, from the runs saved by JudgeRobustnessRunner. Makes no API calls.
 *
 * Compares the new runs with the original verdicts of the paper (List.txt), with each other and with the experts,
 * breaks the results down by strategy and by audit group (the alignments of GeneralRealismAnalysis), and reweights
 * the change rates to the 600 judged instances, since the audit sample is balanced 25 R / 25 U per strategy.
 *
 * Arguments:
 *   --out DIR     folder with the runs (default src/main/resources/judge-analysis/robustness/)
 *   --report DIR  folder for judge-robustness.md (default src/main/resources/judge-analysis/)
 */
public class JudgeRobustnessAnalysis {

    private static final String DATA_DIR = GeneralBatchRunner.DATA_DIR;
    private static final String INSTANCES_FILE = DATA_DIR + "GeneralBatchRunnerInstances.txt";
    private static final String LIST_FILE = DATA_DIR + "List.txt";
    private static final String HUMAN_EVAL_FILE = DATA_DIR + "human_eval.xlsx";
    private static final String REPORT_NAME = "judge-robustness.md";
    private static final String DATASET = "GPT_5_2";
    private static final String[] TYPES = { "Simple", "CoT" };

    private static final Pattern LABEL_ROW = Pattern.compile("(?m)^\\| Label \\| (Realistic|Unrealistic|Doubtful) \\|");
    private static final Pattern RESPONSE = Pattern.compile("(?im)^\\*\\*Response\\*\\*:\\s*(Realistic|Unrealistic|Doubtful)\\b");
    private static final Pattern RUN_DIR = Pattern.compile("run-(\\d+)");

    /** Labels as single letters: R, U or D (Doubtful). */
    record Row(InstanceResult audit, String original, String expert, List<String> runs) {
        String label() {
            return audit.label();
        }

        String type() {
            return audit.ref().type();
        }

        /** Original label followed by the new runs. */
        List<String> all() {
            List<String> all = new ArrayList<>();
            all.add(original);
            all.addAll(runs);
            return all;
        }

        boolean changed() {
            return all().stream().distinct().count() > 1;
        }

        boolean changedAmongNew() {
            return runs.stream().distinct().count() > 1;
        }
    }

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);

        String outDir = JudgeRobustnessRunner.DEFAULT_OUT_DIR;
        String reportDir = DATA_DIR;
        for (int i = 0; i < args.length; i++) {
            switch (args[i]) {
                case "--out" -> outDir = args[++i].endsWith("/") ? args[i] : args[i] + "/";
                case "--report" -> reportDir = args[++i].endsWith("/") ? args[i] : args[i] + "/";
                default -> throw new IllegalArgumentException("Unknown argument: " + args[i]);
            }
        }

        Map<Integer, Map<String, String>> runs = loadRuns(Paths.get(outDir));
        if (runs.isEmpty()) {
            throw new RuntimeException("No runs found in " + outDir);
        }

        List<InstanceResult> audit = loadAudit();
        List<Integer> runIds = new ArrayList<>(runs.keySet());

        // Only instances judged in every run, so that all statistics use the same instances
        List<Row> rows = new ArrayList<>();
        List<String> incomplete = new ArrayList<>();
        for (InstanceResult r : audit) {
            String slug = JudgeRobustnessRunner.slug(r.label());
            List<String> labels = new ArrayList<>();
            for (int run : runIds) {
                String l = runs.get(run).get(slug);
                if (l != null) {
                    labels.add(l);
                }
            }
            if (labels.size() == runIds.size()) {
                rows.add(new Row(r, r.judgeCode(), r.expertCode(), labels));
            } else if (!labels.isEmpty()) {
                incomplete.add(r.label());
            }
        }

        Map<String, int[]> population = loadPopulationCounts();
        String report = buildReport(rows, runIds, incomplete, population, audit.size());
        Utils.saveFile(report, reportDir, REPORT_NAME, false);
        System.out.println("Done. Wrote " + reportDir + REPORT_NAME + " (" + rows.size() + " instances, "
                + runIds.size() + " run(s))");
    }

    // ---------------------------------------------------------------- loading

    /** run number -> (instance slug -> R/U/D). */
    static Map<Integer, Map<String, String>> loadRuns(Path outDir) {
        Map<Integer, Map<String, String>> runs = new TreeMap<>();
        if (!Files.isDirectory(outDir)) {
            return runs;
        }
        try (Stream<Path> dirs = Files.list(outDir)) {
            for (Path dir : dirs.filter(Files::isDirectory).toList()) {
                Matcher m = RUN_DIR.matcher(dir.getFileName().toString());
                if (!m.matches()) {
                    continue;
                }
                Map<String, String> labels = new LinkedHashMap<>();
                try (Stream<Path> files = Files.list(dir)) {
                    for (Path f : files.filter(p -> p.toString().endsWith(".md")).toList()) {
                        Matcher lm = LABEL_ROW.matcher(Files.readString(f));
                        if (!lm.find()) {
                            throw new RuntimeException("No label in " + f);
                        }
                        String name = f.getFileName().toString();
                        labels.put(name.substring(0, name.length() - 3), code(lm.group(1)));
                    }
                }
                if (!labels.isEmpty()) {
                    runs.put(Integer.parseInt(m.group(1)), labels);
                }
            }
        } catch (IOException e) {
            throw new RuntimeException("Failed to read runs from " + outDir, e);
        }
        return runs;
    }

    /** Original verdicts, expert labels, invariants and audit group, as computed for judge-vs-ocl.md. */
    private static List<InstanceResult> loadAudit() {
        Map<String, JudgeLabel> labels = GeneralRealismAnalysis.loadJudgeLabels(Paths.get(LIST_FILE));
        Map<String, HumanEvalRecord> humanEval = HumanEvalLoader.load(Paths.get(HUMAN_EVAL_FILE));
        List<GeneralBatchRunner.InstanceRef> instances = GeneralBatchRunner.loadInstances(Paths.get(INSTANCES_FILE));
        GeneralBatchRunner.validateAll(instances);

        List<InstanceResult> results = new ArrayList<>();
        for (GeneralBatchRunner.InstanceRef ref : instances) {
            JudgeLabel judge = labels.get(ref.label());
            HumanEvalRecord human = humanEval.get(ref.label());
            if (judge == null || human == null) {
                throw new RuntimeException("Missing judge label or human eval for: " + ref.label());
            }
            String experimentDir = GeneralBatchRunner.resolveExperimentDir(ref.type(), ref.system());
            General g = new General();
            g.calculate(ref.diagramPath(), ref.instancePath(experimentDir));
            boolean invFail = g.getInvariantsErrors() > 0;
            results.add(new InstanceResult(ref, judge, g.getSyntaxErrors(), g.getMultiplicitiesErrors(),
                    g.getInvariantsErrors(), List.copyOf(g.getInvariantsErrorsList()), human,
                    GeneralRealismAnalysis.computeAlignment(judge, invFail, human.problemExists())));
        }
        return results;
    }

    /** Original verdicts on all judged instances: type -> {R, U, D}. */
    private static Map<String, int[]> loadPopulationCounts() {
        Map<String, int[]> counts = new LinkedHashMap<>();
        for (String type : TYPES) {
            String md = Utils.readFile(ProjectPaths.datasetTypeRoot(DATASET, type) + "judge-responses.md");
            int[] c = new int[3];
            Matcher m = RESPONSE.matcher(md);
            while (m.find()) {
                c[index(code(m.group(1)))]++;
            }
            counts.put(type, c);
        }
        return counts;
    }

    // ---------------------------------------------------------------- statistics

    private static final List<String> CATEGORIES = List.of("R", "U", "D");

    static String code(String label) {
        return switch (label.toLowerCase()) {
            case "realistic" -> "R";
            case "unrealistic" -> "U";
            case "doubtful" -> "D";
            default -> throw new IllegalArgumentException("Unknown label: " + label);
        };
    }

    private static int index(String code) {
        return CATEGORIES.indexOf(code);
    }

    /** Share of label pairs of the same instance that agree, averaged over instances. */
    static double meanPairwiseAgreement(List<List<String>> labelsPerInstance) {
        double sum = 0;
        int n = 0;
        for (List<String> labels : labelsPerInstance) {
            int k = labels.size();
            if (k < 2) {
                continue;
            }
            int agree = 0;
            for (int i = 0; i < k; i++) {
                for (int j = i + 1; j < k; j++) {
                    if (labels.get(i).equals(labels.get(j))) {
                        agree++;
                    }
                }
            }
            sum += agree / (k * (k - 1) / 2.0);
            n++;
        }
        return n == 0 ? Double.NaN : sum / n;
    }

    /** Fleiss' kappa; every instance must have the same number of labels (at least 2). */
    static double fleissKappa(List<List<String>> labelsPerInstance) {
        int n = labelsPerInstance.size();
        if (n == 0) {
            return Double.NaN;
        }
        int k = labelsPerInstance.get(0).size();
        if (k < 2) {
            return Double.NaN;
        }
        double[] p = new double[CATEGORIES.size()];
        double pBar = 0;
        for (List<String> labels : labelsPerInstance) {
            int[] counts = new int[CATEGORIES.size()];
            labels.forEach(l -> counts[index(l)]++);
            double sumSq = 0;
            for (int j = 0; j < counts.length; j++) {
                p[j] += counts[j];
                sumSq += (double) counts[j] * counts[j];
            }
            pBar += (sumSq - k) / (k * (k - 1.0));
        }
        pBar /= n;
        double pe = 0;
        for (double pj : p) {
            pe += Math.pow(pj / (n * k), 2);
        }
        return pe == 1 ? Double.NaN : (pBar - pe) / (1 - pe);
    }

    /** Cohen's kappa between two raters over the same instances. */
    static double cohenKappa(List<String> a, List<String> b) {
        int n = a.size();
        if (n == 0) {
            return Double.NaN;
        }
        int agree = 0;
        int[] ca = new int[CATEGORIES.size()];
        int[] cb = new int[CATEGORIES.size()];
        for (int i = 0; i < n; i++) {
            if (a.get(i).equals(b.get(i))) {
                agree++;
            }
            ca[index(a.get(i))]++;
            cb[index(b.get(i))]++;
        }
        double po = (double) agree / n;
        double pe = 0;
        for (int j = 0; j < ca.length; j++) {
            pe += ((double) ca[j] / n) * ((double) cb[j] / n);
        }
        return pe == 1 ? Double.NaN : (po - pe) / (1 - pe);
    }

    // ---------------------------------------------------------------- report

    private static String buildReport(List<Row> rows, List<Integer> runIds, List<String> incomplete,
            Map<String, int[]> population, int auditSize) {
        StringBuilder sb = new StringBuilder();
        int n = rows.size();
        int k = runIds.size();

        sb.append("# Judge robustness (test-retest)\n\n");
        sb.append("The judge of the paper (").append(JudgeRobustnessRunner.MODEL.getModelName())
                .append(", same prompt and parameters, plain domain models) is run again on the audited instances, ")
                .append("one independent call per instance and run. The new runs are compared with the original ")
                .append("verdicts in [`List.txt`](List.txt), with each other and with the expert labels of ")
                .append("[`experts-vs-ocl.md`](experts-vs-ocl.md).\n\n");
        sb.append("The new runs pin the OpenRouter provider (`").append(JudgeRobustnessRunner.PROVIDER)
                .append("`, no fallbacks). The original run used OpenRouter's default routing and did not log the ")
                .append("provider, so a difference between the original and the new runs may include a change of ")
                .append("backend. Agreement among the new runs only is free of that effect.\n\n");
        sb.append("Labels are R (realistic), U (unrealistic) and D (doubtful). D is its own label, so R → D is a change.\n\n");

        sb.append("| Setting | Value |\n|---|---|\n");
        sb.append("| Audited instances | ").append(auditSize).append(" |\n");
        sb.append("| Instances in every run | ").append(n).append(" |\n");
        sb.append("| New runs | ").append(k).append(" (").append(runIds).append(") |\n");
        sb.append("| Labels per instance | ").append(k + 1).append(" (original + new runs) |\n\n");
        if (!incomplete.isEmpty()) {
            sb.append("**Incomplete instances** (missing in some run, excluded): ").append(String.join("; ", incomplete))
                    .append("\n\n");
        }
        if (n == 0) {
            return sb.toString();
        }

        appendPerRun(sb, rows, runIds);
        appendStability(sb, rows, k);
        appendBreakdown(sb, "By strategy", rows, List.of("Simple", "CoT"), (r, key) -> r.type().equals(key));
        List<String> groups = new ArrayList<>();
        for (Alignment a : Alignment.values()) {
            groups.add(a.name());
        }
        appendBreakdown(sb, "By audit group", rows, groups, (r, key) -> r.audit().alignment().name().equals(key));
        sb.append("Groups as in [`judge-vs-ocl.md`](judge-vs-ocl.md): `AGREE_R` judge R and invariants pass, ")
                .append("`JUDGE_LENIENT` judge R and invariants fail, `AGREE_U_FORMAL` judge U confirmed by experts ")
                .append("and invariants, `SEMANTIC_ONLY` judge U confirmed by experts with invariants passing, ")
                .append("`HUMAN_REJECTS_U` judge U rejected by experts, `HUMAN_PARTIAL` judge U partially confirmed.\n\n");
        appendPopulation(sb, rows, k, population);
        appendChanged(sb, rows, runIds);
        return sb.toString();
    }

    private static void appendPerRun(StringBuilder sb, List<Row> rows, List<Integer> runIds) {
        int n = rows.size();
        List<String> original = rows.stream().map(Row::original).toList();
        List<String> experts = rows.stream().map(Row::expert).toList();

        sb.append("## Per run\n\n");
        sb.append("| Run | R | U | D | Agreement with original | Cohen's κ vs original | Agreement with experts |\n");
        sb.append("|---|---|---|---|---|---|---|\n");
        sb.append(perRunRow("Original", original, original, experts, true));
        for (int i = 0; i < runIds.size(); i++) {
            final int idx = i;
            List<String> labels = rows.stream().map(r -> r.runs().get(idx)).toList();
            sb.append(perRunRow("Run " + runIds.get(i), labels, original, experts, false));
        }
        sb.append("\nAgreement with experts compares each run's label with the per-instance expert label (")
                .append(n).append(" instances).\n\n");
    }

    private static String perRunRow(String name, List<String> labels, List<String> original, List<String> experts,
            boolean isOriginal) {
        int n = labels.size();
        long r = labels.stream().filter("R"::equals).count();
        long u = labels.stream().filter("U"::equals).count();
        long d = labels.stream().filter("D"::equals).count();
        return "| " + name + " | " + r + " | " + u + " | " + d + " | "
                + (isOriginal ? "—" : pct(agreement(labels, original), n)) + " | "
                + (isOriginal ? "—" : fmt(cohenKappa(labels, original))) + " | "
                + pct(agreement(labels, experts), n) + " |\n";
    }

    private static int agreement(List<String> a, List<String> b) {
        int agree = 0;
        for (int i = 0; i < a.size(); i++) {
            if (a.get(i).equals(b.get(i))) {
                agree++;
            }
        }
        return agree;
    }

    private static void appendStability(StringBuilder sb, List<Row> rows, int k) {
        int n = rows.size();
        List<List<String>> all = rows.stream().map(Row::all).toList();
        List<List<String>> fresh = rows.stream().map(Row::runs).toList();
        long changed = rows.stream().filter(Row::changed).count();

        sb.append("## Stability\n\n");
        sb.append("| Metric | Original + new runs | New runs only |\n|---|---|---|\n");
        sb.append("| Instances with at least one change | ").append(pct((int) changed, n)).append(" | ")
                .append(k < 2 ? "—" : pct((int) rows.stream().filter(Row::changedAmongNew).count(), n)).append(" |\n");
        sb.append("| Mean pairwise agreement | ").append(fmtPct(meanPairwiseAgreement(all))).append(" | ")
                .append(k < 2 ? "—" : fmtPct(meanPairwiseAgreement(fresh))).append(" |\n");
        sb.append("| Fleiss' κ | ").append(fmt(fleissKappa(all))).append(" | ")
                .append(k < 2 ? "—" : fmt(fleissKappa(fresh))).append(" |\n\n");
        sb.append("Mean pairwise agreement is the probability that two runs on the same instance give the same label. ")
                .append("The share of instances with a change grows with the number of runs, the pairwise agreement does not.\n\n");
    }

    private interface RowFilter {
        boolean test(Row row, String key);
    }

    private static void appendBreakdown(StringBuilder sb, String title, List<Row> rows, List<String> keys,
            RowFilter filter) {
        sb.append("## ").append(title).append("\n\n");
        sb.append("| Group | Instances | With a change | Mean pairwise agreement | Agreement with experts (all labels) |\n");
        sb.append("|---|---|---|---|---|\n");
        for (String key : keys) {
            List<Row> subset = rows.stream().filter(r -> filter.test(r, key)).toList();
            if (subset.isEmpty()) {
                continue;
            }
            long changed = subset.stream().filter(Row::changed).count();
            int expertAgree = 0;
            int total = 0;
            for (Row r : subset) {
                for (String l : r.all()) {
                    total++;
                    if (l.equals(r.expert())) {
                        expertAgree++;
                    }
                }
            }
            sb.append("| ").append(key).append(" | ").append(subset.size()).append(" | ")
                    .append(pct((int) changed, subset.size())).append(" | ")
                    .append(fmtPct(meanPairwiseAgreement(subset.stream().map(Row::all).toList()))).append(" | ")
                    .append(pct(expertAgree, total)).append(" |\n");
        }
        sb.append("\n");
    }

    /**
     * The audit sample has 25 R and 25 U per strategy, while the population does not. The probability that a new
     * run gives R is estimated per strategy and original label, and weighted with the population counts.
     */
    private static void appendPopulation(StringBuilder sb, List<Row> rows, int k, Map<String, int[]> population) {
        sb.append("## Reweighted to all judged instances\n\n");
        sb.append("The audit sample is balanced (25 R and 25 U per strategy), the population is not. For each strategy ")
                .append("and original label, the new runs give the probability of a change and of a new R. These are ")
                .append("weighted with the original counts of the 600 judged instances to estimate how much the ")
                .append("realism rates of the paper would move on a re-run. It assumes the audited instances are ")
                .append("representative of their strategy and label.\n\n");

        sb.append("| Strategy | Original label | Sample | New labels | P(change) | P(new = R) | Population |\n");
        sb.append("|---|---|---|---|---|---|---|\n");

        StringBuilder summary = new StringBuilder();
        summary.append("| Strategy | Population | Original realism | Expected realism on a re-run | Expected changes |\n");
        summary.append("|---|---|---|---|---|\n");

        for (String type : TYPES) {
            int[] pop = population.get(type);
            int popTotal = pop[0] + pop[1] + pop[2];
            double expectedR = 0;
            double expectedChanges = 0;
            boolean complete = true;
            for (String orig : List.of("R", "U")) {
                List<Row> cell = rows.stream().filter(r -> r.type().equals(type) && r.original().equals(orig)).toList();
                int popCount = pop[index(orig)];
                int labels = cell.size() * k;
                long changes = cell.stream().flatMap(r -> r.runs().stream()).filter(l -> !l.equals(orig)).count();
                long newR = cell.stream().flatMap(r -> r.runs().stream()).filter("R"::equals).count();
                if (labels == 0) {
                    complete = false;
                    sb.append("| ").append(type).append(" | ").append(orig).append(" | 0 | 0 | — | — | ")
                            .append(popCount).append(" |\n");
                    continue;
                }
                double pChange = (double) changes / labels;
                double pR = (double) newR / labels;
                expectedR += popCount * pR;
                expectedChanges += popCount * pChange;
                sb.append("| ").append(type).append(" | ").append(orig).append(" | ").append(cell.size()).append(" | ")
                        .append(labels).append(" | ").append(fmtPct(pChange)).append(" | ").append(fmtPct(pR))
                        .append(" | ").append(popCount).append(" |\n");
            }
            if (pop[2] > 0) {
                complete = false; // original Doubtful labels are not in the audit sample
            }
            summary.append("| ").append(type).append(" | ").append(popTotal).append(" | ")
                    .append(fmtPct((double) pop[0] / popTotal)).append(" | ")
                    .append(complete ? fmtPct(expectedR / popTotal) : "—").append(" | ")
                    .append(complete ? String.format("%.1f (%s)", expectedChanges, fmtPct(expectedChanges / popTotal))
                            : "—")
                    .append(" |\n");
        }
        sb.append("\n").append(summary).append("\n");
    }

    private static void appendChanged(StringBuilder sb, List<Row> rows, List<Integer> runIds) {
        List<Row> changed = rows.stream().filter(Row::changed).toList();
        sb.append("## Instances with a change (").append(changed.size()).append(")\n\n");
        if (changed.isEmpty()) {
            sb.append("None.\n");
            return;
        }
        sb.append("| Instance | Group | Experts | Original |");
        runIds.forEach(r -> sb.append(" Run ").append(r).append(" |"));
        sb.append("\n|---|---|---|---|");
        runIds.forEach(r -> sb.append("---|"));
        sb.append("\n");
        for (Row r : changed) {
            sb.append("| ").append(r.label()).append(" | `").append(r.audit().alignment()).append("` | ")
                    .append(r.expert()).append(" | ").append(r.original()).append(" |");
            r.runs().forEach(l -> sb.append(" ").append(l).append(" |"));
            sb.append("\n");
        }
        sb.append("\nEach response is in `robustness/run-k/<instance>.md`.\n");
    }

    private static String pct(int count, int total) {
        return count + "/" + total + " (" + fmtPct(total == 0 ? Double.NaN : (double) count / total) + ")";
    }

    private static String fmtPct(double v) {
        return Double.isNaN(v) ? "—" : String.format("%.1f%%", 100 * v);
    }

    private static String fmt(double v) {
        return Double.isNaN(v) ? "—" : String.format("%.3f", v);
    }
}
