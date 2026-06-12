# Android and Kotlin Interview Question Bank, Early 2026

Prepared for Google-style Android SWE III / L4 preparation.

Verified in this workspace on 2026-06-12. The bank consolidates recurring public interview patterns, recruiter-provided Android domain expectations, official Android and Kotlin documentation, common Android prep repositories, and high-signal DSA sheets. It is a study artifact, not a leaked-question list. Do not try to memorize answers. Use it to practice explaining, designing, coding, testing, and making tradeoffs.

## How to Use This Bank

- Practice the `H` items first. They recur across the recruiter packet, Android docs, Amit Shekhar / Outcome School, and public Android Google reports.
- For every Android domain prompt, answer in this order: clarify requirements, choose architecture, define state/data flow, code the core, then discuss lifecycle, concurrency, failure, testing, and performance.
- For every Kotlin prompt, be ready to write code without IDE help.
- For every DSA prompt, solve in Kotlin and state time/space complexity.
- For every design prompt, be explicit about tradeoffs. Google-style interviewers usually care less about one "correct" architecture and more about whether the design remains maintainable under changed constraints.

Structured exports:

- CSV: `android_kotlin_interview_question_bank_early_2026.csv`
- JSON: `android_kotlin_interview_question_bank_early_2026.json`

Worked companion artifacts:

- Master index: `interview_prep_master_index_early_2026.md`
- Kotlin mastery answer key: `kotlin_mastery_idiomatic_answer_key_early_2026.md`
- Android domain answer key: `android_domain_answer_key_early_2026.md`
- Android domain worked outlines: `android_domain_worked_solution_outlines_early_2026.md`
- Android public experience prompt audit: `android_public_experience_prompt_audit_early_2026.md`
- DSA Kotlin solution outlines: `dsa_kotlin_solution_outlines_early_2026.md`
- DSA prep-sheet crosswalk: `dsa_prep_sheet_crosswalk_early_2026.md`
- DSA source precision audit: `dsa_source_precision_audit_early_2026.md`
- Outcome School / Amit Shekhar source crosswalk: `outcome_school_section_crosswalk_early_2026.md`
- Googlyness and leadership answer key: `googlyness_leadership_answer_key_early_2026.md`
- Conference and blog trend appendix: `conference_blog_trend_appendix_early_2026.md`
- Source evidence catalog: `source_evidence_catalog_early_2026.md`
- Source traceability matrix: `source_traceability_matrix_early_2026.md`
- Row-level evidence precision audit: `row_level_evidence_precision_audit_early_2026.md`
- Completion audit: `completion_audit_early_2026.md`
- Standalone Kotlin practice snippets: `kotlin_interview_snippets_early_2026.kt`
- Kotlin snippet verification notes: `kotlin_snippet_verification_early_2026.md`

Legend:

- `H`: high-priority recurring pool.
- `M`: medium-priority recurring or important supporting topic.
- `L`: lower-priority or bonus depth.
- `CODE`: likely to require writing Kotlin.
- `DESIGN`: likely to require architecture/LLD discussion.
- `DEBUG`: likely to require scenario diagnosis.
- `TALK`: explanation/theory.

## Practice Tracks

Use these tracks to convert the bank into deliberate practice.

### Track A: Kotlin mastery

- Day 1: `KOT-001` to `KOT-010`, then code immutable list transformations.
- Day 2: `KOT-011` to `KOT-024`, then explain scope functions and generics out loud.
- Day 3: `KOT-025` to `KOT-040`, then implement LRU cache, rate limiter, and debounce.
- Graduation check: you can write Kotlin in a plain text editor without lookup for 30 minutes.

### Track B: Android domain coding / LLD

- Day 1: `ARC-001` to `ARC-015`, then Mock 1.
- Day 2: `COR-001` to `COR-025`, then Mock 3.
- Day 3: `UI-001` to `UI-025`, then Mock 4.
- Day 4: `DATA-001` to `DATA-025`, then Mock 2.
- Day 5: `PERF-001` to `PERF-025`, then diagnose 3 debug scenarios.
- Day 6: `MCD-017` to `MCD-026`, then practice shared-doc coding with no IDE autocomplete.
- Graduation check: you can run the 45-minute sprint flow without freezing at the design-to-code transition.

### Track C: Google DSA baseline

- Day 1: arrays, hash maps, prefix sums, two pointers.
- Day 2: sliding window, binary search, intervals.
- Day 3: linked lists, stacks, queues.
- Day 4: trees, BFS/DFS, graph traversal.
- Day 5: heaps, tries, union find.
- Day 6: dynamic programming and backtracking.
- Graduation check: you can solve one medium in 25-35 minutes and explain complexity clearly.

### Track D: G&L

- Prepare 8 STAR stories mapped to `GL-001` through `GL-010`.
- Keep each story near 90 seconds.
- End every story with a measurable result or concrete learning.

## Source Map

Primary sources used:

- Google recruiter packet in Gmail: Android domain interview described as a 45-minute mobile domain coding / LLD hybrid requiring immediate Kotlin implementation, clean architecture, coroutines/Flow, lifecycle awareness, memory, battery, storage, networking, Jetpack, testing, and DSA fundamentals.
- Google Careers SWE prep guide: https://www.google.com/about/careers/applications/candidate-prep/swe
- Android app architecture guide: https://developer.android.com/topic/architecture
- Android data layer guide: https://developer.android.com/topic/architecture/data-layer
- Android coroutines guide: https://developer.android.com/kotlin/coroutines
- Android Flow guide: https://developer.android.com/kotlin/flow
- Android StateFlow and SharedFlow guide: https://developer.android.com/kotlin/flow/stateflow-and-sharedflow
- Jetpack Compose state guide: https://developer.android.com/develop/ui/compose/state
- Jetpack Compose state-saving guide: https://developer.android.com/develop/ui/compose/state-saving
- Android Save UI states guide: https://developer.android.com/topic/libraries/architecture/saving-states
- Android Navigation 3 save/manage state guide: https://developer.android.com/guide/navigation/navigation-3/save-state
- Android ANR guide: https://developer.android.com/topic/performance/vitals/anr
- Android memory guide: https://developer.android.com/topic/performance/memory
- Android WorkManager guide: https://developer.android.com/develop/background-work/background-tasks/persistent
- Android Room guide: https://developer.android.com/training/data-storage/room
- Android DataStore guide: https://developer.android.com/topic/libraries/architecture/datastore
- Android Keystore guide: https://developer.android.com/privacy-and-security/keystore
- Android security best practices: https://developer.android.com/privacy-and-security/security-best-practices
- Android network security configuration: https://developer.android.com/privacy-and-security/security-config
- Kotlin null safety: https://kotlinlang.org/docs/null-safety.html
- Kotlin coroutines overview: https://kotlinlang.org/docs/coroutines-overview.html
- Kotlin sealed classes: https://kotlinlang.org/docs/sealed-classes.html
- Kotlin scope functions: https://kotlinlang.org/docs/scope-functions.html
- Kotlin data classes: https://kotlinlang.org/docs/data-classes.html
- Kotlin object declarations: https://kotlinlang.org/docs/object-declarations.html
- Kotlin inline functions: https://kotlinlang.org/docs/inline-functions.html
- Kotlin generics: https://kotlinlang.org/docs/generics.html
- Kotlin equality: https://kotlinlang.org/docs/equality.html
- Kotlin extensions: https://kotlinlang.org/docs/extensions.html
- Kotlin collections and sequences: https://kotlinlang.org/docs/collections-overview.html and https://kotlinlang.org/docs/sequences.html
- Kotlin Java interop: https://kotlinlang.org/docs/java-to-kotlin-interop.html
- Kotlin properties and delegated properties: https://kotlinlang.org/docs/properties.html and https://kotlinlang.org/docs/delegated-properties.html
- Kotlin exceptions: https://kotlinlang.org/docs/exceptions.html
- Kotlin value classes: https://kotlinlang.org/docs/inline-classes.html
- Kotlin inheritance: https://kotlinlang.org/docs/inheritance.html
- Kotlin type aliases: https://kotlinlang.org/docs/type-aliases.html
- Kotlin shared mutable state and concurrency: https://kotlinlang.org/docs/shared-mutable-state-and-concurrency.html
- Kotlin type-safe builders: https://kotlinlang.org/docs/type-safe-builders.html
- Amit Shekhar / Outcome School Android interview questions: https://github.com/amitshekhariitbhu/android-interview-questions
- LeetCode public discussion: Google L4 Android interview, Feb 17 2026: https://leetcode.com/discuss/post/7587004/
- Reddit public Android domain thread: https://www.reddit.com/r/androiddev/comments/1pn04nw/google_android_domain_interview_l4/
- Reddit public Google Android interview preparation thread: https://www.reddit.com/r/androiddev/comments/1qa5iyy/google_interview_in_2_weeks_with_0_leetcode/
- GeeksforGeeks Google Interview Experience, Android Core Team signal: https://www.geeksforgeeks.org/interview-experiences/google-interview-experience/
- GeeksforGeeks Google practice archive: https://www.geeksforgeeks.org/explore?company=Google&page=1&sortBy=submissions
- droidcon global Android conference/community hub: https://www.droidcon.com/
- droidCon USA 2026 site and agenda: https://usa.droidcon.com/ and https://usa.droidcon.com/agenda
- ProAndroidDev publication: https://proandroiddev.com/
- droidcon ProAndroidDev feed entries on Remote Compose, state-aware routing, Compose security, Compose Multiplatform, Automotive UI, and AppFunctions: https://www.droidcon.com/
- ProAndroidDev Remote Compose / Android Automotive article: https://proandroiddev.com/remote-compose-in-android-automotive-os-embed-rich-ui-without-the-usual-pain-90b857d59d8c
- ProAndroidDev Navigation 3 state-aware routing article: https://proandroiddev.com/ditching-savedstatehandle-and-remembersaveable-embracing-state-aware-routing-with-navigation-3-53f1321c52fb
- ProAndroidDev Compose security / Keystore article: https://proandroiddev.com/securing-your-android-app-in-jetpack-compose-from-flag-secure-to-keystore-encryption-8f9a8386996d
- KotlinConf 2026 official JetBrains event page: https://kotlinconf.com/
- KotlinConf 2026 speakers page: https://kotlinconf.com/speakers/
- KotlinConf 2026 session pages for Navigation3, Android/Kotlin performance tracing, AndroidX/Gradle reliability, and reflection/language support: https://kotlinconf.com/speakers/7371dd7e-cdb2-4ffd-8181-ca559a38c7ab/ , https://kotlinconf.com/speakers/9ec6dc3b-9c9f-4dc4-9838-865f519e9769/ , https://kotlinconf.com/speakers/8e2c2869-4beb-4868-8651-8567219ea947/ , https://kotlinconf.com/speakers/9ff98d8b-f176-49b9-a871-339cf8fad50b/
- droidCon USA 2026 agentic engineering and tech-lead track pages: https://usa.droidcon.com/agentic-track and https://usa.droidcon.com/techlead-summit
- Striver SDE Sheet: https://takeuforward.org/dsa/strivers-sde-sheet-top-coding-interview-problems
- Blind 75 / Grind 75 author page: https://www.techinterviewhandbook.org/best-practice-questions/
- NeetCode practice index: https://neetcode.io/practice

