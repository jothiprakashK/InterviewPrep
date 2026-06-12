# Android Domain Worked Solution Outlines, Early 2026

Companion to `android_kotlin_interview_question_bank_early_2026.md`.

Purpose: convert the high-yield Android domain prompts into repeatable 45-minute practice runs. These are intentionally skeletons, not full app projects. In a Google-style shared-doc interview, the winning signal is usually: clarify fast, pick stable boundaries, code the core, and harden with lifecycle/concurrency/performance/testing notes.

## 45-Minute Sprint Template

Use this for every prompt:

1. Clarify, 5 min: required states, data size, offline behavior, failure behavior, threading, lifecycle, and constraints.
2. Approach, 5 min: state the architecture and main invariants.
3. Design, 5 min: list models, interfaces, and ownership boundaries.
4. Code, 25 min: implement the core logic first.
5. Refine, 5 min: edge cases, tests, complexity, performance, lifecycle, and production hardening.

Reusable interview sentence:

> I will keep UI state in the ViewModel, business/data coordination in the repository, and isolate each data source. The public state will be immutable, long work will be main-safe, and expected failures will be represented in typed UI state instead of being thrown into the UI.

## Solution 1: Thread-Safe LRU Memory Cache

Source question IDs: `KOT-035`, `KOT-036`, `MCD-001`, `DATA-006`

Clarify:

- Is capacity by item count or bytes?
- Should `get` update recency?
- Is this used from multiple threads/coroutines?
- What should happen when capacity is zero?

Design:

- `LinkedHashMap` with access order gives O(1) get/put/remove and maintains recency.
- Synchronize compound operations because map mutation plus eviction must be atomic.
- Return immutable snapshots where exposing collections.

Core Kotlin:

```kotlin
class LruCache<K, V>(
    private val maxEntries: Int
) {
    private val lock = Any()

    private val map = object : LinkedHashMap<K, V>(16, 0.75f, true) {
        override fun removeEldestEntry(eldest: MutableMap.MutableEntry<K, V>?): Boolean {
            return size > maxEntries
        }
    }

    init {
        require(maxEntries >= 0) { "maxEntries must be non-negative" }
    }

    fun get(key: K): V? = synchronized(lock) {
        map[key]
    }

    fun put(key: K, value: V) = synchronized(lock) {
        if (maxEntries == 0) return@synchronized
        map[key] = value
    }

    fun remove(key: K): V? = synchronized(lock) {
        map.remove(key)
    }

    fun snapshot(): Map<K, V> = synchronized(lock) {
        map.toMap()
    }
}
```

Hardening:

- For byte capacity, track `currentBytes` and repeatedly evict eldest.
- For coroutine-heavy code, a `Mutex` can avoid blocking a dispatcher thread, but keep the critical section small.
- For Android image cache, use a platform-aware memory cache and react to memory trim callbacks.

Tests:

- Evicts least recently used after `get`.
- Overwriting an existing key does not increase size.
- Capacity zero stores nothing.
- Concurrent put/get does not corrupt state.

## Solution 2: Image Loader for a Scrolling Feed

Source question IDs: `ARC-016`, `DATA-007`, `MCD-002`, `UI-031`, `UI-032`, `TEST-015`

Clarify:

- Input is URL only or also headers/auth?
- Required transformations: resize, crop, rounded corners?
- Cache by original URL or URL plus size/transformation?
- Needed APIs: callback, suspend function, or Flow?

Design:

- API layer: `ImageLoader.load(request)`.
- Memory cache: fast path.
- Disk cache: persistent path.
- Network fetcher: slow path.
- In-flight map: dedupe concurrent requests for same key.
- Cancellation: caller owns scope; ViewHolder cancels on recycle; Compose uses `LaunchedEffect`.

Core Kotlin:

