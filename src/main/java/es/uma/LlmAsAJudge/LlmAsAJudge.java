package es.uma.LlmAsAJudge;

import es.uma.Table;
import es.uma.Utils;
import es.uma.LlmAsAJudge.JudgeUtils.Section;
import es.uma.LlmAsAJudge.JudgeUtils.WorkItem;

import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Future;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.LongAdder;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class LlmAsAJudge {

    private static final Model MODEL = Model.GEMINI_3_1_PRO;
    private static final int MAX_CONCURRENT_REQUESTS = 30;
    private static final int MAX_RETRY_ATTEMPTS = 10;
    private static final long INITIAL_RETRY_DELAY_MS = 500;
    private static final Pattern ERROR_PATH_PATTERN = Pattern.compile("\\((.*?\\.soil)\\)");

    private record WorkResult(WorkItem item, Section section, String label, String errorMessage) {
    }

    private static WorkResult judgeWorkItem(
            WorkItem item,
            String modeTitle,
            String domainModel,
            ThreadLocal<IJudge> judgeByThread) {
        try {
            String categoryLabel;
            if ("CoT".equalsIgnoreCase(modeTitle)) {
                String fileName = new java.io.File(item.filePath()).getName();
                String category = fileName.replace(".soil", "");
                categoryLabel = item.system() + " : " + item.gen() + " : " + category;
            } else {
                categoryLabel = item.system() + " : " + item.gen();
            }
            Listener.setCurrentCategory(categoryLabel);

            String instance = Utils.readFile(item.filePath());
            String response = judgeByThread.get().chat(domainModel, instance);
            String label = JudgeUtils.extractResponseLabelOrThrow(response, item.context());

            StringBuilder md = new StringBuilder();
            md.append("## ").append(item.sectionName()).append("\n\n");
            md.append(response).append("\n\n");

            System.out.println("Judged: " + item.system() + "/" + item.gen() + "/" + item.filePath());
            return new WorkResult(item, new Section(item.sortKey(), md.toString()), label, null);
        } catch (Exception e) {
            String msg = "Error judging " + item.system() + "/" + item.gen() + " (" + item.filePath() + "): "
                    + e.getClass().getSimpleName() + " - " + e.getMessage();
            return new WorkResult(item, null, null, msg);
        }
    }

    private static Set<String> readErroredInstancePaths(String dataset, String modeTitle) {
        String errorsPath = "src/main/resources/dataset/" + dataset + "/" + modeTitle + "/judge-errors.md";
        String errorsMarkdown = Utils.readFile(errorsPath);
        Set<String> filePaths = new HashSet<>();
        Matcher matcher = ERROR_PATH_PATTERN.matcher(errorsMarkdown);
        while (matcher.find()) {
            filePaths.add(matcher.group(1));
        }
        return filePaths;
    }

    private static void judgeBySystem(String modeTitle, String dataset, Map<String, Map<String, List<String>>> paths) {
        judgeBySystem(modeTitle, dataset, paths, null, "judge");
    }

    private static void judgeBySystem(
            String modeTitle,
            String dataset,
            Map<String, Map<String, List<String>>> paths,
            Set<String> selectedFilePaths,
            String outputPrefix) {

        if (paths == null || paths.isEmpty()) {
            return;
        }

        String outDir = null;
        StringBuilder responsesMd = new StringBuilder();
        StringBuilder resultsMd = new StringBuilder();

        // Counts per system
        Map<String, LongAdder> realisticBySystem = new ConcurrentHashMap<>();
        Map<String, LongAdder> unrealisticBySystem = new ConcurrentHashMap<>();
        Map<String, LongAdder> unknownBySystem = new ConcurrentHashMap<>();

        // Collect non-fatal errors instead of throwing from worker threads
        ConcurrentLinkedQueue<String> errors = new ConcurrentLinkedQueue<>();

        try {
            // Derive output directory from .soil path.
            // Works for:
            // - Simple: .../Simple/<system>/<date>/<gen>/output.soil (levelsUp=4 =>
            // /Simple/)
            // - CoT: .../CoT/<system>/<date>/<gen>/<category>.soil (levelsUp=4 => /CoT/)
            String firstPath = paths.values().iterator().next().values().iterator().next().get(0);
            outDir = JudgeUtils.deriveOutDirFromAnyPath(firstPath, 4);

            // Responses markdown: contains all systems
            responsesMd.append("# ")
                    .append(modeTitle)
                    .append(" / ")
                    .append(dataset)
                    .append(" / ")
                    .append(MODEL.name())
                    .append("\n\n");

            List<String> orderedSystems = new ArrayList<>(paths.keySet());
            Collections.sort(orderedSystems);

            for (String system : orderedSystems) {
                Map<String, List<String>> genMap = paths.get(system);
                if (genMap == null || genMap.isEmpty()) {
                    continue;
                }

                if (system.equalsIgnoreCase("example1") || system.equalsIgnoreCase("example2")
                        || system.equalsIgnoreCase("example3")) { // skip example systems
                    continue;
                }

                String domainModelPath = "src/main/resources/prompts/" + system.toLowerCase() + "/diagram.use";
                String domainModel;
                try {
                    domainModel = Utils.readFile(domainModelPath);
                } catch (Exception e) {
                    errors.add("Failed to read domain model for system '" + system + "' at " + domainModelPath
                            + ": " + e.getMessage());
                    continue;
                }

                // Initialize counters
                LongAdder realistic = new LongAdder();
                LongAdder unrealistic = new LongAdder();
                LongAdder unknown = new LongAdder();
                realisticBySystem.put(system, realistic);
                unrealisticBySystem.put(system, unrealistic);
                unknownBySystem.put(system, unknown);

                responsesMd.append("# ").append(system).append("\n\n");

                // Flatten all gens/files into per-file work items (so we can parallelize per
                // file)
                List<WorkItem> work = new ArrayList<>();
                for (Map.Entry<String, List<String>> entry : genMap.entrySet()) {
                    String gen = entry.getKey();
                    List<String> soilFiles = entry.getValue();
                    if (soilFiles == null || soilFiles.isEmpty()) {
                        continue;
                    }

                    for (String filePath : soilFiles) {
                        if (selectedFilePaths != null && !selectedFilePaths.contains(filePath)) {
                            continue;
                        }
                        work.add(JudgeUtils.toWorkItem(system, gen, filePath, modeTitle));
                    }
                }

                if (work.isEmpty()) {
                    continue;
                }

                // Judge each soil file with bounded concurrency to avoid saturating the API.
                ConcurrentLinkedQueue<Section> sections = new ConcurrentLinkedQueue<>();
                ThreadLocal<IJudge> judgeByThread = ThreadLocal.withInitial(() -> Llms.getAgent(IJudge.class, MODEL));
                List<WorkItem> pending = new ArrayList<>(work);
                long retryDelayMs = INITIAL_RETRY_DELAY_MS;

                for (int attempt = 1; attempt <= MAX_RETRY_ATTEMPTS && !pending.isEmpty(); attempt++) {
                    int concurrency = Math.max(1, Math.min(MAX_CONCURRENT_REQUESTS, pending.size()));
                    ExecutorService executor = Executors.newFixedThreadPool(concurrency);
                    try {
                        List<Future<WorkResult>> futures = new ArrayList<>();
                        for (WorkItem item : pending) {
                            futures.add(
                                    executor.submit(() -> judgeWorkItem(item, modeTitle, domainModel, judgeByThread)));
                        }

                        List<WorkItem> nextPending = new ArrayList<>();
                        for (Future<WorkResult> future : futures) {
                            WorkResult result = future.get();

                            if (result.errorMessage() == null) {
                                if ("Realistic".equalsIgnoreCase(result.label())) {
                                    realistic.increment();
                                } else if ("Unrealistic".equalsIgnoreCase(result.label())) {
                                    unrealistic.increment();
                                } else if ("Doubtful".equalsIgnoreCase(result.label())) {
                                    unknown.increment();
                                }
                                sections.add(result.section());
                            } else {
                                if (attempt == MAX_RETRY_ATTEMPTS) {
                                    errors.add(result.errorMessage());

                                    StringBuilder md = new StringBuilder();
                                    md.append("## ").append(result.item().sectionName()).append("\n\n");
                                    md.append("**ERROR**: ").append(result.errorMessage()).append("\n\n");
                                    sections.add(new Section(result.item().sortKey(), md.toString()));
                                } else {
                                    nextPending.add(result.item());
                                }
                            }
                        }

                        pending = nextPending;
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        errors.add("Judging interrupted for system '" + system + "': " + e.getMessage());
                        break;
                    } catch (Exception e) {
                        errors.add("Unexpected executor failure for system '" + system + "': "
                                + e.getClass().getSimpleName() + " - " + e.getMessage());
                        break;
                    } finally {
                        executor.shutdownNow();
                    }

                    if (!pending.isEmpty() && attempt < MAX_RETRY_ATTEMPTS) {
                        try {
                            Thread.sleep(retryDelayMs);
                        } catch (InterruptedException e) {
                            Thread.currentThread().interrupt();
                            errors.add("Retry backoff interrupted for system '" + system + "': " + e.getMessage());
                            break;
                        }
                        retryDelayMs = Math.min(retryDelayMs * 2, Long.MAX_VALUE / 2);
                    }
                }

                // Append this system's sections in a stable order (gen/category)
                List<Section> ordered = new ArrayList<>(sections);
                ordered.sort((a, b) -> a.sortKey().compareToIgnoreCase(b.sortKey()));
                for (Section s : ordered) {
                    responsesMd.append(s.markdown());
                }
            }

            // Build results table by system (even if partial)
            List<String> systems = new ArrayList<>(realisticBySystem.keySet());
            Collections.sort(systems);

            Table resultsTable = JudgeUtils.buildSystemResultsTable(modeTitle + " / " + MODEL.name(), systems,
                    realisticBySystem, unrealisticBySystem, unknownBySystem);

            resultsMd.append("# ")
                    .append(modeTitle)
                    .append(" / ")
                    .append(dataset)
                    .append(" / ")
                    .append(MODEL.name())
                    .append("\n\n");
            resultsMd.append(resultsTable.toMarkdown()).append("\n");

        } finally {
            // Always attempt to save whatever we have.
            // If outDir couldn't be derived, fall back to a deterministic location.
            String safeOutDir = JudgeUtils.computeSafeOutDir(outDir, dataset, modeTitle, MODEL.name());

            Utils.saveFile(responsesMd.toString(), safeOutDir, outputPrefix + "-responses.md", false);

            if (resultsMd.length() > 0) {
                Utils.saveFile(resultsMd.toString(), safeOutDir, outputPrefix + "-results.md", false);
            } else {
                Utils.saveFile(
                        "# " + modeTitle + " / " + MODEL.name()
                                + "\n\n(No results generated; run may have failed early.)\n",
                        safeOutDir, outputPrefix + "-results.md", false);
            }

            // Save logs even on failure
            Logger.save(safeOutDir, outputPrefix + "-logs.md", false);

            if (!errors.isEmpty()) {
                StringBuilder errMd = new StringBuilder();
                JudgeUtils.appendErrorsMarkdown(errMd, errors);
                Utils.saveFile(errMd.toString(), safeOutDir, outputPrefix + "-errors.md", false);
            }
        }
    }

    public static void judge(String dataset) {
        judgeBySystem("Simple", dataset, Utils.getPaths("Simple", dataset));
        //judgeBySystem("CoT", dataset, Utils.getPaths("CoT", dataset));
    }

    public static void retryErrors(String dataset, String modeTitle) {
        Set<String> erroredFilePaths = readErroredInstancePaths(dataset, modeTitle);
        if (erroredFilePaths.isEmpty()) {
            System.out.println("No errored instances found for dataset " + dataset + ".");
            return;
        }

        judgeBySystem(modeTitle, dataset, Utils.getPaths(modeTitle, dataset), erroredFilePaths, "retry-judge");
    }

    // Main method for testing
    public static void main(String[] args) {
        //retryErrors("GPT_4O", "Simple");
        judge("GPT_5_2");
    }
}