Source tag legend for future row-level tracing:

- `SRC-RECRUITER`: recruiter Android domain and technical prep packet.
- `SRC-GOOGLE-CAREERS`: official Google SWE prep guidance and interview process advice.
- `SRC-ANDROID-DOCS`: official Android docs.
- `SRC-KOTLIN-DOCS`: official Kotlin docs.
- `SRC-AMIT`: Amit Shekhar / Outcome School Android interview repository.
- `SRC-PUBLIC-GOOGLE-ANDROID`: LeetCode/Reddit public Google Android reports.
- `SRC-GFG`: reachable GeeksforGeeks Google interview experience and Google-tagged practice archive evidence.
- `SRC-GLASSDOOR`: visible Glassdoor Google Android Software Engineer interview-page content; used only for the prompts exposed on the public page.
- `SRC-DSA-SHEETS`: Blind 75, NeetCode, Striver, Google SWE prep DSA guidance.
- `SRC-CONF-BLOG`: conference/blog-derived pressure areas, including article-body evidence for Compose interop, saved-state/process-death navigation, security, performance, modularization, and emerging app integrations.

Evidence notes:

- Public Google Android interview reports are sparse and inconsistent. The recurring signals are Android domain + coding, nested RecyclerView / feature implementation, lifecycle/concurrency/performance, and separate DSA/G&L rounds.
- GeeksforGeeks is now represented by one reachable Google interview-experience page with Android Core Team context and by its Google-tagged practice archive topic counts.
- Glassdoor was checked directly again on 2026-06-12. The target interview page exposed limited public rows, so only the visible prompt families are integrated.
- Conference/blog material is represented as topic pressure rather than copied content. Three ProAndroidDev article bodies now support specific rows around Compose interop, process-death-safe navigation, and security; official KotlinConf speaker/session pages now support selected Navigation3, Android performance, Gradle/build, reflection, and testing rows; droidcon track pages support agentic engineering and tech-lead process rows.

## Public Experience Integration Appendix

| Source | Access result | Signals integrated into the bank |
| --- | --- | --- |
| Recruiter Gmail packet | Read directly through Gmail connector. | 45-minute Android domain coding/LLD hybrid, Kotlin implementation, coroutines/Flow, lifecycle, memory/battery, architecture, storage, networking, testing, DSA, and G&L. |
| LeetCode Discuss Google L4 Android thread | Public page reachable. | Android round uncertainty, L4/Bengaluru context, coding/design expectations. |
| Reddit Android domain L4 thread | Public page reachable. | Android coding interview, nested RecyclerView/Netflix-style screen, merge intervals, permutations, subdomain visits, separate DSA and G&L signals. |
| Reddit Google Android prep thread | Public page reachable. | Round breakdown, lifecycle/Compose/concurrency/performance expectations, DSA baseline list, confidence/communication advice. |
| GeeksforGeeks Google Interview Experience | Public page reachable after redirect. | Android Core Team context, shared Google Doc coding, bidirectional MySQL/SQLite sync, sorting objects, string cleanup, power function, Snake game data structures, distributed search-query splitting, think-aloud and compilable-code advice. |
| GeeksforGeeks Google practice archive | Public page reachable, dynamic problem list content limited. | Google-tagged archive shows heavy arrays, strings, and linked-list pressure; this supports DSA category weighting rather than exact problem copying. |
| Glassdoor | Public page reachable with limited visible interview rows. | Top-k user/message-count prompt, schedule availability/sorting prompt, smallest-number-in-matrix prompt, and process metadata; used only where visible rows support a bank pattern. |
| Amit Shekhar / Outcome School repo | Public GitHub page reachable. | Kotlin, coroutines, Flow, Android fundamentals, architecture, libraries, system design, testing, tools, Compose, Java, DSA. |
| Android official docs | Public docs reachable. | Architecture, data layer, main-safety, lifecycle, WorkManager, Room, DataStore, performance, ANR, memory, Compose state. |
| Kotlin official docs | Public docs reachable. | Null safety, coroutines concepts, sealed classes, scope functions. |
| droidcon and ProAndroidDev | Public hub and selected article pages reachable. | Community pressure areas around Compose, saved state/process death, Android security, automotive/embedded UI, conference talks, practical Android engineering patterns, and article-body support for selected rows. |
| KotlinConf 2026 | Public official JetBrains event and speaker/session pages reachable. | Confirms current Kotlin ecosystem focus and exposes selected session-level support for Navigation3, Android/Kotlin performance tracing, AndroidX/Gradle reliability, reflection/language support, and tooling. |

## Round Shape to Practice

| ID | Priority | Mode | Question / Drill | Strong answer should cover |
| --- | --- | --- | --- | --- |
| META-001 | H | TALK | Walk me through how you would approach a 45-minute Android domain coding prompt. | Clarify, propose data/state flow, define interfaces/classes, code core, validate, edge cases, complexity, lifecycle and concurrency notes. |
| META-002 | H | TALK | What clarifying questions do you ask before implementing an Android feature? | Users, required states, offline behavior, API contract, data size, pagination, auth, error handling, lifecycle, threading, caching, testing. |
| META-003 | H | TALK | How do you communicate while coding without slowing down? | Explain approach and invariants before coding; narrate important decisions and fixes; stay quiet during mechanical typing; summarize complexity/tests. |
| META-004 | H | CODE | Implement the smallest working core first, then harden it. | Demonstrate feature slicing: models, pure logic, repository/ViewModel, edge cases, tests. |
| META-005 | M | TALK | What makes Kotlin code "production-ready" in a shared doc? | Correctness, null-safety, idiomatic types, clear naming, immutability, small functions, sealed states, no hidden global scope, testability. |
| META-006 | M | TALK | What if the interviewer changes the requirement mid-way? | Identify impacted layer, keep interfaces stable, adapt data model or strategy, preserve tests and invariants. |

## Kotlin Mastery and Idiomatic Code