```kotlin
data class ImageRequest(
    val url: String,
    val width: Int,
    val height: Int
) {
    val key: String = "$url#$width:$height"
}

sealed interface ImageResult {
    data object Loading : ImageResult
    data class Success(val bytes: ByteArray) : ImageResult
    data class Error(val throwable: Throwable) : ImageResult
}

interface MemoryCache {
    fun get(key: String): ByteArray?
    fun put(key: String, bytes: ByteArray)
}

interface DiskCache {
    suspend fun get(key: String): ByteArray?
    suspend fun put(key: String, bytes: ByteArray)
}

interface ImageFetcher {
    suspend fun fetch(url: String): ByteArray
}

class ImageLoader(
    private val memoryCache: MemoryCache,
    private val diskCache: DiskCache,
    private val fetcher: ImageFetcher
) {
    private val inFlight = mutableMapOf<String, Deferred<ByteArray>>()
    private val lock = Mutex()

    fun load(request: ImageRequest): Flow<ImageResult> = flow {
        memoryCache.get(request.key)?.let {
            emit(ImageResult.Success(it))
            return@flow
        }

        emit(ImageResult.Loading)

        val bytes = coroutineScope {
            lock.withLock {
                inFlight[request.key] ?: async {
                    diskCache.get(request.key)?.also {
                        memoryCache.put(request.key, it)
                    } ?: fetcher.fetch(request.url).also {
                        diskCache.put(request.key, it)
                        memoryCache.put(request.key, it)
                    }
                }.also { inFlight[request.key] = it }
            }.await()
        }

        emit(ImageResult.Success(bytes))
    }.catch { error ->
        emit(ImageResult.Error(error))
    }.onCompletion {
        lock.withLock { inFlight.remove(request.key) }
    }
}
```

What to say if challenged:

- This skeleton treats image data as bytes. In production, decode/downsample off main thread before caching.
- The cache key must include size and transformations, or a small thumbnail can poison a large image request.
- UI integration must cancel stale requests when a recycled cell binds a different URL.

Tests:

- Memory hit avoids disk/network.
- Disk hit populates memory.
- Concurrent same-key loads call network once.
- Failed fetch emits `Error`.
- Cancellation removes in-flight entry.

## Solution 3: Offline-First Feed

Source question IDs: `ARC-014`, `DATA-004`, `MCD-003`, `TEST-016`

Clarify:

- Is cached content shown while refresh fails?
- Is pagination required?
- Are users allowed to create/update/delete items offline?
- What freshness indicator is required?

Design:

- Room database is the single source of truth.
- UI observes database as Flow.
- Repository triggers refresh and writes results into DB.
- Network errors should not clear cached data.

Core Kotlin:

```kotlin
data class Post(
    val id: String,
    val title: String,
    val body: String,
    val updatedAtMillis: Long
)

sealed interface FeedUiState {
    data object Loading : FeedUiState
    data class Content(
        val posts: List<Post>,
        val isRefreshing: Boolean,
        val message: String? = null
    ) : FeedUiState
    data class Error(val message: String) : FeedUiState
}

interface PostDao {
    fun observePosts(): Flow<List<Post>>
    suspend fun replaceAll(posts: List<Post>)
}

interface FeedApi {
    suspend fun fetchPosts(): List<Post>
}

class FeedRepository(
    private val dao: PostDao,
    private val api: FeedApi,
    private val ioDispatcher: CoroutineDispatcher
) {
    fun observePosts(): Flow<List<Post>> = dao.observePosts()

    suspend fun refresh(): Result<Unit> = withContext(ioDispatcher) {
        runCatching {
            val remotePosts = api.fetchPosts()
            dao.replaceAll(remotePosts)
        }
    }
}

class FeedViewModel(
    private val repository: FeedRepository
) : ViewModel() {
    private val isRefreshing = MutableStateFlow(false)
    private val message = MutableStateFlow<String?>(null)

    val uiState: StateFlow<FeedUiState> =
        combine(repository.observePosts(), isRefreshing, message) { posts, refreshing, msg ->
            if (posts.isEmpty() && refreshing) {
                FeedUiState.Loading
            } else if (posts.isEmpty() && msg != null) {
                FeedUiState.Error(msg)
            } else {
                FeedUiState.Content(posts, refreshing, msg)
            }
        }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), FeedUiState.Loading)

    fun refresh() {
        viewModelScope.launch {
            isRefreshing.value = true
            message.value = null
            repository.refresh()
                .onFailure { message.value = "Could not refresh. Showing cached data." }
            isRefreshing.value = false
        }
    }
}
```

