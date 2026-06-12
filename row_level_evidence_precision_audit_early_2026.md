# Row-Level Evidence Precision Audit, Early 2026

Companion to `android_kotlin_interview_question_bank_early_2026.csv` and `source_traceability_matrix_early_2026.md`.

Purpose: distinguish direct public-experience signals from broader source-family support. The CSV/JSON `evidence_ids` field intentionally keeps source-family context; this audit narrows the high-signal rows so exact public prompts are not blurred with general prep or official-doc evidence.

For DSA-only exact-vs-category support, see `dsa_source_precision_audit_early_2026.md`.

For Android-domain public prompt details, see `android_public_experience_prompt_audit_early_2026.md`.

For Amit Shekhar / Outcome School prep-repository section details, see `outcome_school_section_crosswalk_early_2026.md`.

## Evidence Precision Legend

| Precision | Meaning | How to use it |
| --- | --- | --- |
| Exact public signal | The public source describes the same prompt or a very close prompt family. | Prioritize as interview-style practice, but still do not treat as guaranteed. |
| Direct round-shape signal | The public/recruiter source describes round structure or topic expectations, not a precise question. | Use for practice format and prioritization. |
| Source-family support | Official docs, prep repos, sheets, or archives support the topic family. | Use for coverage completeness and answer correctness. |
| Blocked/limited | Source was checked but exact content cannot be used. | Do not assert exact questions from this source. |

## Exact Or Near-Exact Public Experience Rows

| Bank row | Public evidence | Precision | Why this row is included |
| --- | --- | --- | --- |
| `UI-001` | `E019` | Exact public signal | Public Android domain report mentions a Netflix-style nested RecyclerView/home-screen style prompt. |
| `MCD-004` | `E019` | Exact public signal | Machine-coding version of the same nested carousel/home-screen signal. |
| `MCD-018` | `E019` | Exact public signal | Public Android domain report mentions merge intervals as a coding example. |
| `MCD-019` | `E019` | Exact public signal | Public Android domain report mentions subdomain visits as a coding example. |
| `MCD-020` | `E019` | Exact public signal | Public Android domain report mentions permutations as a coding example. |
| `MCD-021` | `E021` | Exact public signal | GFG Android Core Team signal includes Snake game data structures. |
| `MCD-022` | `E021` | Exact public signal | GFG Android Core Team signal includes bidirectional MySQL/SQLite sync. |
| `MCD-023` | `E021` | Exact public signal | GFG Android Core Team signal includes removing unnecessary spaces from a string. |
| `MCD-024` | `E021` | Exact public signal | GFG Android Core Team signal includes power function implementation. |
| `MCD-025` | `E021` | Exact public signal | GFG Android Core Team signal includes sorting `Person` objects by age. |
| `MCD-026` | `E021` | Exact public signal | GFG Android Core Team signal includes splitting a search query across machines. |
| `DATA-010` | `E021` | Near-exact public signal | General unstable-network sync row covers the same sync design family as the GFG MySQL/SQLite prompt. |
| `DSA-001` | `E029` | Near-exact public signal | Visible Glassdoor row describes a top-k user/message-count prompt, matching hash-map/top-k practice. |
| `DSA-006` | `E029` | Near-exact public signal | Visible Glassdoor row describes schedule availability with sorting, matching interval/scheduling practice. |
| `DSA-021` | `E029` | Near-exact public signal | Visible Glassdoor row describes finding the smallest number in a matrix, matching matrix traversal/search practice. |

## Direct Public Prep-List Rows