| ID | Priority | Mode | Question / Drill | Strong answer should cover |
| --- | --- | --- | --- | --- |
| KOT-001 | H | TALK | Explain `val` vs `var` and when mutation is acceptable. | Prefer immutable public state; mutation inside localized algorithms, builders, caches, or synchronized sections. |
| KOT-002 | H | CODE | Model loading, success, empty, and error UI states. | `sealed interface`, `data object`, `data class`, exhaustive `when`, no invalid state combinations. |
| KOT-003 | H | TALK | Why are sealed classes useful for state management? | Finite hierarchy, compile-time exhaustiveness, safer public APIs, clear UI state transitions. |
| KOT-004 | H | CODE | Write a generic `Result` or `Resource` wrapper. | Success/error/loading, error metadata, no throwing for expected domain failures. |
| KOT-005 | H | TALK | Explain nullable and non-nullable types. | Kotlin type system, `?`, safe call, Elvis, smart casts, avoiding `!!`, platform types from Java. |
| KOT-006 | H | CODE | Convert nullable API DTOs into non-null domain models. | Validation, defaults, `mapNotNull`, `requireNotNull` only when invalid data should fail. |
| KOT-007 | H | TALK | When is `!!` acceptable? | Rarely; only when invariant is externally guaranteed and failure should crash loudly; prefer explicit checks. |
| KOT-008 | H | TALK | Explain `data class` generated methods and caveats. | `equals`, `hashCode`, `toString`, `copy`, destructuring; shallow copy; mutable properties risk. |
| KOT-009 | H | CODE | Update one item in an immutable list. | `map`, copy modified item, preserve identity/keys, mention cost O(n). |
| KOT-010 | M | TALK | `List` vs `MutableList`; `Map` vs `MutableMap`. | Read-only interface vs actual immutability, defensive copying, concurrent mutation risks. |
| KOT-011 | H | TALK | Explain `object`, `companion object`, and singleton caveats. | Initialization, global state risk, testability, DI alternative. |
| KOT-012 | M | TALK | `const val` vs `val`. | Compile-time constants, top-level/object only, primitives/String, annotation use. |
| KOT-013 | M | TALK | `lateinit` vs `lazy`. | Mutable non-null property initialized later vs lazy initialization; lifecycle/test pitfalls. |
| KOT-014 | H | TALK | When do you use `let`, `run`, `with`, `apply`, `also`? | Receiver vs argument, return value, readability; avoid nesting scope functions. |
| KOT-015 | M | CODE | Refactor nested null checks using safe calls and `let`. | Keep readability, avoid `it` ambiguity, use early returns. |
| KOT-016 | H | TALK | `==` vs `===`. | Structural equality vs referential identity. |
| KOT-017 | M | TALK | Explain `open`, `final`, `abstract`, and interface defaults. | Kotlin classes final by default, extension points intentional. |
| KOT-018 | M | TALK | Abstract class vs interface in Kotlin. | State/constructors vs contracts, multiple interface implementation, default methods. |
| KOT-019 | H | CODE | Write an extension function and discuss tradeoffs. | Static dispatch, nullable receivers, discoverability, avoid abusing for hidden dependencies. |
| KOT-020 | M | TALK | Inline functions and why Kotlin uses them. | Lambda allocation, non-local returns, reified generics, code size tradeoff. |
| KOT-021 | M | TALK | `reified` type parameters. | Only with inline, runtime type checks, generic serializers/factories. |
| KOT-022 | M | TALK | `noinline` and `crossinline`. | Control lambda inlining and non-local returns. |
| KOT-023 | M | TALK | Variance: `in`, `out`, and star projections. | Producer extends consumer super, API design, collections. |
| KOT-024 | M | TALK | Explain type aliases and when not to use them. | Readability vs hiding semantics; no new type safety. |
| KOT-025 | H | CODE | Group, sort, and transform a list idiomatically. | `filter`, `groupBy`, `mapValues`, `sortedBy`; complexity and intermediate allocations. |
| KOT-026 | H | TALK | `Sequence` vs collection operations. | Lazy operations, avoids intermediates, overhead for small lists, terminal operations. |
| KOT-027 | H | CODE | Implement `distinctBy` manually. | HashSet, stable order, O(n), generic selector. |
| KOT-028 | H | CODE | Implement `associateBy` behavior manually. | Duplicate key overwrite semantics, LinkedHashMap order. |
| KOT-029 | M | TALK | `require`, `check`, and `error`. | Argument validation vs state validation, exception semantics. |
| KOT-030 | H | CODE | Parse and validate API input into a sealed domain result. | Null handling, range checks, mapping, clear error types. |
| KOT-031 | H | TALK | Exception handling philosophy in Kotlin Android code. | Expected failures as values, unexpected failures as exceptions, structured coroutine error handling. |
| KOT-032 | M | TALK | Java interoperability pitfalls. | Platform types, SAM, annotations, checked exceptions absent, Java nullability. |
| KOT-033 | M | TALK | `@JvmStatic`, `@JvmField`, `@JvmOverloads`. | Java-facing APIs, generated methods/fields/overloads. |
| KOT-034 | M | CODE | Write a small DSL or builder. | Receiver lambdas, validation, readability, avoid magic. |
| KOT-035 | H | CODE | Implement an LRU cache in Kotlin. | `LinkedHashMap(accessOrder=true)`, `removeEldestEntry`, capacity, O(1), thread safety. |
| KOT-036 | H | CODE | Make a cache thread-safe. | `synchronized`, `Mutex`, copy-on-write, immutable exposure, race condition examples. |
| KOT-037 | H | CODE | Implement a rate limiter. | Token bucket or sliding window, monotonic time, concurrency, memory cleanup. |
| KOT-038 | M | CODE | Implement debounce logic without Android APIs. | Timer/coroutine Job cancellation, last value wins, tests with virtual time. |
| KOT-039 | M | TALK | What are Kotlin value classes and where can they help? | Type-safe wrappers, allocation caveats, API clarity. |
| KOT-040 | M | TALK | Explain Kotlin memory model concerns for shared mutable state. | Race conditions, atomicity, synchronization, volatile/atomic types, coroutines are not magic. |

## Coroutines, Flow, and Concurrency

| ID | Priority | Mode | Question / Drill | Strong answer should cover |
| --- | --- | --- | --- | --- |
| COR-001 | H | TALK | What is a coroutine? | Lightweight concurrency, suspending without blocking, structured lifecycle. |
| COR-002 | H | TALK | Suspending vs blocking. | Suspension releases thread; blocking occupies thread; why main-safety matters. |
| COR-003 | H | TALK | `launch` vs `async`. | Fire-and-forget Job vs Deferred result; exception timing; await required. |
| COR-004 | H | TALK | `withContext` vs `async`. | Switch context for sequential work vs concurrent child task. |
| COR-005 | H | TALK | Dispatchers: Main, IO, Default, Unconfined. | UI, blocking IO, CPU, avoid Unconfined in app code. |
| COR-006 | H | TALK | What does main-safe repository code mean? | Caller can invoke from main; repository shifts blocking work using injected dispatcher. |
| COR-007 | H | CODE | Write a ViewModel method that loads data with `viewModelScope`. | State updates, try/catch, cancellation awareness, injected repository. |
| COR-008 | H | TALK | What happens to `viewModelScope` when ViewModel is cleared? | Scope cancellation and child coroutine cancellation. |
| COR-009 | H | TALK | `lifecycleScope` vs `viewModelScope`. | UI lifecycle vs screen state holder lifecycle; avoid long work tied to destroyed view. |
| COR-010 | H | TALK | Why avoid `GlobalScope`? | Unstructured lifetime, leaks, hard cancellation/testing. |
| COR-011 | H | TALK | Structured concurrency. | Parent-child jobs, cancellation propagation, bounded lifetimes, failure semantics. |
| COR-012 | H | TALK | `coroutineScope` vs `supervisorScope`. | Fail-fast sibling cancellation vs independent child failures. |
| COR-013 | H | CODE | Run two network calls in parallel and combine results. | `coroutineScope`, `async`, `await`, error/cancellation handling. |
| COR-014 | M | CODE | Run three tasks where one failure should not cancel others. | `supervisorScope`, collect partial results, explicit error model. |
| COR-015 | H | TALK | Cancellation in coroutines. | Cooperative, cancellation points, `isActive`, `ensureActive`, avoid swallowing `CancellationException`. |
| COR-016 | H | TALK | Coroutine exception handling. | Builder differences, parent propagation, `CoroutineExceptionHandler` limits. |
| COR-017 | M | TALK | `runBlocking`: when is it okay? | Tests/main entry only; avoid in Android UI and repository code. |
| COR-018 | M | TALK | `suspendCoroutine` vs `suspendCancellableCoroutine`. | Callback bridge, cancellation cleanup. |
| COR-019 | H | TALK | Cold Flow vs hot Flow. | Cold producer per collector vs shared state/event streams. |
| COR-020 | H | TALK | `StateFlow` vs `SharedFlow` vs `Channel`. | State with current value, broadcast events, point-to-point/event queue; replay/buffer. |
| COR-021 | H | TALK | `StateFlow` vs LiveData. | Lifecycle awareness differences, Kotlin multiplatform/coroutines, initial value, operators, UI collection. |
| COR-022 | H | CODE | Expose UI state from a ViewModel using `MutableStateFlow`. | Private mutable, public immutable `StateFlow`, update atomically. |
| COR-023 | H | CODE | Implement instant search using Flow. | `debounce`, `distinctUntilChanged`, `flatMapLatest`, loading/error states, cancellation. |
| COR-024 | H | CODE | Retry a network Flow with exponential backoff. | `retryWhen`, delay, max attempts, HTTP retry policy. |
| COR-025 | H | TALK | `flowOn` and dispatcher boundaries. | Upstream context shift, downstream unaffected. |
| COR-026 | H | TALK | `catch` placement in Flow. | Catches upstream exceptions only; cancellation exceptions; emit error state. |
| COR-027 | M | TALK | `collect`, `collectLatest`, `first`, `single`, `toList`. | Terminal operators and cancellation behavior. |
| COR-028 | M | TALK | `map`, `filter`, `combine`, `zip`, `flatMapConcat`, `flatMapLatest`, `flatMapMerge`. | Operator semantics and interview examples. |
| COR-029 | H | CODE | Convert callback API to Flow. | `callbackFlow`, `awaitClose`, backpressure/buffer, unregister callback. |
| COR-030 | H | TALK | How do you collect Flow safely in Fragment/Activity? | `repeatOnLifecycle`, lifecycle state, avoid collecting in plain `launch` forever. |
| COR-031 | H | TALK | How do you collect Flow in Compose? | `collectAsStateWithLifecycle`, state hoisting, stable state. |
| COR-032 | H | DEBUG | A Flow keeps firing network calls on rotation. Diagnose. | Cold flow recreated, collection lifecycle, caching in ViewModel, `stateIn`/`shareIn`. |
| COR-033 | H | DEBUG | A screen leaks after navigation. What coroutine mistakes could cause it? | Global scope, collecting with wrong lifecycle owner, callbackFlow not closing, holding View. |
| COR-034 | H | DEBUG | UI freezes while using coroutines. Diagnose. | Blocking on Main, CPU on Main, wrong dispatcher, lock contention. |
| COR-035 | M | TALK | Mutex vs synchronized. | Coroutine-friendly suspension vs JVM monitor blocking; scope and fairness caveats. |
| COR-036 | M | TALK | Atomic variables vs Mutex. | Simple atomic state vs compound invariants. |
| COR-037 | H | CODE | Implement a thread-safe in-memory recent-search cache. | Map/list invariant, capacity, synchronization, immutable return. |
| COR-038 | M | TALK | Backpressure in Flow-like pipelines. | Buffering, conflation, dropping, latest-wins semantics. |
| COR-039 | M | TALK | `stateIn` vs `shareIn`. | Convert cold to hot; initial state, replay, started policy. |
| COR-040 | M | TALK | `SharingStarted.WhileSubscribed` tradeoffs. | Resource saving, stop timeout, data freshness. |
| COR-041 | H | CODE | Write a repository that emits cached data, refreshes network, and updates cache. | Local-first Flow, refresh side effect, error handling, single source of truth. |
| COR-042 | H | TALK | How do Room and Flow work together conceptually? | DAO returns observable query; database as SSOT; UI updates from DB changes. |
| COR-043 | M | TALK | How do you test coroutine code? | `runTest`, test dispatcher, injected dispatcher, Turbine or manual collection, virtual time. |
| COR-044 | M | DEBUG | A coroutine test hangs. Diagnose. | Uncompleted jobs, real dispatcher, infinite Flow, missing cancellation. |
| COR-045 | L | TALK | What changed with newer Kotlin/coroutine versions that matters conceptually? | Structured concurrency remains core; use latest lifecycle APIs; avoid deprecated patterns. |

