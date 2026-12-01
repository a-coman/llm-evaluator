package es.uma.JudgeAnalysis;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

import dev.langchain4j.model.chat.response.ChatResponse;
import dev.langchain4j.model.output.TokenUsage;
import dev.langchain4j.service.Result;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.V;
import es.uma.ProjectPaths;
import es.uma.Utils;
import es.uma.LlmAsAJudge.IJudge;
import es.uma.LlmAsAJudge.JudgeUtils;
import es.uma.LlmAsAJudge.Listener;
import es.uma.LlmAsAJudge.Llms;
import es.uma.LlmAsAJudge.Logger;
import es.uma.LlmAsAJudge.Model;

/**
 * Re-runs the LLM judge on the audited instances (GeneralBatchRunnerInstances.txt) to measure how stable its
 * verdicts are (test-retest). The judge is exactly the one of the paper (LlmAsAJudge): same model, same prompt,
 * same parameters, the plain domain models (ModelSet.MODELS, not the experts' OCL) and one independent call per
 * instance and run. The only difference is that the OpenRouter provider is pinned, so that all new runs are served
 * by the same backend.
 *
 * Each response is saved to its own file, out/run-k/instance.md, and existing files are skipped, so the runner can
 * be resumed after a failure and new runs can be added later (e.g. --runs 1 first, then --runs 3).
 *
 * Arguments:
 *   --runs N      number of runs to have on disk (default 1)
 *   --limit K     only the first K instances (for testing)
 *   --out DIR     output folder (default src/main/resources/judge-analysis/robustness/)
 *
 * The analysis of the saved runs is done by JudgeRobustnessAnalysis, which makes no API calls.
 */
public class JudgeRobustnessRunner {

    static final Model MODEL = Model.GEMINI_3_1_PRO;
    static final String PROVIDER = "google-ai-studio";
    static final String DEFAULT_OUT_DIR = GeneralBatchRunner.DATA_DIR + "robustness/";

    private static final String INSTANCES_FILE = GeneralBatchRunner.DATA_DIR + "GeneralBatchRunnerInstances.txt";
    private static final int MAX_CONCURRENT_REQUESTS = 20;
    private static final int MAX_ATTEMPTS = 5;
    private static final long INITIAL_RETRY_DELAY_MS = 2000;

    /** Same system and user messages as IJudge, but returning the full result to log tokens and generation id. */
    public interface RobustnessJudge {
        @SystemMessage(IJudge.system)
        @UserMessage(IJudge.message)
        Result<String> chat(@V("domain_model") String domainModel, @V("object_model") String objectModel);
    }

