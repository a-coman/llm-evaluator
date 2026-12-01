# llm-evaluator

**Paper**: "LLM-based Generation of Realistic and Diverse Domain Model Instances". [ArXiv Preprint](https://arxiv.org/pdf/2604.10350)

**Repository**: Main repository with examples [instagen](https://github.com/a-coman/instagen)

This project evaluate the instances created by [llm-instancer](https://github.com/a-coman/llm-instancer), i.e. Simple / CoT.

## Metrics
- **Well-formedness and conformance** (`es.uma.Checks`): USE checks the syntax, multiplicities and invariants of every instance. CoT `invalid` instances only count syntax, and their multiplicity and invariant errors are reported apart (overconstraints detection).
- **Realism** (`es.uma.Realism`): domain-specific checks on attribute values, such as IBAN/BIC validity (bank), movies that exist (videoclub, OMDB) or real addresses (addressbook, vehiclerental, Geoapify).
- **Similarity** (`es.uma.Similarity`): numerical and string equality, and Levenshtein distance. Reported as difference/diversity ie. 1 - similarity, inside one instance and across a run. Values are only compared within the same attribute (`Class.attribute`, read from the `.use` model by `ModelAttributes`), attributes with fewer than two values are left out, and the per-attribute scores are averaged with equal weight.
- **Shannon entropy** (`es.uma.Shannon`).
- **Coverage** (`es.uma.Coverage`) of classes, associations and attributes.
- **Semantics** (`es.uma.Semantics`): embedding distance on selected attributes per domain.
- **LLM as a judge** (`es.uma.LlmAsAJudge`).
- **Judge analysis** (`es.uma.JudgeAnalysis`): compares the judge with the formal checks (against `models-with-ocl`) and the human evaluation. Its input files and reports are in `src/main/resources/judge-analysis`.
- **Judge robustness** (`es.uma.JudgeAnalysis.JudgeRobustnessRunner` and `JudgeRobustnessAnalysis`): re-runs the judge of the paper on the 100 audited instances (same model, prompt and parameters, OpenRouter provider pinned to Google AI Studio) and measures how stable its verdicts are. See [Judge robustness](#judge-robustness).

`es.uma.Export.CreatePdfs` renders every `.soil` instance as a PDF object diagram next to it.

## Requirements
- **Java 21** and **Maven**.
- A `.env` file with `GEMINI_KEY` and/or `OPENROUTER_API_KEY` (semantics, judge) and `OMDB_KEY` and `GEOAPIFY_KEY` (realism).
- The modified USE 7.5.0 build with headless PDF export. `UseLocator` uses `src/main/resources/use-7.5.0` if it is there. Otherwise it downloads the [v7.5.0-export release](https://github.com/a-coman/use/releases/tag/v7.5.0-export) and unzips it into that folder (gitignored).

## Datasets and domain models
- Datasets are read from `src/main/resources/dataset/<MODEL>/`.
- Diagrams are read from `src/main/resources/models` (`ModelSet.MODELS`) or `src/main/resources/models-with-ocl` (`ModelSet.MODELS_WITH_OCL`), copies of `docs/models` and `docs/experts-judge/models-with-ocl` in [instagen](https://github.com/a-coman/instagen). Other local diagrams can go in `src/main/resources/examples/<name>/diagram.use` (gitignored).

A dataset follows the layout of `docs/instances` in instagen: `<MODEL>/<Simple|CoT>/<domain>/<time>/gen<N>/`, with `output.soil` (Simple) or `<category>.soil` (CoT) in each generation.

Reports are written inside the dataset they were computed from:
- `<MODEL>/combinedDifference.md`
- `<MODEL>/valueDiversity.md`, the value diversity summary per domain and strategy (IL/CoT) and the score of every attribute
- `<MODEL>/<Type>/` for the similarity, Shannon, coverage, semantics and judge reports of that type.
- `<MODEL>/<Type>/<domain>/<time>/metrics.md` for the well-formedness, conformance and realism metrics of each experiment (`metrics-ocl.md` when checked against `models-with-ocl`).

## Run
Set the dataset in `src/main/java/es/uma/Main.java`, then run:

```bash
mvn -q compile exec:java
```

### Judge robustness
The runner saves one file per call in `src/main/resources/judge-analysis/robustness/run-<k>/` and skips the ones already there, so it can be resumed after a failure and more runs can be added later with the same command:

```bash
mvn -q compile exec:java -Dexec.mainClass=es.uma.JudgeAnalysis.JudgeRobustnessRunner -Dexec.args="--runs 1"
```

`--runs 3` then adds runs 2 and 3. `--limit K` judges only the first K instances and `--out DIR` changes the output folder, useful for a test. The analysis makes no API calls and writes `src/main/resources/judge-analysis/judge-robustness.md`:

```bash
mvn -q compile exec:java -Dexec.mainClass=es.uma.JudgeAnalysis.JudgeRobustnessAnalysis
```

## License and acknowledgements
**USE** is copyright © 1999-2024 University of Bremen & University of Applied Sciences Hamburg and is licensed under the **GNU General Public License v2** (see `COPYING` in the USE build). The modified version used here is distributed under the same license, and its source code is available at [a-coman/use](https://github.com/a-coman/use). USE comes with no warranty of any kind. llm-evaluator runs USE as a separate program and does not include its code.

**llm-evaluator** is copyright © 2025-2026 Andrei Coman and is licensed under the **GNU General Public License v3.0 or later** (see `LICENSE` in this repo). llm-evaluator includes libraries from third parties (such as LangChain4j, dotenv-java, Jackson, and bank-account-validator), each under its own license. See `pom.xml` for the full list of dependencies and their licenses.