| Bank row | Public evidence | Precision | Why this row is included |
| --- | --- | --- | --- |
| `DSA-001` | `E020` | Direct public prep-list signal | Public Android prep thread lists hash-map/anagram/top-k style practice problems. |
| `DSA-002` | `E020` | Direct public prep-list signal | Public Android prep thread lists product-except-self, maximum-subarray, and subarray-sum practice. |
| `DSA-003` | `E020` | Direct public prep-list signal | Public Android prep thread lists palindrome and 3Sum practice. |
| `DSA-004` | `E020` | Direct public prep-list signal | Public Android prep thread lists longest-substring sliding-window practice. |
| `DSA-005` | `E020` | Direct public prep-list signal | Public Android prep thread lists rotated-array binary-search practice. |
| `DSA-006` | `E020` | Direct public prep-list signal | Public Android prep thread lists merge/insert interval practice. |
| `DSA-007` | `E020` | Direct public prep-list signal | Public Android prep thread lists reverse-linked-list practice. |
| `DSA-009` | `E020` | Direct public prep-list signal | Public Android prep thread lists tree DFS/BFS and BST validation practice. |
| `DSA-020` | `E020` | Direct public prep-list signal | Public Android prep thread lists LRU cache as a design practice problem. |
| `DSA-024` | `E020` | Direct public prep-list signal | Public Android prep thread calls out Big-O awareness during Google-style prep. |

## Direct Round-Shape Rows

| Bank row | Evidence | Precision | Why this row is included |
| --- | --- | --- | --- |
| `META-001` | `E001`, `E018`, `E019`, `E020` | Direct round-shape signal | Recruiter packet plus public reports support practicing a 45-minute Android domain coding/LLD flow. |
| `META-002` | `E001`, `E020` | Direct round-shape signal | Clarifying requirements is explicitly important for mobile-domain and coding interview execution. |
| `META-003` | `E001`, `E002`, `E020` | Direct round-shape signal | Communication while coding is supported by recruiter/Google prep and public prep discussion. |
| `META-004` | `E001`, `E002` | Direct round-shape signal | Smallest-working-core-first is interview execution guidance, not an exact prompt. |
| `META-005` | `E001`, `E013` to `E016`, `E030` to `E045` | Direct round-shape signal | Production-ready Kotlin quality is recruiter-supported and official-doc anchored. |
| `META-006` | `E001`, `E002` | Direct round-shape signal | Handling requirement changes is interview execution guidance. |

## Targeted Official Android Documentation Rows

| Bank row | Official evidence | Precision | Why this row is stronger after the doc audit |
| --- | --- | --- | --- |
| `AND-003` | `E052` | Source-family support, row-specific official anchor | Save UI states docs directly cover preserving UI state across system-initiated host recreation. |
| `AND-022` | `E052`, `E054` | Source-family support, row-specific official anchor | Save UI states and Navigation 3 docs directly cover process death, saved state, and back-stack persistence. |
| `AND-030` | `E052`, `E054` | Source-family support, row-specific official anchor | Process-recreation crash diagnosis is anchored to official saved-state and navigation-state persistence guidance. |
| `AND-040` | `E052`, `E054` | Source-family support, row-specific official anchor | Background/restore state loss is anchored to official saved-state and Navigation 3 process-death guidance. |
| `UI-010` | `E053` | Source-family support, row-specific official anchor | Compose state docs directly cover observable state and state-driven recomposition. |
| `UI-011` | `E052`, `E053` | Source-family support, row-specific official anchor | Compose and architecture saved-state docs directly distinguish `remember`, `rememberSaveable`, and saved-state APIs. |
| `UI-019` | `E053` | Source-family support, row-specific official anchor | Compose state docs directly recommend lifecycle-aware Flow collection with `collectAsStateWithLifecycle`. |
| `UI-025` | `E054` | Source-family support, row-specific official anchor | Navigation 3 save-state docs directly cover stateful back-stack preservation. |
| `UI-038` | `E052`, `E053` | Source-family support, row-specific official anchor | UI state restoration rows now cite both general saved-state and Compose-specific state-saving docs. |
| `COR-031` | `E053`, `E055` | Source-family support, row-specific official anchor | Compose lifecycle collection and StateFlow/SharedFlow docs directly support Flow collection and sharing choices. |
| `COR-039` | `E055` | Source-family support, row-specific official anchor | StateFlow/SharedFlow docs directly cover `shareIn`, hot flow conversion, and sharing policy. |
| `COR-040` | `E055` | Source-family support, row-specific official anchor | StateFlow/SharedFlow docs directly mention `SharingStarted.WhileSubscribed`. |
| `DATA-015` | `E056` | Source-family support, row-specific official anchor | Android Keystore docs directly support local encryption/key-material handling guidance. |
| `DATA-024` | `E056` | Source-family support, row-specific official anchor | Android Keystore docs directly support secure app-specific credential/key storage discussion. |
| `PERF-019` | `E057` | Source-family support, row-specific official anchor | Android security best-practices docs directly support security hygiene discussion. |
| `PERF-020` | `E057` | Source-family support, row-specific official anchor | Network security configuration docs directly support cleartext traffic opt-out and network-security discussion. |
| `PERF-021` | `E057` | Source-family support, row-specific official anchor | Security docs directly cover careful WebView use, allowlisting, and JavaScript-interface caution. |

