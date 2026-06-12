# Kotlin Mastery and Idiomatic Code Answer Key, Early 2026

Companion to `android_kotlin_interview_question_bank_early_2026.md`, section `KOT-001` to `KOT-040`.

Use this as a speaking and coding guide, not a script to memorize. In a Google-style Android domain interview, Kotlin mastery means you can make invalid states hard to represent, keep data transformations readable, explain tradeoffs, and write small pure Kotlin cores without IDE help.

## Source Anchors

- Kotlin null safety: https://kotlinlang.org/docs/null-safety.html
- Kotlin sealed classes: https://kotlinlang.org/docs/sealed-classes.html
- Kotlin scope functions: https://kotlinlang.org/docs/scope-functions.html
- Kotlin data classes: https://kotlinlang.org/docs/data-classes.html
- Kotlin object declarations: https://kotlinlang.org/docs/object-declarations.html
- Kotlin inline functions: https://kotlinlang.org/docs/inline-functions.html
- Kotlin generics: https://kotlinlang.org/docs/generics.html
- Kotlin equality: https://kotlinlang.org/docs/equality.html
- Kotlin extensions: https://kotlinlang.org/docs/extensions.html
- Kotlin collections: https://kotlinlang.org/docs/collections-overview.html
- Kotlin sequences: https://kotlinlang.org/docs/sequences.html
- Kotlin Java interop: https://kotlinlang.org/docs/java-to-kotlin-interop.html
- Kotlin properties and delegates: https://kotlinlang.org/docs/properties.html and https://kotlinlang.org/docs/delegated-properties.html
- Kotlin exceptions: https://kotlinlang.org/docs/exceptions.html
- Kotlin value classes: https://kotlinlang.org/docs/inline-classes.html
- Kotlin inheritance: https://kotlinlang.org/docs/inheritance.html
- Kotlin type aliases: https://kotlinlang.org/docs/type-aliases.html
- Kotlin shared mutable state and concurrency: https://kotlinlang.org/docs/shared-mutable-state-and-concurrency.html
- Kotlin type-safe builders: https://kotlinlang.org/docs/type-safe-builders.html
- Amit Shekhar / Outcome School Android interview repo: https://github.com/amitshekhariitbhu/android-interview-questions

## Interview Bar

A strong Kotlin answer usually has four parts:

1. State the simple language rule.
2. Explain the production consequence.
3. Write a small idiomatic example.
4. Name the edge case or tradeoff.

Red flags:

- Using `!!` casually.
- Making mutable lists part of public UI state.
- Overusing scope functions until code becomes a puzzle.
- Throwing exceptions for expected domain outcomes.
- Hiding dependencies inside extension functions or singletons.
- Knowing syntax but not cost, allocation, equality, or lifecycle implications.

## Day 1: Core Kotlin State, Nullability, and Value Semantics

### KOT-001: `val` vs `var`

Strong answer:

- `val` means the reference cannot be reassigned after initialization.
- `var` means the reference can be reassigned.
- `val` does not make the object deeply immutable. A `val items: MutableList<Item>` can still be mutated.
- Prefer immutable public state because it is easier to reason about, test, diff, and expose to UI.
- Local mutation is fine inside algorithms, builders, caches, and synchronized critical sections.

Good example:

```kotlin
data class CartState(
    val items: List<CartItem>,
    val totalCents: Int
)

fun addItem(state: CartState, item: CartItem): CartState {
    return state.copy(
        items = state.items + item,
        totalCents = state.totalCents + item.priceCents
    )
}
```

What to say under follow-up:

- In ViewModel state, expose `StateFlow<UiState>` and keep mutation private.
- In a hot path algorithm, a local `var left = 0` is clearer and cheaper than forcing a functional style.

### KOT-002: Model loading, success, empty, and error UI states

Strong answer:

- Use a sealed hierarchy so only valid states exist.
- Put data only in states that need it.
- Use `data object` for singleton states and `data class` for states carrying data.
- Render with an exhaustive `when`.

Code:

```kotlin
sealed interface ProfileUiState {
    data object Loading : ProfileUiState
    data object Empty : ProfileUiState
    data class Content(val profile: Profile) : ProfileUiState
    data class Error(val message: String, val retryable: Boolean) : ProfileUiState
}

fun titleFor(state: ProfileUiState): String {
    return when (state) {
        ProfileUiState.Loading -> "Loading"
        ProfileUiState.Empty -> "No profile"
        is ProfileUiState.Content -> state.profile.name
        is ProfileUiState.Error -> state.message
    }
}
```

Why it beats booleans:

- `isLoading`, `isError`, and `data != null` can create contradictory states.
- A sealed model makes invalid combinations unrepresentable.
- Tests become direct: one input state maps to one UI.

### KOT-003: Why sealed classes are useful

Strong answer:

- Sealed types define a closed set of subtypes known at compile time.
- They enable exhaustive `when` checks.
- They are excellent for UI state, domain results, navigation events, permissions, and parse outcomes.
- They communicate ownership: callers cannot invent random states outside the permitted hierarchy.

Production consequence:

- When a new state is added, the compiler points to renderers, reducers, and tests that must change.

Pitfall:

- Do not use sealed hierarchies for open plugin models or data that genuinely needs third-party extension.

### KOT-004: Generic `Result` or `Resource` wrapper

Strong answer:

- Use a result wrapper for expected outcomes, especially where failure is part of the domain.
- Do not throw for ordinary empty/error states like "not found", validation failure, or offline mode.
- Keep unexpected programmer errors as exceptions.

Code:

```kotlin
sealed interface DomainResult<out T> {
    data class Success<T>(val value: T) : DomainResult<T>
    data class Failure(val reason: DomainError) : DomainResult<Nothing>
}

sealed interface DomainError {
    data object NetworkUnavailable : DomainError
    data object NotFound : DomainError
    data class Validation(val field: String, val message: String) : DomainError
}

fun <T, R> DomainResult<T>.map(transform: (T) -> R): DomainResult<R> {
    return when (this) {
        is DomainResult.Success -> DomainResult.Success(transform(value))
        is DomainResult.Failure -> this
    }
}
```

Follow-up:

- Kotlin also has standard `Result`, but many Android apps use custom domain results because they need typed error reasons, retryability, or UI messaging.

### KOT-005: Nullable and non-nullable types

Strong answer:

- `String` cannot hold null. `String?` can.
- Safe calls `?.`, Elvis `?:`, smart casts, and early returns are preferred.
- Avoid pushing nullable DTO fields deep into the domain layer.
- Treat Java platform types as suspicious because Java may not express nullability precisely.

Good pattern:

```kotlin
fun displayName(first: String?, last: String?): String {
    val cleanFirst = first?.trim().orEmpty()
    val cleanLast = last?.trim().orEmpty()
    return listOf(cleanFirst, cleanLast)
        .filter { it.isNotBlank() }
        .joinToString(" ")
        .ifBlank { "Unknown" }
}
```

What not to do:

```kotlin
fun badName(first: String?, last: String?): String {
    return first!! + " " + last!!
}
```

### KOT-006: Convert nullable DTOs into non-null domain models

Strong answer:

- DTOs mirror the API and may be messy.
- Domain models should encode app invariants.
- Validate at the boundary.
- Return null, a sealed error, or throw depending on whether invalid data is expected and recoverable.

Code:

```kotlin
data class UserDto(
    val id: String?,
    val name: String?,
    val avatarUrl: String?
)

data class User(
    val id: String,
    val name: String,
    val avatarUrl: String?
)

fun UserDto.toDomainOrNull(): User? {
    val id = id?.trim()?.takeIf { it.isNotEmpty() } ?: return null
    val name = name?.trim()?.takeIf { it.isNotEmpty() } ?: return null

    return User(
        id = id,
        name = name,
        avatarUrl = avatarUrl?.trim()?.takeIf { it.isNotEmpty() }
    )
}
```

Testing:

- Missing ID is rejected.
- Blank name is rejected.
- Blank avatar becomes null, not an invalid user.

### KOT-007: When is `!!` acceptable?

Strong answer:

- Almost never in normal app flow.
- It can be acceptable when an invariant is externally guaranteed and a crash is the correct signal that code is broken.
- Prefer explicit checks with useful error messages.

Better:

```kotlin
fun requireUserId(arguments: Map<String, String>): String {
    return requireNotNull(arguments["user_id"]) {
        "user_id argument is required"
    }
}
```

