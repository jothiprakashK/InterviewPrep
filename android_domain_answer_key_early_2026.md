# Android Domain Answer Key, Early 2026

Companion to `android_kotlin_interview_question_bank_early_2026.md`.

Coverage: `COR-001` to `COR-045`, `ARC-001` to `ARC-046`, `AND-001` to `AND-040`, `UI-001` to `UI-040`, `DATA-001` to `DATA-025`, `PERF-001` to `PERF-025`, `TEST-001` to `TEST-020`, and `MCD-001` to `MCD-026`.

Use this as an interview answer key. The goal is not to recite paragraphs. The goal is to consistently answer with architecture, lifecycle, threading, failure modes, testing, and performance in view.

## Explicit Row Coverage Index

- COR: `COR-001`, `COR-002`, `COR-003`, `COR-004`, `COR-005`, `COR-006`, `COR-007`, `COR-008`, `COR-009`, `COR-010`; `COR-011`, `COR-012`, `COR-013`, `COR-014`, `COR-015`, `COR-016`, `COR-017`, `COR-018`, `COR-019`, `COR-020`; `COR-021`, `COR-022`, `COR-023`, `COR-024`, `COR-025`, `COR-026`, `COR-027`, `COR-028`, `COR-029`, `COR-030`; `COR-031`, `COR-032`, `COR-033`, `COR-034`, `COR-035`, `COR-036`, `COR-037`, `COR-038`, `COR-039`, `COR-040`; `COR-041`, `COR-042`, `COR-043`, `COR-044`, `COR-045`
- ARC: `ARC-001`, `ARC-002`, `ARC-003`, `ARC-004`, `ARC-005`, `ARC-006`, `ARC-007`, `ARC-008`, `ARC-009`, `ARC-010`; `ARC-011`, `ARC-012`, `ARC-013`, `ARC-014`, `ARC-015`, `ARC-016`, `ARC-017`, `ARC-018`, `ARC-019`, `ARC-020`; `ARC-021`, `ARC-022`, `ARC-023`, `ARC-024`, `ARC-025`, `ARC-026`, `ARC-027`, `ARC-028`, `ARC-029`, `ARC-030`; `ARC-031`, `ARC-032`, `ARC-033`, `ARC-034`, `ARC-035`, `ARC-036`, `ARC-037`, `ARC-038`, `ARC-039`, `ARC-040`; `ARC-041`, `ARC-042`, `ARC-043`, `ARC-044`, `ARC-045`, `ARC-046`
- AND: `AND-001`, `AND-002`, `AND-003`, `AND-004`, `AND-005`, `AND-006`, `AND-007`, `AND-008`, `AND-009`, `AND-010`; `AND-011`, `AND-012`, `AND-013`, `AND-014`, `AND-015`, `AND-016`, `AND-017`, `AND-018`, `AND-019`, `AND-020`; `AND-021`, `AND-022`, `AND-023`, `AND-024`, `AND-025`, `AND-026`, `AND-027`, `AND-028`, `AND-029`, `AND-030`; `AND-031`, `AND-032`, `AND-033`, `AND-034`, `AND-035`, `AND-036`, `AND-037`, `AND-038`, `AND-039`, `AND-040`
- UI: `UI-001`, `UI-002`, `UI-003`, `UI-004`, `UI-005`, `UI-006`, `UI-007`, `UI-008`, `UI-009`, `UI-010`; `UI-011`, `UI-012`, `UI-013`, `UI-014`, `UI-015`, `UI-016`, `UI-017`, `UI-018`, `UI-019`, `UI-020`; `UI-021`, `UI-022`, `UI-023`, `UI-024`, `UI-025`, `UI-026`, `UI-027`, `UI-028`, `UI-029`, `UI-030`; `UI-031`, `UI-032`, `UI-033`, `UI-034`, `UI-035`, `UI-036`, `UI-037`, `UI-038`, `UI-039`, `UI-040`
- DATA: `DATA-001`, `DATA-002`, `DATA-003`, `DATA-004`, `DATA-005`, `DATA-006`, `DATA-007`, `DATA-008`, `DATA-009`, `DATA-010`; `DATA-011`, `DATA-012`, `DATA-013`, `DATA-014`, `DATA-015`, `DATA-016`, `DATA-017`, `DATA-018`, `DATA-019`, `DATA-020`; `DATA-021`, `DATA-022`, `DATA-023`, `DATA-024`, `DATA-025`
- PERF: `PERF-001`, `PERF-002`, `PERF-003`, `PERF-004`, `PERF-005`, `PERF-006`, `PERF-007`, `PERF-008`, `PERF-009`, `PERF-010`; `PERF-011`, `PERF-012`, `PERF-013`, `PERF-014`, `PERF-015`, `PERF-016`, `PERF-017`, `PERF-018`, `PERF-019`, `PERF-020`; `PERF-021`, `PERF-022`, `PERF-023`, `PERF-024`, `PERF-025`
- TEST: `TEST-001`, `TEST-002`, `TEST-003`, `TEST-004`, `TEST-005`, `TEST-006`, `TEST-007`, `TEST-008`, `TEST-009`, `TEST-010`; `TEST-011`, `TEST-012`, `TEST-013`, `TEST-014`, `TEST-015`, `TEST-016`, `TEST-017`, `TEST-018`, `TEST-019`, `TEST-020`
- MCD: `MCD-001`, `MCD-002`, `MCD-003`, `MCD-004`, `MCD-005`, `MCD-006`, `MCD-007`, `MCD-008`, `MCD-009`, `MCD-010`; `MCD-011`, `MCD-012`, `MCD-013`, `MCD-014`, `MCD-015`, `MCD-016`, `MCD-017`, `MCD-018`, `MCD-019`, `MCD-020`; `MCD-021`, `MCD-022`, `MCD-023`, `MCD-024`, `MCD-025`, `MCD-026`

