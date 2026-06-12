# Outcome School / Amit Shekhar Source Crosswalk, Early 2026

Companion to evidence ID `E017` in `source_evidence_catalog_early_2026.md`.

Purpose: make the broad Amit Shekhar / Outcome School Android interview repository useful at section level. The repository is a prep source, not company-specific Google evidence. Use it for topic coverage and Android interview vocabulary; use official docs and public interview reports for correctness and recurrence strength.

Source: https://github.com/amitshekhariitbhu/android-interview-questions

## Verified Repository Structure

| Repo section | Public detail visible | Bank rows affected |
| --- | --- | --- |
| Contents | The README lists Kotlin Coroutines, Kotlin Flow API, Kotlin, Android, Android Libraries, Android Architecture, Design Pattern, Android System Design, Android Unit Testing, Android Tools And Technologies, Jetpack Compose, Java, Other Topics, and Data Structures and Algorithms. | Confirms `E017` as broad Android interview topic coverage. |
| Kotlin Coroutines | The README lists coroutines, suspend, launch/async/withContext, dispatchers, scope/context/job, lifecycleScope/viewModelScope/GlobalScope, callback bridging, coroutineScope/supervisorScope, runBlocking, and exception handling. | `COR-001` to `COR-018`, `COR-030`, `COR-033`, `COR-034`, `COR-043`, `COR-044`; also supports `KOT-031`, `KOT-038`, and coroutine-heavy `MCD-*` prompts. |
| Kotlin Flow API | The README lists Flow builders/operators/collectors, `flowOn`, filter/map/zip/flatMap/retry/debounce/distinctUntilChanged/flatMapLatest, terminal operators, cold vs hot Flow, StateFlow, SharedFlow, callbackFlow, and channelFlow. | `COR-019` to `COR-040`, especially `COR-023`, `COR-024`, `COR-025`, `COR-026`, `COR-028`, `COR-029`, `COR-031`, `COR-039`, `COR-040`, `COR-041`, `COR-042`, `COR-043`; also `UI-019`, `MCD-005`, and `MCD-003`. |
| Kotlin | The README lists Kotlin interview questions around `const`, `lateinit`, inline, companion objects, extension functions, data classes, JVM annotations, `noinline`, `crossinline`, scope functions, reified, equality, higher-order functions, lambdas, `associateBy`, open, partition, KMP, `val` vs `var`, sealed classes, collections, Elvis, coroutine jobs, debounce, delegates, `stateIn` vs `shareIn`, and Flow operators. | `KOT-001` to `KOT-024`, `KOT-025`, `KOT-028`, `KOT-031` to `KOT-033`, `KOT-038`, `KOT-039`; supports Kotlin fluency across the whole bank. |
| Android Base and Activity/Fragment | The README lists app lag, Context, Zygote, Android app components, project structure, manifest, Application, Fragment default constructor, Activity/Fragment lifecycle, `onSaveInstanceState`, Bundle, launch modes, ViewPager adapters, dialogs, toasts, intents, broadcasts, services, IPC, AIDL, ContentProvider, background processing, ANR, Looper/Handler/HandlerThread, memory leaks, and RecyclerView/list topics. | `AND-001` to `AND-024`, `AND-026`, `AND-030`, `AND-032`, `AND-037`, `AND-040`; `UI-001` to `UI-009`, `UI-027` to `UI-034`; `PERF-001` to `PERF-005`, `PERF-009`, `PERF-022`; `MCD-004`. |
| Displaying Lists of Content | The README lists RecyclerView, RecyclerView optimization, nested RecyclerView optimization, adapters/view holders, layout managers, multiple view types, DiffUtil, item updates, and SnapHelper. | `UI-001` to `UI-009`, `UI-028`, `UI-031`, `UI-032`, `MCD-004`, `PERF-005`. |
| Battery, Runtime, Jetpack, and Other Android topics | The README lists battery optimization, Doze/App Standby, overdraw, screen sizes, permissions, NDK, Android Runtime, Dalvik/ART/JIT/AOT, baseline profiles, DEX, Multidex, garbage collection, hot/warm/cold starts, ViewModel, SharedViewModel, StateFlow vs LiveData, WorkManager, Parcelable/Serializable, crash troubleshooting, AAPT, FlatBuffers vs JSON, ArrayMap/SparseArray, annotations, and Data Binding. | `AND-025` to `AND-040`, `PERF-006` to `PERF-018`, `PERF-024`, `PERF-025`, `ARC-039`, `DATA-020`, `DATA-024`, `UI-038`, `TEST-020`. |
| Android Libraries | The README lists OkHttp, HTTP caching, logging, interceptors, Retrofit, Glide, memory cache, image loading, Room, DataStore, WorkManager, Dagger, Hilt, and RxJava. | `ARC-016`, `ARC-018`, `ARC-022` to `ARC-024`, `DATA-001` to `DATA-009`, `DATA-011`, `DATA-012`, `DATA-017`, `MCD-001`, `MCD-002`, `MCD-006`, `MCD-011`. |
| Android Architecture | The README lists last-app architecture, MVVM, MVC vs MVP vs MVVM, Clean Architecture, MVI, software architecture vs design, and multi-module architecture. | `ARC-001` to `ARC-010`, `ARC-021`, `ARC-025`, `ARC-026`, `ARC-035`, `ARC-039`, `ARC-040`; supports `META-005` production-ready discussion. |
| Design Pattern | The README lists Builder, Singleton, Factory, Observer, Repository, Adapter, Facade, Dependency Injection, Strategy, Retrofit/Glide/AOSP patterns, and Kotlin optional parameters vs Builder. | `ARC-012`, `ARC-022`, `ARC-035`, `ARC-036`, `KOT-011`, `KOT-034`, `MCD-001`, `MCD-002`, `MCD-008`, `MCD-009`. |
| Android System Design | The README lists image loading library, file downloader, WhatsApp, Instagram Stories, networking library, nearby/location app, caching library, location-based app prompts, offline-first architecture, LRU cache, analytics library, logging library, HTTP long-polling/WebSocket/SSE, voice/video calls, unstable-network data sync, Uber, offline train app, database normalization/denormalization, encryption/encoding, webhook vs polling, realtime update options, network optimization, remote config, SQLite query optimization, and WebSocket vs Socket.IO. | `ARC-014` to `ARC-020`, `ARC-028`, `ARC-032`, `ARC-041` to `ARC-045`, `DATA-004`, `DATA-007`, `DATA-010`, `DATA-016`, `DATA-017`, `DATA-020`, `DATA-021`, `DATA-023`, `MCD-001` to `MCD-016`, `MCD-022`, `PERF-010`, `PERF-023`. |
| Android Unit Testing | The README lists ViewModel coroutine/LiveData tests, ViewModel Flow/StateFlow tests, Espresso, Robolectric, UI Automator, unit tests, instrumented tests, Mockito, and coverage. | `TEST-001` to `TEST-019`, `COR-043`, `COR-044`, `UI-039`, `UI-040`. |
| Android Tools And Technologies | The README lists CI/CD, ADB, 16 KB page size, StrictMode, Lint, release checklist, Firebase, SQLite debugging, ProGuard, Kotlin DSL for Gradle, `implementation` vs `api`, Gradle, custom Gradle tasks, annotationProcessor/kapt/KSP, build variants, desugaring, APK size reduction, Gradle build speed, multiple APK, ProGuard/R8, obfuscation, remote config, and WAL. | `PERF-014` to `PERF-018`, `PERF-020`, `TEST-017`, `TEST-020`, `DATA-019`, `ARC-025`, `ARC-028`, `AND-028`. |
| Jetpack Compose | The README lists Compose, state with `remember`/`rememberSaveable`/MutableState, recomposition, state hoisting, side effects, Modifier, theme, layout/list, gestures/animation, CompositionLocal, phases, Compose vs Views, declarative UI, composables, state management, stateless/stateful composables, LaunchedEffect/DisposableEffect, Flow/LiveData observation, async operations, derivedStateOf, rememberUpdatedState, lifecycle, performance, interop, semantics, input/events, navigation, orientation changes, UDF, and custom layouts. | `UI-010` to `UI-026`, `UI-035` to `UI-040`, `COR-031`, `AND-022`, `AND-030`, `AND-040`, `ARC-037`, `ARC-038`, `MCD-004`. |
| Java and Other Topics | The README lists SOLID, OOP, abstract class vs interface, generics, Java collections, String immutability, primitive/wrapper types, pass-by-value/reference, garbage collection, synchronized, ThreadPoolExecutor, volatile, atomics, exceptions, shallow/deep copy, serialization, equality/hashCode, static/final/finally/finalize, reflection, dependency injection, SQLite/Room, best practices, performance metrics, API-key security, KMP, memory heap dumps, dark theme, cleartext traffic, annotation processing, notifications, and local notifications. | `KOT-016`, `KOT-017`, `KOT-018`, `KOT-023`, `KOT-031`, `KOT-032`, `KOT-040`, `ARC-021`, `ARC-022`, `ARC-035`, `DATA-011`, `DATA-015`, `DATA-024`, `PERF-001`, `PERF-002`, `PERF-017`, `PERF-020`, `TEST-020`. |
| Data Structures and Algorithms | The README points Android developers to data structures for interviews. | Supports `DSA-001` to `DSA-025` as general Android-interview prep only; stronger DSA precision is in `dsa_source_precision_audit_early_2026.md`. |

