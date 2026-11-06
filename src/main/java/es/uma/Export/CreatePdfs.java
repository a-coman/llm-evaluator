package es.uma.Export;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.stream.Stream;

import es.uma.ProjectPaths;
import es.uma.ProjectPaths.ModelSet;
import es.uma.Use;

/**
 * Renders every .soil instance of a dataset as a PDF object diagram next to it (USE headless export).
 * Dataset layout: <dataset>/<Type>/<system>/<time>/gen<N>/*.soil
 */
public class CreatePdfs {

    public static void main(String[] args) {
        exportDataset("GPT_5_2", ModelSet.MODELS);
    }

    public static void exportDataset(String dataset, ModelSet modelSet) {
        Path root = Paths.get(ProjectPaths.datasetRoot(dataset));
        if (!Files.isDirectory(root)) {
            System.err.println("Dataset directory does not exist: " + root);
            return;
        }

        System.out.println("Starting PDF creation for " + root);
        List<Path> soils;
        try (Stream<Path> paths = Files.walk(root)) {
            soils = paths.filter(Files::isRegularFile)
                    .filter(p -> p.toString().endsWith(".soil"))
                    .sorted()
                    .toList();
        } catch (IOException e) {
            throw new RuntimeException("Failed to list " + root, e);
        }

        Use use = new Use();
        try {
            for (Path path : soils) {
                try {
                    createPdf(use, path, root, modelSet);
                } catch (Exception e) {
                    System.err.println("Error processing file: " + path);
                    e.printStackTrace();
                }
            }
        } finally {
            use.close();
        }
        System.out.println("Finished.");
    }

    // Renders the instances of one experiment folder (<dataset>/<Type>/<system>/<time>/)
    public static void exportExperiment(String experimentPath, String system, ModelSet modelSet) {
        String diagramPath = ProjectPaths.diagramPath(system, modelSet);
        List<Path> soils;
        try (Stream<Path> paths = Files.walk(Paths.get(experimentPath))) {
            soils = paths.filter(Files::isRegularFile)
                    .filter(p -> p.toString().endsWith(".soil"))
                    .sorted()
                    .toList();
        } catch (IOException e) {
            throw new RuntimeException("Failed to list " + experimentPath, e);
        }

        Use use = new Use();
        try {
            for (Path path : soils) {
                use.instanceToPdf(diagramPath, path.toString());
            }
        } finally {
            use.close();
        }
    }

    private static void createPdf(Use use, Path instancePath, Path datasetRoot, ModelSet modelSet) {
        // Structure: {Simple|CoT}/{system}/{time}/gen{N}/{file}.soil
        Path relativePath = datasetRoot.relativize(instancePath);
        if (relativePath.getNameCount() < 3) {
            System.err.println("Skipping path with unexpected structure: " + relativePath);
            return;
        }

        String system = relativePath.getName(1).toString();
        Path diagramPath = Paths.get(ProjectPaths.diagramPath(system, modelSet));
        if (!Files.exists(diagramPath)) {
            System.err.println("Diagram not found for system '" + system + "' at: " + diagramPath);
            return;
        }

        System.out.println("Generating PDF for: " + instancePath);
        use.instanceToPdf(diagramPath.toString(), instancePath.toString());
    }
}