## Android Architecture, LLD, and App Design

| ID | Priority | Mode | Question / Drill | Strong answer should cover |
| --- | --- | --- | --- | --- |
| ARC-001 | H | TALK | Describe the architecture of your last Android app. | Layers, data flow, state holders, data sources, DI, tests, tradeoffs. |
| ARC-002 | H | TALK | Explain separation of concerns in Android. | UI components host UI; ViewModel holds screen state; repositories own data/business logic. |
| ARC-003 | H | TALK | Why should Activities/Fragments not hold app data? | Lifecycle destruction/recreation, process death, state loss. |
| ARC-004 | H | TALK | Recommended modern Android architecture. | UI layer, data layer, optional domain layer, UDF, coroutines/Flow, DI. |
| ARC-005 | H | TALK | What is unidirectional data flow? | State down, events up, SSOT, predictable debugging. |
| ARC-006 | H | TALK | What is single source of truth? | One owner mutates data; immutable exposure; DB often SSOT offline-first. |
| ARC-007 | H | TALK | MVVM vs MVI. | State holder vs reducer/intent model, one-shot effects, testability/tradeoffs. |
| ARC-008 | H | TALK | MVC vs MVP vs MVVM. | Responsibility split, Android lifecycle pain points, modern preference. |
| ARC-009 | H | TALK | Clean Architecture in Android. | Entities/use cases/repositories/interfaces, dependency direction, overengineering risk. |
| ARC-010 | H | TALK | When should you add a domain/use-case layer? | Shared complex business logic, multiple ViewModels, orchestration; not for trivial pass-through. |
| ARC-011 | H | DESIGN | Design a feature with UI, ViewModel, Repository, RemoteDataSource, LocalDataSource. | Interfaces, DTO/domain/UI models, mapping, error model, threading. |
| ARC-012 | H | TALK | Repository responsibilities. | Expose data, centralize mutations, resolve multi-source conflicts, abstract data sources, business logic. |
| ARC-013 | H | TALK | DataSource responsibilities. | Exactly one source such as API, DB, file, preferences, platform service. |
| ARC-014 | H | DESIGN | Offline-first feed architecture. | DB SSOT, network refresh, sync metadata, WorkManager, conflict handling, stale UI states. |
| ARC-015 | H | DESIGN | Add disk cache to an existing memory-cache design. | Interface boundaries, cache policy, eviction, serialization, invalidation. |
| ARC-016 | H | DESIGN | Design image loading for a scrolling feed. | Memory/disk cache, request dedupe, cancellation, placeholder/error, downsampling, lifecycle. |
| ARC-017 | H | DESIGN | Design file downloader library. | Queue, progress, resume, retries, constraints, foreground notification, cancellation. |
| ARC-018 | H | DESIGN | Design networking library. | Request model, interceptors, retries, timeouts, caching, serialization, auth refresh. |
| ARC-019 | M | DESIGN | Design analytics library for Android. | Event schema, batching, offline queue, privacy, flushing, backpressure. |
| ARC-020 | M | DESIGN | Design logging library. | Levels, sinks, redaction, file rotation, crash attachment, performance overhead. |
| ARC-021 | H | TALK | How do you make Android code testable? | Constructor injection, interfaces, pure functions, dispatcher injection, fake repositories. |
| ARC-022 | H | TALK | Dependency Injection: why and how. | Inversion, lifecycle scopes, replaceability, Hilt/Dagger basics, avoid service locator sprawl. |
| ARC-023 | M | TALK | Hilt scopes and ViewModel injection. | Singleton, ActivityRetained, ViewModel scope, module bindings. |
| ARC-024 | M | TALK | Manual DI vs Hilt/Dagger. | Simplicity vs scale, compile-time graph, startup overhead, test replacement. |
| ARC-025 | H | TALK | Multi-module architecture: benefits and costs. | Build time, ownership, encapsulation, feature modules, dependency graph complexity. |
| ARC-026 | H | TALK | How do you structure packages/modules in a large app? | By feature/layer hybrid, API/internal boundaries, avoid god modules. |
| ARC-027 | M | TALK | Dynamic feature modules. | On-demand delivery, navigation, dependency direction, testing complexity. |
| ARC-028 | H | DESIGN | How would you handle feature flags and remote config? | Defaults, caching, startup path, experiment assignment, offline/failure behavior. |
| ARC-029 | H | DESIGN | How would you handle auth token refresh? | Interceptor/authenticator, synchronized refresh, retry original request, logout on terminal failure. |
| ARC-030 | H | DESIGN | How do you represent errors across layers? | Network/domain/UI error mapping, retryable vs terminal, user messages vs logs. |
| ARC-031 | H | TALK | DTO vs domain model vs UI model. | API coupling, invariants, formatting, stability and testability. |
| ARC-032 | H | DESIGN | Add pagination to an existing feed. | Paging 3, key strategy, DB + RemoteMediator, loading states. |
| ARC-033 | M | TALK | Paging from network and database. | RemoteMediator, DB SSOT, invalidation, retry. |
| ARC-034 | M | TALK | How do you handle one-time UI events? | SharedFlow/Channel/Event wrapper tradeoffs, navigation/snackbar, process death semantics. |
| ARC-035 | H | TALK | SOLID principles in Android examples. | SRP ViewModel/repository split; OCP strategies; DIP via interfaces; ISP small contracts. |
| ARC-036 | M | TALK | Common design patterns used in Android. | Observer, Adapter, Factory, Builder, Strategy, Repository, Facade, DI. |
| ARC-037 | H | DESIGN | Design a screen that works on phone, tablet, and foldable. | Adaptive layout, window size classes, state preservation, navigation pattern. |
| ARC-038 | M | TALK | How do you decide between XML Views and Compose in a legacy app? | Migration path, interop, team familiarity, performance, testing, design system. |
| ARC-039 | H | TALK | What belongs in ViewModel and what should not? | UI state, UI events, orchestration; no View refs, no Context unless application-safe and injected. |
| ARC-040 | H | DEBUG | A ViewModel has too much code. How do you refactor? | Extract use cases, mappers, validators, repositories, pure functions. |
| ARC-041 | H | DESIGN | Implement search screen LLD. | Query state, debounce, cancellation, repository, recent searches, error/empty states. |
| ARC-042 | H | DESIGN | Implement checkout/payment flow LLD. | State machine, idempotency, retries, secure storage, navigation, analytics. |
| ARC-043 | M | DESIGN | Implement chat screen LLD. | Local DB, websocket/polling, sync, ordering, pending messages, paging. |
| ARC-044 | M | DESIGN | Implement map/location feature. | Permission, foreground/background location, battery, geofencing, privacy. |
| ARC-045 | M | TALK | How do you evaluate architecture tradeoffs in an interview? | State constraints, team size, release risk, future change, testability, complexity. |
| ARC-046 | L | TALK/DESIGN | How would you expose app capabilities safely to on-device agents or system integrations? | AppFunctions-style action surface, explicit schemas, permissions/privacy, validation, idempotency, audit logs, fallback UI. |

## Android Fundamentals and Components