## Interview Bar

For Android domain interviews, a strong answer has this shape:

1. Clarify the user-visible behavior and constraints.
2. Name the state owner and data owner.
3. Define the data flow: UI event -> ViewModel/state holder -> repository/use case -> data source -> state update.
4. Call out lifecycle and process death.
5. Call out threading/main-safety and cancellation.
6. Call out failure states, retries, and observability.
7. Add tests that prove the dangerous paths.

Red flags:

- Activity or Fragment owns durable app data.
- Network or DB work can run on Main.
- UI state is split across contradictory booleans.
- Coroutine lifetime is not tied to a real owner.
- Process death is answered with "ViewModel handles it."
- Repository is a vague pass-through with no ownership.
- No answer for cancellation, retry, idempotency, or testing.

## Coroutines, Flow, and Concurrency

Rows: `COR-001` to `COR-045`

### Core Concurrency Model

Applies to: `COR-001` to `COR-018`, `COR-034` to `COR-036`, `COR-040`, `COR-045`

Strong answer:

- A coroutine is a structured unit of asynchronous work. Suspension does not block the underlying thread.
- Blocking occupies a thread; suspension lets the thread do other work.
- `launch` returns `Job` for fire-and-forget work; `async` returns `Deferred<T>` and must be awaited.
- `withContext` switches context for sequential work; `async` creates concurrent child work.
- Main is for UI, IO is for blocking IO, Default is for CPU-bound work, and Unconfined should rarely appear in app code.
- Main-safety means callers can invoke repository APIs from Main because blocking work is shifted internally.
- Cancellation is cooperative and should not be swallowed. Re-throw `CancellationException`.
- `GlobalScope` is usually wrong because it has no useful owner.

Good speaking pattern:

> I would put long-running work in a scope owned by the screen or application component, make repository functions main-safe, inject dispatchers for tests, and let cancellation propagate. If I catch exceptions, I keep `CancellationException` special and map expected failures into state.

Code sketch:

```kotlin
class ProfileViewModel(
    private val repository: ProfileRepository
) : ViewModel() {
    private val _state = MutableStateFlow<ProfileUiState>(ProfileUiState.Loading)
    val state: StateFlow<ProfileUiState> = _state

    fun load(id: String) {
        viewModelScope.launch {
            _state.value = ProfileUiState.Loading
            _state.value = try {
                ProfileUiState.Content(repository.loadProfile(id))
            } catch (e: CancellationException) {
                throw e
            } catch (e: IOException) {
                ProfileUiState.Error("Network error", retryable = true)
            }
        }
    }
}
```

Follow-up traps:

- `CoroutineExceptionHandler` is not a local try/catch replacement for `async`.
- `runBlocking` is acceptable in some tests and main functions, not Android UI code.
- `Mutex` is for suspending mutual exclusion; `synchronized` is fine for tiny JVM critical sections that never suspend.
- `volatile` visibility does not make compound operations atomic.