Hardening:

- Use transaction for multi-table writes.
- Add `lastFetchedAt` and stale state.
- Use Paging 3 + RemoteMediator for large feeds.
- Add WorkManager for periodic background sync.

Tests:

- Cached posts render immediately.
- Refresh success updates DB and UI.
- Refresh failure preserves cached posts.
- Empty DB plus refresh failure shows error.

## Solution 4: Instant Search With Debounce and Cancellation

Source question IDs: `ARC-041`, `COR-023`, `MCD-005`, `DATA-017`

Clarify:

- Minimum query length?
- Should empty query show recent searches?
- Should results be cached?
- What retry/error UI is expected?

Design:

- `MutableStateFlow` holds query.
- `debounce` reduces calls.
- `flatMapLatest` cancels stale searches.
- Repository is main-safe.

Core Kotlin:

```kotlin
sealed interface SearchUiState {
    data object Idle : SearchUiState
    data object Loading : SearchUiState
    data class Results(val items: List<SearchItem>) : SearchUiState
    data class Empty(val query: String) : SearchUiState
    data class Error(val query: String, val message: String) : SearchUiState
}

data class SearchItem(val id: String, val title: String)

interface SearchRepository {
    fun search(query: String): Flow<List<SearchItem>>
}

class SearchViewModel(
    private val repository: SearchRepository
) : ViewModel() {
    private val query = MutableStateFlow("")

    val uiState: StateFlow<SearchUiState> = query
        .debounce(300)
        .map { it.trim() }
        .distinctUntilChanged()
        .flatMapLatest { value ->
            if (value.length < 2) {
                flowOf(SearchUiState.Idle)
            } else {
                repository.search(value)
                    .map { items: List<SearchItem> ->
                        if (items.isEmpty()) SearchUiState.Empty(value) else SearchUiState.Results(items)
                    }
                    .onStart { emit(SearchUiState.Loading) }
                    .catch { emit(SearchUiState.Error(value, "Search failed")) }
            }
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), SearchUiState.Idle)

    fun onQueryChanged(value: String) {
        query.value = value
    }
}
```

Interview correction note:

- If the typealias feels too cute in a shared doc, remove it and use explicit lambda parameter types. Clarity beats cleverness.

Hardening:

- Cache by normalized query.
- Track recent searches in DataStore/Room.
- Use `retryWhen` only for retryable failures.

Tests:

- Debounce delays network call.
- New query cancels old search.
- Empty result maps to empty state.
- Error maps to error state.

## Solution 5: Netflix-Style Home Page With Nested Carousels

Source question IDs: `UI-001`, `UI-003`, `MCD-004`

Clarify:

- Are sections fixed or paginated?
- Is each row independently paginated?
- Are there multiple card types?
- Is implementation expected in RecyclerView or Compose?

Design:

- Immutable section model with stable IDs.
- Outer vertical list; inner horizontal list.
- Images loaded asynchronously with cancellation.
- Keep binding light.

Core models:

```kotlin
data class HomeSection(
    val id: String,
    val title: String,
    val items: List<HomeItem>
)

data class HomeItem(
    val id: String,
    val title: String,
    val imageUrl: String
)
```

RecyclerView sketch:

```kotlin
class SectionAdapter(
    private val sharedPool: RecyclerView.RecycledViewPool
) : ListAdapter<HomeSection, SectionViewHolder>(SectionDiff) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SectionViewHolder {
        return SectionViewHolder.create(parent, sharedPool)
    }

    override fun onBindViewHolder(holder: SectionViewHolder, position: Int) {
        holder.bind(getItem(position))
    }
}

object SectionDiff : DiffUtil.ItemCallback<HomeSection>() {
    override fun areItemsTheSame(oldItem: HomeSection, newItem: HomeSection): Boolean {
        return oldItem.id == newItem.id
    }

    override fun areContentsTheSame(oldItem: HomeSection, newItem: HomeSection): Boolean {
        return oldItem == newItem
    }
}
```

