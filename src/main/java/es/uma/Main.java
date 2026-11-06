package es.uma;

import es.uma.Checks.MetricsRunner;
import es.uma.Coverage.Coverage;
import es.uma.Export.CreatePdfs;
import es.uma.LlmAsAJudge.LlmAsAJudge;
import es.uma.ProjectPaths.ModelSet;
import es.uma.Semantics.Semantics;
import es.uma.Shannon.Shannon;
import es.uma.Similarity.Similarity;

public class Main {
    // Calculate all metrics main
    public static void main(String[] args) {
        String dataset = "GPT_5_2";

        Similarity.calculateSimilarities(dataset);
        Shannon.calculateShannon(dataset);
        Coverage.calculateCoverage(dataset);
        Semantics.calculateSemantics(dataset);
        LlmAsAJudge.judge(dataset);

        // Well-formedness, conformance and realism checks: metrics.md in every experiment folder
        // (ModelSet.MODELS_WITH_OCL checks against the models with the experts' OCL constraints -> metrics-ocl.md)
        MetricsRunner.runDataset(dataset, ModelSet.MODELS);

        // PDF object diagram next to every .soil instance
        CreatePdfs.exportDataset(dataset, ModelSet.MODELS);
    }
}