    private record Task(GeneralBatchRunner.InstanceRef ref, int run, Path outFile) {
    }

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);

        int runs = 1;
        int limit = Integer.MAX_VALUE;
        String outDir = DEFAULT_OUT_DIR;
        for (int i = 0; i < args.length; i++) {
            switch (args[i]) {
                case "--runs" -> runs = Integer.parseInt(args[++i]);
                case "--limit" -> limit = Integer.parseInt(args[++i]);
                case "--out" -> outDir = args[++i].endsWith("/") ? args[i] : args[i] + "/";
                default -> throw new IllegalArgumentException("Unknown argument: " + args[i]);
            }
        }

        List<GeneralBatchRunner.InstanceRef> instances = GeneralBatchRunner.loadInstances(Paths.get(INSTANCES_FILE));
        if (instances.size() > limit) {
            instances = instances.subList(0, limit);
        }
        validateInputs(instances);

        List<Task> tasks = new ArrayList<>();
        int existing = 0;
        for (int run = 1; run <= runs; run++) {
            for (GeneralBatchRunner.InstanceRef ref : instances) {
                Path outFile = responsePath(outDir, run, ref);
                if (Files.isRegularFile(outFile)) {
                    existing++;
                } else {
                    tasks.add(new Task(ref, run, outFile));
                }
            }
        }

        System.out.println("Instances: " + instances.size() + ", runs: " + runs + ", already on disk: " + existing
                + ", calls to make: " + tasks.size());
        System.out.println("Model: " + MODEL.getModelName() + ", provider: " + PROVIDER + ", output: " + outDir);
        if (tasks.isEmpty()) {
            return;
        }

        RobustnessJudge judge = Llms.getAgent(RobustnessJudge.class, MODEL, PROVIDER);
        ConcurrentLinkedQueue<String> errors = new ConcurrentLinkedQueue<>();

        List<Task> pending = tasks;
        long retryDelayMs = INITIAL_RETRY_DELAY_MS;
        for (int attempt = 1; attempt <= MAX_ATTEMPTS && !pending.isEmpty(); attempt++) {
            if (attempt > 1) {
                System.out.println("Retrying " + pending.size() + " failed call(s), attempt " + attempt);
                sleep(retryDelayMs);
                retryDelayMs *= 2;
            }

            ExecutorService executor = Executors.newFixedThreadPool(Math.min(MAX_CONCURRENT_REQUESTS, pending.size()));
            List<Future<String>> futures = new ArrayList<>();
            for (Task task : pending) {
                futures.add(executor.submit(() -> judgeTask(judge, task)));
            }

            List<Task> failed = new ArrayList<>();
            for (int i = 0; i < pending.size(); i++) {
                String error;
                try {
                    error = futures.get(i).get();
                } catch (Exception e) {
                    error = e.getClass().getSimpleName() + " - " + e.getMessage();
                }
                if (error != null) {
                    Task task = pending.get(i);
                    System.err.println("Failed (attempt " + attempt + ") run " + task.run() + " / " + task.ref().label()
                            + ": " + error);
                    failed.add(task);
                    if (attempt == MAX_ATTEMPTS) {
                        errors.add("run " + task.run() + " / " + task.ref().label() + ": " + error);
                    }
                }
            }
            executor.shutdown();
            pending = failed;
        }

        String stamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd--HH-mm-ss"));
        Logger.save(outDir + "logs/", "logs-" + stamp + ".md", false);

        if (!errors.isEmpty()) {
            StringBuilder md = new StringBuilder();
            JudgeUtils.appendErrorsMarkdown(md, errors);
            md.append("These calls produced no file and will be retried on the next invocation.\n");
            Utils.saveFile(md.toString(), outDir + "logs/", "errors-" + stamp + ".md", false);
            System.err.println(errors.size() + " call(s) failed. See " + outDir + "logs/errors-" + stamp + ".md");
        }
        System.out.println("Done. " + (tasks.size() - errors.size()) + "/" + tasks.size() + " calls saved to " + outDir);
    }

    /** Returns null on success, or the error message. A response without a valid label counts as a failure. */
    private static String judgeTask(RobustnessJudge judge, Task task) {
        GeneralBatchRunner.InstanceRef ref = task.ref();
        try {
            Listener.setCurrentAgent("IJudge");
            Listener.setCurrentCategory("run " + task.run() + " : " + ref.label());

            String domainModel = Utils.readFile(ProjectPaths.diagramPath(ref.system()));
            String instance = Utils.readFile(instancePath(ref));

            Result<String> result = judge.chat(domainModel, instance);
            String response = result.content();
            String label = JudgeUtils.extractResponseLabelOrThrow(response, ref.label());

            ChatResponse chatResponse = result.finalResponse();
            TokenUsage usage = result.tokenUsage();
            StringBuilder md = new StringBuilder();
            md.append("# ").append(ref.label()).append("\n\n");
            md.append("| Field | Value |\n|---|---|\n");
            md.append("| Run | ").append(task.run()).append(" |\n");
            md.append("| Label | ").append(label).append(" |\n");
            md.append("| Model | ").append(chatResponse == null ? MODEL.getModelName() : chatResponse.modelName())
                    .append(" |\n");
            md.append("| Provider (pinned) | ").append(PROVIDER).append(" |\n");
            md.append("| Generation id | ").append(chatResponse == null ? "" : chatResponse.id()).append(" |\n");
            md.append("| Finish reason | ").append(result.finishReason()).append(" |\n");
            md.append("| Input tokens | ").append(usage == null ? "" : usage.inputTokenCount()).append(" |\n");
            md.append("| Output tokens | ").append(usage == null ? "" : usage.outputTokenCount()).append(" |\n");
            md.append("| Timestamp | ").append(LocalDateTime.now()).append(" |\n\n");
            md.append("## Response\n\n").append(response.strip()).append("\n");

            writeAtomically(task.outFile(), md.toString());
            System.out.println("Judged run " + task.run() + " / " + ref.label() + ": " + label);
            return null;
        } catch (Exception e) {
            return e.getClass().getSimpleName() + " - " + e.getMessage();
        }
    }

    /** Same .soil file the original judge read (dataset of the paper), with the plain domain model. */
    static String instancePath(GeneralBatchRunner.InstanceRef ref) {
        return ref.instancePath(GeneralBatchRunner.resolveExperimentDir(ref.type(), ref.system()));
    }

    static Path responsePath(String outDir, int run, GeneralBatchRunner.InstanceRef ref) {
        return Paths.get(outDir, "run-" + run, slug(ref.label()) + ".md");
    }

    /** "gpt_5_2 / cot / bank / gen5 / boundary" -> "cot__bank__gen5__boundary". */
    static String slug(String label) {
        String[] parts = label.split("\\s*/\\s*");
        return String.join("__", java.util.Arrays.copyOfRange(parts, 1, parts.length));
    }

    private static void validateInputs(List<GeneralBatchRunner.InstanceRef> instances) {
        List<String> missing = new ArrayList<>();
        for (GeneralBatchRunner.InstanceRef ref : instances) {
            Path diagram = Paths.get(ProjectPaths.diagramPath(ref.system()));
            if (!Files.isRegularFile(diagram)) {
                missing.add("diagram: " + diagram);
            }
            try {
                Path instance = Paths.get(instancePath(ref));
                if (!Files.isRegularFile(instance)) {
                    missing.add("instance: " + instance);
                }
            } catch (RuntimeException e) {
                missing.add(ref.label() + " -> " + e.getMessage());
            }
        }
        if (!missing.isEmpty()) {
            missing.forEach(m -> System.err.println("  " + m));
            throw new RuntimeException("Missing " + missing.size() + " input file(s). Aborting.");
        }
    }

    private static void writeAtomically(Path file, String content) throws IOException {
        Files.createDirectories(file.getParent());
        Path tmp = file.resolveSibling(file.getFileName() + ".tmp");
        Files.writeString(tmp, content);
        Files.move(tmp, file, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
    }

    private static void sleep(long ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException(e);
        }
    }
}