| ID | Priority | Mode | Question / Drill | Strong answer should cover |
| --- | --- | --- | --- | --- |
| AND-001 | H | TALK | What are Android app components? | Activity, Service, BroadcastReceiver, ContentProvider; manifest and entry points. |
| AND-002 | H | TALK | Activity lifecycle. | create/start/resume/pause/stop/destroy, configuration changes, process death. |
| AND-003 | H | DEBUG | What happens on screen rotation? | Activity recreation, ViewModel retention, saved instance state, Compose rememberSaveable. |
| AND-004 | H | TALK | `onSaveInstanceState` vs ViewModel vs persistent storage. | Small UI state, screen state, durable data. |
| AND-005 | H | TALK | Fragment lifecycle vs view lifecycle. | Avoid binding leaks, collect with viewLifecycleOwner, view destroyed before fragment. |
| AND-006 | H | TALK | Activity vs Fragment. | Host/navigation/reuse, lifecycle, modern Compose alternatives. |
| AND-007 | M | TALK | Why Fragment should have default constructor. | System recreation, arguments Bundle. |
| AND-008 | M | TALK | Launch modes and task/back stack. | standard/singleTop/singleTask/singleInstance, intent handling. |
| AND-009 | H | TALK | What is Context? | Access resources/services; Activity vs Application context; leak risks. |
| AND-010 | H | DEBUG | How can Context cause memory leaks? | Static references to Activity/View, long-lived singletons, callback retention. |
| AND-011 | H | TALK | Service types and lifecycle. | Started, bound, foreground; main thread caveat; background restrictions. |
| AND-012 | H | TALK | Foreground service vs WorkManager. | User-visible immediate long work vs persistent deferrable/guaranteed work. |
| AND-013 | H | TALK | BroadcastReceiver and implicit broadcast restrictions. | Short work, goAsync, manifest vs dynamic, background limits. |
| AND-014 | M | TALK | ContentProvider use cases. | Cross-app data, system integration, initialization caveat. |
| AND-015 | M | TALK | Intents and intent filters. | Explicit/implicit, actions, categories, data, security/exported. |
| AND-016 | M | TALK | Deep links and app links. | Intent filters, verification, navigation, security. |
| AND-017 | M | TALK | Permissions and protection levels. | Normal/dangerous/signature, runtime permission, rationale, least privilege. |
| AND-018 | M | TALK | Scoped storage. | App-specific storage, MediaStore, SAF, privacy changes. |
| AND-019 | H | TALK | Main thread and Looper/Handler. | Message queue, UI thread, HandlerThread, modern coroutine alternatives. |
| AND-020 | H | DEBUG | What causes ANR? | Main thread blocked, input timeout, service/broadcast timeout, lock contention. |
| AND-021 | H | TALK | How do you prevent ANRs? | Move blocking work, avoid lock contention, optimize startup, trace/profile, strict mode. |
| AND-022 | H | TALK | What is process death and how do you survive it? | Persist data, SavedStateHandle, idempotent reload, avoid assuming singleton state. |
| AND-023 | M | TALK | Parcelable vs Serializable. | Android IPC performance, boilerplate/Kotlin parcelize, versioning. |
| AND-024 | M | TALK | Bundle limitations. | Binder transaction size, parcelable types, small transient state only. |
| AND-025 | M | TALK | AIDL and IPC. | Binder, bound service, interface, threading/security. |
| AND-026 | M | TALK | Multiple processes in Android. | Manifest process, separate memory, IPC, singleton duplication. |
| AND-027 | M | TALK | Zygote and app startup conceptually. | Forking preloaded runtime, startup path. |
| AND-028 | M | TALK | ART, DEX, JIT, AOT, baseline profiles. | Runtime, bytecode, compilation modes, startup performance. |
| AND-029 | M | TALK | Multidex. | Method count, DEX files, legacy concerns. |
| AND-030 | H | DEBUG | App crashes only after process recreation. Diagnose. | Missing saved state, dependency initialization, non-parcelable args, singleton assumptions. |
| AND-031 | H | DEBUG | List screen is slow to open. Diagnose. | Main-thread work, DB/network blocking, heavy layout, diffing, image loading, cold start. |
| AND-032 | M | TALK | App startup: cold, warm, hot. | Process creation vs activity recreation vs resume, measurement and optimization. |
| AND-033 | M | TALK | Notifications and channels. | Channel importance, runtime permission newer Android, pending intents. |
| AND-034 | M | TALK | Exact alarms vs WorkManager. | Timing guarantee, permission/restrictions, battery tradeoff. |
| AND-035 | M | TALK | FCM push notification flow. | Token, backend send, notification/data payload, foreground handling. |
| AND-036 | M | TALK | Dark mode implementation. | Resources/theme, Compose Material, configuration, force dark caveats. |
| AND-037 | L | TALK | NDK use cases. | Native libraries, performance-sensitive code, JNI complexity. |
| AND-038 | H | TALK | How do you handle configuration changes beyond rotation? | Locale, font scale, window size, night mode, keyboard, multi-window. |
| AND-039 | M | TALK | Accessibility fundamentals. | Content descriptions, touch targets, semantics, font scaling, TalkBack order. |
| AND-040 | H | DEBUG | User reports "state disappeared after coming back from background." | Process death, not saved, ViewModel cleared, non-durable cache, lifecycle reload. |

## UI, RecyclerView, and Jetpack Compose

| ID | Priority | Mode | Question / Drill | Strong answer should cover |
| --- | --- | --- | --- | --- |
| UI-001 | H | DESIGN | Implement a Netflix-style home page with vertical sections and horizontal carousels. | Nested RecyclerView or Compose LazyColumn/LazyRow, view types, data flow, recycling, prefetch, image loading. |
| UI-002 | H | CODE | Sketch RecyclerView Adapter with DiffUtil/ListAdapter. | Stable item identity, `areItemsTheSame`, `areContentsTheSame`, bind minimal data. |
| UI-003 | H | TALK | RecyclerView performance best practices. | Diffing, stable IDs, avoid work in bind, view recycling, image cancellation, pagination. |
| UI-004 | M | TALK | `View.GONE` vs `View.INVISIBLE`. | Layout pass participation vs occupying space. |
| UI-005 | M | TALK | View vs ViewGroup. | Drawing vs measuring/layout children. |
| UI-006 | M | CODE | Create a custom View. | constructors, onMeasure/onDraw, avoid allocations, invalidate/requestLayout. |
| UI-007 | H | TALK | Declarative vs imperative UI. | UI as function of state vs mutating views; recomposition/rendering. |
| UI-008 | H | TALK | What is a Composable function? | Emits UI description, may re-run, should be side-effect disciplined. |
| UI-009 | H | TALK | What is recomposition? | Re-execution after state changes; skip behavior; performance implications. |
| UI-010 | H | TALK | Compose state basics. | `remember`, `rememberSaveable`, `mutableStateOf`, observable immutable state. |
| UI-011 | H | TALK | `remember` vs `rememberSaveable`. | Recomposition retention vs configuration/process-saveable Bundle-backed state. |
| UI-012 | H | TALK | State hoisting. | Stateless reusable composables, value and event callbacks, UDF. |
| UI-013 | H | TALK | Stateful vs stateless composables. | Local convenience vs reusable/testable external state. |
| UI-014 | H | CODE | Build a search box composable with hoisted state. | `value`, `onValueChange`, preview/testability. |
| UI-015 | H | TALK | Side effects in Compose. | `LaunchedEffect`, `DisposableEffect`, `SideEffect`, `rememberCoroutineScope`, `produceState`. |
| UI-016 | H | TALK | `LaunchedEffect` vs `DisposableEffect`. | Coroutine tied to key vs setup/cleanup. |
| UI-017 | M | TALK | `rememberUpdatedState`. | Latest lambda/value in long-lived effect without restarting. |
| UI-018 | M | TALK | `derivedStateOf`. | Memoized derived state for frequently changing inputs; avoid overuse. |
| UI-019 | H | TALK | How do you collect Flow in Compose? | Lifecycle-aware collection, ViewModel state, stable UI state. |
| UI-020 | H | TALK | Compose stability and immutability. | Stable parameters, immutable models, avoid mutable lists, recomposition skipping. |
| UI-021 | H | DEBUG | Compose list recomposes too much. Diagnose. | Keys, stable data, item lambdas, derived state, avoid allocating in composition. |
| UI-022 | H | DEBUG | TextField does not update in Compose. Diagnose. | Controlled component; value must change via state. |
| UI-023 | M | TALK | Modifier order. | Order matters for layout, drawing, click handling. |
| UI-024 | M | TALK | CompositionLocal use cases and risks. | Theme/ambient dependencies; avoid hidden business dependencies. |
| UI-025 | M | TALK | Compose navigation basics. | NavHost, routes/types, saved state, deep links. |
| UI-026 | M | TALK | Compose and Views interop. | ComposeView, AndroidView, lifecycle/disposal, migration. |
| UI-027 | M | TALK | Compose custom layout. | MeasurePolicy, constraints, placeables. |
| UI-028 | M | TALK | Semantics in Compose. | Accessibility/testing metadata. |
| UI-029 | M | TALK | Gesture handling in Compose. | clickable, pointerInput, nested scroll. |
| UI-030 | M | TALK | Animation in Compose. | animate*AsState, transition, performance and interruption. |
| UI-031 | H | DEBUG | Images flicker in a scrolling list. | Request lifecycle, stable keys, placeholders, cache, binding old async result. |
| UI-032 | H | DEBUG | RecyclerView shows wrong item after scroll. | View recycling, async image cancellation, stale listeners/state. |
| UI-033 | H | DESIGN | Implement pagination UI states. | Initial load, append load, refresh, error, empty, retry. |
| UI-034 | M | TALK | ConstraintLayout vs nested layouts. | Flatten hierarchy, performance, readability. |
| UI-035 | M | TALK | Overdraw and layout performance. | Remove unnecessary backgrounds/layers, use profiler. |
| UI-036 | M | TALK | Responsive/adaptive UI. | Window size classes, navigation rail/bar/drawer, foldable posture. |
| UI-037 | H | TALK | Accessibility in complex lists. | Content descriptions, headings, collection info, focus order. |
| UI-038 | M | TALK | Handling orientation changes in Compose. | ViewModel, rememberSaveable, adaptive layouts. |
| UI-039 | M | TALK | Dialog vs DialogFragment vs Compose dialog. | Lifecycle, configuration, back handling. |
| UI-040 | H | CODE | Implement a simple sectioned list data model for UI. | Immutable section/item models, stable ids, mapping from domain. |

