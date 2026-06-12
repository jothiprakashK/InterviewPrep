# Conference and Blog Trend Appendix, Early 2026

Companion to `android_kotlin_interview_question_bank_early_2026.md`.

Purpose: use droidcon, ProAndroidDev, and KotlinConf as current ecosystem pressure signals. These sources are not treated as exact Google interview-question evidence. They are used to keep the bank modern around Android UI, state, security, build/performance, Kotlin ecosystem direction, and emerging app integration surfaces.

## Source Snapshot

| Evidence ID | Source | Public detail verified | How it affects the bank |
| --- | --- | --- | --- |
| E026 | droidcon global hub | The hub describes droidcon as a global Android developer learning/community series and lists 2026 events plus recent past 2025 events. | Keeps Android architecture, Compose, performance, security, and platform-evolution topics current. |
| E027 | ProAndroidDev publication | The publication exists as an Android engineering blog with a large reader base; crawler access to article bodies is limited. | Supports practical Android engineering topic pressure when paired with droidcon feed titles. |
| E028 | KotlinConf 2026 | KotlinConf 2026 is an official JetBrains event in Munich, May 20-22, with public conference metadata. | Keeps Kotlin mastery, coroutine, language, and multiplatform topics current. |
| E046 | droidCon USA 2026 site and agenda page | droidCon USA 2026 lists July 16-17 in Orlando, 90 speakers/panelists, 70 sessions/workshops, an agentic engineering track, and a preliminary agenda page. | Adds current signal for agentic engineering, platform integration, large-app architecture, and Android leadership/communication topics. |
| E047 | droidcon ProAndroidDev feed | Current feed titles include Remote Compose in Automotive, state-aware routing replacing SavedStateHandle/rememberSaveable patterns, Compose security from FLAG_SECURE to Keystore encryption, Compose Multiplatform framework choice, scalable Automotive UI embedding/window orchestration, and AppFunctions for AI agents. | Strengthens row-level priority for Compose state/navigation, process death, security, adaptive/embedded UI, framework tradeoffs, and app capability exposure. |
| E048 | KotlinConf 2026 speakers/scope | KotlinConf page reports 100 speakers and 108 sessions; speaker roles visible in the crawler include Kotlin language evolution, app performance, Gradle, Kotlin compiler/libraries, KMP tooling, Kotlin/Native, security, and Google/JetBrains Android/Kotlin roles. | Strengthens row-level priority for Kotlin language fluency, Gradle/build performance, concurrency, compiler/library awareness, and Kotlin Multiplatform discussion. |
| E049 | ProAndroidDev Remote Compose / Android Automotive article | Article body is visible and covers cross-app UI embedding, AIDL transport, lifecycle isolation, View host support, accessibility limitations, and adoption tradeoffs. | Adds article-body support for Compose/View interop, embedded/adaptive UI, accessibility, and architecture tradeoff rows. |
| E050 | ProAndroidDev Navigation 3 state-aware routing article | Article body is visible and covers NavKey, typed serializable routes, process-death restoration, replacing `SavedStateHandle`/`rememberSaveable`, and state ownership boundaries. | Adds article-body support for Compose navigation, process-death, saved-state, and state-restoration debugging rows. |
| E051 | ProAndroidDev Compose security / Keystore article | Article body is visible and covers `FLAG_SECURE`, Android Keystore AES/GCM, randomized IVs, biometrics, and moving cryptographic work off the main thread. | Adds article-body support for encryption, secure token storage, and Android security best-practice rows. |
| E058 | KotlinConf 2026 official speaker/session pages | Selected official pages expose concrete sessions: "Peeling back the Layers: A Navigation3 Deep Dive"; "Kotlin Performance Tracing on Android: From Coroutines to Reality"; "Moments When Things Go Wrong" from a Google/AndroidX/Gradle speaker; and "Reflection is Evil" from Google's Android programming-language support lead. | Adds session-level support for Navigation3, process-death/navigation-state rows, Android/Kotlin performance tracing, startup/runtime/build performance, reflection/release-crash risk, and release-quality checks. |
| E059 | droidCon USA 2026 agentic engineering and tech-lead pages | Track pages expose agent-led workflows, agent-generated PRs, team context engines, orchestration, peer-level engineering leadership, AI/emerging technologies, and scalable-team topics. | Adds track-level support for app capability exposure to agents, release-readiness quality gates, and team-process improvement prompts. |

