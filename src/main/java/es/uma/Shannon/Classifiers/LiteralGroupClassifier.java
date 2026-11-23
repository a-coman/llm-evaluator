package es.uma.Shannon.Classifiers;

import java.util.List;

import es.uma.Shannon.GroupClassifier;

/**
 * Classifies the value of an enumeration or Boolean attribute into one of its
 * literals. Values that are not a literal (e.g. invalid enum values) are
 * skipped.
 */
public class LiteralGroupClassifier implements GroupClassifier {

    private final List<String> literals;

    public LiteralGroupClassifier(List<String> literals) {
        this.literals = literals;
    }

    @Override
    public List<String> getGroups() {
        return literals;
    }

    @Override
    public String classify(String value) {
        if (value == null) {
            return null;
        }
        // Enum literals are written as #LITERAL or Enum::LITERAL in SOIL
        String literal = value.trim().replaceFirst("^#", "").replaceFirst("^\\w+::", "");
        return literals.contains(literal) ? literal : null;
    }
}