Compose sketch:

```kotlin
@Composable
fun HomeScreen(
    sections: List<HomeSection>,
    onItemClick: (HomeItem) -> Unit
) {
    LazyColumn {
        items(sections, key = { it.id }) { section ->
            Text(text = section.title)
            LazyRow {
                items(section.items, key = { it.id }) { item ->
                    HomeCard(item = item, onClick = { onItemClick(item) })
                }
            }
        }
    }
}
```

Performance notes:

- Use stable keys/IDs.
- Avoid creating adapters repeatedly in bind.
- Cancel old image requests in recycled cells.
- Consider prefetch and shared recycled view pool.
- Avoid nested scrolling conflicts.

## Solution 6: Background File Upload With Progress

Source question IDs: `MCD-006`, `MCD-007`, `MCD-014`, `PERF-022`

Clarify:

- Must upload continue after app process death?
- Is upload user-initiated and visible?
- Are files large enough to require resumable chunks?
- What should cancel mean after partial upload?

Design:

- Persist upload records in DB.
- Use WorkManager for guaranteed persistent work.
- Use foreground progress for long-running user-visible uploads.
- Make server operation idempotent using upload ID.

Core model:

```kotlin
enum class UploadStatus {
    QUEUED, RUNNING, SUCCEEDED, FAILED, CANCELED
}

data class UploadRecord(
    val id: String,
    val filePath: String,
    val uploadedBytes: Long,
    val totalBytes: Long,
    val status: UploadStatus
)
```

Worker sketch:

```kotlin
class UploadWorker(
    appContext: Context,
    params: WorkerParameters,
    private val repository: UploadRepository
) : CoroutineWorker(appContext, params) {

    override suspend fun doWork(): Result {
        val uploadId = inputData.getString("upload_id") ?: return Result.failure()

        return try {
            setForeground(createForegroundInfo(uploadId, progress = 0))
            repository.upload(uploadId) { sent, total ->
                setProgress(workDataOf("sent" to sent, "total" to total))
            }
            Result.success()
        } catch (e: IOException) {
            Result.retry()
        } catch (e: CancellationException) {
            throw e
        } catch (e: Throwable) {
            Result.failure()
        }
    }

    private fun createForegroundInfo(uploadId: String, progress: Int): ForegroundInfo {
        TODO("Build notification for user-visible long-running upload")
    }
}
```

Hardening:

- Store URI permissions safely.
- Chunk upload for resume.
- Constrain to network type if needed.
- Use backoff criteria.
- Surface progress from WorkInfo or DB.

Tests:

- Retry on transient network failure.
- Failure on validation error.
- Progress updates are persisted/emitted.
- Cancel updates local status and stops work.

## Solution 7: Token Refresh Manager

Source question IDs: `ARC-029`, `DATA-024`, `DATA-025`, `MCD-011`

Clarify:

- Is refresh token available?
- Can multiple requests fail with 401 simultaneously?
- Should all requests wait for one refresh?
- When should user be logged out?

Design:

- Use single-flight refresh protected by `Mutex`.
- Re-check token after acquiring lock.
- Persist token securely.
- Retry original request once.

Core Kotlin:

```kotlin
data class AuthTokens(
    val accessToken: String,
    val refreshToken: String
)

interface TokenStore {
    suspend fun read(): AuthTokens?
    suspend fun write(tokens: AuthTokens)
    suspend fun clear()
}

interface AuthApi {
    suspend fun refresh(refreshToken: String): AuthTokens
}

class TokenRefresher(
    private val tokenStore: TokenStore,
    private val authApi: AuthApi
) {
    private val mutex = Mutex()

    suspend fun refreshIfNeeded(observedAccessToken: String): AuthTokens? {
        return mutex.withLock {
            val current = tokenStore.read() ?: return@withLock null
            if (current.accessToken != observedAccessToken) {
                return@withLock current
            }

            runCatching {
                authApi.refresh(current.refreshToken)
            }.onSuccess {
                tokenStore.write(it)
            }.onFailure {
                tokenStore.clear()
            }.getOrNull()
        }
    }
}
```