## Storage, Networking, Offline, and Sync

| ID | Priority | Mode | Question / Drill | Strong answer should cover |
| --- | --- | --- | --- | --- |
| DATA-001 | H | TALK | What storage options exist on Android? | Room/SQLite, DataStore, files, MediaStore, cache, encrypted storage. |
| DATA-002 | H | TALK | Room vs SQLite directly. | Compile-time query validation, DAO, entities, migrations, Flow integration. |
| DATA-003 | H | TALK | SharedPreferences vs DataStore. | Async, transactional, Flow, type-safety via Proto, migration. |
| DATA-004 | H | DESIGN | Offline-first architecture for feed. | DB SSOT, sync, conflict policy, stale indicators, WorkManager. |
| DATA-005 | H | DESIGN | Cache invalidation strategy. | TTL, ETag/version, manual refresh, size limits, stale-while-revalidate. |
| DATA-006 | H | CODE | Implement LRU cache with max item count. | O(1), access order, eviction, thread safety. |
| DATA-007 | H | TALK | Memory cache vs disk cache. | Speed, persistence, memory pressure, serialization, invalidation. |
| DATA-008 | H | TALK | Retrofit vs OkHttp. | Type-safe API layer vs HTTP client/interceptors/connection pooling. |
| DATA-009 | H | DESIGN | Network error handling strategy. | Timeouts, retry policy, backoff, idempotency, offline, user messaging. |
| DATA-010 | H | DESIGN | Data sync on unstable network. | Queue, constraints, retries, conflict resolution, observability. |
| DATA-011 | M | TALK | HTTP cache headers relevant to mobile. | Cache-Control, ETag, Last-Modified, stale data decisions. |
| DATA-012 | M | TALK | Long polling vs WebSocket vs SSE vs normal HTTP. | Directionality, latency, battery, reconnection, backend support. |
| DATA-013 | M | DESIGN | Chat message sync. | Local pending state, server ack, ordering, retries, pagination. |
| DATA-014 | M | DESIGN | Upload queue with progress. | WorkManager/foreground, progress Flow, cancellation, resume. |
| DATA-015 | M | TALK | How to encrypt local data. | Jetpack Security, Keystore, keys, threat model. |
| DATA-016 | M | TALK | API DTO versioning and backward compatibility. | Optional fields, mapping, feature flags, tolerant readers. |
| DATA-017 | H | DEBUG | Duplicate network calls happen on every rotation. | Cold flow, ViewModel scope, stateIn/shareIn, effect keys. |
| DATA-018 | H | DEBUG | App shows stale data forever. | Missing invalidation, no refresh trigger, TTL bug, DB not updated. |
| DATA-019 | M | DEBUG | Room migration crash. | Schema version, migration path, destructive migration risk, tests. |
| DATA-020 | M | TALK | JSON vs protobuf/flatbuffers tradeoffs. | Readability, schema, size, speed, compatibility. |
| DATA-021 | M | TALK | Pagination key strategies. | Page number, offset, cursor, item key, invalidation. |
| DATA-022 | M | TALK | How do you dedupe in-flight requests? | Request key map, shared Deferred/Flow, cancellation/ref counting. |
| DATA-023 | M | TALK | Repository conflict resolution between sources. | Local pending writes, server truth, merge policy, timestamps/version vectors if needed. |
| DATA-024 | M | TALK | Secure auth token storage. | Encrypted storage, memory exposure, refresh token policy, logout. |
| DATA-025 | M | DEBUG | Token refresh races. | Single-flight refresh, synchronized authenticator, replay requests. |

## Performance, Memory, Battery, Runtime, Build, and Security

| ID | Priority | Mode | Question / Drill | Strong answer should cover |
| --- | --- | --- | --- | --- |
| PERF-001 | H | TALK | What causes memory leaks in Android? | Long-lived refs to Activity/View/Context, callbacks, wrong DI scope, coroutines. |
| PERF-002 | H | DEBUG | How do you find memory leaks? | Memory Profiler, heap dumps, LeakCanary, lifecycle review. |
| PERF-003 | H | TALK | How do you avoid Fragment binding leaks? | Null binding in `onDestroyView`, use view lifecycle, avoid storing views in ViewModel. |
| PERF-004 | H | TALK | What is memory churn? | Frequent allocations, GC pressure, onDraw allocations, list binding allocations. |
| PERF-005 | H | DEBUG | App janks while scrolling. Diagnose. | Heavy bind, image decode, layout depth, diffing, main-thread work, Compose recomposition. |
| PERF-006 | H | DEBUG | App startup is slow. Diagnose. | Cold start tracing, app init, DI reflection, ContentProviders, lazy init, baseline profiles. |
| PERF-007 | M | TALK | Baseline profiles. | Precompile hot paths, startup/runtime performance, macrobenchmark generation. |
| PERF-008 | M | TALK | Macrobenchmark vs microbenchmark. | End-to-end UI/startup vs small code paths. |
| PERF-009 | H | TALK | How do you diagnose ANR? | ANR traces, main thread state, lock contention, broadcasts/services, Android vitals. |
| PERF-010 | H | TALK | Battery optimization principles. | Batch work, constraints, avoid wake locks, network efficiency, location throttling. |
| PERF-011 | M | TALK | Doze and App Standby. | Background restrictions and scheduling implications. |
| PERF-012 | M | TALK | Wake locks: when and how. | Rarely, acquire/release safely, prefer WorkManager/foreground service. |
| PERF-013 | M | TALK | Image memory management. | Downsampling, bitmap reuse/caching, lifecycle, hardware bitmaps caveats. |
| PERF-014 | M | TALK | R8, minification, shrinking, obfuscation. | Size/performance/security-by-obscurity caveat, keep rules. |
| PERF-015 | M | DEBUG | Release build crashes but debug works. | R8 keep rules, reflection/serialization, DI, resource shrinking. |
| PERF-016 | M | TALK | APK vs AAB. | Play delivery, split APKs, dynamic features, size. |
| PERF-017 | M | TALK | Annotation processing vs KSP. | Build performance, generated code, kapt cost. |
| PERF-018 | M | TALK | Gradle build performance basics. | Configuration cache, module boundaries, incremental builds, avoid unnecessary kapt. |
| PERF-019 | M | TALK | Android permission/security best practices. | Exported components, PendingIntent mutability, least privilege, input validation. |
| PERF-020 | M | TALK | Cleartext traffic. | Network security config, HTTPS, debugging exceptions. |
| PERF-021 | M | TALK | WebView security basics. | JS bridge risk, URL validation, mixed content, file access. |
| PERF-022 | H | DEBUG | Background task does not run reliably. | Background restrictions, constraints, WorkManager state, battery optimizations. |
| PERF-023 | H | DEBUG | Periodic sync drains battery. | Frequency, constraints, batching, delta sync, payload size. |
| PERF-024 | M | TALK | `ArrayMap` and `SparseArray` vs `HashMap`. | Android memory optimizations, primitive keys, size tradeoffs. |
| PERF-025 | M | TALK | Can you force garbage collection? | You can request, not guarantee; fix allocation/leak causes. |

## Testing, Debugging, Tooling, and Quality

| ID | Priority | Mode | Question / Drill | Strong answer should cover |
| --- | --- | --- | --- | --- |
| TEST-001 | H | TALK | Test pyramid for Android. | Unit, integration, UI, contract/snapshot where useful. |
| TEST-002 | H | CODE | Unit test a ViewModel loading flow. | Fake repo, test dispatcher, assert loading/success/error. |
| TEST-003 | H | TALK | How do you test coroutines? | `runTest`, injected dispatcher, virtual time, cancellation. |
| TEST-004 | H | TALK | How do you test Flow? | Collect emissions, Turbine/manual, finite windows, cancel collection. |
| TEST-005 | M | TALK | How do you test Room? | In-memory DB, DAO tests, migrations. |
| TEST-006 | M | TALK | How do you test WorkManager? | Test helpers, constraints, worker input/output, fake dependencies. |
| TEST-007 | M | TALK | Compose UI testing basics. | Semantics, test tags as last resort, assert state and interactions. |
| TEST-008 | M | TALK | Espresso vs Compose tests. | View hierarchy vs semantics tree. |
| TEST-009 | H | DEBUG | Production crash triage. | Reproduce, logs, stack trace, breadcrumbs, version/device, rollout, rollback. |
| TEST-010 | H | DEBUG | Debug a memory leak report. | Ownership graph, lifecycle, heap dump, fix scope/reference. |
| TEST-011 | H | DEBUG | Debug network flakiness. | Logs, retries, timeouts, connectivity, server errors, idempotency. |
| TEST-012 | M | TALK | StrictMode use cases. | Detect main-thread disk/network, leaked resources. |
| TEST-013 | M | TALK | Android Studio Profiler types. | CPU, memory, network/energy, system trace. |
| TEST-014 | M | TALK | Crashlytics/observability event design. | Breadcrumbs, non-fatal errors, privacy, sampling. |
| TEST-015 | H | TALK | What tests would you add for an image loader? | Cache hit/miss, dedupe, cancellation, failures, eviction, threading. |
| TEST-016 | H | TALK | What tests would you add for offline-first feed? | DB emissions, refresh, stale state, retry, conflict, migration. |
| TEST-017 | M | TALK | Mock vs fake. | Behavior verification vs realistic test double; prefer fakes for repositories. |
| TEST-018 | M | TALK | Dependency injection in tests. | Override bindings, test modules, constructor injection. |
| TEST-019 | M | TALK | Accessibility testing. | Semantics, labels, font scaling, contrast, TalkBack flows. |
| TEST-020 | M | TALK | Release readiness checks. | Crash-free, ANR, performance, migration, rollout, rollback, monitoring. |

