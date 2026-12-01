package es.uma.Similarity;

import java.util.List;
import java.util.stream.IntStream;

public class SimilarityMethod {

    // Pairwise diversity of the values of a single attribute. With fewer than two
    // values there is no pair to compare, so the result is NaN and the attribute
    // is left out of any average.

    // Exact match: share of unordered pairs whose numbers differ
    public static double calculateNumeric(List<Double> numericAttributes) {
        if (numericAttributes == null || numericAttributes.size() < 2) {
            return Double.NaN;
        }
        double sum = 0;
        double iterations = 0; // (n * (n - 1)) / 2.0;
        for (int i = 0; i < numericAttributes.size(); i++) {
            for (int j = i + 1; j < numericAttributes.size(); j++) {
                iterations++;
                double d1 = numericAttributes.get(i);
                double d2 = numericAttributes.get(j);
                if (d1 != d2) {
                    sum += 1.0;
                }
            }
        }

        return sum / iterations;
    }

    // Exact match: share of unordered pairs whose strings differ
    public static double calculateStringEquals(List<String> stringAttributes) {
        if (stringAttributes == null || stringAttributes.size() < 2) {
            return Double.NaN;
        }

        double sum = 0;
        double iterations = 0;
        for (int i = 0; i < stringAttributes.size(); i++) {
            for (int j = i + 1; j < stringAttributes.size(); j++) {
                iterations++;
                if (!stringAttributes.get(i).equals(stringAttributes.get(j))) {
                    sum += 1.0;
                }
            }
        }

        return sum / iterations;
    }

    // Normalized Levenshtein over all unordered pairs. Rows are computed in
    // parallel and their sums are added in row order.
    public static double calculateStringLv(List<String> stringAttributes) {
        if (stringAttributes == null || stringAttributes.size() < 2) {
            return Double.NaN;
        }

        int n = stringAttributes.size();
        String[] values = stringAttributes.toArray(new String[0]);
        double[] rowSums = new double[n];
        IntStream.range(0, n).parallel().forEach(i -> {
            double rowSum = 0;
            for (int j = i + 1; j < n; j++) {
                String a = values[i];
                String b = values[j];
                int maxLen = Math.max(a.length(), b.length());
                rowSum += maxLen == 0 ? 0.0 : Lv.computeLvDistance(a, b) / (double) maxLen;
            }
            rowSums[i] = rowSum;
        });

        double sum = 0;
        for (double rowSum : rowSums) {
            sum += rowSum;
        }
        double iterations = n * (n - 1) / 2.0;
        return sum / iterations;
    }

    public static void main(String[] args) {
        System.out.println("Numeric (one value): " + calculateNumeric(List.of(1.0)));
        System.out.println("Equals: " + calculateStringEquals(List.of("cat", "dog", "per")));
        System.out.println("LV: " + calculateStringLv(List.of("Carlos", "Silva", "February 15, 2024",
                "February 22, 2024", "February 15, 2024", "February 22, 2024",
                "Rental of traditional Carnaval costumes.", "Exclusive breakfast with a view of Copacabana Beach.")));
    }
}
