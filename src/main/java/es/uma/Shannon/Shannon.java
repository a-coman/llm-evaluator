package es.uma.Shannon;

import java.util.List;
import java.util.Map;
import java.util.LinkedHashMap;
import java.util.ArrayList;

import es.uma.ProjectPaths;
import es.uma.Extractor;
import es.uma.Table;
import es.uma.Utils;

public class Shannon {
    public static void main(String[] args) {
        calculateShannon("GPT_4O");
    }

    private static Map<String, List<String>> normalizeAttributes(Map<String, List<String>> extractedAttributes,
            List<String> expectedAttributes) {
        Map<String, List<String>> normalized = new LinkedHashMap<>();

        for (String attribute : expectedAttributes) {
            List<String> values = extractedAttributes.get(attribute);
            normalized.put(attribute, values != null ? new ArrayList<>(values) : new ArrayList<>());
        }

        return normalized;
    }

    private static String calculateSimple(Map<String, Map<String, List<String>>> simplePaths) {

        StringBuilder output = new StringBuilder();

        output.append("# Simple\n\n");

        for (String system : simplePaths.keySet()) {

            Domain domain = null;
            try {
                domain = Domain.valueOf(system.toUpperCase());
            } catch (IllegalArgumentException e) {
                System.out.println("Unknown system: " + system);
                continue;
            }

            List<String> attributeNames = (domain != null) ? domain.getAttributes() : List.of();

            output.append("## " + system + "\n\n");
            Map<String, List<String>> genMap = simplePaths.get(system);

            Table systemTable = new Table(system, genMap.keySet().toArray(new String[0]),
                    attributeNames.toArray(new String[0]));
            ShannonMetrics systemMetrics = new ShannonMetrics();

            // Whithin instances
            for (String gen : genMap.keySet()) {
                String filePath = genMap.get(gen).get(0); // Single output.soil
                String instance = Utils.readFile(filePath);
                Map<String, List<String>> attributes = Extractor.getInstanceAttributes(instance, attributeNames); // attributeName,
                                                                                                                  // listOfValues
                attributes = normalizeAttributes(attributes, attributeNames);

                systemTable.setColumnsNumberAttributes(gen, attributes);

                ShannonMetrics genMetrics = new ShannonMetrics();

                genMetrics.addAttributesMap(attributes, system);
                systemMetrics.addAttributesMap(attributes, system);

                output.append("### " + gen + "\n\n");
                System.out.println("Calculating within " + system + "/" + gen + "...");

                List<Table> genTables = genMetrics.calculate();
                for (Table table : genTables) {
                    output.append(table.toMarkdown()).append("\n\n");
                }
            }

            // Across instances
            output.append("### ALL Gen \n\n");
            System.out.println("Calculating across " + system + "...");
            List<Table> systemTables = systemMetrics.calculate();
            for (Table table : systemTables) {
                output.append(table.toMarkdown()).append("\n\n");
            }
        }

        return output.toString();
    }

    private static String calculateCoT(Map<String, Map<String, List<String>>> cotPaths) {
        StringBuilder output = new StringBuilder();
        output.append("# CoT\n\n");

        for (String system : cotPaths.keySet()) {
            Domain domain = null;
            try {
                domain = Domain.valueOf(system.toUpperCase());
            } catch (IllegalArgumentException e) {
                System.out.println("Unknown system: " + system);
                continue;
            }

            List<String> attributeNames = (domain != null) ? domain.getAttributes() : List.of();

            output.append("## " + system + "\n\n");
            Map<String, List<String>> genMap = cotPaths.get(system);

            ShannonMetrics systemMetrics = new ShannonMetrics();

            for (String gen : genMap.keySet()) {
                output.append("### " + gen + "\n\n");
                List<String> categoryFiles = genMap.get(gen);

                ShannonMetrics genMetrics = new ShannonMetrics();

                for (String filePath : categoryFiles) {
                    String instance = Utils.readFile(filePath);
                    Map<String, List<String>> attributes = Extractor.getInstanceAttributes(instance, attributeNames);
                    attributes = normalizeAttributes(attributes, attributeNames);

                    genMetrics.addAttributesMap(attributes, system);
                    systemMetrics.addAttributesMap(attributes, system);

                    String category = new java.io.File(filePath).getName().replace(".soil", "");
                    output.append("#### " + category + "\n\n");

                    ShannonMetrics categoryMetrics = new ShannonMetrics();
                    categoryMetrics.addAttributesMap(attributes, system);

                    System.out.println("Calculating within " + system + "/" + gen + "/" + category + "...");

                    List<Table> catTables = categoryMetrics.calculate();
                    for (Table table : catTables) {
                        output.append(table.toMarkdown()).append("\n\n");
                    }
                }

                // Across categories (within generation)
                output.append("#### ALL Categories\n\n");
                System.out.println("Calculating across " + system + "/" + gen + "...");
                List<Table> genTables = genMetrics.calculate();
                for (Table table : genTables) {
                    output.append(table.toMarkdown()).append("\n\n");
                }
            }

            // Across generations (within system)
            output.append("### ALL Gen\n\n");
            System.out.println("Calculating across " + system + "...");
            List<Table> systemTables = systemMetrics.calculate();
            for (Table table : systemTables) {
                output.append(table.toMarkdown()).append("\n\n");
            }
        }

        return output.toString();
    }

    public static void calculateShannon(String dataset) {

        Map<String, Map<String, List<String>>> simplePaths = Utils.getPaths("Simple", dataset);
        Map<String, Map<String, List<String>>> cotPaths = Utils.getPaths("CoT", dataset);

        String simpleOutput = calculateSimple(simplePaths);
        Utils.saveFile(simpleOutput, ProjectPaths.datasetTypeRoot(dataset, "Simple"), "simpleShannon.md", false);

        String cotOutput = calculateCoT(cotPaths);
        Utils.saveFile(cotOutput, ProjectPaths.datasetTypeRoot(dataset, "CoT"), "cotShannon.md", false);
        System.out.println("Shannon metrics calculated and saved.");
    }

}