## Mobile System Design and Machine Coding Prompts

For each prompt, practice for 45 minutes: 5 min clarify, 5 min approach, 5 min classes, 25 min Kotlin, 5 min hardening.

| ID | Priority | Mode | Prompt | Must cover |
| --- | --- | --- | --- | --- |
| MCD-001 | H | CODE/DESIGN | LRU memory cache with capacity and thread safety. | O(1), eviction, synchronization, tests. |
| MCD-002 | H | CODE/DESIGN | Image loading library for feed. | Cache hierarchy, request cancellation, dedupe, lifecycle, placeholders. |
| MCD-003 | H | CODE/DESIGN | Offline-first news/feed app. | DB SSOT, repository, refresh, pagination, errors. |
| MCD-004 | H | CODE/DESIGN | Netflix-style home screen with nested carousels. | Section model, RecyclerView/Compose, image loading, performance. |
| MCD-005 | H | CODE/DESIGN | Instant search with debounce and recent searches. | Flow, cancellation, cache, UI states. |
| MCD-006 | H | CODE/DESIGN | File downloader with pause/resume/progress. | WorkManager/foreground, persistence, retries. |
| MCD-007 | H | CODE/DESIGN | Upload queue with unreliable network. | Offline queue, backoff, idempotency, progress. |
| MCD-008 | M | CODE/DESIGN | Analytics SDK. | Event queue, batching, privacy, flush policy. |
| MCD-009 | M | CODE/DESIGN | Logging SDK. | Levels, sinks, rotation, redaction. |
| MCD-010 | H | CODE/DESIGN | Rate limiter for API calls. | Window/token bucket, concurrency, tests. |
| MCD-011 | H | CODE/DESIGN | Token refresh manager. | Single-flight refresh, retry original, logout state. |
| MCD-012 | M | CODE/DESIGN | In-app notification center. | Local cache, read state, pagination, sync. |
| MCD-013 | M | CODE/DESIGN | Chat screen. | Local-first messages, websocket, ordering, paging. |
| MCD-014 | M | CODE/DESIGN | Location sharing feature. | Permission, battery, foreground service, privacy. |
| MCD-015 | M | CODE/DESIGN | Feature flag client. | Defaults, cache, targeting, refresh, failure modes. |
| MCD-016 | M | CODE/DESIGN | A/B experiment assignment. | Stable bucketing, cache, analytics, privacy. |
| MCD-017 | H | CODE | View hierarchy traversal. | DFS/BFS over views/tree nodes, filters, complexity. |
| MCD-018 | H | CODE | Merge intervals in Kotlin. | Sort, merge invariant, O(n log n). |
| MCD-019 | H | CODE | Count subdomain visits. | String parsing, hash map aggregation. |
| MCD-020 | H | CODE | Generate permutations of a string. | Backtracking, duplicates, complexity. |
| MCD-021 | H | CODE/DESIGN | Design and code the core data structures for Snake game. | Deque for body, set for occupied cells, collision, growth, O(1) move. |
| MCD-022 | H | DESIGN | Design bidirectional sync between local SQLite and remote MySQL/server DB. | Local outbox, server version, idempotency, conflict policy, WorkManager, offline states. |
| MCD-023 | M | CODE | Remove unnecessary spaces from a string of words. | Tokenization or single-pass write, trimming, O(n), edge cases with leading/trailing spaces. |
| MCD-024 | M | CODE | Implement fast power `a^b`. | Exponentiation by squaring, negative exponent if needed, overflow discussion. |
| MCD-025 | M | CODE/DESIGN | Sort a very large array of `Person` objects by age. | Comparator/counting sort if bounded age, memory tradeoffs, stable sort if required. |
| MCD-026 | M | DESIGN | Split a search query across multiple machines. | Tokenization, sharding, fan-out/fan-in, ranking merge, latency, partial failure. |

## DSA Question Bank for Google-Style Rounds

This is not Android-specific, but public reports and the recruiter technical tips both indicate DSA remains important. Prioritize patterns over memorized solutions.

| ID | Priority | Pattern | Problems to practice in Kotlin | Strong answer should demonstrate |
| --- | --- | --- | --- | --- |
| DSA-001 | H | Arrays/hash map | Two Sum; Contains Duplicate; Valid Anagram; Group Anagrams; Top K Frequent Elements; Top K users by message volume. | Hash-map keys/counts, key design, heap/bucket option for top-k, one-pass tradeoffs, O(n) baseline. |
| DSA-002 | H | Arrays/prefix | Product of Array Except Self; Subarray Sum Equals K; Maximum Subarray. | Prefix products/sums or Kadane, zero/negative handling, invariant proof, O(n). |
| DSA-003 | H | Two pointers | Valid Palindrome; 3Sum; Container With Most Water; Trapping Rain Water. | Sorted/two-index invariant, duplicate skipping, pointer movement proof, O(n) or O(n^2). |
| DSA-004 | H | Sliding window | Longest Substring Without Repeating Characters; Longest Repeating Character Replacement; Minimum Window Substring. | Window invariant, frequency map/set, shrink condition, boundary cases, O(n). |
| DSA-005 | H | Binary search | Binary Search; Search in Rotated Sorted Array; Find Minimum in Rotated Sorted Array; Koko Eating Bananas. | Monotonic predicate or rotated invariant, overflow-safe mid, edge cases, O(log n). |
| DSA-006 | H | Intervals | Merge Intervals; Insert Interval; Non-overlapping Intervals; Meeting Rooms II; availability from people schedules. | Sort by start/end, merge or sweep invariant, overlap boundaries, O(n log n). |
| DSA-007 | H | Linked list | Reverse Linked List; Detect Cycle; Merge Two Lists; Remove Nth From End; Reorder List. | Pointer rewiring, sentinel nodes, cycle detection, null safety, O(n). |
| DSA-008 | H | Stack/queue | Valid Parentheses; Min Stack; Daily Temperatures; Evaluate RPN; Monotonic queue basics. | Stack/monotonic deque invariants, amortized operations, invalid input handling, O(n). |
| DSA-009 | H | Trees DFS/BFS | Max Depth; Invert Tree; Validate BST; Level Order; LCA; Diameter. | Recursive/iterative DFS/BFS, base cases, BST bounds, traversal order, O(n). |
| DSA-010 | H | Trees advanced | Construct Tree from Traversals; Serialize/Deserialize; Binary Tree Maximum Path Sum. | Tree construction indexes, serialization format, global state caveats, O(n). |
| DSA-011 | H | Graph traversal | Number of Islands; Clone Graph; Rotting Oranges; Pacific Atlantic Water Flow. | Grid/graph visited set, BFS/DFS queue or stack, bounds checks, O(V+E). |
| DSA-012 | H | Graph topology | Course Schedule; Alien Dictionary; topological sort patterns. | Indegree or DFS cycle detection, ordering validity, disconnected nodes, O(V+E). |
| DSA-013 | M | Shortest path | Dijkstra; BFS shortest path in unweighted grid; A* conceptually. | When BFS vs Dijkstra applies, priority queue, relaxation, path/state modeling. |
| DSA-014 | H | Heap/priority queue | Kth Largest; K Closest Points; Merge K Sorted Lists; Find Median from Data Stream. | Heap ordering, k-size heap vs full heap, streaming updates, comparator correctness. |
| DSA-015 | M | Trie | Implement Trie; Word Search II; Add and Search Word. | Trie node model, insert/search/prefix DFS, pruning, memory tradeoffs. |
| DSA-016 | M | Union find | Number of Connected Components; Graph Valid Tree; Accounts Merge. | Parent/rank compression, union semantics, component count, near O(alpha(n)). |
| DSA-017 | H | Backtracking | Permutations; Subsets; Combination Sum; Word Search. | Choice/undo recursion, duplicate handling, pruning, output-size complexity. |
| DSA-018 | H | Dynamic programming | Climbing Stairs; House Robber; Coin Change; Longest Increasing Subsequence; Word Break; Unique Paths. | State definition, transition, base cases, memo/tabulation choice, complexity. |
| DSA-019 | M | Greedy | Jump Game; Gas Station; Task Scheduler; Partition Labels. | Greedy choice proof, counterexample awareness, sorting/heap if needed, complexity. |
| DSA-020 | M | Design | LRU Cache; Time Based Key-Value Store; RandomizedSet; Hit Counter. | API contract, map plus linked/heap/time structure, invariants, tests. |
| DSA-021 | M | Matrix | Spiral Matrix; Set Matrix Zeroes; Rotate Image; Search 2D Matrix; smallest number in a matrix. | Index boundary management, in-place mutation rules, traversal invariants, O(mn). |
| DSA-022 | M | Bit manipulation | Single Number; Counting Bits; Reverse Bits; Missing Number. | XOR/bit masks/shifts, signed vs unsigned concerns, constant-space reasoning. |
| DSA-023 | M | Math/probability | Pow(x,n); Random pick with weight; combinatorics basics. | Fast exponentiation or prefix probabilities, overflow/precision, edge cases. |
| DSA-024 | H | Complexity | Explain Big-O, average/worst case, memory complexity, amortized time. | Time/space derivation, worst vs average case, amortized examples, tradeoffs. |
| DSA-025 | H | Implementation fluency | Implement HashMap basics; BFS/DFS from scratch; sorting comparator; priority queue usage in Kotlin. | Core Kotlin collections, comparator/heap syntax, BFS/DFS templates, tests. |