Interview phrasing:

- "`!!` removes the compiler's help. I would rather make the invariant visible with `requireNotNull`, model the absence in the type, or return a domain error."

### KOT-008: Data class generated methods and caveats

Strong answer:

- Data classes generate `equals`, `hashCode`, `toString`, `copy`, and destructuring functions for primary-constructor properties.
- `copy` is shallow.
- Mutable properties inside a data class can break reasoning and equality.
- Properties in the class body are excluded from generated equality/copy behavior.

Example:

```kotlin
data class FeedItem(
    val id: String,
    val title: String,
    val tags: List<String>
)

fun markTitle(item: FeedItem): FeedItem {
    return item.copy(title = item.title.trim())
}
```

Warning:

- `data class User(val roles: MutableList<String>)` is risky because copies share the same mutable list reference.

### KOT-009: Update one item in an immutable list

Strong answer:

- Use `map` and `copy` for clarity.
- Preserve stable IDs.
- Complexity is O(n), which is usually fine for UI state but should be considered for very large lists.

Code:

```kotlin
data class TodoItem(
    val id: String,
    val title: String,
    val completed: Boolean
)

fun toggleTodo(items: List<TodoItem>, id: String): List<TodoItem> {
    return items.map { item ->
        if (item.id == id) item.copy(completed = !item.completed) else item
    }
}
```

Follow-up:

- For massive collections, use paging, indexed structures, a map by ID, or local DB updates rather than rebuilding everything in memory.

### KOT-010: Read-only collections vs mutable collections

Strong answer:

- `List<T>` is a read-only interface, not a guarantee of deep immutability.
- `MutableList<T>` exposes mutation.
- If you receive a mutable collection from outside, defensively copy before storing or exposing it.
- In concurrent code, mutating shared collections without synchronization is unsafe.

Code:

```kotlin
class SearchHistory(initial: List<String>) {
    private val values = initial.toMutableList()

    fun snapshot(): List<String> {
        return values.toList()
    }
}
```

What to say:

- Public APIs should usually expose `List<T>` and keep mutation private.

## Day 2: Objects, Scope, Extensions, Generics, and Interop

### KOT-011: `object`, `companion object`, and singleton caveats

Strong answer:

- `object` creates a singleton instance.
- `companion object` holds class-associated factories/constants and can implement interfaces.
- Object declarations are convenient, but global state hurts testability and can create hidden dependencies.

Example:

```kotlin
class UserId private constructor(val value: String) {
    companion object {
        fun parse(raw: String): UserId? {
            val clean = raw.trim()
            return clean.takeIf { it.isNotEmpty() }?.let(::UserId)
        }
    }
}
```

Tradeoff:

- Use objects for stateless utilities or type-safe sentinels.
- Prefer dependency injection for services with state, IO, clocks, or configuration.

### KOT-012: `const val` vs `val`

Strong answer:

- `const val` is a compile-time constant.
- It can be top-level or inside an object/companion object.
- It only works for primitives and `String`.
- Use it for annotation arguments, keys, and constants that must be inlined at compile time.

Code:

```kotlin
private const val EXTRA_USER_ID = "extra_user_id"

class RetryPolicy {
    val maxAttempts: Int = computeMaxAttempts()
}
```

Follow-up:

- A normal `val` can be initialized at runtime and can hold any type.

### KOT-013: `lateinit` vs `lazy`

Strong answer:

- `lateinit var` is for non-null mutable properties initialized later.
- `lazy` computes a read-only value on first access.
- On Android, `lateinit` is common in tests or framework-created classes, but constructor injection is better when possible.
- Accessing an uninitialized `lateinit` property crashes.

Code:

```kotlin
class AnalyticsHolder {
    lateinit var analytics: Analytics

    val sessionId: String by lazy {
        createSessionId()
    }
}
```

Pitfall:

- Do not use `lateinit` to dodge nullability in objects with complex lifecycle. Model the lifecycle explicitly or inject the dependency.

### KOT-014: Scope functions

Strong answer:

- `let`: argument is `it`, returns lambda result. Good for nullable transformations.
- `run`: receiver is `this`, returns lambda result. Good for computing from receiver.
- `with`: non-extension receiver, returns lambda result. Good when object is already available.
- `apply`: receiver is `this`, returns receiver. Good for configuration.
- `also`: argument is `it`, returns receiver. Good for side effects like logging.