Hardening:

- Do not retry refresh recursively.
- Distinguish invalid refresh token from transient network failure.
- Avoid logging tokens.
- Use encrypted storage if threat model requires it.

## Solution 8: Rate Limiter

Source question IDs: `KOT-037`, `MCD-010`

Clarify:

- Limit per user, API key, endpoint, or whole app?
- Fixed window, sliding window, or token bucket?
- Should calls wait or fail fast?

Core Kotlin, sliding window:

```kotlin
class SlidingWindowRateLimiter(
    private val maxEvents: Int,
    private val windowMillis: Long,
    private val now: () -> Long = { System.currentTimeMillis() }
) {
    private val lock = Any()
    private val events = ArrayDeque<Long>()

    fun tryAcquire(): Boolean = synchronized(lock) {
        val cutoff = now() - windowMillis
        while (events.isNotEmpty() && events.first() <= cutoff) {
            events.removeFirst()
        }

        if (events.size >= maxEvents) {
            false
        } else {
            events.addLast(now())
            true
        }
    }
}
```

Hardening:

- Use monotonic time in production.
- Track per key with cleanup.
- For distributed rate limiting, local memory is insufficient.

Tests:

- Allows first `maxEvents`.
- Rejects next event in the same window.
- Allows again after time advances.

## Solution 9: View Hierarchy Traversal

Source question IDs: `MCD-017`

Clarify:

- Need DFS or BFS?
- Match by ID, type, text, or predicate?
- Return first match or all matches?

Core Kotlin:

```kotlin
fun View.findAll(predicate: (View) -> Boolean): List<View> {
    val result = mutableListOf<View>()
    val stack = ArrayDeque<View>()
    stack.add(this)

    while (stack.isNotEmpty()) {
        val current = stack.removeLast()
        if (predicate(current)) result.add(current)

        if (current is ViewGroup) {
            for (index in 0 until current.childCount) {
                stack.add(current.getChildAt(index))
            }
        }
    }

    return result
}
```

Complexity:

- Time O(n), where n is number of views.
- Space O(h) to O(n), depending tree shape and traversal container.

Hardening:

- Avoid running heavy traversal every frame.
- Prefer stable references/test tags/semantics when appropriate.

## Solution 10: Snake Game Data Structures

Source question IDs: `MCD-021` related public-experience signal from GFG, plus DSA design patterns.

Clarify:

- Board size?
- Walls?
- Food generation?
- Self-collision?
- Need rendering or just game engine?

Design:

- Deque stores snake body in order.
- Set stores occupied cells for O(1) collision.
- On each move, compute new head, remove tail unless eating, then check collision.

Core Kotlin:

```kotlin
data class Cell(val row: Int, val col: Int)

enum class Direction { UP, DOWN, LEFT, RIGHT }

class SnakeGame(
    private val rows: Int,
    private val cols: Int,
    initial: Cell
) {
    private val body = ArrayDeque<Cell>()
    private val occupied = mutableSetOf<Cell>()

    init {
        body.addFirst(initial)
        occupied.add(initial)
    }

    fun move(direction: Direction, food: Cell?): Boolean {
        val head = body.first()
        val next = when (direction) {
            Direction.UP -> Cell(head.row - 1, head.col)
            Direction.DOWN -> Cell(head.row + 1, head.col)
            Direction.LEFT -> Cell(head.row, head.col - 1)
            Direction.RIGHT -> Cell(head.row, head.col + 1)
        }

        if (next.row !in 0 until rows || next.col !in 0 until cols) return false

        val grows = next == food
        if (!grows) {
            val tail = body.removeLast()
            occupied.remove(tail)
        }

        if (next in occupied) return false

        body.addFirst(next)
        occupied.add(next)
        return true
    }
}
```

