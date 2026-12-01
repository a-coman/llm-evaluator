package es.uma.Similarity;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import es.uma.ProjectPaths;
import es.uma.Utils;

/**
 * Numeric and string attributes of a domain model, read from its .use file,
 * whose values are compared pairwise for value diversity. Enumeration and
 * Boolean attributes are left out, since they are measured with Shannon
 * evenness.
 *
 * Integer and Real attributes are numeric. String attributes and attributes of
 * a custom data type built from a string (e.g. Date('2026-02-10')) are strings.
 *
 * Attributes are keyed by the class that declares them ("Class.attribute"), as
 * in es.uma.Shannon.CategoricalAttributes: values assigned to objects of a
 * subclass are pooled under the declaring class.
 */
public class ModelAttributes {

    public enum Kind {
        NUMERIC, STRING
    }

    public record Attribute(String className, String name, String type, Kind kind) {
        public String key() {
            return className + "." + name;
        }
    }

    /** Values of each attribute in one instance, keyed by "Class.attribute". */
    public record Values(Map<String, List<Double>> numeric, Map<String, List<String>> strings) {
    }

    private static final Pattern DATATYPE_PATTERN = Pattern.compile("^dataType\\s+(\\w+)\\s*$");
    private static final Pattern CLASS_PATTERN = Pattern
            .compile("^(?:abstract\\s+)?class\\s+(\\w+)(?:\\s*<\\s*(\\w+))?\\s*$");
    private static final Pattern ATTRIBUTE_PATTERN = Pattern.compile("^(\\w+)\\s*:\\s*(\\w+)\\s*$");
    private static final Pattern NEW_INSTANCE_PATTERN = Pattern.compile("!new\\s+(\\w+)\\('([^']+)'\\)");
    private static final Pattern ASSIGNMENT_PATTERN = Pattern
            .compile("(?m)^\\s*!(?:set\\s+)?(\\w+)\\.(\\w+)\\s*:=\\s*(.*?)\\s*$");
    // A quoted SOIL string, possibly inside a constructor call; escaped quotes (O\'Rourke) are part of the value
    private static final Pattern STRING_VALUE = Pattern.compile("^(?:[A-Z]\\w*\\(\\s*)?'((?:[^'\\\\]|\\\\.)*)'");
    private static final Pattern NUMERIC_VALUE = Pattern.compile("^-?\\d+(?:\\.\\d+)?$");

    private static final Map<String, ModelAttributes> CACHE = new HashMap<>();

    private final Map<String, String> parents = new HashMap<>();
    private final Map<String, Attribute> attributes = new LinkedHashMap<>();

    public static synchronized ModelAttributes forSystem(String system) {
        return CACHE.computeIfAbsent(system.toLowerCase(),
                s -> new ModelAttributes(Utils.readFile(ProjectPaths.diagramPath(s))));
    }

    public ModelAttributes(String model) {
        Set<String> dataTypes = new HashSet<>();
        for (String rawLine : model.split("\\R")) {
            Matcher dataTypeMatcher = DATATYPE_PATTERN.matcher(rawLine.trim());
            if (dataTypeMatcher.matches()) {
                dataTypes.add(dataTypeMatcher.group(1));
            }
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
            Kind kind = null;
            if (type.equals("Integer") || type.equals("Real")) {
                kind = Kind.NUMERIC;
            } else if (type.equals("String") || dataTypes.contains(type)) {
                kind = Kind.STRING;
            }
            if (kind != null) {
                Attribute attribute = new Attribute(currentClass, name, type, kind);
                attributes.put(attribute.key(), attribute);
            }
        }
    }

    public List<Attribute> attributes() {
        return new ArrayList<>(attributes.values());
    }

    public Attribute get(String key) {
        return attributes.get(key);
    }

    /**
     * Extracts the values of every numeric and string attribute from a SOIL
     * instance. Every attribute of the model is present in the result, with an
     * empty list if the instance assigns no value to it. Values that do not
     * match the declared type (e.g. a quoted number for an Integer) are skipped.
     */
    public Values extract(String instance) {
        Map<String, List<Double>> numeric = new LinkedHashMap<>();
        Map<String, List<String>> strings = new LinkedHashMap<>();
        for (Attribute attribute : attributes.values()) {
            if (attribute.kind() == Kind.NUMERIC) {
                numeric.put(attribute.key(), new ArrayList<>());
            } else {
                strings.put(attribute.key(), new ArrayList<>());
            }
        }

        Map<String, String> objectToClass = new HashMap<>();
        Matcher newMatcher = NEW_INSTANCE_PATTERN.matcher(instance);
        while (newMatcher.find()) {
            objectToClass.put(newMatcher.group(2), newMatcher.group(1));
        }

        Matcher assignmentMatcher = ASSIGNMENT_PATTERN.matcher(instance);
        while (assignmentMatcher.find()) {
            String className = objectToClass.get(assignmentMatcher.group(1));
            String attributeName = assignmentMatcher.group(2);
            String value = assignmentMatcher.group(3);

            // Walk up the hierarchy to the class that declares the attribute
            Attribute attribute = null;
            for (String c = className; c != null && attribute == null; c = parents.get(c)) {
                attribute = attributes.get(c + "." + attributeName);
            }
            if (attribute == null) {
                continue;
            }

            if (attribute.kind() == Kind.NUMERIC) {
                if (NUMERIC_VALUE.matcher(value).matches()) {
                    numeric.get(attribute.key()).add(Double.parseDouble(value));
                }
            } else {
                Matcher stringMatcher = STRING_VALUE.matcher(value);
                if (stringMatcher.find()) {
                    strings.get(attribute.key()).add(unescape(stringMatcher.group(1)));
                }
            }
        }
        return new Values(numeric, strings);
    }

    // Resolves the escape sequences of a SOIL string literal, e.g. \' -> ' and \n -> newline
    static String unescape(String value) {
        StringBuilder result = new StringBuilder(value.length());
        for (int i = 0; i < value.length(); i++) {
            char c = value.charAt(i);
            if (c == '\\' && i + 1 < value.length()) {
                char next = value.charAt(++i);
                result.append(switch (next) {
                    case 'n' -> '\n';
                    case 't' -> '\t';
                    case 'r' -> '\r';
                    default -> next;
                });
            } else {
                result.append(c);
            }
        }
        return result.toString();
    }

    // Main for testing: lists the numeric and string attributes of every domain model
    public static void main(String[] args) {
        for (String system : List.of("addressbook", "bank", "football", "hotelmanagement", "myexpenses",
                "pickupnet", "restaurant", "statemachine", "vehiclerental", "videoclub")) {
            ModelAttributes model = forSystem(system);
            System.out.println(system);
            model.attributes.values().forEach(a -> System.out
                    .println("  " + a.kind() + " " + a.key() + " : " + a.type()));
        }
    }
}
