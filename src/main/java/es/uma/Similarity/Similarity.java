package es.uma.Similarity;

import java.io.File;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;

import es.uma.ProjectPaths;
import es.uma.Utils;

/**
 * Value diversity of the numeric and string attributes. Values are only
 * compared with values of the same attribute (see SimilarityMetrics):
 * - within an instance, the diversity of each attribute with at least two
 * values, averaged over those attributes;
 * - across instances, the values of each attribute are pooled over the
 * instances, and the diversity of each attribute is averaged over the
 * attributes.
 *
 * Writes simpleDifference.md, cotDifference.md and combinedDifference.md (read
 * by llm-viewer) and valueDiversity.md, with the summary per domain and
 * strategy and the per-attribute detail.
 */
public class Similarity {

    public static void main(String[] args) {
        calculateSimilarities(args.length > 0 ? args[0] : "GPT_5_2");
    }

    private static final String IL = "IL";
    private static final String COT = "CoT";

    // key: system name
    private static final Map<String, SimilarityMetrics> acrossMetricsMap = new TreeMap<>();
    // key: strategy -> system
    private static final Map<String, Map<String, SimilarityMetrics>> strategyAcross = new LinkedHashMap<>();
    private static final Map<String, Map<String, List<SimilarityMetrics>>> strategyWithin = new LinkedHashMap<>();

    private static final String interpretationText = """
            **Table values interpretation:**

            - Values are compared only with values of the same attribute (Class.attribute). Each
            attribute with at least two values gets a diversity score, and the scores are averaged
            over the attributes, each with the same weight.
            - **1.0** means that the values are completely **different**.
            - **0.0** means the values are entirely **identical**.
            - **NaN** indicates that no attribute of that type has at least two values.
            """;

    private static ModelAttributes.Values readInstance(String system, String filePath) {
        return ModelAttributes.forSystem(system).extract(Utils.readFile(filePath));
    }

    private static void record(String strategy, String system, SimilarityMetrics within) {
        strategyWithin.computeIfAbsent(strategy, k -> new TreeMap<>())
                .computeIfAbsent(system, k -> new ArrayList<>()).add(within);
    }

    private static String calculateSimpleSimilarities(Map<String, Map<String, List<String>>> simplePaths) {
        StringBuilder output = new StringBuilder();
        SimilarityMetrics experimentsMetrics = new SimilarityMetrics();

        output.append("# Simple\n\n");
        output.append(interpretationText).append("\n");
        for (String system : new TreeMap<>(simplePaths).keySet()) {
            acrossMetricsMap.putIfAbsent(system, new SimilarityMetrics());
            output.append("## " + system + "\n\n");
            Map<String, List<String>> genMap = simplePaths.get(system);
            SimilarityMetrics systemMetrics = new SimilarityMetrics();

            output.append("| Generations | Numeric | StringEquals | StringLv |\n");
            output.append("|---|---|---|---|\n");

            // Within instances
            for (String gen : genMap.keySet()) {
                String filePath = genMap.get(gen).get(0); // Single output.soil
                ModelAttributes.Values values = readInstance(system, filePath);

                SimilarityMetrics genMetrics = new SimilarityMetrics();
                genMetrics.addInstance(system, values);
                systemMetrics.addInstance(system, values);
                record(IL, system, genMetrics);

                System.out.println("Calculating within " + system + "/" + gen + "...");
                output.append(genMetrics.calculate().toMarkdownRow(gen)).append("\n");
            }

            // Across instances
            System.out.println("Calculating across " + system + "...");
            output.append(systemMetrics.calculate().toMarkdownRow("ALL Gen")).append("\n\n");

            strategyAcross.computeIfAbsent(IL, k -> new TreeMap<>()).put(system, systemMetrics);
            experimentsMetrics.aggregate(systemMetrics);
            acrossMetricsMap.get(system).aggregate(systemMetrics);
        }

        System.out.println("Calculating across ALL Experiments...");
        output.append("## ALL Experiments\n\n");
        output.append("| ALL Experiments | Numeric | StringEquals | StringLv |\n");
        output.append("|---|---|---|---|\n");
        output.append(experimentsMetrics.calculate().toMarkdownRow("ALL Systems")).append("\n\n");

        return output.toString().trim();
    }

