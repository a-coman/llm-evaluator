package es.uma.JudgeAnalysis;

import java.io.File;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

import es.uma.Checks.General;
import es.uma.Checks.MetricsRunner;
import es.uma.ProjectPaths;
import es.uma.ProjectPaths.ModelSet;
import es.uma.Utils;

/**
 * Checks every GPT_5_2 instance (300 IL + 300 CoT) against the original models and the models with the experts'
 * OCL constraints, to see how the added invariants behave beyond the 100 audited instances. Writes one row per
 * instance to judge-analysis/ocl-all-instances.tsv: well-formedness and conformance against models-with-ocl, plus
 * the failed invariant names against both model sets.
 */
public class OclAllInstancesRunner {

    private static final String DATASET = "GPT_5_2";
    private static final String OUTPUT_FILE_NAME = "ocl-all-instances.tsv";

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Set<String> audited = new LinkedHashSet<>();
        for (GeneralBatchRunner.InstanceRef ref : GeneralBatchRunner
                .loadInstances(Paths.get(GeneralBatchRunner.DATA_DIR + "GeneralBatchRunnerInstances.txt"))) {
            audited.add(ref.label());
        }

        List<String[]> instances = listInstances(); // {label, type, system, instancePath}
        System.out.println("Instances: " + instances.size() + ", audited: " + audited.size());

        StringBuilder sb = new StringBuilder();
        sb.append("instance\ttype\tsystem\tcategory\taudited\tocl_syntax\tocl_multiplicities\tocl_invariants\t")
                .append("ocl_failed\torig_invariants\torig_failed\n");

        int done = 0;
        for (String[] inst : instances) {
            String label = inst[0], type = inst[1], system = inst[2], instancePath = inst[3];
            String category = type.equals("CoT") ? label.substring(label.lastIndexOf('/') + 1).trim() : "il";

            General ocl = new General();
            ocl.calculate(ProjectPaths.diagramPath(system, ModelSet.MODELS_WITH_OCL), instancePath);
            General orig = new General();
            orig.calculate(ProjectPaths.diagramPath(system, ModelSet.MODELS), instancePath);

            sb.append(label).append('\t').append(type).append('\t').append(system).append('\t')
                    .append(category).append('\t').append(audited.contains(label) ? "yes" : "no").append('\t')
                    .append(ocl.getSyntaxErrors()).append('\t').append(ocl.getMultiplicitiesErrors()).append('\t')
                    .append(ocl.getInvariantsErrors()).append('\t').append(names(ocl.getInvariantsErrorsList()))
                    .append('\t').append(orig.getInvariantsErrors()).append('\t')
                    .append(names(orig.getInvariantsErrorsList())).append('\n');

            done++;
            System.out.println("[" + done + "/" + instances.size() + "] " + label);
        }

        Utils.saveFile(sb.toString(), GeneralBatchRunner.DATA_DIR, OUTPUT_FILE_NAME, false);
        System.out.println("Done. Wrote " + GeneralBatchRunner.DATA_DIR + OUTPUT_FILE_NAME);
    }

    private static String names(List<String> failures) {
        List<String> names = new ArrayList<>();
        for (String failure : failures) {
            names.add(GeneralRealismAnalysis.shortInvariantName(failure));
        }
        return String.join(";", names);
    }

    // Labels follow List.txt / GeneralBatchRunnerInstances.txt, e.g. "gpt_5_2 / cot / bank / gen3 / edge"
    private static List<String[]> listInstances() {
        List<String[]> out = new ArrayList<>();
        for (String type : List.of("Simple", "CoT")) {
            File typeDir = new File(ProjectPaths.datasetTypeRoot(DATASET, type));
            File[] systems = typeDir.listFiles(File::isDirectory);
            java.util.Arrays.sort(systems);
            for (File systemDir : systems) {
                String system = systemDir.getName();
                String experimentDir = GeneralBatchRunner.resolveExperimentDir(type, system);
                for (File gen : MetricsRunner.genDirs(new File(experimentDir))) {
                    String prefix = "gpt_5_2 / " + type.toLowerCase() + " / " + system + " / " + gen.getName();
                    if (type.equals("Simple")) {
                        out.add(new String[] { prefix, type, system, gen.getPath() + "/output.soil" });
                        continue;
                    }
                    for (String category : MetricsRunner.CATEGORIES) {
                        File soil = new File(gen, category + ".soil");
                        if (soil.isFile()) {
                            out.add(new String[] { prefix + " / " + category, type, system, soil.getPath() });
                        }
                    }
                }
            }
        }
        return out;
    }
}