### Flow And UI State

Applies to: `COR-019` to `COR-033`, `COR-037` to `COR-044`

Strong answer:

- Cold Flow runs per collector. Hot streams share state or events.
- `StateFlow` represents current state and always has a value.
- `SharedFlow` broadcasts events/configurable replay.
- `Channel` is point-to-point and often too easy to misuse for UI events.
- Use private mutable/public immutable exposure.
- Use `stateIn` or `shareIn` when a cold source should be shared.
- Collect with lifecycle-aware APIs in UI.
- In Compose, collect into state and render from immutable UI state.

Instant search pattern:

```kotlin
val state: StateFlow<SearchUiState> = query
    .map { it.trim() }
    .debounce(300)
    .distinctUntilChanged()
    .flatMapLatest { clean ->
        if (clean.length < 2) {
            flowOf(SearchUiState.Idle)
        } else {
            repository.search(clean)
                .map<SearchResult, SearchUiState> { SearchUiState.Results(it.items) }
                .onStart { emit(SearchUiState.Loading) }
                .catch { emit(SearchUiState.Error(clean)) }
        }
    }
    .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), SearchUiState.Idle)
```

Debug answers:

- Flow fires on every rotation: the cold flow is recreated or recollected without caching. Move creation to ViewModel, use `stateIn`, and avoid starting refresh directly inside every collection.
- Screen leaks after navigation: check `GlobalScope`, wrong lifecycle owner, callback not unregistered in `callbackFlow`, view reference captured by long-lived coroutine.
- UI freezes despite coroutines: blocking code is running on Main, CPU work is on Main, or there is lock contention.
- Coroutine test hangs: uncompleted child job, infinite Flow not cancelled, real dispatcher used, or virtual time not advanced.

Testing:

- Inject dispatchers.
- Use `runTest`.
- Assert state sequences.
- Cancel long-lived collectors.
- Test cancellation and retries, not just success.

## Android Architecture, LLD, and App Design

Rows: `ARC-001` to `ARC-046`

### Modern Android Architecture

Applies to: `ARC-001` to `ARC-014`, `ARC-021`, `ARC-030`, `ARC-031`, `ARC-039`, `ARC-040`

Strong answer:

- UI layer renders state and sends events.
- ViewModel/state holder owns screen state and orchestration.
- Repository owns data operations and source coordination.
- Data sources each own one concrete source: API, DB, DataStore, files, platform service.
- Domain/use-case layer is optional and justified by shared or complex business logic.
- Use unidirectional data flow: state down, events up.
- Single source of truth means one owner mutates a piece of data.

Feature answer skeleton:

```text
UI: renders FeedUiState, sends Refresh/Retry/ItemClick events.
ViewModel: holds StateFlow, calls repository, maps domain state to UI.
Repository: exposes Flow<List<Post>>, refreshes network, writes DB.
LocalDataSource: Room DAO.
RemoteDataSource: Retrofit/OkHttp API.
Mapper: DTO -> Entity -> Domain -> UI.
Tests: mapper unit tests, repository fake data sources, ViewModel state tests, DAO migration tests.
```

When to add a use case:

- Multiple ViewModels need the same orchestration.
- Business rules are complex enough to test independently.
- It coordinates multiple repositories.
- It prevents ViewModel from becoming a transaction script.

When not to add it:

- It only calls one repository method with the same arguments.

### Mobile LLD Patterns

Applies to: `ARC-015` to `ARC-020`, `ARC-028`, `ARC-029`, `ARC-032`, `ARC-033`, `ARC-041` to `ARC-044`, `ARC-046`, `MCD-001` to `MCD-026`

Strong LLD answer:

- Start with requirements and scale.
- Define public API before implementation.
- Define data models and state machine.
- Make side effects cancellable and idempotent where possible.
- Persist work that must survive process death.
- Add tests around concurrency, failures, and lifecycle.

Reusable design moves:

- Cache: key, value, capacity, eviction, thread safety, invalidation.
- Image loader: memory cache, disk cache, in-flight dedupe, lifecycle cancellation, downsampling.
- Downloader/uploader: persistent job table, WorkManager/foreground work, progress, retry, resume, cancel.
- Networking library: request/response model, interceptors, auth, timeout, retry, serialization, cache.
- Analytics/logging: batching, offline queue, redaction, privacy, backpressure, flush policy.
- Feature flags: defaults, cached remote config, targeting, refresh, offline behavior.
- Auth refresh: single-flight refresh, retry original once, terminal logout path.
- App capability exposure: small schema, validation, user consent, idempotency, audit log, versioning, fallback UI.

What interviewers often test:

- Can you choose persistence when process death matters?
- Can you prevent duplicate requests?
- Can you avoid leaking UI references?
- Can you make retries safe?
- Can you give a simple core first, then harden?

### Modularity And Tradeoffs

Applies to: `ARC-022` to `ARC-027`, `ARC-034` to `ARC-038`, `ARC-045`

Strong answer:

- Dependency injection improves replaceability and testing; it is not a substitute for clean boundaries.
- Hilt/Dagger give compile-time graph and lifecycle scopes; manual DI can be simpler for small apps.
- Multi-module architecture helps ownership, boundaries, build times, and feature isolation, but adds dependency graph complexity.
- Dynamic features help delivery size/on-demand flows, but complicate navigation, testing, and dependencies.
- XML vs Compose should be decided by migration risk, design system state, team skill, testing, performance, and interop needs.

One-time event answer:

- Prefer state for anything that must survive recreation.
- Use event streams for ephemeral snackbar/navigation effects.
- Be explicit about process death semantics.

Tradeoff answer frame:

> I would choose the simplest architecture that preserves state ownership, testability, and lifecycle correctness. If constraints change, I would identify which boundary absorbs the change rather than adding layers preemptively.

## Android Fundamentals and Components

Rows: `AND-001` to `AND-040`

### Lifecycle, State, And Process Death

Applies to: `AND-001` to `AND-010`, `AND-022`, `AND-030`, `AND-038`, `AND-040`

Strong answer:

- Android components are system entry points: Activity, Service, BroadcastReceiver, ContentProvider.
- Activity lifecycle is not the same as process lifetime.
- Configuration change recreates Activity by default.
- ViewModel survives configuration change but not guaranteed process death.
- `onSaveInstanceState` is for small transient state.
- Durable data belongs in DB/DataStore/files/server.
- Fragment view lifecycle is shorter than Fragment lifecycle, so use `viewLifecycleOwner`.
- Context leaks happen when Activity/View context outlives its lifecycle.

Process death answer:

> I assume the process can be killed in the background. I persist durable data outside memory, keep navigation arguments small and parcelable, use SavedStateHandle or saved instance state for small restoration keys, and reload idempotently from repository/DB when recreated.

Debug checklist:

- Missing nav argument?
- Non-parcelable or oversized Bundle?
- Singleton assumed to still hold state?
- ViewModel expected to survive process death?
- Dependency initialized only in an Activity path?
- UI state not derived from durable source?

### Components, Background Work, IPC, And Platform APIs

Applies to: `AND-011` to `AND-021`, `AND-023` to `AND-037`, `AND-039`

Strong answer:

- Foreground service is for immediate user-visible long-running work.
- WorkManager is for persistent deferrable work with constraints and retry.
- BroadcastReceiver should do short work; use `goAsync` carefully and hand off long work.
- ContentProvider is for cross-app data or platform integration; do not hide heavy startup work there.
- Explicit intents are safer than implicit intents for internal navigation.
- Runtime permissions require least privilege, rationale when useful, and graceful denial.
- Scoped storage protects user files; use MediaStore/SAF/app-specific storage appropriately.
- Binder/Bundle have size limits; keep arguments small.
- AIDL/Binder IPC needs threading and permission checks.
- Multiple processes do not share singleton memory.
- Notifications require channels and correct PendingIntent mutability.

ANR answer:

- Inspect ANR trace and main-thread stack.
- Look for disk/network/DB work on Main.
- Look for lock contention.
- Check broadcasts/services/startup.
- Move blocking work behind main-safe repository or worker boundary.
- Add StrictMode, trace, or regression test.

## UI, RecyclerView, and Jetpack Compose

Rows: `UI-001` to `UI-040`

### RecyclerView And Classic Views

Applies to: `UI-001` to `UI-006`, `UI-031` to `UI-035`, `UI-040`

Strong answer:

- Use stable item identity and `DiffUtil`/`ListAdapter`.
- Keep bind light.
- Cancel old async work when view is recycled.
- Use shared recycled view pools for nested carousels when appropriate.
- Avoid layout nesting and overdraw.
- Custom View must implement measurement/drawing carefully and avoid allocations in `onDraw`.

Nested carousel answer:

- Model sections and items separately with stable IDs.
- Outer vertical list, inner horizontal list.
- Submit immutable lists.
- Image requests are keyed and cancelled on recycle.
- Consider prefetch and pagination by section.
- Test wrong-item-after-scroll and flicker cases.

### Compose State And Effects

Applies to: `UI-007` to `UI-030`, `UI-036` to `UI-039`

Strong answer:

- Compose is declarative: UI is a function of state.
- Composables can re-run; side effects must be controlled.
- Hoist state for reusable components.
- Use `remember` for recomposition memory and `rememberSaveable` for Bundle-saveable state.
- Use ViewModel/repository for durable state.
- Collect Flow with lifecycle-aware collection.
- Use stable immutable models and keys in lazy lists.
- `LaunchedEffect` starts a coroutine tied to keys; `DisposableEffect` adds cleanup.
- `rememberUpdatedState` keeps latest value in long-lived effects without restarting them.
- `derivedStateOf` is for expensive/frequently changing derived state; avoid casual overuse.

Compose debugging:

- TextField not updating: controlled value is not being updated.
- Excess recomposition: unstable models, missing keys, allocations in composition, expensive derived work.
- Stale callback in effect: use `rememberUpdatedState` or correct effect key.
- Lost state after background: distinguish `remember`, `rememberSaveable`, ViewModel, and durable storage.

Adaptive/accessibility answer:

- Use window size classes and adaptive navigation patterns.
- Support font scale, TalkBack order, touch targets, semantics, and content descriptions.
- Foldables/tablets are layout problems and state-preservation problems.

## Storage, Networking, Offline, and Sync

Rows: `DATA-001` to `DATA-025`

### Storage And Offline-First

Applies to: `DATA-001` to `DATA-007`, `DATA-010`, `DATA-017` to `DATA-019`, `DATA-021`, `DATA-023`

Strong answer:

- Room/SQLite for relational structured data.
- DataStore for small key-value or typed preferences.
- Files/MediaStore/SAF for file/media ownership.
- Encrypted storage when threat model requires it.
- Offline-first usually means DB is the single source of truth.
- UI observes DB; refresh writes DB; errors do not clear cached content.
- Sync needs queue/outbox, server version/cursor, idempotency, conflict policy, retry/backoff, and observability.

Sync answer:

```text
Local write transaction:
1. update local entity
2. append outbox mutation
3. UI marks pending

Worker:
1. upload pending mutations with idempotency key
2. apply server ack/version
3. pull remote deltas
4. resolve conflicts
5. expose sync status
```

Debug answers:

- Duplicate network calls on rotation: cold Flow collection or refresh side effect is tied to UI collection.
- Stale forever: no invalidation policy or refresh trigger.
- Room migration crash: missing migration path, schema version mismatch, untested migration.
- Token refresh races: use single-flight refresh and replay once.

### Networking, API Modeling, And Security

Applies to: `DATA-008`, `DATA-009`, `DATA-011` to `DATA-016`, `DATA-020`, `DATA-022`, `DATA-024`, `DATA-025`

Strong answer:

- Retrofit models typed API endpoints; OkHttp handles HTTP client concerns like interceptors, timeouts, cache, and connection pooling.
- Network error strategy should distinguish timeout, connectivity, server error, auth error, parsing error, and domain validation.
- Retry only idempotent or explicitly safe operations.
- HTTP cache uses headers like ETag, Last-Modified, Cache-Control, and app-level freshness policy.
- DTOs should be tolerant readers; domain models should encode app invariants.
- Secure tokens should avoid logs, use appropriate encrypted storage, and have a clear logout/rotation story.

In-flight dedupe:

- Key requests by normalized request parameters.
- Share a `Deferred`/Flow for identical requests.
- Remove entry on completion/failure.
- Define cancellation/ref counting semantics.

## Performance, Memory, Battery, Runtime, Build, and Security

Rows: `PERF-001` to `PERF-025`

### Memory, Jank, Startup, And ANR

