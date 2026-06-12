# Source Traceability Matrix, Early 2026

This matrix connects the consolidated Android/Kotlin interview bank to the evidence catalog and structured exports.

Generated from `android_kotlin_interview_question_bank_early_2026.csv` after the 2026-06-12 refresh. Current export row count: 353.

For exact-vs-family row precision, see `row_level_evidence_precision_audit_early_2026.md`.

## Source Strength Legend

- Direct public experience: source describes a specific interview loop, prompt, or observed question style.
- Official documentation: Android, Kotlin, or Google Careers guidance used to anchor expected answers.
- Prep repository or sheet: widely used practice material used for coverage weighting, not as proof of a Google question.
- Conference/blog trend: current Android/Kotlin ecosystem pressure area used to update topic priority.
- Limited/blocked: source was checked, but exact question extraction is not supported.

## Evidence Coverage Counts

| Evidence ID | Rows | Source family | Strength |
| --- | ---: | --- | --- |
| E001 | 353 | Recruiter Gmail packet | Direct recruiter-provided scope |
| E002 | 46 | Google Careers SWE prep | Official Google prep guidance |
| E003 | 132 | Android architecture docs | Official documentation |
| E004 | 97 | Android data layer docs | Official documentation |
| E005 | 65 | Android coroutines docs | Official documentation |
| E006 | 45 | Android Flow docs | Official documentation |
| E007 | 40 | Compose state docs | Official documentation |
| E008 | 65 | Android ANR docs | Official documentation |
| E009 | 65 | Android memory docs | Official documentation |
| E010 | 65 | WorkManager docs | Official documentation |
| E011 | 45 | Room docs | Official documentation |
| E012 | 25 | DataStore docs | Official documentation |
| E013 | 6 | Kotlin null safety docs | Official documentation |
| E014 | 48 | Kotlin coroutines docs | Official documentation |
| E015 | 4 | Kotlin sealed classes docs | Official documentation |
| E016 | 2 | Kotlin scope functions docs | Official documentation |
| E017 | 307 | Amit Shekhar / Outcome School repo | Prep repository |
| E018 | 32 | LeetCode Google L4 Android thread | Direct public experience, sparse |
| E019 | 72 | Reddit Google Android domain L4 thread | Direct public experience |
| E020 | 82 | Reddit Google Android prep thread | Direct public experience and prep discussion |
| E021 | 116 | GFG Google Interview Experience | Direct public experience |
| E022 | 50 | GFG Google practice archive | Prep archive weighting |
| E023 | 27 | Striver SDE Sheet | Prep sheet |
| E024 | 27 | Blind 75 / Grind 75 | Prep sheet |
| E025 | 27 | NeetCode practice index | Prep sheet |
| E026 | 111 | droidcon | Conference/community trend |
| E027 | 111 | ProAndroidDev | Blog/community trend |
| E028 | 85 | KotlinConf | Conference trend |
| E029 | 3 | Glassdoor Google Android Software Engineer interview page | Direct public experience, limited visible rows |
| E030 | 3 | Kotlin data classes docs | Official documentation |
| E031 | 2 | Kotlin object declarations docs | Official documentation |
| E032 | 3 | Kotlin inline functions docs | Official documentation |
| E033 | 3 | Kotlin generics docs | Official documentation |
| E034 | 1 | Kotlin equality docs | Official documentation |
| E035 | 1 | Kotlin extensions docs | Official documentation |
| E036 | 7 | Kotlin collections overview | Official documentation |
| E037 | 1 | Kotlin sequences docs | Official documentation |
| E038 | 4 | Kotlin Java interoperability docs | Official documentation |
| E039 | 3 | Kotlin properties/delegates docs | Official documentation |
| E040 | 5 | Kotlin exceptions docs | Official documentation |
| E041 | 1 | Kotlin inline value classes docs | Official documentation |
| E042 | 2 | Kotlin inheritance docs | Official documentation |
| E043 | 1 | Kotlin type aliases docs | Official documentation |
| E044 | 3 | Kotlin shared mutable state docs | Official documentation |
| E045 | 1 | Kotlin type-safe builders docs | Official documentation |
| E046 | 2 | droidCon USA 2026 site and agenda | Conference/community trend |
| E047 | 28 | droidcon ProAndroidDev feed | Blog/community trend |
| E048 | 10 | KotlinConf 2026 speakers and scope | Conference trend |
| E049 | 6 | ProAndroidDev Remote Compose / Android Automotive article | Blog article body |
| E050 | 5 | ProAndroidDev Navigation 3 state-aware routing article | Blog article body |
| E051 | 3 | ProAndroidDev Compose security / Keystore article | Blog article body |
| E052 | 6 | Android Save UI states docs | Official documentation |
| E053 | 5 | Compose state and state-saving docs | Official documentation |
| E054 | 4 | Navigation 3 save/manage state docs | Official documentation |
| E055 | 3 | Android StateFlow and SharedFlow docs | Official documentation |
| E056 | 2 | Android Keystore docs | Official documentation |
| E057 | 3 | Android security best practices and network security config docs | Official documentation |
| E058 | 14 | KotlinConf 2026 official speaker/session pages | Conference session trend |
| E059 | 3 | droidCon USA 2026 agentic engineering and tech-lead track pages | Conference/community trend |