    private static String calculateCoTSimilarities(Map<String, Map<String, List<String>>> cotPaths) {
        StringBuilder output = new StringBuilder();
        SimilarityMetrics experimentsMetrics = new SimilarityMetrics();

        output.append("# CoT\n\n");
        output.append(interpretationText).append("\n");

        for (String system : new TreeMap<>(cotPaths).keySet()) {
            acrossMetricsMap.putIfAbsent(system, new SimilarityMetrics());
            Map<String, List<String>> genMap = cotPaths.get(system);
            SimilarityMetrics systemMetrics = new SimilarityMetrics();

            output.append("## " + system + "\n\n");

            // Generation
            for (String gen : genMap.keySet()) {
                List<String> categoryFiles = genMap.get(gen);
                SimilarityMetrics genMetrics = new SimilarityMetrics();

                output.append("| " + gen + " | Numeric | StringEquals | StringLv |\n");
                output.append("|---|---|---|---|\n");

                // Category: each category file is one instance
                for (String filePath : categoryFiles) {
                    String category = new File(filePath).getName().replace(".soil", "");
                    ModelAttributes.Values values = readInstance(system, filePath);

                    SimilarityMetrics categoryMetrics = new SimilarityMetrics();
                    categoryMetrics.addInstance(system, values);
                    genMetrics.addInstance(system, values);
                    record(COT, system, categoryMetrics);

                    System.out.println("Calculating within " + system + "/" + gen + "/" + category + "...");
                    output.append(categoryMetrics.calculate().toMarkdownRow(category)).append("\n");
                }

                // Across the categories of the generation
                System.out.println("Calculating across " + system + "/" + gen + "...");
                output.append(genMetrics.calculate().toMarkdownRow("ALL Categories")).append("\n\n");

                systemMetrics.aggregate(genMetrics);
            }

            System.out.println("Calculating across " + system + "...");
            output.append("| ALL Generations | Numeric | StringEquals | StringLv |\n");
            output.append("|---|---|---|---|\n");
            output.append(systemMetrics.calculate().toMarkdownRow("ALL Generations")).append("\n\n");

            strategyAcross.computeIfAbsent(COT, k -> new TreeMap<>()).put(system, systemMetrics);
            experimentsMetrics.aggregate(systemMetrics);
            acrossMetricsMap.get(system).aggregate(systemMetrics);
        }

        System.out.println("Calculating across ALL Systems...");
        output.append("## ALL Experiments\n\n");
        output.append("| ALL Experiments | Numeric | StringEquals | StringLv |\n");
        output.append("|---|---|---|---|\n");
        output.append(experimentsMetrics.calculate().toMarkdownRow("ALL Systems")).append("\n\n");

        return output.toString().trim();
    }

    private static String calculateCombined() {
        StringBuilder output = new StringBuilder();
        SimilarityMetrics experimentsMetrics = new SimilarityMetrics();

        // Across systems
        output.append("# Across Systems\n");
        output.append(interpretationText).append("\n");
        for (String system : acrossMetricsMap.keySet()) {
            SimilarityMetrics systemMetrics = acrossMetricsMap.get(system);
            output.append("## " + system + "\n");
            output.append("|  Across Systems | Numeric | StringEquals | StringLv |\n");
            output.append("|---|---|---|---|\n");
            output.append(systemMetrics.calculate().toMarkdownRow("ALL Generations")).append("\n");

            experimentsMetrics.aggregate(systemMetrics);
        }

        // Across all systems (Simple + CoT)
        System.out.println("Calculating combined across ALL Systems...");
        output.append("\n## ALL Experiments\n\n");
        output.append("| ALL Experiments | Numeric | StringEquals | StringLv |\n");
        output.append("|---|---|---|---|\n");
        output.append(experimentsMetrics.calculate().toMarkdownRow("ALL Systems")).append("\n");

        return output.toString().trim();
    }

    // ---------------------------------------------------------------------
    // valueDiversity.md: summary per domain and strategy, and per attribute
    // ---------------------------------------------------------------------

    private static String fmt(double value) {
        return Double.isNaN(value) ? "--" : String.format(Locale.US, "%.4f", value);
    }

    // Mean ± population standard deviation over the non-NaN values, and their count
    private static String meanStd(List<Double> values) {
        double[] v = values.stream().filter(d -> !Double.isNaN(d)).mapToDouble(Double::doubleValue).toArray();
        if (v.length == 0) {
            return "--";
        }
        double mean = SimilarityMetrics.mean(v);
        double var = 0;
        for (double d : v) {
            var += (d - mean) * (d - mean);
        }
        double std = Math.sqrt(var / v.length);
        return String.format(Locale.US, "%.4f ± %.4f (n=%d)", mean, std, v.length);
    }

    private static String withinRow(String label, List<SimilarityMetrics> instances) {
        List<Double> numeric = new ArrayList<>();
        List<Double> equals = new ArrayList<>();
        List<Double> lv = new ArrayList<>();
        for (SimilarityMetrics instance : instances) {
            SimilarityResult result = instance.calculate();
            numeric.add(result.getNumericSimilarity());
            equals.add(result.getStringEqualsSimilarity());
            lv.add(result.getStringLvSimilarity());
        }
        return "| " + label + " | Within | " + meanStd(numeric) + " | " + meanStd(equals) + " | " + meanStd(lv)
                + " |\n";
    }

    private static String acrossRow(String label, SimilarityMetrics metrics) {
        SimilarityResult result = metrics.calculate();
        return "| " + label + " | Across | " + fmt(result.getNumericSimilarity()) + " | "
                + fmt(result.getStringEqualsSimilarity()) + " | " + fmt(result.getStringLvSimilarity()) + " |\n";
    }