Applies to: `PERF-001` to `PERF-009`, `PERF-013`, `PERF-024`, `PERF-025`

Strong answer:

- Leaks come from long-lived references to short-lived objects: Activity, Fragment view, Context, callbacks, observers, adapters, coroutines, DI scopes.
- Find leaks with heap dumps, Memory Profiler, LeakCanary, and lifecycle review.
- Memory churn is allocation pressure that triggers GC and jank.
- Jank during scroll often comes from heavy bind, image decode, nested layout, diffing, main-thread work, or Compose recomposition.
- Startup slowness needs tracing before guessing.
- Baseline profiles improve startup/runtime by precompiling hot paths.
- Macrobenchmark measures app/user flows; microbenchmark measures small code paths.

Startup checklist:

- ContentProvider initialization.
- DI graph creation.
- Synchronous DB/files/network.
- Reflection/serialization setup.
- Image/font/resource work.
- First screen overdraw/layout.
- Baseline profile coverage.

### Battery, Background, Build, And Security

Applies to: `PERF-010` to `PERF-023`

Strong answer:

- Battery: batch work, use constraints, avoid wake locks, reduce network frequency/payload, respect Doze/App Standby.
- Background work: choose WorkManager/foreground service/exact alarm based on guarantee and user visibility.
- Build: prefer KSP over kapt where supported, avoid unnecessary annotation processing, use configuration cache, modularize carefully.
- Security: least privilege, exported components reviewed, PendingIntent mutability, HTTPS/network security config, safe WebView settings, input validation.

Periodic sync drains battery:

- Reduce frequency.
- Add network/charging constraints if acceptable.
- Use delta sync and compression.
- Avoid waking for no-op work.
- Combine jobs.
- Add metrics for bytes, duration, and wakeups.

## Testing, Debugging, Tooling, and Quality

Rows: `TEST-001` to `TEST-020`

Strong answer:

- Test pyramid: many unit tests, fewer integration tests, targeted UI tests.
- Unit-test ViewModel state with fake repositories and test dispatchers.
- Test Flow by collecting finite emissions and cancelling long-lived streams.
- Test Room with in-memory DB and migration tests.
- Test WorkManager with test helpers, fake dependencies, and constraints.
- Compose tests should assert semantics and user-visible state.
- Production crash triage starts with stack trace, version/device, breadcrumbs, rollout, and reproduction path.
- Observability should avoid sensitive data and include enough context to debug.

What tests to add by feature:

- Image loader: cache hit/miss, dedupe, cancellation, decode failure, eviction, wrong-item-after-scroll.
- Offline feed: cached render, refresh success, refresh failure with cache preserved, empty/error states, migration.
- Search: debounce, cancellation, empty query, stale result suppression, retry.
- Token refresh: concurrent 401s, single refresh, replay once, invalid refresh logout.
- Background upload: retry, cancel, progress persistence, process recreation.

Debugging flow:

1. Reproduce or narrow the failure.
2. Identify owner: UI state, lifecycle, data, threading, platform, backend.
3. Inspect logs/traces/profilers.
4. Make one falsifiable hypothesis.
5. Add regression coverage after the fix.

## Machine Coding Sprint Rubric

Rows: `MCD-001` to `MCD-026`

Use this 45-minute structure:

| Minute | Action |
| ---: | --- |
| 0-5 | Clarify behavior, constraints, and edge cases. |
| 5-10 | Define API, data models, state, and invariants. |
| 10-30 | Code smallest correct core. |
| 30-38 | Add hardening: lifecycle, concurrency, errors, persistence. |
| 38-43 | Walk through tests and complexity. |
| 43-45 | Summarize tradeoffs and what you would improve with more time. |

For pure coding prompts:

- State invariant before coding.
- Use explicit names.
- Prefer simple loops if collection chaining obscures complexity.
- Handle empty/null/duplicate/overflow cases when relevant.
- State time and space complexity.

For Android LLD prompts:

- Identify what must survive process death.
- Choose state owner and data owner.
- Make network/storage operations idempotent when retried.
- Include cancellation.
- Add observability.

## Final Android Domain Checklist

Before calling an answer complete, ask:

- What owns this state?
- What survives rotation?
- What survives process death?
- What runs on Main?
- What cancels stale work?
- What happens offline?
- What happens on retry?
- What prevents duplicate work?
- What is tested?
- What is the simplest version that is still correct?