Tests:

- Moving into wall fails.
- Moving into self fails.
- Moving into previous tail is allowed if not growing.
- Eating food grows body.

## Solution 11: Bidirectional SQLite/MySQL Sync

Source question IDs: `DATA-010`, `ARC-014`, GFG Android Core Team experience signal.

Clarify:

- Is server authoritative?
- Can same entity be edited on both sides?
- Do records have version, timestamp, or operation log?
- What are conflict rules?

Design:

- Local DB keeps entity plus sync metadata.
- Offline writes append to an outbox table.
- Sync worker pushes pending mutations, pulls server changes, resolves conflicts.
- Use stable IDs and idempotent operations.

Core models:

```kotlin
enum class SyncState {
    SYNCED, PENDING_CREATE, PENDING_UPDATE, PENDING_DELETE, CONFLICT
}

data class SyncEntity(
    val id: String,
    val payload: String,
    val localVersion: Long,
    val serverVersion: Long?,
    val syncState: SyncState,
    val updatedAtMillis: Long
)

data class PendingMutation(
    val id: String,
    val entityId: String,
    val operation: SyncState,
    val createdAtMillis: Long
)
```

Sync algorithm:

1. Read pending mutations in order.
2. Push each mutation with idempotency key.
3. On success, mark local row synced with server version.
4. Pull remote changes since last sync token.
5. If remote conflicts with local pending edit, mark conflict or apply deterministic policy.
6. Persist new sync token transactionally.

Hardening:

- Last-write-wins is simple but can lose data.
- Version-based compare-and-swap is safer.
- Operation logs make deletes and conflict resolution clearer.
- WorkManager handles retries and network constraints.

## Solution 12: App Startup Slow Diagnosis

Source question IDs: `PERF-006`, `AND-032`, `TEST-013`

Clarify:

- Cold, warm, or hot startup?
- Which devices/API levels?
- Debug or release?
- Regression from which version?

Investigation flow:

1. Measure startup with Macrobenchmark or Android Studio startup profiling.
2. Inspect `Application.onCreate`, ContentProviders, DI graph creation, disk IO, network calls, and synchronous SDK initialization.
3. Move non-critical init lazy or background.
4. Use Baseline Profiles for hot startup paths.
5. Verify release-like build, not debug-only behavior.

Answer structure:

- "First I would measure, not guess."
- "Then I would separate mandatory first-frame work from deferrable work."
- "Finally I would add regression coverage with startup benchmarks."

Common fixes:

- Avoid disk/network on main.
- Defer analytics/ads/non-critical SDKs.
- Reduce reflection-heavy startup paths.
- Avoid eager database creation when not required.
- Remove accidental heavy work from ContentProvider initializers.

## Solution 13: Memory Leak Diagnosis

Source question IDs: `PERF-001`, `PERF-002`, `PERF-003`, `COR-033`

Clarify:

- Leak after rotation, back navigation, long session, or backgrounding?
- Is memory growing steadily or is there an OOM?
- Is it a Fragment view leak or Activity leak?

Investigation flow:

1. Reproduce the lifecycle path.
2. Capture heap dump or use LeakCanary.
3. Identify GC root retaining Activity/View.
4. Check static references, callbacks, observers, adapters, coroutines, DI scopes.
5. Fix owner lifetime mismatch.

Example fix for Fragment binding:

```kotlin
class FeedFragment : Fragment(R.layout.feed) {
    private var binding: FeedBinding? = null

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        binding = FeedBinding.bind(view)
    }

    override fun onDestroyView() {
        binding = null
        super.onDestroyView()
    }
}
```

Hardening:

- Collect Flows with `viewLifecycleOwner.repeatOnLifecycle`.
- Do not put View or Activity references in ViewModel.
- Scope DI bindings correctly.

## Solution 14: ANR Diagnosis

