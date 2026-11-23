package es.uma.Shannon;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import es.uma.ProjectPaths;
import es.uma.Utils;

/**
 * Enumeration- and Boolean-typed attributes of a domain model, i.e. the
 * attributes whose values come from a small fixed set of literals and are
 * therefore measured with Shannon evenness instead of pairwise distance.
 *
 * Unlike for coverage, attributes are keyed by the class that declares them
 * ("Class.attribute"): values assigned to objects of a subclass are pooled
 * under the declaring class, since evenness concerns the literals of the
 * attribute and not the class that uses it. E.g. Vehicle.vehicleTypeCode pools
 * the values of Vehicle and Truck objects.
 */
public class CategoricalAttributes {

    public enum Kind {
        ENUM, BOOLEAN
    }

    public record Attribute(String className, String name, Kind kind, List<String> literals) {
        public String key() {
            return className + "." + name;
        }
    }

    private static final Pattern ENUM_PATTERN = Pattern.compile("enum\\s+(\\w+)\\s*\\{([^}]*)\\}");
    private static final Pattern CLASS_PATTERN = Pattern
            .compile("^(?:abstract\\s+)?class\\s+(\\w+)(?:\\s*<\\s*(\\w+))?\\s*$");
    private static final Pattern ATTRIBUTE_PATTERN = Pattern.compile("^(\\w+)\\s*:\\s*(\\w+)\\s*$");
    private static final Pattern NEW_INSTANCE_PATTERN = Pattern.compile("!new\\s+(\\w+)\\('([^']+)'\\)");
    private static final Pattern ASSIGNMENT_PATTERN = Pattern
            .compile("!(?:set\\s+)?(\\w+)\\.(\\w+)\\s*:=\\s*(?:'([^']*)'|(\\S+))");
    private static final List<String> BOOLEAN_LITERALS = List.of("true", "false");

    private static final Map<String, CategoricalAttributes> CACHE = new HashMap<>();

    private final Map<String, String> parents = new HashMap<>();
    private final Map<String, Attribute> attributes = new LinkedHashMap<>();

    public static synchronized CategoricalAttributes forSystem(String system) {
        return CACHE.computeIfAbsent(system.toLowerCase(),
                s -> new CategoricalAttributes(Utils.readFile(ProjectPaths.diagramPath(s))));
    }

    public CategoricalAttributes(String model) {
        Map<String, List<String>> enums = new HashMap<>();
        Matcher enumMatcher = ENUM_PATTERN.matcher(model);
        while (enumMatcher.find()) {
            List<String> literals = new ArrayList<>();
            for (String literal : enumMatcher.group(2).split(",")) {
                if (!literal.isBlank()) {
                    literals.add(literal.trim());
                }
            }
            enums.put(enumMatcher.group(1), List.copyOf(literals));
        }

        String currentClass = null;
        boolean inAttributes = false;
        for (String rawLine : model.split("\\R")) {
            String line = rawLine.trim();
            if (line.isEmpty() || line.startsWith("--")) {
                continue;
            }

            Matcher classMatcher = CLASS_PATTERN.matcher(line);
            if (classMatcher.matches()) {
                currentClass = classMatcher.group(1);
                inAttributes = false;
                if (classMatcher.group(2) != null) {
                    parents.put(currentClass, classMatcher.group(2));
                }
                continue;
            }
            if (currentClass == null) {
                continue;
            }
            if (line.equals("end")) {
                currentClass = null;
                inAttributes = false;
                continue;
            }
            if (line.equals("attributes")) {
                inAttributes = true;
                continue;
            }
            if (line.equals("operations") || line.equals("constraints")) {
                inAttributes = false;
                continue;
            }
            if (!inAttributes) {
                continue;
            }

            Matcher attributeMatcher = ATTRIBUTE_PATTERN.matcher(line);
            if (!attributeMatcher.matches()) {
                continue;
            }
            String name = attributeMatcher.group(1);
            String type = attributeMatcher.group(2);
            Attribute attribute = null;
            if (enums.containsKey(type)) {
                attribute = new Attribute(currentClass, name, Kind.ENUM, enums.get(type));
            } else if (type.equals("Boolean")) {
                attribute = new Attribute(currentClass, name, Kind.BOOLEAN, BOOLEAN_LITERALS);
            }
            if (attribute != null) {
                attributes.put(attribute.key(), attribute);
            }
        }
    }

    public List<String> keys() {
        return new ArrayList<>(attributes.keySet());
    }

    public Attribute get(String key) {
        return attributes.get(key);
    }

    /**
     * Extracts the raw values of every categorical attribute from a SOIL
     * instance. Every attribute is present in the result, with an empty list if
     * the instance assigns no value to it.
     */
    public Map<String, List<String>> extract(String instance) {
        Map<String, List<String>> result = new LinkedHashMap<>();
        attributes.keySet().forEach(key -> result.put(key, new ArrayList<>()));

        Map<String, String> instanceToClass = new HashMap<>();
        Matcher newMatcher = NEW_INSTANCE_PATTERN.matcher(instance);
        while (newMatcher.find()) {
            instanceToClass.put(newMatcher.group(2), newMatcher.group(1));
        }

        Matcher assignmentMatcher = ASSIGNMENT_PATTERN.matcher(instance);
        while (assignmentMatcher.find()) {
            String className = instanceToClass.get(assignmentMatcher.group(1));
            String attributeName = assignmentMatcher.group(2);
            String value = assignmentMatcher.group(3) != null ? assignmentMatcher.group(3)
                    : assignmentMatcher.group(4);

            // Walk up the hierarchy to the class that declares the attribute
            for (String c = className; c != null; c = parents.get(c)) {
                List<String> values = result.get(c + "." + attributeName);
                if (values != null) {
                    values.add(value);
                    break;
                }
            }
        }
        return result;
    }

    // Main for testing: lists the categorical attributes of every domain model
    public static void main(String[] args) {
        for (String system : List.of("addressbook", "bank", "football", "hotelmanagement", "myexpenses",
                "pickupnet", "restaurant", "statemachine", "vehiclerental", "videoclub")) {
            CategoricalAttributes model = forSystem(system);
            System.out.println(system);
            model.attributes.values().forEach(a -> System.out
                    .println("  " + a.kind() + " " + a.key() + " " + a.literals()));
        }
    }
}