Code:

```kotlin
val request = Request.Builder()
    .url(url)
    .apply {
        header("Accept", "application/json")
    }
    .build()

val userId = rawUserId
    ?.trim()
    ?.takeIf { it.isNotEmpty() }
```

Red flag:

- Nested scope functions with multiple `it` values. Clarity beats cleverness.

### KOT-015: Refactor nested null checks

Before:

```kotlin
fun cityName(user: UserDto?): String {
    if (user != null) {
        if (user.address != null) {
            if (user.address.city != null) {
                return user.address.city
            }
        }
    }
    return "Unknown"
}
```

After:

```kotlin
fun cityName(user: UserDto?): String {
    return user
        ?.address
        ?.city
        ?.trim()
        ?.takeIf { it.isNotEmpty() }
        ?: "Unknown"
}
```

What to say:

- Safe calls express the happy path.
- Elvis handles the fallback.
- If validation has multiple reasons, use explicit early returns or a sealed validation error instead.

### KOT-016: `==` vs `===`

Strong answer:

- `==` is structural equality and calls `equals`.
- `===` is referential equality and checks whether two references point to the same instance.
- Data classes and value classes provide structural equality by default.
- Arrays are a special case; use `contentEquals` for element equality.

Code:

```kotlin
data class Point(val x: Int, val y: Int)

val first = Point(1, 2)
val second = Point(1, 2)

check(first == second)
check(first !== second)
```

Android angle:

- RecyclerView/Compose diffing often depends on correct equality and stable IDs.

### KOT-017: `open`, `final`, `abstract`, and interface defaults

Strong answer:

- Kotlin classes and methods are final by default.
- `open` is an explicit extension point.
- `abstract` members must be implemented by subclasses.
- Interfaces can have default method bodies.

What to say:

- Final-by-default reduces accidental inheritance.
- Prefer composition unless subclassing is a deliberate API.

Example:

```kotlin
interface Logger {
    fun log(message: String)

    fun logError(message: String) {
        log("ERROR: $message")
    }
}
```

### KOT-018: Abstract class vs interface

Strong answer:

- Use an interface for a capability or contract.
- Use an abstract class when shared constructor state or protected implementation is genuinely needed.
- A class can implement multiple interfaces but inherit from only one class.

Example:

```kotlin
interface Clock {
    fun nowMillis(): Long
}

abstract class BaseRepository(
    protected val clock: Clock
)
```

Interview judgement:

- For Android app architecture, interfaces are often better repository/data-source boundaries. Abstract base classes can become inheritance-heavy quickly.

### KOT-019: Extension functions

Strong answer:

- Extension functions add callable syntax without modifying the original type.
- They are statically dispatched.
- They are good for pure transformations and adapters.
- Do not hide dependencies, IO, or business behavior behind surprising extensions.

Code:

```kotlin
fun String?.cleanOrNull(): String? {
    return this?.trim()?.takeIf { it.isNotEmpty() }
}

fun UserDto.toDomainOrNull(): User? {
    val id = id.cleanOrNull() ?: return null
    val name = name.cleanOrNull() ?: return null
    return User(id = id, name = name, avatarUrl = avatarUrl.cleanOrNull())
}
```

Pitfall:

- If an extension needs a repository or database, it is probably not the right shape.

### KOT-020: Inline functions

Strong answer:

- Higher-order functions can allocate function objects and capture closures.
- `inline` asks the compiler to copy the function body and lambda at call sites.
- It can reduce overhead and enables non-local returns and reified generics.
- It can increase bytecode size if abused.

Code:

```kotlin
inline fun <T> measureMillis(block: () -> T): Pair<T, Long> {
    val start = System.currentTimeMillis()
    val value = block()
    return value to (System.currentTimeMillis() - start)
}
```

Judgement:

- Do not inline every small function. Inline is most useful around higher-order APIs or reified type needs.

### KOT-021: Reified type parameters

Strong answer:

- Generic type information is normally erased at runtime on the JVM.
- `reified` keeps the type available inside an inline function.
- Useful for type checks, factories, and serializers.

Code:

```kotlin
inline fun <reified T> Any?.asOrNull(): T? {
    return this as? T
}
```

