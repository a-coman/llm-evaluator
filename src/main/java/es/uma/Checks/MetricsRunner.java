package es.uma.Checks;

import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

import es.uma.ProjectPaths;
import es.uma.ProjectPaths.ModelSet;
import es.uma.Realism.IMetrics;
import es.uma.Realism.MetricsFactory;
import es.uma.Utils;

/**
 * Well-formedness (syntax), conformance (multiplicities, invariants) and realism (domain-specific)
 * metrics for one experiment folder: <dataset>/<Type>/<system>/<time>/. Writes metrics.md into that
 * folder (metrics-ocl.md when checked against models-with-ocl).
 *
 * Generations are the gen<N> folders found in the experiment. Simple reads gen<N>/output.soil, CoT reads
 * gen<N>/<category>.soil for each category in CATEGORIES that exists.
 */
public class MetricsRunner {

    // Same order as CategoryPrompts in llm-instancer
    public static final List<String> CATEGORIES = List.of("baseline", "boundary", "complex", "edge", "invalid");

    // Run metrics for every experiment in a dataset
    public static void runDataset(String dataset, ModelSet modelSet) {
        for (String type : List.of("Simple", "CoT")) {
            File typeDir = new File(ProjectPaths.datasetTypeRoot(dataset, type));
            for (File systemDir : subdirs(typeDir)) {
                for (File experimentDir : subdirs(systemDir)) {
                    if (genDirs(experimentDir).isEmpty()) {
                        continue;
                    }
                    run(dataset, type, systemDir.getName(), experimentDir.getPath() + "/", modelSet,
                            experimentDir.getPath() + "/");
                }
            }
        }
    }

    // Run metrics for one experiment of a dataset, e.g. ("GPT_5_2", "Simple", "bank", "18-02-2026--09-49-16")
    public static void run(String dataset, String type, String system, String time, ModelSet modelSet) {
        String experimentPath = ProjectPaths.datasetTypeRoot(dataset, type) + system + "/" + time + "/";
        run(dataset, type, system, experimentPath, modelSet, experimentPath);
    }

    /**
     * @param modelName      Shown in the summary table (the dataset name, e.g. GPT_5_2)
     * @param experimentPath Folder holding the gen<N> folders, with trailing slash
     * @param outputPath     Folder where the report is written, with trailing slash
     */
    public static void run(String modelName, String type, String system, String experimentPath, ModelSet modelSet,
            String outputPath) {
        if (!type.equals("Simple") && !type.equals("CoT")) {
            throw new IllegalArgumentException("Invalid type: " + type + ". Valid types: Simple, CoT");
        }

        String diagramPath = ProjectPaths.diagramPath(system, modelSet);
        List<File> gens = genDirs(new File(experimentPath));
        System.out.println("Metrics for " + experimentPath + " (" + gens.size() + " generations, diagram "
                + diagramPath + ")");

        StringBuilder sb = new StringBuilder();
        General sumGeneral = new General();
        IMetrics sumSpecific = MetricsFactory.createMetrics(system);

        // For each generation
        for (int i = 0; i < gens.size(); i++) {
            int gen = i + 1;
            String genPath = gens.get(i).getPath() + "/";
            sb.append("# Generation ").append(gen).append("\n");
            General genGeneral = new General();
            IMetrics genSpecific = MetricsFactory.createMetrics(system);

            if (type.equals("CoT")) {
                for (String category : CATEGORIES) {
                    String instancePath = genPath + category + ".soil";
                    if (!new File(instancePath).isFile()) {
                        continue;
                    }

                    sb.append("## Category ").append(category).append("\n");
                    String instance = Utils.readFile(instancePath);
                    sb.append("```\n").append(instance).append("\n```\n");

                    // Calculate category-level metrics
                    General catGeneral = new General();
                    IMetrics catSpecific = MetricsFactory.createMetrics(system);

                    // Calculate and output category metrics
                    switch (category) {
                        // For invalid instances -> partial checks (syntax), all semantics
                        case "invalid":
                            catGeneral.calculateInvalid(diagramPath, instancePath);
                            catSpecific.calculate(diagramPath, instancePath);
                            sb.append(catGeneral.invalidToString()).append("\n");
                            sb.append(catSpecific.toString()).append("\n");
                            break;
                        // Otherwise -> all checks, all semantics
                        default:
                            catGeneral.calculate(diagramPath, instancePath);
                            catSpecific.calculate(diagramPath, instancePath);
                            sb.append(catGeneral.toString()).append("\n");
                            sb.append(catSpecific.toString()).append("\n");
                            break;
                    }

                    // Aggregate category metrics into generation metrics
                    genGeneral.aggregate(catGeneral);
                    genSpecific.aggregate(catSpecific);
                }
            }

            if (type.equals("Simple")) {
                String instancePath = genPath + "output.soil";
                genGeneral.calculate(diagramPath, instancePath);
                genSpecific.calculate(diagramPath, instancePath);
                String instance = Utils.readFile(instancePath);
                sb.append("```\n").append(instance).append("\n```\n");
            }

            // Aggregate generation metrics into summary metrics
            sumGeneral.aggregate(genGeneral);
            sumSpecific.aggregate(genSpecific);

            // Output generation metrics
            sb.append("## Generation ").append(gen).append(" summary\n");
            sb.append(genGeneral.toString()).append("\n");

            if (type.equals("CoT")) {
                sb.append(genGeneral.invalidToString()).append("\n");
            }

            sb.append(genSpecific.toString()).append("\n");
        }

        // Output summary metrics and save
        sb.append("# Summary for all generations\n");
        sb.append("| Summary | Value | \n").append("|---|---| \n");
        sb.append("| Model | ").append(modelName).append(" | \n");
        sb.append("| Type | ").append(type).append(" | \n");
        sb.append("| System | ").append(system).append(" | \n");
        sb.append("| Number of generations | ").append(gens.size()).append(" | \n\n");
        sb.append(sumGeneral.toString()).append("\n");

        if (type.equals("CoT")) {
            sb.append(sumGeneral.invalidToString()).append("\n");
        }

        sb.append(sumSpecific.toString()).append("\n");

        String fileName = modelSet == ModelSet.MODELS_WITH_OCL ? "metrics-ocl.md" : "metrics.md";
        Utils.saveFile(sb.toString(), outputPath, fileName, false);
    }

    // gen<N> folders sorted by N
    public static List<File> genDirs(File experimentDir) {
        File[] dirs = experimentDir.listFiles(f -> f.isDirectory() && f.getName().matches("gen\\d+"));
        if (dirs == null) {
            return new ArrayList<>();
        }
        return Arrays.stream(dirs)
                .sorted(Comparator.comparingInt(f -> Integer.parseInt(f.getName().substring(3))))
                .toList();
    }

    private static List<File> subdirs(File dir) {
        File[] dirs = dir.listFiles(File::isDirectory);
        if (dirs == null) {
            return new ArrayList<>();
        }
        return Arrays.stream(dirs).sorted().toList();
    }

    public static void main(String[] args) {
        MetricsRunner.run("GPT_5_2", "Simple", "bank", "18-02-2026--09-49-16", ModelSet.MODELS);
    }
}