## Highest-Value Outcome School Overlaps

| Interview area | Bank rows | Why this source matters |
| --- | --- | --- |
| Coroutines and Flow | `COR-001` to `COR-045` | The repo explicitly separates coroutine and Flow prep, matching the recruiter Android-domain scope. |
| Compose | `UI-010` to `UI-026`, `UI-035` to `UI-040` | The repo names current Compose state, lifecycle, side-effect, navigation, and performance topics. |
| Android system design | `MCD-001` to `MCD-016`, `ARC-014` to `ARC-020`, `DATA-010` | The repo lists the same kind of mobile LLD prompts the Android domain round can turn into coding/design drills. |
| Android fundamentals | `AND-001` to `AND-040` | The repo covers lifecycle, components, runtime, WorkManager, saved state, crash diagnosis, and app start topics. |
| Testing/tools/release | `TEST-001` to `TEST-020`, `PERF-014` to `PERF-018` | The repo covers test tooling, CI/CD, lint, release checklists, Gradle, R8/ProGuard, KSP/kapt, and build variants. |

## Limits

- `E017` is not Google-specific interview evidence.
- Some linked answers point to YouTube, LinkedIn, StackOverflow, Outcome School, or official docs; this crosswalk uses the README topic list, not every linked article body.
- Exact prompt recurrence should come from public experience audits and recruiter scope, not from this prep repository.
- Official Kotlin and Android docs remain the correctness anchors for API behavior.

## How To Use This Crosswalk

When a row has `E017`, interpret it as: "This topic is in a major Android interview prep repository." Then check:

1. Official docs for correctness.
2. Public prompt audits for recurrence.
3. Worked answer keys for interview-ready phrasing.
4. Kotlin snippets or mock drills for implementation fluency.