## Direct Public Experience Mappings

| Evidence | Public signal | Bank rows most directly affected |
| --- | --- | --- |
| E018 | Google L4 Android thread reports Android round ambiguity and L4/Bengaluru context. | `META-001` to `META-006`, Android-domain source weighting for `MCD-*` rows. |
| E019 | Android domain L4 thread mentions nested RecyclerView/Netflix-style screen and separate coding problems. | `UI-001`, `MCD-004`, `MCD-018`, `MCD-019`, `MCD-020`. |
| E020 | Android prep thread emphasizes round breakdown, Android lifecycle/Compose/concurrency/performance, DSA baseline, and communication; it also lists concrete DSA practice families. | `META-*`, `AND-*`, `UI-*`, `COR-*`, `PERF-*`, and DSA rows directly named by the public prep list. |
| E021 | GFG Android Core Team signal includes shared Google Doc coding and Android/data-design prompts. | `MCD-021`, `MCD-022`, `MCD-023`, `MCD-024`, `MCD-025`, `MCD-026`, `DATA-010`. |
| E022 | GFG Google practice archive supports arrays, strings, linked lists, and general Google DSA category weighting. | `DSA-001` to `DSA-025`; selected string/array-heavy machine-coding rows. |
| E029 | Glassdoor page exposed limited Google Android Software Engineer rows and prompt families. | `DSA-001`, `DSA-006`, `DSA-021`. |

The Android public experience prompt audit maps the same public-experience evidence to exact and near-exact Android/domain practice rows, including `UI-001`, `MCD-004`, `MCD-018` to `MCD-026`, `DATA-010`, and the three Glassdoor-visible DSA families.

## Official Documentation Anchors

| Evidence family | Anchors in the bank |
| --- | --- |
| Android architecture/data docs (`E003`, `E004`) | `ARC-*`, `DATA-*`, offline-first, repository boundaries, data sources, SSOT, modularity. |
| Android coroutines/Flow docs (`E005`, `E006`, `E055`) | `COR-*`, ViewModel loading, Flow cancellation, StateFlow, SharedFlow, `shareIn`, `stateIn`, main-safety, lifecycle collection. |
| Compose docs (`E007`, `E053`) | `UI-*`, state hoisting, recomposition, effects, lazy lists, semantics, testing, `rememberSaveable`, `collectAsStateWithLifecycle`, and saved UI element state. |
| Android saved-state and Navigation 3 docs (`E052`, `E054`) | Process death, configuration changes, `SavedStateHandle`, small transient UI state, Compose saved state, and Navigation 3 back stack preservation. |
| Performance docs (`E008`, `E009`) | `PERF-*`, ANR diagnosis, memory leaks, allocation churn, profiling, startup. |
| WorkManager/Room/DataStore docs (`E010`, `E011`, `E012`) | `DATA-*`, `MCD-006`, `MCD-007`, `MCD-022`, sync, migrations, local storage. |
| Android security docs (`E056`, `E057`) | Keystore-backed key material, secure credential storage, avoiding main-thread cryptography, WebView allowlisting, JavaScript interface caution, cleartext traffic opt-out, network security configuration, and Android security best practices. |
| Kotlin language docs (`E013` to `E016`, `E030` to `E045`) | `KOT-*`, null-safety, sealed state, scope functions, data classes, objects, inline/reified functions, generics, equality, extensions, collections, sequences, Java interop, properties, exceptions, value classes, inheritance, type aliases, shared mutable state, and DSL builders. |

