package es.uma.Similarity;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Values of a set of instances grouped by attribute. Diversity is computed per
 * attribute, comparing only values of the same attribute, and then averaged
 * over the attributes with at least two values, each attribute with the same
 * weight.
 *
 * Keys are "system/Class.attribute", so that metrics of several domain models
 * can be aggregated without mixing attributes that share a name.
 */
public class SimilarityMetrics {
    private final Map<String, List<Double>> numericAttributes = new LinkedHashMap<>();
    private final Map<String, List<String>> stringAttributes = new LinkedHashMap<>();

    /** Diversity of a single attribute; NaN for the metrics it has no pair for. */
    public record AttributeResult(String key, int values, long distinct, double numeric,
            double stringEquals, double stringLv) {
    }

    public void addInstance(String system, ModelAttributes.Values values) {
        cachedResults = null;
        values.numeric().forEach((key, list) -> numericAttributes
                .computeIfAbsent(system + "/" + key, k -> new ArrayList<>()).addAll(list));
        values.strings().forEach((key, list) -> stringAttributes
                .computeIfAbsent(system + "/" + key, k -> new ArrayList<>()).addAll(list));
    }

    public void aggregate(SimilarityMetrics other) {
        cachedResults = null;
        other.numericAttributes.forEach((key, list) -> numericAttributes
                .computeIfAbsent(key, k -> new ArrayList<>()).addAll(list));
        other.stringAttributes.forEach((key, list) -> stringAttributes
                .computeIfAbsent(key, k -> new ArrayList<>()).addAll(list));
    }

    public SimilarityResult calculate() {
        double numeric = mean(attributeResults().stream().mapToDouble(AttributeResult::numeric).toArray());
        double stringEquals = mean(
                attributeResults().stream().mapToDouble(AttributeResult::stringEquals).toArray());
        double stringLv = mean(attributeResults().stream().mapToDouble(AttributeResult::stringLv).toArray());
        return new SimilarityResult(numeric, stringEquals, stringLv);
    }

    private List<AttributeResult> cachedResults;

    /** Per-attribute diversity, numeric attributes first. */
    public List<AttributeResult> attributeResults() {
        if (cachedResults != null) {
            return cachedResults;
        }
        List<AttributeResult> results = new ArrayList<>();
        numericAttributes.forEach((key, list) -> results.add(new AttributeResult(key, list.size(),
                list.stream().distinct().count(), SimilarityMethod.calculateNumeric(list), Double.NaN,
                Double.NaN)));
        stringAttributes.forEach((key, list) -> results.add(new AttributeResult(key, list.size(),
                list.stream().distinct().count(), Double.NaN, SimilarityMethod.calculateStringEquals(list),
                SimilarityMethod.calculateStringLv(list))));
        cachedResults = results;
        return results;
    }

    // Mean over the non-NaN values; NaN if there is none
    static double mean(double[] values) {
        double sum = 0;
        int count = 0;
        for (double v : values) {
            if (!Double.isNaN(v)) {
                sum += v;
                count++;
            }
        }
        return count == 0 ? Double.NaN : sum / count;
    }
}
