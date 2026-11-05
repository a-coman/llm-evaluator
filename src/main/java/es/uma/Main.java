package es.uma;

import es.uma.Coverage.Coverage;
import es.uma.Semantics.Semantics;
import es.uma.Shannon.Shannon;
import es.uma.Similarity.Similarity;
import es.uma.LlmAsAJudge.LlmAsAJudge;

public class Main {
    // Calculate all metrics main
    public static void main(String[] args) {
        // TODO: Add use-checks metrics
        Similarity.calculateSimilarities("GPT_5_2");
        Shannon.calculateShannon("GPT_5_2");
        Coverage.calculateCoverage("GPT_5_2");
        Semantics.calculateSemantics("GPT_5_2");
        LlmAsAJudge.judge("GPT_5_2");
    }
}