Source question IDs: `AND-020`, `AND-021`, `PERF-009`

Clarify:

- Is it input dispatch timeout, service timeout, or broadcast timeout?
- Which thread is blocked?
- Is it device/version specific?

Investigation flow:

1. Inspect ANR traces and main thread stack.
2. Look for disk/network/database work on main.
3. Look for lock contention where main waits for background thread.
4. Check broadcast receivers and services for long synchronous work.
5. Move blocking work to main-safe repositories/workers.

Example answer:

> If the main thread is blocked on a database query, I would move the query behind a suspend DAO/repository boundary, make the repository main-safe, expose loading state, and add StrictMode or regression tests so the issue does not return.

Hardening:

- Keep critical sections tiny.
- Avoid synchronous binder calls on main when possible.
- Use traces to validate the fix.

## Solution 15: Compose Recomposition Performance

Source question IDs: `UI-009`, `UI-020`, `UI-021`

Clarify:

- Is the issue jank, excessive recomposition counts, or stale UI?
- Which composables recompose?
- Are models stable/immutable?

Diagnosis:

- Check whether mutable lists or mutable data classes are used as state.
- Add stable keys to lazy lists.
- Move expensive calculations out of composition or wrap with `remember`.
- Use `derivedStateOf` for derived values from frequently changing state.
- Avoid passing newly allocated lambdas/objects unnecessarily when they cause unstable parameters.

Core Compose pattern:

```kotlin
@Composable
fun SearchResults(
    items: List<SearchItem>,
    onClick: (SearchItem) -> Unit
) {
    LazyColumn {
        items(items, key = { it.id }) { item ->
            SearchResultRow(
                item = item,
                onClick = { onClick(item) }
            )
        }
    }
}
```

What to say:

- Compose is declarative; state changes drive recomposition.
- Recomposition is normal. The bug is unnecessary expensive work or unstable state causing too much work.
- Prefer immutable state and stable item keys.

## Solution 16: GFG Android Core Shared-Doc Micro-Drills

Source question IDs: `MCD-022`, `MCD-023`, `MCD-024`, `MCD-025`, `MCD-026`, `DATA-010`

These are short public-experience style prompts. The interview skill is to write the small code cleanly, then immediately discuss edge cases, complexity, and production hardening.

### Drill A: Bidirectional SQLite to Server Sync

Clarify:

- Is local data editable while offline?
- Is server the final authority?
- Do records have stable IDs, updated timestamps, or versions?
- What should happen on conflicting edits?

Design:

- Local Room/SQLite is the source of truth for UI reads.
- Every local write happens in a transaction that also appends an outbox mutation.
- WorkManager drains the outbox when constraints allow.
- Each mutation has an idempotency key so retries are safe.
- Pull uses a cursor or server version to fetch remote deltas.
- Conflict resolution is domain-specific: last-write-wins, server-wins, merge fields, or user-visible conflict.

Core model:

```kotlin
enum class MutationType { UPSERT, DELETE }

data class PendingMutation(
    val id: String,
    val entityId: String,
    val type: MutationType,
    val payloadJson: String?,
    val baseServerVersion: Long?,
    val createdAtMillis: Long
)

data class SyncResult(
    val uploaded: Int,
    val downloaded: Int,
    val conflicts: Int
)
```

Answer shape:

1. UI observes local database only.
2. Local edits update DB plus outbox transactionally.
3. Sync worker uploads pending mutations with retry/backoff.
4. Server responses update local server version and remove acknowledged outbox rows.
5. Pull remote deltas after upload, then merge into DB.
6. Expose pending/error/conflict state in the UI.

Hardening:

- Use idempotent server APIs.
- Avoid timestamp-only conflict logic when clients can have clock skew.
- Do not block UI on sync.
- Add sync telemetry: queue depth, last successful sync, retry count.

### Drill B: Remove Unnecessary Spaces

Code:

