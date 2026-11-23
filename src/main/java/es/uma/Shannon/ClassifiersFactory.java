package es.uma.Shannon;

import es.uma.Shannon.Classifiers.AgeGroupClassifier;
import es.uma.Shannon.Classifiers.LiteralGroupClassifier;

public class ClassifiersFactory {

    public static GroupClassifier getClassifier(String attribute, String system) {

        // Enumeration and Boolean attributes of the domain model -> one group per literal
        CategoricalAttributes.Attribute categorical = CategoricalAttributes.forSystem(system).get(attribute);
        if (categorical != null) {
            return new LiteralGroupClassifier(categorical.literals());
        }

        // Otherwise, specific classifiers
        switch (attribute) {
            case "Person.age":
                return new AgeGroupClassifier();

            default:
                throw new IllegalArgumentException("Unknown classifier type: " + attribute);
        }
    }

}