## Targeted Conference And Blog Trend Rows

| Bank row | Conference/blog evidence | Precision | Why this row is stronger after the trend audit |
| --- | --- | --- | --- |
| `UI-025` | `E058` | Session-level trend support | KotlinConf 2026 exposes an official Navigation3 deep-dive session page. |
| `AND-022` | `E058` | Session-level trend support | Navigation3 session support strengthens process-death/navigation-state practice priority. |
| `AND-030` | `E058` | Session-level trend support | Navigation3 session support strengthens process-recreation debugging priority. |
| `AND-040` | `E058` | Session-level trend support | Navigation3 session support strengthens background/restore state-loss practice priority. |
| `COR-045` | `E058` | Session-level trend support | KotlinConf 2026 exposes Android/Kotlin performance tracing from coroutines to runtime reality. |
| `AND-028` | `E058` | Session-level trend support | Android runtime/performance rows are reinforced by Kotlin performance tracing on Android. |
| `AND-032` | `E058` | Session-level trend support | Startup/runtime performance rows are reinforced by Android performance tracing. |
| `PERF-006` | `E058` | Session-level trend support | Startup diagnosis is reinforced by Android/Kotlin performance tracing and AndroidX/Gradle context. |
| `PERF-008` | `E058` | Session-level trend support | Benchmark/tracing rows are reinforced by performance-tracing session evidence. |
| `PERF-015` | `E058` | Session-level trend support | Reflection/release-risk row is reinforced by the official "Reflection is Evil" KotlinConf session page. |
| `PERF-017` | `E058` | Session-level trend support | Build-tooling rows are reinforced by AndroidX/Gradle speaker/session context. |
| `PERF-018` | `E058` | Session-level trend support | Gradle/build performance row is reinforced by AndroidX build/test infrastructure speaker context. |
| `TEST-020` | `E058`, `E059` | Session/track-level trend support | Release-readiness row is reinforced by AndroidX build/test infrastructure and agent-generated-PR quality concerns. |
| `KOT-032` | `E058` | Session-level trend support | Java/JVM interop and reflection discussion is reinforced by KotlinConf language-support session evidence. |
| `ARC-046` | `E059` | Track-level trend support | droidCon USA agentic engineering page directly supports practicing safe agent/system integration surfaces. |
| `GL-013` | `E059` | Track-level trend support | droidCon tech-lead/agentic workflow pages support team-process improvement examples around AI-native engineering. |

## Source-Family Rows That Should Not Be Treated As Exact Prompts

