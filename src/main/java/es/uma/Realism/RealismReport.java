package es.uma.Realism;

import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import es.uma.ProjectPaths;
import es.uma.ProjectPaths.ModelSet;
import es.uma.Utils;
import es.uma.Checks.MetricsRunner;

/**
 * Per-instance realism checks of a dataset as JSON lines: one line per instance with the
 * invalid and total counts of every domain-specific check. Simple reads gen<N>/output.soil and
 * CoT reads gen<N>/<category>.soil, as MetricsRunner does. Run with -Drealism.offline=true to
 * skip the API checks.
 *
 * Usage: RealismReport <dataset> <output file>
 */
public class RealismReport {

    private static final Pattern ROW = Pattern.compile("^\\| ([^|]+?) \\| (\\d+) \\| (\\d+) \\|", Pattern.MULTILINE);

    public static void main(String[] args) {
        String dataset = args.length > 0 ? args[0] : "GPT_5_2";
        String output = args.length > 1 ? args[1] : "realism-report.jsonl";
        StringBuilder sb = new StringBuilder();

        for (String type : List.of("Simple", "CoT")) {
            for (File systemDir : subdirs(new File(ProjectPaths.datasetTypeRoot(dataset, type)))) {
                for (File experimentDir : subdirs(systemDir)) {
                    for (File genDir : MetricsRunner.genDirs(experimentDir)) {
                        if (type.equals("Simple")) {
                            line(sb, type, systemDir.getName(), genDir, "", new File(genDir, "output.soil"));
                        } else {
                            for (String category : MetricsRunner.CATEGORIES) {
                                line(sb, type, systemDir.getName(), genDir, category,
                                        new File(genDir, category + ".soil"));
                            }
                        }
                    }
                }
            }
        }

        File out = new File(output).getAbsoluteFile();
        Utils.saveFile(sb.toString(), out.getParent() + "/", out.getName(), false);
    }

    private static void line(StringBuilder sb, String type, String system, File genDir, String category, File soil) {
        if (!soil.isFile()) {
            return;
        }
        IMetrics metrics = MetricsFactory.createMetrics(system);
        metrics.calculate(ProjectPaths.diagramPath(system, ModelSet.MODELS), soil.getPath());

        List<String> checks = new ArrayList<>();
        Matcher m = ROW.matcher(metrics.toString());
        while (m.find()) {
            checks.add(String.format("\"%s\": [%s, %s]", m.group(1).trim(), m.group(2), m.group(3)));
        }
        sb.append(String.format("{\"type\": \"%s\", \"system\": \"%s\", \"gen\": \"%s\", \"category\": \"%s\", \"checks\": {%s}}%n",
                type, system, genDir.getName(), category, String.join(", ", checks)));
    }

    private static List<File> subdirs(File dir) {
        File[] dirs = dir.listFiles(File::isDirectory);
        return dirs == null ? new ArrayList<>() : Arrays.stream(dirs).sorted().toList();
    }
}
