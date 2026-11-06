package es.uma.Shannon.Classifiers;

import java.util.List;

import es.uma.ProjectPaths;
import es.uma.Utils;
import es.uma.Shannon.GroupClassifier;

public class EnumGroupClassifier implements GroupClassifier {

    private List<String> groups;
    private String className;
    private String attributeName;
    private String system;

    public EnumGroupClassifier(String attribute, String system) {
        String[] parts = attribute.split("\\.");
        this.className = parts[0]; // Get the class name before the dot
        this.attributeName = parts[1]; // Get the attribute name after the dot
        this.system = system;
        this.groups = getGroups();
    }

    private String getClassDiagram(String system) {
        system = system.toLowerCase(); // TODO: ensure system names are always lowercase
        String filePath = ProjectPaths.diagramPath(system);
        return Utils.readFile(filePath);
    }

    @Override
    public List<String> getGroups() {

        String classDiagram = getClassDiagram(system);

        // Get the class definition body from the class diagram
        String classDefinitionPattern = "class\\s+" + className + "([\\s\\S]*?)end";
        List<String> classMatches = Utils.match(classDiagram, classDefinitionPattern);
        if (classMatches.isEmpty()) {
            throw new IllegalArgumentException(
                    "Class " + className + " not found in the class diagram of " + system + ".");
        }
        String classBody = classMatches.get(0); // Only one match for that class name

        // Get the enum name from the attribute type from the class body
        String enumNamePattern = attributeName + "\\s*:\\s*([A-Za-z0-9_]+)";
        List<String> enumNameMatches = Utils.match(classBody, enumNamePattern);
        if (enumNameMatches.isEmpty()) {
            throw new IllegalArgumentException(
                    "Attribute " + attributeName + " not found in class " + className + " of " + system + ".");
        }
        String enumName = enumNameMatches.get(0); // Only one match for that attribute name

        // Get the enum groups from the class diagram
        String enumGroupsPattern = "enum\\s+" + enumName + "\\s*\\{([^}]*)\\}";
        List<String> enumGroupsMatches = Utils.match(classDiagram, enumGroupsPattern);
        if (enumGroupsMatches.isEmpty()) {
            throw new IllegalArgumentException(
                    "Enum " + enumName + " not found in the class diagram of " + system + ".");
        }
        String enumGroupsBody = enumGroupsMatches.get(0);
        if (enumGroupsBody.isEmpty()) {
            throw new IllegalArgumentException(
                    "Enum " + enumName + " has no values in the class diagram of " + system + ".");
        }

        // Extract the individual enum group names
        String[] groupsArray = enumGroupsBody.replaceAll("\\s+", "").split(",");

        return List.of(groupsArray);
    }

    @Override
    public String classify(String value) {

        if (value == null) {
            return null;
        }

        value = value.replace("#", ""); // Remove # if present in the value
        if (groups.contains(value)) {
            return value;
        } else {
            return null; // Return null if the value does not match any group (e.g., invalid enum value)
            // throw new IllegalArgumentException("Value " + value + " not found in enum " +
            // attributeName + " of class " + className + " in " + system + ".");
        }

    }

    // Main for testing
    public static void main(String[] args) {
        EnumGroupClassifier classifier = new EnumGroupClassifier("Note.type", "addressbook");
        List<String> groups = classifier.getGroups();
        System.out.println(groups);
    }
}