## Trend To Question Mapping

| Trend | Source evidence | Bank rows to practice | Interview framing |
| --- | --- | --- | --- |
| Compose state and process-death-safe navigation | E047, E050, E058 | `UI-011`, `UI-025`, `AND-022`, `AND-030`, `AND-040` | Explain what state is transient vs durable, how navigation state survives configuration/process recreation, and when to persist in DB/DataStore instead of a Bundle. |
| Compose side effects, Flow collection, and recomposition performance | E026, E047 | `UI-015`, `UI-017`, `UI-019`, `UI-020`, `UI-021`, `COR-031`, `COR-039`, `COR-040` | Connect Compose state APIs to lifecycle-aware collection, stable immutable models, and avoiding unnecessary work during recomposition. |
| Compose/View interop and embedded/adaptive UI | E047, E049 | `ARC-037`, `ARC-038`, `ARC-045`, `UI-026`, `UI-036`, `UI-037` | Be ready to discuss migration from Views to Compose, embedded UI surfaces, accessibility ownership, window-size adaptation, automotive/foldable constraints, and ownership boundaries. |
| Android app security in modern UI flows | E047, E051 | `DATA-015`, `DATA-024`, `PERF-019`, `PERF-020`, `PERF-021`, `ARC-042` | Explain least privilege, secure token storage, encryption, safe pending intents/exported components, WebView risk, redaction in sensitive UI, and keeping cryptographic work off the main thread. |
| Agentic app capabilities and system integrations | E046, E047, E059 | `ARC-046`, `PERF-019`, `DATA-016`, `TEST-020` | Treat app-exposed actions as public API: schema, validation, permissions, idempotency, logging, user consent, versioning, and fallback UX. |
| Kotlin ecosystem maturity and language fluency | E028, E048, E058 | `KOT-001` to `KOT-040`, `COR-045` | Kotlin mastery still matters: null-safety, sealed state, generics, inline/reified, Java interop, concurrency, value classes, and clear idiomatic code. |
| Build and app performance | E046, E048, E058 | `PERF-006`, `PERF-007`, `PERF-008`, `PERF-015`, `PERF-017`, `PERF-018`, `AND-028`, `AND-032`, `TEST-020` | Discuss startup measurement, baseline profiles, build tooling, KSP/kapt tradeoffs, reflection/R8 risk, Gradle performance, tracing, and profiling before guessing. |
| Team process in AI-native Android engineering | E059 | `GL-013`, `TEST-020`, `ARC-046` | For behavioral answers, connect process improvements to quality gates, review discipline, context-sharing, measurement, and safe rollout rather than hype. |
| Multiplatform/framework tradeoffs | E047, E048 | `ARC-038`, `ARC-045`, `KOT-032`, `KOT-039` | In interviews, avoid advocacy mode. Compare team skill, platform UX, interoperability, performance, testing, rollout risk, and long-term ownership. |

## Study Drill

For every trend-backed row:

1. Give the normal interview answer first.
2. Add a "what changed recently" note from the trend.
3. State the risk of overengineering.
4. Return to first principles: correctness, lifecycle, privacy, performance, testability, and user impact.

Example:

> For AppFunctions-style integrations, I would not start by exposing every app action. I would define a small stable action surface, validate every input as untrusted, require explicit user consent for sensitive operations, make writes idempotent, log/audit execution, and keep fallback UI paths. The core architectural question is the same as any public API: what contract are we willing to support safely?

## Limits

- droidcon and KotlinConf agenda pages are partly JavaScript-rendered; selected KotlinConf speaker pages now expose concrete session titles and selected droidCon track pages expose detailed track scope, but full agenda/talk-transcript coverage is still incomplete.
- ProAndroidDev article bodies are accessible for `E049` to `E051`; other ProAndroidDev items remain feed/title evidence unless separately verified.
- These trend sources do not replace recruiter/public-interview evidence for high-priority question recurrence.