| Row family | Evidence families | Precision | Note |
| --- | --- | --- | --- |
| `KOT-*` | `E013` to `E016`, `E030` to `E045`, `E017`, `E028`, `E058` | Source-family support | Official Kotlin docs, prep repos, and selected KotlinConf session pages support answer correctness and priority; these are not exact Google prompts. |
| `COR-*` | `E005`, `E006`, `E014`, `E017`, `E028`, `E053`, `E055`, `E058` | Source-family support | Android/Kotlin coroutine docs and prep repos support coverage. Public prep threads strengthen priority but do not make every row exact. |
| `ARC-*` except exact rows above | `E003`, `E004`, `E017`, `E026`, `E027`, `E046`, `E047`, `E049`, `E059` | Source-family support | Official architecture docs and trend/article sources support topic coverage. |
| `AND-*` | `E003`, `E008`, `E009`, `E010`, `E017`, `E020`, `E047`, `E048`, `E050`, `E052`, `E054`, `E058` | Source-family support | Lifecycle/process/performance topics recur across prep and docs, but most are not exact public prompts. |
| `UI-*` except `UI-001` | `E007`, `E017`, `E019`, `E020`, `E026`, `E027`, `E047`, `E049`, `E050`, `E052`, `E053`, `E054`, `E058` | Source-family support | Compose/RecyclerView topics are strongly relevant; only `UI-001` is exact/near-exact from public Android-domain evidence. |
| `DATA-*` except `DATA-010` | `E004`, `E010`, `E011`, `E012`, `E017`, `E021`, `E022`, `E047`, `E051`, `E056` | Source-family support | Offline/sync/storage rows are official-doc and prep-supported. |
| `PERF-*` | `E008`, `E009`, `E017`, `E026`, `E027`, `E048`, `E051`, `E057`, `E058` | Source-family support | Performance/security rows are doc/trend-supported; not exact public prompts unless separately cited. |
| `TEST-*` | `E003`, `E005`, `E011`, `E017`, `E047`, `E058`, `E059` | Source-family support | Testing rows are prep/doc-supported and needed for strong Android answers. |
| `DSA-*` outside rows listed above | `E001`, `E002`, `E022`, `E023`, `E024`, `E025` | Source-family support | DSA rows are prep-list and Google-prep weighted; `dsa_source_precision_audit_early_2026.md` identifies which rows have exact visible prep-list support, category support, or dynamic/limited support. |
| `GL-*` | `E001`, `E002`, `E059` | Source-family support | Behavioral prompts are standard prep coverage, not exact public-question claims; `E059` only strengthens `GL-013` around team-process improvement. |

## Blocked Or Limited Source Handling

| Source | Evidence ID | Handling |
| --- | --- | --- |
| Glassdoor visible page | `E029` | Public page exposed only limited rows without sign-in. Use visible prompt families only; do not infer hidden Glassdoor content. |
| NeetCode practice index | `E025` | Dynamic page output is limited. Used only as pattern-taxonomy support. |
| GFG Google archive | `E022` | Dynamic archive details are limited. Used for topic weighting, not exact problem copying. |
| ProAndroidDev article bodies | `E049`, `E050`, `E051` | Three article bodies are accessible and mapped to specific row families; other ProAndroidDev items remain feed/title evidence unless separately verified. |
| droidcon/KotlinConf sessions and tracks | `E026`, `E028`, `E046`, `E048`, `E058`, `E059` | Selected KotlinConf speaker/session pages and droidCon track pages now support specific row families; full talk-transcript and complete agenda coverage remains incomplete. |

## High-Priority Hand-Audit Queue

If more time is available, audit these rows first for tighter per-row source precision:

1. `UI-001`, `MCD-004`, `MCD-018`, `MCD-019`, `MCD-020`
2. `MCD-021` to `MCD-026`
3. `DATA-010`, `ARC-014`, `ARC-041`, `UI-019`, `UI-020`, `PERF-009`
4. `DSA-008`, `DSA-010` to `DSA-019`, `DSA-022`, `DSA-023`, and `DSA-025`, because only selected DSA rows now have direct public prep-list or Glassdoor-visible prompt support
5. `GL-001` to `GL-008`, because they are highest behavioral priority

## Current Decision

This audit improves precision but does not eliminate every source-family citation. The bank remains honest when read as:

- Exact public prompt signals where specifically listed above.
- Strong source-family coverage elsewhere.
- Glassdoor content only where the public page exposes the prompt family; no hidden/sign-in-gated Glassdoor content is used.
