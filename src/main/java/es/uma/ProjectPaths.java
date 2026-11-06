package es.uma;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

/**
 * Resolves where domain models and datasets are read from. Everything lives in src/main/resources, using
 * the same layout as instagen's docs folder:
 *   models/<system>/diagram.use            (docs/models/<system>/diagram.use)
 *   models-with-ocl/<system>/diagram.use   (docs/experts-judge/models-with-ocl/<system>/diagram.use)
 *   examples/<name>/diagram.use            (local extra models, gitignored)
 *   dataset/<MODEL>/<Type>/<system>/<time>/gen<N>/...   (docs/instances/<MODEL>/...)
 *
 * Reports are written inside the dataset they were computed from.
 */
public final class ProjectPaths {

    public enum ModelSet {
        MODELS("models"),
        MODELS_WITH_OCL("models-with-ocl");

        private final String dir;

        ModelSet(String dir) {
            this.dir = dir;
        }
    }

    private static final Path RESOURCES = Paths.get("src", "main", "resources");
    private static final Path EXAMPLES = RESOURCES.resolve("examples");
    private static final Path DATASETS = RESOURCES.resolve("dataset");

    private ProjectPaths() {
    }

    /** A file under the given model set, e.g. "bank/diagram.use" or "syntax_example.soil", falling back to examples/. */
    public static String modelPath(ModelSet set, String relative) {
        Path model = RESOURCES.resolve(set.dir).resolve(relative);
        if (Files.exists(model)) {
            return model.toString();
        }
        Path example = EXAMPLES.resolve(relative);
        if (Files.exists(example)) {
            return example.toString();
        }
        return model.toString(); // Missing everywhere: let the caller fail on the expected path
    }

    public static String modelPath(String relative) {
        return modelPath(ModelSet.MODELS, relative);
    }

    public static String diagramPath(String system, ModelSet set) {
        return modelPath(set, system.toLowerCase() + "/diagram.use");
    }

    public static String diagramPath(String system) {
        return diagramPath(system, ModelSet.MODELS);
    }

    /** Root of a dataset (e.g. "GPT_5_2"), with trailing slash: src/main/resources/dataset/<dataset>/. */
    public static String datasetRoot(String dataset) {
        return DATASETS.resolve(dataset) + "/";
    }

    /** Folder for the reports of one type of a dataset: <datasetRoot>/<type>/. */
    public static String datasetTypeRoot(String dataset, String type) {
        return datasetRoot(dataset) + type + "/";
    }

    /** Folder for local data files of a package, e.g. src/main/resources/judge-analysis/. */
    public static String resourcesPath(String relative) {
        return RESOURCES.resolve(relative) + "/";
    }
}