Follow-up:

- Reified only works on inline functions.
- It does not magically solve all nested generic type erasure cases.

### KOT-022: `noinline` and `crossinline`

Strong answer:

- In an inline function, lambdas are inlined by default.
- `noinline` keeps a lambda as a normal object so it can be stored or passed elsewhere.
- `crossinline` prevents non-local returns when a lambda will run in another execution context.

Example:

```kotlin
inline fun runWithLogging(
    name: String,
    crossinline block: () -> Unit
) {
    val runnable = Runnable {
        println("start $name")
        block()
        println("end $name")
    }
    runnable.run()
}
```

### KOT-023: Variance: `in`, `out`, and star projections

Strong answer:

- Use `out T` when a type only produces `T`.
- Use `in T` when a type only consumes `T`.
- Invariant types both consume and produce.
- Star projections are useful when you do not know the exact type but still want safe access.

Memory hook:

- Producer out, consumer in.

Code:

```kotlin
interface Source<out T> {
    fun read(): T
}

interface Sink<in T> {
    fun write(value: T)
}
```

Interview follow-up:

- `List<out T>` can safely produce values.
- `MutableList<T>` is invariant because it both reads and writes.

### KOT-024: Type aliases

Strong answer:

- A type alias gives another name to an existing type.
- It improves readability for complex function types.
- It does not create a new type or extra type safety.

Code:

```kotlin
typealias UserId = String
typealias ClickHandler<T> = (T) -> Unit
```

Warning:

- If mixing two strings would be a bug, use a value class instead of a type alias.

```kotlin
@JvmInline
value class StrongUserId(val value: String)
```

## Day 3: Collections, Validation, Interop, DSLs, and Shared State

### KOT-025: Group, sort, and transform idiomatically

Strong answer:

- Use collection operators when they make intent obvious.
- Know intermediate allocation costs.
- Use explicit loops in hot paths or when they are clearer.

Code:

```kotlin
data class Order(val userId: String, val totalCents: Int)

fun totalsByUser(orders: List<Order>): List<Pair<String, Int>> {
    return orders
        .groupBy { it.userId }
        .mapValues { (_, userOrders) -> userOrders.sumOf { it.totalCents } }
        .toList()
        .sortedByDescending { (_, total) -> total }
}
```

What to say:

- Complexity is roughly O(n + u log u), where `u` is number of users.
- `groupBy` allocates lists. For large data, consider `groupingBy`/fold or a manual map.

### KOT-026: `Sequence` vs collection operations

Strong answer:

- Collections execute each operation eagerly and create intermediate collections.
- Sequences are lazy and run the pipeline per element until a terminal operation.
- Sequences help for large chains, early termination, or expensive transformations.
- For small lists, sequence overhead may not be worth it.

Code:

```kotlin
fun firstLargeCleanName(names: List<String>): String? {
    return names
        .asSequence()
        .map { it.trim() }
        .filter { it.length > 10 }
        .firstOrNull()
}
```

### KOT-027: Implement `distinctBy` manually

Code:

```kotlin
fun <T, K> Iterable<T>.distinctByManual(selector: (T) -> K): List<T> {
    val seen = HashSet<K>()
    val result = ArrayList<T>()

    for (item in this) {
        if (seen.add(selector(item))) {
            result.add(item)
        }
    }

    return result
}
```

Strong answer:

- Stable order is preserved.
- Time O(n) average with hashing.
- Space O(k), where `k` is number of distinct keys.

### KOT-028: Implement `associateBy` manually

Code:

```kotlin
fun <T, K> Iterable<T>.associateByManual(keySelector: (T) -> K): Map<K, T> {
    val result = LinkedHashMap<K, T>()
    for (item in this) {
        result[keySelector(item)] = item
    }
    return result
}
```

Strong answer:

- Later duplicate keys overwrite earlier values.
- `LinkedHashMap` preserves insertion order of keys.
- Time O(n) average, space O(k).

### KOT-029: `require`, `check`, and `error`

Strong answer:

- `require` validates caller arguments and throws `IllegalArgumentException`.
- `check` validates object state and throws `IllegalStateException`.
- `error` indicates an impossible or unsupported state and throws `IllegalStateException`.

Code:

