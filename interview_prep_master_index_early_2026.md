# Interview Prep Master Index, Early 2026

This is the front door for the Android/Kotlin Google-style interview prep workspace.

The main bank is `android_kotlin_interview_question_bank_early_2026.md`. Everything else either explains answers, turns rows into drills, or proves where the rows came from.

## Start Here

| Need | Open |
| --- | --- |
| Full question bank | `android_kotlin_interview_question_bank_early_2026.md` |
| Filter/sort rows | `android_kotlin_interview_question_bank_early_2026.csv` |
| Machine-readable export | `android_kotlin_interview_question_bank_early_2026.json` |
| Kotlin answers | `kotlin_mastery_idiomatic_answer_key_early_2026.md` |
| Android-domain answers | `android_domain_answer_key_early_2026.md` |
| Android mock prompts and skeletons | `android_domain_worked_solution_outlines_early_2026.md` |
| DSA solution outlines | `dsa_kotlin_solution_outlines_early_2026.md` |
| DSA prep-sheet crosswalk | `dsa_prep_sheet_crosswalk_early_2026.md` |
| Behavioral answers | `googlyness_leadership_answer_key_early_2026.md` |
| Standalone Kotlin snippets | `kotlin_interview_snippets_early_2026.kt` |
| Kotlin snippet compile/run verification | `kotlin_snippet_verification_early_2026.md` |

## Fast Practice Path

Use this if the interview is close.

| Day | Focus | Files |
| ---: | --- | --- |
| 1 | Kotlin fundamentals and idiomatic state modeling | `kotlin_mastery_day1_workout_early_2026.md`, then `KOT-001` to `KOT-010` in the main bank |
| 2 | Coroutines and Flow | `COR-001` to `COR-045`, plus Android answer key |
| 3 | Android lifecycle, components, process death | `AND-001` to `AND-040`, plus official-doc evidence rows in the source catalog |
| 4 | Compose and UI performance | `UI-001` to `UI-040`, plus Android public prompt audit for `UI-001` |
| 5 | Architecture, data, storage, networking | `ARC-*`, `DATA-*`, and Android domain worked outlines |
| 6 | Machine coding | `MCD-001` to `MCD-026`, especially public-experience rows in the Android public prompt audit |
| 7 | DSA baseline | `DSA-001` to `DSA-025`, DSA solution outlines, and DSA source precision audit |
| 8 | Testing, release, performance, G&L | `TEST-*`, `PERF-*`, `GL-*`, and the G&L answer key |

## Evidence And Traceability

| Question | Open |
| --- | --- |
| What does each evidence ID mean? | `source_evidence_catalog_early_2026.md` |
| How many rows does each source support? | `source_traceability_matrix_early_2026.md` |
| Which rows are exact public prompt signals? | `row_level_evidence_precision_audit_early_2026.md` |
| Which Android public prompts are strongest? | `android_public_experience_prompt_audit_early_2026.md` |
| Which DSA rows have exact vs category support? | `dsa_source_precision_audit_early_2026.md` |
| How does Amit Shekhar / Outcome School map to the bank? | `outcome_school_section_crosswalk_early_2026.md` |
| How do droidcon, ProAndroidDev, and KotlinConf affect the bank? | `conference_blog_trend_appendix_early_2026.md` |
| What is complete and what is limited? | `completion_audit_early_2026.md` |

## Strongest Public Prompt Rows

Prioritize these because they have direct or near-direct public interview-experience support:

| Row | Prompt family | Evidence |
| --- | --- | --- |
| `UI-001` / `MCD-004` | Netflix-style nested home screen | Reddit Android domain thread |
| `MCD-018` | Merge intervals | Reddit Android domain thread |
| `MCD-019` | Subdomain visit counting | Reddit Android domain thread |
| `MCD-020` | String permutations | Reddit Android domain thread |
| `MCD-021` | Snake game data structures | GFG Android Core experience |
| `MCD-022` / `DATA-010` | Bidirectional/offline sync | GFG Android Core experience |
| `MCD-023` | Remove unnecessary spaces | GFG Android Core experience |
| `MCD-024` | Fast power | GFG Android Core experience |
| `MCD-025` | Sort `Person` objects by age | GFG Android Core experience |
| `MCD-026` | Split search query across machines | GFG Android Core experience |
| `DSA-001` | Top-k users/message counts | Glassdoor visible prompt family |
| `DSA-006` | Availability/scheduling intervals | Glassdoor visible prompt family |
| `DSA-021` | Smallest number in matrix | Glassdoor visible prompt family |

## Source Families Covered

| Source family | Coverage artifact |
| --- | --- |
| Recruiter Gmail packet | `source_evidence_catalog_early_2026.md`, `completion_audit_early_2026.md` |
| Google Careers SWE prep | `source_evidence_catalog_early_2026.md`, source traceability matrix |
| LeetCode Discuss | Android public prompt audit and row-level audit |
| Reddit public Android threads | Android public prompt audit |
| GeeksforGeeks Google experience/archive | Android public prompt audit, DSA source precision audit |
| Glassdoor | Android public prompt audit, DSA source precision audit |
| Amit Shekhar / Outcome School | Outcome School section crosswalk |
| Blind/Grind, Striver, NeetCode | DSA prep crosswalk and DSA source precision audit |
| Official Kotlin docs | Kotlin answer key, source evidence catalog |
| Official Android docs | Android answer key, source evidence catalog, row-level audit |
| ProAndroidDev, droidcon, KotlinConf | Conference/blog trend appendix |

## Validation Snapshot

Latest verified state from `completion_audit_early_2026.md`:

- Markdown rows: 353
- CSV rows: 353
- JSON rows: 353
- Evidence IDs defined/used: 59/59
- Android-domain rows: 267
- Kotlin rows: 40
- DSA rows: 25
- G&L rows: 15
- Kotlin snippet smoke harness compiles and runs with exit `0`

## Known Limits

- Private recruiter evidence cannot be externally linked.
- Glassdoor is only used for public visible prompt families; hidden/sign-in-gated rows are not inferred.
- Reddit and LeetCode are anecdotal public signals, not official Google guidance.
- NeetCode and some GFG archive pages are dynamic in crawler output, so they are used as taxonomy/category support where exact problem detail is not visible.
- Conference/blog material is used as current topic pressure; selected ProAndroidDev articles, KotlinConf session pages, and droidCon track pages are mapped, but complete talk-transcript coverage is not available from stable public pages.

## How To Study Each Row

For any row in the main bank:

1. Read the row and answer from memory.
2. Check the answer key or worked outline.
3. Look up its `evidence_ids` in the CSV if you care why it is included.
4. Use the source precision audits to decide whether it is exact public signal, broad prep support, official-doc support, or trend support.
5. Rehearse the answer out loud with tradeoffs, tests, and edge cases.