    private static String calculateValueDiversity() {
        StringBuilder output = new StringBuilder();
        output.append("# Value diversity per attribute\n\n");
        output.append(interpretationText).append("\n");
        output.append("""
                Within: mean ± standard deviation of the per-instance scores over the instances that
                have at least one attribute of that type with two or more values (n). Across: the
                values of each attribute are pooled over the 30 instances of a domain and strategy.
                The ALL rows average over all instances (within) and over the attributes of all
                domains (across). Enumeration and Boolean attributes are measured with Shannon evenness.

                """);

        output.append("## Summary\n\n");
        output.append("| Domain | Strategy | Scope | Numeric | StringEquals | StringLv |\n");
        output.append("|---|---|---|---|---|---|\n");
        for (String strategy : List.of(IL, COT)) {
            Map<String, List<SimilarityMetrics>> within = strategyWithin.getOrDefault(strategy, Map.of());
            Map<String, SimilarityMetrics> across = strategyAcross.getOrDefault(strategy, Map.of());
            List<SimilarityMetrics> allWithin = new ArrayList<>();
            SimilarityMetrics allAcross = new SimilarityMetrics();
            for (String system : across.keySet()) {
                output.append(withinRow(system + " | " + strategy, within.get(system)));
                output.append(acrossRow(system + " | " + strategy, across.get(system)));
                allWithin.addAll(within.get(system));
                allAcross.aggregate(across.get(system));
            }
            output.append(withinRow("ALL | " + strategy, allWithin));
            output.append(acrossRow("ALL | " + strategy, allAcross));
        }
        output.append("\n");

        output.append("## Attributes\n\n");
        output.append("""
                Per attribute: number of values and distinct values pooled over the 30 instances, the
                across-instance score, and the mean within-instance score over the instances in which
                the attribute has at least two values (n).

                """);
        for (String system : acrossMetricsMap.keySet()) {
            output.append("### " + system + "\n\n");
            output.append("| Attribute | Strategy | Values | Distinct | Numeric across | StringEquals across "
                    + "| StringLv across | Numeric within | StringEquals within | StringLv within |\n");
            output.append("|---|---|---|---|---|---|---|---|---|---|\n");
            for (String strategy : List.of(IL, COT)) {
                SimilarityMetrics across = strategyAcross.getOrDefault(strategy, Map.of()).get(system);
                if (across == null) {
                    continue;
                }
                // Per-attribute within scores over the instances of this domain and strategy
                Map<String, List<Double>> numericWithin = new LinkedHashMap<>();
                Map<String, List<Double>> equalsWithin = new LinkedHashMap<>();
                Map<String, List<Double>> lvWithin = new LinkedHashMap<>();
                for (SimilarityMetrics instance : strategyWithin.get(strategy).get(system)) {
                    for (SimilarityMetrics.AttributeResult r : instance.attributeResults()) {
                        numericWithin.computeIfAbsent(r.key(), k -> new ArrayList<>()).add(r.numeric());
                        equalsWithin.computeIfAbsent(r.key(), k -> new ArrayList<>()).add(r.stringEquals());
                        lvWithin.computeIfAbsent(r.key(), k -> new ArrayList<>()).add(r.stringLv());
                    }
                }
                for (SimilarityMetrics.AttributeResult r : across.attributeResults()) {
                    String attribute = r.key().substring(r.key().indexOf('/') + 1);
                    output.append("| " + attribute + " | " + strategy + " | " + r.values() + " | " + r.distinct()
                            + " | " + fmt(r.numeric()) + " | " + fmt(r.stringEquals()) + " | " + fmt(r.stringLv())
                            + " | " + meanStd(numericWithin.getOrDefault(r.key(), List.of()))
                            + " | " + meanStd(equalsWithin.getOrDefault(r.key(), List.of()))
                            + " | " + meanStd(lvWithin.getOrDefault(r.key(), List.of())) + " |\n");
                }
            }
            output.append("\n");
        }

        return output.toString().trim();
    }

    public static void calculateSimilarities(String dataset) {
        acrossMetricsMap.clear();
        strategyAcross.clear();
        strategyWithin.clear();

        Map<String, Map<String, List<String>>> simplePaths = Utils.getPaths("Simple", dataset);
        Map<String, Map<String, List<String>>> cotPaths = Utils.getPaths("CoT", dataset);
        System.out.println("SimplePaths:\n" + simplePaths + "\n\n");
        System.out.println("CoTPaths:\n" + cotPaths + "\n\n");

        String simpleoutput = calculateSimpleSimilarities(simplePaths);
        Utils.saveFile(simpleoutput, ProjectPaths.datasetTypeRoot(dataset, "Simple"), "simpleDifference.md", false);

        String cotoutput = calculateCoTSimilarities(cotPaths);
        Utils.saveFile(cotoutput, ProjectPaths.datasetTypeRoot(dataset, "CoT"), "cotDifference.md", false);

        String combinedOutput = calculateCombined();
        Utils.saveFile(combinedOutput, ProjectPaths.datasetRoot(dataset), "combinedDifference.md", false);

        String valueDiversity = calculateValueDiversity();
        Utils.saveFile(valueDiversity, ProjectPaths.datasetRoot(dataset), "valueDiversity.md", false);
        System.out.println("Similarity metrics calculated and saved.");
    }
}