```kotlin
class PageLoader(private val pageSize: Int) {
    init {
        require(pageSize > 0) { "pageSize must be positive" }
    }

    private var started = false

    fun start() {
        check(!started) { "PageLoader already started" }
        started = true
    }
}
```

### KOT-030: Parse and validate API input into a sealed domain result

Code:

```kotlin
sealed interface ParseUserResult {
    data class Success(val user: User) : ParseUserResult
    data class Invalid(val reason: String) : ParseUserResult
}

fun parseUser(dto: UserDto): ParseUserResult {
    val id = dto.id?.trim()?.takeIf { it.isNotEmpty() }
        ?: return ParseUserResult.Invalid("missing id")

    val name = dto.name?.trim()?.takeIf { it.isNotEmpty() }
        ?: return ParseUserResult.Invalid("missing name")

    return ParseUserResult.Success(
        User(id = id, name = name, avatarUrl = dto.avatarUrl?.trim())
    )
}
```

Strong answer:

- Invalid remote data is an expected integration issue, so a typed result is cleaner than a surprise crash.
- Keep parse errors observable for logging and quality metrics.

### KOT-031: Exception handling philosophy

Strong answer:

- Expected domain outcomes should often be modeled as values.
- Unexpected programmer errors can be exceptions.
- Do not swallow `CancellationException` in coroutines.
- Catch at the boundary where you can add context or recover.

Code:

```kotlin
suspend fun loadUser(id: String): DomainResult<User> {
    return try {
        DomainResult.Success(api.fetchUser(id).toDomainOrNull() ?: return DomainResult.Failure(DomainError.NotFound))
    } catch (e: CancellationException) {
        throw e
    } catch (e: IOException) {
        DomainResult.Failure(DomainError.NetworkUnavailable)
    }
}
```

### KOT-032: Java interoperability pitfalls

Strong answer:

- Java nullability may appear as platform types.
- Kotlin default arguments are not automatically Java overloads.
- Kotlin has no checked exceptions.
- SAM conversion helps with Java functional interfaces.
- Generics and variance may create wildcard surprises.

What to say:

- For Java-facing APIs, be explicit with nullability annotations, `@JvmOverloads`, `@JvmStatic`, `@Throws`, and names.
- Avoid exposing overly Kotlin-specific APIs to Java callers unless the module is Kotlin-only.

### KOT-033: `@JvmStatic`, `@JvmField`, and `@JvmOverloads`

Strong answer:

- `@JvmStatic` generates static access for companion/object members.
- `@JvmField` exposes a field without getters/setters.
- `@JvmOverloads` generates Java overloads for default parameters.

Code:

```kotlin
class RetryConfig @JvmOverloads constructor(
    val maxAttempts: Int,
    val baseDelayMillis: Long = 500L
) {
    companion object {
        @JvmField
        val DEFAULT = RetryConfig(maxAttempts = 3)

        @JvmStatic
        fun defaultConfig(): RetryConfig = DEFAULT
    }
}
```

Judgement:

- Use these annotations only when Java callers need them.

### KOT-034: Small DSL or builder

Strong answer:

- DSLs use receiver lambdas to make configuration readable.
- Validate at build time.
- Avoid magic or hidden side effects.

Code:

```kotlin
class MenuBuilder {
    private val items = mutableListOf<String>()

    fun item(title: String) {
        require(title.isNotBlank()) { "title must not be blank" }
        items.add(title)
    }

    fun build(): List<String> = items.toList()
}

fun menu(block: MenuBuilder.() -> Unit): List<String> {
    return MenuBuilder().apply(block).build()
}

val mainMenu = menu {
    item("Home")
    item("Settings")
}
```

### KOT-035: LRU cache in Kotlin

Strong answer:

- Use `LinkedHashMap` with access order.
- Override eviction based on capacity.
- Operations are O(1) average.
- Add synchronization if shared across threads.

Minimal core:

```kotlin
class SimpleLruCache<K, V>(private val maxEntries: Int) {
    private val map = object : LinkedHashMap<K, V>(16, 0.75f, true) {
        override fun removeEldestEntry(eldest: MutableMap.MutableEntry<K, V>?): Boolean {
            return size > maxEntries
        }
    }

    fun get(key: K): V? = map[key]

    fun put(key: K, value: V) {
        if (maxEntries > 0) map[key] = value
    }
}
```

