# Judge robustness (test-retest)

The judge of the paper (google/gemini-3.1-pro-preview, same prompt and parameters, plain domain models) is run again on the audited instances, one independent call per instance and run. The new runs are compared with the original verdicts in [`List.txt`](List.txt), with each other and with the expert labels of [`experts-vs-ocl.md`](experts-vs-ocl.md).

Labels are R (realistic), U (unrealistic) and D (doubtful). D is its own label, so R -> D is a change.

| Setting | Value |
|---|---|
| Audited instances | 100 |
| Instances in every run | 100 |
| New runs | 3 ([1, 2, 3]) |
| Labels per instance | 4 (original + new runs) |

## Per run

| Run | R | U | D | Agreement with original | Cohen's κ vs original | Agreement with experts |
|---|---|---|---|---|---|---|
| Original | 50 | 50 | 0 | — | — | 92/100 (92.0%) |
| Run 1 | 53 | 47 | 0 | 91/100 (91.0%) | 0.820 | 85/100 (85.0%) |
| Run 2 | 53 | 47 | 0 | 91/100 (91.0%) | 0.820 | 87/100 (87.0%) |
| Run 3 | 48 | 52 | 0 | 90/100 (90.0%) | 0.800 | 84/100 (84.0%) |

Agreement with experts compares each run's label with the per-instance expert label (100 instances).

## Stability

| Metric | Original + new runs | New runs only |
|---|---|---|
| Instances with at least one change | 17/100 (17.0%) | 15/100 (15.0%) |
| Mean pairwise agreement | 90.3% | 90.0% |
| Fleiss' κ | 0.807 | 0.800 |

Mean pairwise agreement is the probability that two runs on the same instance give the same label. The share of instances with a change grows with the number of runs, the pairwise agreement does not.

## By strategy

| Group | Instances | With a change | Mean pairwise agreement | Agreement with experts (all labels) |
|---|---|---|---|---|
| Simple | 50 | 13/50 (26.0%) | 85.3% | 166/200 (83.0%) |
| CoT | 50 | 4/50 (8.0%) | 95.3% | 182/200 (91.0%) |

## By audit group

| Group | Instances | With a change | Mean pairwise agreement | Agreement with experts (all labels) |
|---|---|---|---|---|
| AGREE_R | 44 | 7/44 (15.9%) | 90.5% | 161/176 (91.5%) |
| JUDGE_LENIENT | 6 | 1/6 (16.7%) | 91.7% | 19/24 (79.2%) |
| AGREE_U_FORMAL | 35 | 5/35 (14.3%) | 91.9% | 131/140 (93.6%) |
| SEMANTIC_ONLY | 7 | 2/7 (28.6%) | 83.3% | 25/28 (89.3%) |
| HUMAN_REJECTS_U | 6 | 2/6 (33.3%) | 83.3% | 4/24 (16.7%) |
| HUMAN_PARTIAL | 2 | 0/2 (0.0%) | 100.0% | 8/8 (100.0%) |

Groups as in [`judge-vs-ocl.md`](judge-vs-ocl.md): `AGREE_R` judge R and invariants pass, `JUDGE_LENIENT` judge R and invariants fail, `AGREE_U_FORMAL` judge U confirmed by experts and invariants, `SEMANTIC_ONLY` judge U confirmed by experts with invariants passing, `HUMAN_REJECTS_U` judge U rejected by experts, `HUMAN_PARTIAL` judge U partially confirmed.

## Reweighted to all judged instances

The audit sample is balanced (25 R and 25 U per strategy), the population is not. For each strategy and original label, the new runs give the probability of a change and of a new R. These are weighted with the original counts of the 600 judged instances to estimate how much the realism rates of the paper would move on a re-run. It assumes the audited instances are representative of their strategy and label.

| Strategy | Original label | Sample | New labels | P(change) | P(new = R) | Population |
|---|---|---|---|---|---|---|
| Simple | R | 25 | 75 | 9.3% | 90.7% | 215 |
| Simple | U | 25 | 75 | 20.0% | 20.0% | 85 |
| CoT | R | 25 | 75 | 6.7% | 93.3% | 131 |
| CoT | U | 25 | 75 | 1.3% | 1.3% | 169 |

| Strategy | Population | Original realism | Expected realism on a re-run | Expected changes |
|---|---|---|---|---|
| Simple | 300 | 71.7% | 70.6% | 37.1 (12.4%) |
| CoT | 300 | 43.7% | 41.5% | 11.0 (3.7%) |

## Instances with a change (17)

| Instance | Group | Experts | Original | Run 1 | Run 2 | Run 3 |
|---|---|---|---|---|---|---|
| gpt_5_2 / simple / hotelmanagement / gen14 | `SEMANTIC_ONLY` | U | U | U | U | R |
| gpt_5_2 / cot / hotelmanagement / gen2 / boundary | `AGREE_U_FORMAL` | U | U | R | U | U |
| gpt_5_2 / simple / pickupnet / gen26 | `AGREE_U_FORMAL` | U | U | R | U | U |
| gpt_5_2 / simple / bank / gen27 | `AGREE_U_FORMAL` | U | U | R | R | U |
| gpt_5_2 / cot / addressbook / gen1 / complex | `JUDGE_LENIENT` | R | R | U | R | R |
| gpt_5_2 / cot / vehiclerental / gen3 / baseline | `AGREE_R` | R | R | R | U | U |
| gpt_5_2 / cot / vehiclerental / gen5 / baseline | `AGREE_R` | R | R | U | R | U |
| gpt_5_2 / simple / football / gen27 | `AGREE_R` | R | R | R | U | R |
| gpt_5_2 / simple / myexpenses / gen10 | `AGREE_R` | R | R | U | R | U |
| gpt_5_2 / simple / restaurant / gen7 | `AGREE_R` | R | R | R | R | U |
| gpt_5_2 / simple / vehiclerental / gen11 | `AGREE_R` | R | R | R | U | U |
| gpt_5_2 / simple / videoclub / gen29 | `AGREE_R` | R | R | R | R | U |
| gpt_5_2 / simple / bank / gen16 | `HUMAN_REJECTS_U` | R | U | R | R | R |
| gpt_5_2 / simple / bank / gen20 | `HUMAN_REJECTS_U` | R | U | U | R | U |
| gpt_5_2 / simple / hotelmanagement / gen29 | `AGREE_U_FORMAL` | U | U | U | R | R |
| gpt_5_2 / simple / myexpenses / gen25 | `SEMANTIC_ONLY` | U | U | R | R | U |
| gpt_5_2 / simple / pickupnet / gen19 | `AGREE_U_FORMAL` | U | U | R | R | R |

Each response is in `robustness/run-k/<instance>.md`.