The detailed Kotlin answer key cross-checks the `KOT-*` rows against the same official Kotlin pages, with row-level `evidence_ids` in the CSV/JSON now narrowed to the relevant Kotlin doc families.

## Prep Repository And Sheet Anchors

| Evidence | Anchors in the bank |
| --- | --- |
| E017 | Broad Android fundamentals, Kotlin, coroutines, Flow, architecture, testing, tools, Compose, and machine-coding coverage. |
| E023 | Striver-style DSA topic weighting, especially arrays, linked lists, trees, graphs, DP, and backtracking. |
| E024 | Blind 75 / Grind 75 high-frequency coding baseline. |
| E025 | NeetCode-style pattern grouping for Google DSA baseline. |

`outcome_school_section_crosswalk_early_2026.md` decomposes `E017` by README section, so the 307-row prep-repository mapping is now traceable to concrete repo areas: Kotlin Coroutines, Kotlin Flow API, Kotlin, Android base/lifecycle/components, displaying lists, Android Libraries, Android Architecture, Design Pattern, Android System Design, Android Unit Testing, Android Tools And Technologies, Jetpack Compose, Java, Other Topics, and DSA.

The DSA prep-sheet crosswalk maps `DSA-001` through `DSA-025` to these source families explicitly. The DSA source precision audit further separates exact visible Blind/Grind named-problem support, Striver category support, GFG public prompt signals, Glassdoor-visible prompt families, and weaker dynamic NeetCode/GFG archive support.

## Conference And Blog Trend Anchors

| Evidence | Anchors in the bank |
| --- | --- |
| E026 | Broad droidcon Android community/conference pressure: Compose, architecture, performance, security, platform changes, and Android leadership topics. |
| E027 | ProAndroidDev publication-level Android engineering signal. |
| E028 | KotlinConf official event signal for current Kotlin ecosystem activity. |
| E046 | droidCon USA 2026 event scale, preliminary agenda, and agentic engineering track; supports `ARC-046`, `PERF-018`, and current Android architecture discussion. |
| E047 | droidcon ProAndroidDev feed topics; supports Compose state/navigation, process death, security/encryption, adaptive/embedded UI, AppFunctions, and framework tradeoff rows. |
| E048 | KotlinConf 2026 speakers/scope; supports Kotlin fluency, coroutine currency, Gradle/build performance, KMP, compiler/library, and app-performance rows. |
| E049 | ProAndroidDev Remote Compose article body; supports Compose/View interop, embedded/adaptive UI, accessibility ownership, and architecture tradeoff rows. |
| E050 | ProAndroidDev Navigation 3 state-aware routing article body; supports saved-state, process-death, Compose navigation, and state-restoration debugging rows. |
| E051 | ProAndroidDev Compose security article body; supports local encryption, secure token storage, Android security practice, biometrics, and keeping cryptography off the main thread. |
| E052 to E057 | Official Android docs added as row-specific anchors for saved-state/process-death, Compose Flow collection, Navigation 3 state, StateFlow/SharedFlow sharing policy, Keystore, cleartext traffic, and WebView/security rows. |
| E058 | KotlinConf 2026 official speaker/session pages; supports selected Navigation3, Android/Kotlin performance tracing, AndroidX/Gradle reliability, reflection/release-risk, and release-quality rows. |
| E059 | droidCon USA 2026 agentic engineering and tech-lead track pages; supports agentic app capability exposure, release-readiness quality gates, and team-process improvement rows. |

## Known Limits

- The evidence IDs are source-family links, not per-sentence citations for every row.
- Glassdoor is represented as partially accessible: visible rows are mapped to `DSA-001`, `DSA-006`, and `DSA-021`; sign-in-gated content is not used.
- Conference/blog sources support topic priority and trend currency; selected ProAndroidDev article-body citations are mapped through `E049` to `E051`, selected KotlinConf speaker/session pages through `E058`, and selected droidCon track pages through `E059`, while full talk-transcript and complete agenda-level row citations still need a later audit pass where pages expose stable content.
- The Kotlin snippets are standalone practice code; compile and smoke-run verification passed using Android Studio's bundled `kotlinc`.