Follow-up:

- The standalone snippet file has the synchronized version.

### KOT-036: Make a cache thread-safe

Strong answer:

- Identify shared mutable state.
- Protect reads and writes with the same lock or use a concurrency primitive.
- Do not expose mutable internals.
- Keep critical sections small.

Code:

```kotlin
class SafeCounter {
    private val lock = Any()
    private var value = 0

    fun increment(): Int = synchronized(lock) {
        value += 1
        value
    }

    fun snapshot(): Int = synchronized(lock) {
        value
    }
}
```

Coroutine note:

- `Mutex` is appropriate for suspending code. `synchronized` is fine for short JVM critical sections that do not suspend.

### KOT-037: Rate limiter

Strong answer:

- Clarify limit scope: per user, endpoint, account, or process.
- Pick fixed window, sliding window, or token bucket.
- Use monotonic time in production.
- Consider cleanup for per-key limiters.

Sliding-window core:

```kotlin
class WindowLimiter(
    private val maxEvents: Int,
    private val windowMillis: Long,
    private val now: () -> Long
) {
    private val events = ArrayDeque<Long>()

    fun tryAcquire(): Boolean {
        val cutoff = now() - windowMillis
        while (events.isNotEmpty() && events.first() <= cutoff) {
            events.removeFirst()
        }
        if (events.size >= maxEvents) return false
        events.addLast(now())
        return true
    }
}
```

### KOT-038: Debounce without Android APIs

Strong answer:

- Debounce waits until input has been quiet for a duration.
- New input cancels the previous scheduled emission.
- In coroutine code, keep the `Job` and cancel it on each new value.
- Test with virtual time when possible.

Coroutine sketch:

```kotlin
class Debouncer<T>(
    private val scope: CoroutineScope,
    private val delayMillis: Long,
    private val onValue: (T) -> Unit
) {
    private var job: Job? = null

    fun submit(value: T) {
        job?.cancel()
        job = scope.launch {
            delay(delayMillis)
            onValue(value)
        }
    }

    fun cancel() {
        job?.cancel()
    }
}
```

Interview note:

- If Android/coroutines are not allowed, explain the same cancellation idea with a `Timer`, executor, or fake scheduler.

### KOT-039: Value classes

Strong answer:

- Value classes wrap a single value with a stronger domain type.
- They can reduce accidental mixing of IDs, tokens, or units.
- They may avoid allocation in some cases, but boxing still happens in generics, nullable cases, or interface use.
- Do not use them for validation alone unless construction is controlled.

Code:

```kotlin
@JvmInline
value class UserId(val value: String) {
    init {
        require(value.isNotBlank()) { "UserId must not be blank" }
    }
}

fun loadUser(id: UserId) {
    println(id.value)
}
```

### KOT-040: Kotlin memory model and shared mutable state

Strong answer:

- Kotlin syntax does not remove race conditions.
- Coroutines can still run concurrently on multiple threads.
- Shared mutable state needs confinement, immutability, synchronization, atomics, or a clear owner.
- `volatile` helps visibility, not compound atomicity.

Bad:

```kotlin
class BadCounter {
    var count = 0

    fun increment() {
        count++
    }
}
```

Better:

```kotlin
class LockedCounter {
    private val lock = Any()
    private var count = 0

    fun increment(): Int = synchronized(lock) {
        ++count
    }
}
```

Android framing:

- Prefer immutable UI state snapshots.
- Keep mutation inside ViewModel/repository boundaries.
- Use Room/transactions for persistent consistency.
- Use `Mutex`, `synchronized`, atomic classes, or actors only when the ownership model requires it.

## Practice Loop

For each KOT item:

1. Give a 60-second verbal answer.
2. Write the smallest code example from memory.
3. Add one edge case.
4. Explain when you would avoid the feature.
5. Tie it back to Android state, lifecycle, concurrency, testing, or maintainability.

Graduation standard:

- You can answer `KOT-001` to `KOT-040` without looking up syntax.
- You can write sealed UI states, nullable DTO mapping, immutable list updates, extension functions, collection transformations, manual `distinctBy`, manual `associateBy`, LRU cache, and a rate limiter in a plain text editor.
- You can explain why the code is idiomatic, not merely that it compiles.