```kotlin
fun normalizeSpaces(value: String): String {
    val result = StringBuilder()
    var pendingSpace = false

    for (char in value) {
        if (char.isWhitespace()) {
            if (result.isNotEmpty()) pendingSpace = true
        } else {
            if (pendingSpace) {
                result.append(' ')
                pendingSpace = false
            }
            result.append(char)
        }
    }

    return result.toString()
}
```

Complexity:

- Time O(n).
- Space O(n) for the output.

Edge cases:

- Empty string.
- Only spaces.
- Leading/trailing spaces.
- Tabs/newlines if the interviewer says "whitespace" rather than literal spaces.

### Drill C: Fast Power

Code:

```kotlin
fun fastPow(base: Double, exponent: Int): Double {
    var currentBase = base
    var power = exponent.toLong()

    if (power < 0) {
        currentBase = 1.0 / currentBase
        power = -power
    }

    var result = 1.0
    while (power > 0) {
        if ((power and 1L) == 1L) result *= currentBase
        currentBase *= currentBase
        power = power shr 1
    }
    return result
}
```

What to say:

- This is exponentiation by squaring.
- Time O(log n), space O(1).
- Convert exponent to `Long` before negating so `Int.MIN_VALUE` is safe.
- Ask whether integer overflow, modulo arithmetic, or floating-point precision matters.

### Drill D: Sort Many `Person` Objects By Age

Baseline code:

```kotlin
data class Person(val name: String, val age: Int)

fun sortPeopleByAge(people: List<Person>): List<Person> {
    return people.sortedWith(compareBy<Person> { it.age }.thenBy { it.name })
}
```

If age is bounded:

```kotlin
fun sortPeopleByAgeCounting(people: List<Person>, maxAge: Int = 130): List<Person> {
    require(maxAge >= 0) { "maxAge must be non-negative" }
    val buckets = Array(maxAge + 1) { mutableListOf<Person>() }

    for (person in people) {
        require(person.age in 0..maxAge) { "age out of range: ${person.age}" }
        buckets[person.age].add(person)
    }

    val result = ArrayList<Person>(people.size)
    for (bucket in buckets) result.addAll(bucket)
    return result
}
```

Tradeoff:

- Comparator sort is simple and O(n log n).
- Counting/bucket sort is O(n + k) when age range `k` is small and known.
- If the list is huge, discuss streaming, chunking, memory limits, external sort, and stable ordering.

### Drill E: Split A Search Query Across Machines

Clarify:

- Are machines partitioned by document ID, term, user, or geography?
- Is the query AND/OR, phrase search, fuzzy search, or ranked search?
- Is latency more important than completeness?

High-level design:

- Normalize and tokenize query.
- Route to shards using the same partitioning strategy used by the index.
- Fan out requests in parallel.
- Each shard returns top-k candidates with scores.
- Merge sorted results centrally and dedupe by document ID.
- Handle partial failures with degraded results or retry.

Small routing sketch:

```kotlin
data class ShardQuery(val shardId: Int, val tokens: List<String>)

fun planShardQueries(query: String, shardCount: Int): List<ShardQuery> {
    require(shardCount > 0) { "shardCount must be positive" }

    val tokens = normalizeSpaces(query)
        .lowercase()
        .split(" ")
        .filter { it.isNotBlank() }
        .distinct()

    val assignments = sortedMapOf<Int, MutableList<String>>()
    for (token in tokens) {
        val shardId = positiveModulo(token.hashCode(), shardCount)
        assignments.getOrPut(shardId) { mutableListOf() }.add(token)
    }

    return assignments.map { (shardId, shardTokens) ->
        ShardQuery(shardId, shardTokens.toList())
    }
}

fun positiveModulo(value: Int, divisor: Int): Int {
    val remainder = value % divisor
    return if (remainder < 0) remainder + divisor else remainder
}
```

What to say:

- Real search systems usually shard indexes, not just query tokens.
- Fan-out/fan-in needs timeout budgets and partial-failure policy.
- Ranking merge must use comparable scores across shards.
- Mobile angle: debounce, cancellation, pagination, cache, offline/empty states, and clear loading UI.