Kotlin DSA drills:

- Write BFS over a grid using `ArrayDeque<Pair<Int, Int>>`.
- Write DFS recursively and iteratively; know recursion depth risk.
- Use `PriorityQueue<T>(compareBy { ... })`.
- Sort with `sortedWith(compareBy<T> { ... }.thenBy { ... })`.
- Avoid accidentally using O(n) operations in tight loops, such as repeated `removeAt(0)` on `MutableList`.
- For interview code, prefer explicit loops when it improves clarity or avoids excess allocation.

## Googlyness and Leadership Question Bank

| ID | Priority | Question | Strong answer should show |
| --- | --- | --- | --- |
| GL-001 | H | Tell me about a time you led without authority. | Influence, alignment, outcome, humility. |
| GL-002 | H | Tell me about a technical disagreement. | Listening, evidence, tradeoff, respectful resolution. |
| GL-003 | H | Tell me about a time you made a mistake. | Ownership, mitigation, learning, prevention. |
| GL-004 | H | Tell me about ambiguous requirements. | Clarification, action, stakeholder alignment, iteration. |
| GL-005 | H | Tell me about receiving difficult feedback. | Humility, change, measurable improvement. |
| GL-006 | H | Tell me about mentoring someone. | Teaching, patience, impact on teammate/team. |
| GL-007 | H | Tell me about putting user needs ahead of technical convenience. | User impact, data/feedback, tradeoff. |
| GL-008 | H | Tell me about sacrificing short-term speed for long-term quality. | Strategic judgment, stakeholder buy-in, measurable result. |
| GL-009 | M | Tell me about handling conflict with PM/design/QA. | Inclusion, communication, shared goals. |
| GL-010 | M | Tell me about a production incident. | Calm triage, ownership, communication, prevention. |
| GL-011 | M | Tell me about pushing back on a bad idea. | Respect, evidence, alternatives. |
| GL-012 | M | Tell me about adapting after a major project pivot. | Ambiguity, resilience, planning. |
| GL-013 | M | Tell me about improving team process. | Bias for action, adoption, metrics. |
| GL-014 | M | Tell me about a project you are proud of. | Scope, technical depth, user/business impact. |
| GL-015 | M | Why Google, and why Android? | Mission, product impact, platform depth, growth. |

STAR answer checklist:

- Situation: 2-3 sentences of context.
- Task: your specific responsibility.
- Action: mostly "I", not "we"; include tradeoffs and communication.
- Result: quantified impact where possible.
- Reflection: what you learned or would improve.

## High-Yield Android Domain Mock Scripts

### Mock 1: Offline feed

Prompt: "Build a feed screen that shows cached posts immediately, refreshes from network, supports pull-to-refresh, and works offline."

Expected direction:

- Clarify pagination, freshness, failure UI, authentication, data size.
- Classes: `PostDto`, `PostEntity`, `Post`, `FeedUiState`, `FeedRepository`, `RemoteDataSource`, `PostDao`, `FeedViewModel`.
- DB is source of truth. UI collects DAO Flow through repository. Refresh writes DB. Network errors become UI effects/state without clearing cached content.
- Mention WorkManager for background sync, Room migrations, retry policy, and tests.

### Mock 2: Image loader

Prompt: "Design and implement a simple image loading library for a scrolling list."

Expected direction:

- API: `load(url, targetSize): Flow<ImageResult>` or suspend + callback.
- Memory cache, disk cache, network source.
- Deduplicate in-flight requests by key.
- Cancel request when ViewHolder is recycled or Composable leaves composition.
- Downsample before caching; avoid decoding full-size bitmap.
- Thread safety and memory pressure hooks.

### Mock 3: Search

Prompt: "Implement search with debounce, cancellation, empty state, recent searches, and retry."

Expected direction:

- `MutableStateFlow(query)`.
- `debounce`, `distinctUntilChanged`, `flatMapLatest`.
- Repository maps API/DB results into domain.
- Recent searches local store; cache results by query.
- Tests with virtual time.

### Mock 4: Nested carousel home

Prompt: "Implement a home page similar to Netflix with vertical rows and horizontal items."

Expected direction:

- Data model: `HomeSection(id, title, items)`.
- RecyclerView: outer `ListAdapter`, inner `ListAdapter`, shared view pool, image cancellation, stable IDs.
- Compose: `LazyColumn`, `items(key=...)`, nested `LazyRow`, stable immutable models.
- Pagination at section and item level if needed.
- Discuss jank prevention.

### Mock 5: Background upload

Prompt: "Users can upload files. Upload must continue when app is backgrounded, show progress, retry on network loss, and support cancel."

Expected direction:

- WorkManager or foreground service depending immediacy/user visibility.
- Persist job state.
- Progress observation via WorkInfo/DB.
- Constraints, retry/backoff, idempotent upload token.
- Notification for long-running foreground work.

## Coverage Audit

Covered strongly:

- Kotlin idioms, null safety, sealed state, collections, caches.
- Kotlin mastery answer key with detailed answer shapes and code examples for `KOT-001` through `KOT-040`.
- Coroutines, Flow, StateFlow, lifecycle-aware collection, structured concurrency.
- Modern Android architecture, repositories, data sources, SSOT, UDF, offline-first.
- Android components, lifecycle, process death, services, broadcasts, IPC basics.
- RecyclerView and Compose high-frequency UI topics.
- Performance, ANR, memory leaks, startup, battery, profiling, baseline profiles.
- Testing and debugging workflow.
- Android domain answer key covering coroutines, architecture, components, UI, storage/networking, performance, testing, and machine-coding patterns.
- Mobile LLD/machine coding prompt pool.
- DSA pattern list built from Blind 75, NeetCode-style categories, Striver categories, and Google prep guidance.
- Googlyness and leadership behavioral pool, with answer key coverage for `GL-001` through `GL-015`.
- DSA prep-sheet crosswalk maps `DSA-001` through `DSA-025` to Blind/Grind, NeetCode-style, Striver, GFG, recruiter, and Google Careers practice families.
- Structured CSV/JSON exports with one row per question/drill and source-tag family mapping.
- Public-experience appendix now includes reachable GFG evidence, public LeetCode/Reddit evidence, and limited visible Glassdoor prompt families.
- Android domain worked outline companion with 15 high-yield mock prompts and Kotlin skeletons.
- DSA Kotlin solution-outline companion covering the named Google/Blind75/NeetCode/Striver-style problems in the bank.
- Conference/blog trend appendix maps current droidcon, ProAndroidDev, and KotlinConf signals to the relevant question rows without treating them as exact interview prompts.
- Source evidence catalog, source traceability matrix, and `evidence_ids` export field now connect each CSV/JSON row to source families and public evidence.
- Android public-experience prompt audit separates exact/near-exact Android public prompt signals from broader topic-family support.
- DSA source precision audit separates exact visible prep-list support from category and dynamic-page support.
- Outcome School source crosswalk maps the Amit Shekhar repository sections to the bank row families they support.
- Row-level evidence precision audit ties together exact public prompt signals, official-doc anchors, conference/blog trend rows, and broader source-family support.
- Completion audit tracks objective-level evidence, validation status, and remaining blockers before the whole goal can be called complete.
- CSV/JSON study metadata now includes round type, study track, difficulty estimate, suggested practice minutes, and review cadence.
- Standalone pure-Kotlin practice snippets cover selected high-frequency coding drills without Android framework dependencies and compile/run successfully through the smoke-test `main` harness.

Needs future deepening before marking the overall goal complete:

- Add more Glassdoor-specific rows only if additional visible/source-approved pages can be retrieved.
- Continue replacing generated evidence-family IDs with hand-audited row-level citation IDs beyond the high-signal rows already covered by the row-level precision audit.
- Continue deepening droidcon/ProAndroidDev/KotlinConf evidence with article-body, talk transcript, or full session-level citations where pages expose stable content.
- Expand selected Android skeletons into fully compilable mini-project snippets where Android framework dependencies can be stubbed cleanly.
- Rerun the Kotlin snippet smoke harness after changing `kotlin_interview_snippets_early_2026.kt`.
