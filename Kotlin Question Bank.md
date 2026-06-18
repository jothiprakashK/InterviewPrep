# 1 — Kotlin Question Bank

⭐ = very frequently asked · ➜ = follow-up chain · 💻 = expect to code it · (parentheses) = what they're fishing for

---

## 1. Basics & Type System

1. ⭐ `val` vs `var`. Is `val` immutable? (read-only _reference_, not immutable object; a `val` with a custom getter can return different values each call)
2. ⭐ `const val` vs `val` — where is `const` allowed, compile-time vs runtime constants, why `const` can't hold a computed value.
3. ⭐ `lateinit` vs `by lazy` ➜ restrictions of `lateinit` (only `var`, no primitives, no custom accessors) ➜ `::prop.isInitialized` ➜ which one for DI-injected fields and why.
4. `Unit` vs `Nothing` vs `Any` vs `Any?` ➜ where does `Nothing` show up in real code? (`TODO()`, `throw`, `emptyList(): List<Nothing>`)
5. ⭐ `==` vs `===` vs `equals()` ➜ what does `==` do for nullable operands?
6. ⭐ Smart casts — how they work and the 5+ situations where they _fail_ (mutable `var`, custom getter, `open` property, property from another module, mutation between check and use, delegated property).
7. `is`, `as`, `as?` — unsafe vs safe cast; what does `as?` return on failure.
8. `when` as expression vs statement ➜ exhaustive `when` over sealed/enum without `else` ⭐ (compiler enforcement, why that's a maintainability win) ➜ `when` without subject.
9. `if` as an expression — why Kotlin has no ternary operator.
10. String templates; cost of string concatenation in loops ➜ `buildString`/`StringBuilder`.
11. Ranges and progressions: `..`, `..<`/`until`, `downTo`, `step`; are ranges allocated in a `for` loop? (compiler optimizes common cases)
12. Type inference — where it's disallowed (public API return types in some styles, recursive functions).
13. `Int` vs `Int?` in memory (primitive vs boxed at JVM level) ⭐ interop angle.
14. Backing field — the `field` keyword; when does the compiler generate a backing field and when not?
15. ⭐ Backing property pattern: `private val _state` + `val state` (you will be asked why, in the context of StateFlow/LiveData exposure).
16. Why does Kotlin not have checked exceptions? ➜ consequences when calling Java APIs that throw.
17. Top-level functions and properties — how do they compile to JVM? (`FileNameKt` class) ➜ `@file:JvmName`.
18. `vararg` + spread operator `*` — can vararg be in the middle of the parameter list?
19. Type alias vs value class vs wrapper data class — when each.
20. Destructuring declarations — what makes a type destructurable (`componentN`), destructuring in lambdas and `for ((k, v) in map)`.
21. What is the type of `{ }`? Function types `() -> Unit`, `(Int) -> String`, function types with receiver `String.() -> Unit` ⭐ (gateway to DSL questions).
22. Expression-bodied functions vs block bodies — any semantic difference?
23. `lateinit var` vs nullable `var` — trade-offs in real code.
24. What is `dynamic` type? (Kotlin/JS only — nice trivia filter)

## 2. Null Safety

1. ⭐⭐ Explain Kotlin's null-safety toolkit end to end: `?.`, `!!`, `?:`, `as?`, `let`. Walk a snippet that combines them.
2. ⭐ Elvis with `return`/`throw` on the right-hand side — why this works (`Nothing`).
3. ⭐ `x?.let { }` vs `if (x != null)` — behavioral differences for a mutable `var` (smart cast fails; `let` captures a snapshot).
4. ⭐ Platform types (`String!`) — what they are, why they exist, the runtime risk, how to defend (treat as nullable, annotations).
5. When is `!!` acceptable? Give a defensible example (or argue never).
6. `lateinit` access before init — exact exception type vs NPE.
7. How do `@Nullable`/`@NonNull` (JSR-305, AndroidX annotations) change interop behavior?
8. `filterNotNull`, `mapNotNull`, `firstNotNullOfOrNull`, `listOfNotNull` — null-stripping idioms.
9. Generic nullability: `fun <T> f(x: T)` vs `<T : Any>` — what does `T` allow by default?
10. What is the supertype/subtype relationship between `String` and `String?` ➜ what is `Nothing?` (the type of `null`).
11. `requireNotNull` vs `checkNotNull` vs `!!` — exceptions thrown and intended semantics (argument vs state).
12. How would you design an API to avoid returning null? (sealed results, default values, exceptions — trade-offs)

## 3. Functions, Lambdas & Functional Kotlin

1. ⭐ What is a higher-order function? What's the runtime cost of passing lambdas ➜ leads into `inline`.
2. ⭐⭐ `inline` functions — what the compiler does, when to use (lambda params, reified), when _not_ to (large bodies, no lambdas), effect on bytecode size ➜ `noinline` ➜ `crossinline` (why non-local return must be forbidden when the lambda escapes to another execution context) ➜ non-local returns from inlined lambdas 💻 predict-the-output favorite.
3. ⭐ `reified` type parameters — why they require `inline`, real uses (`Gson.fromJson<T>()`, `startActivity<T>()`, `filterIsInstance<T>()`).
4. ⭐⭐ Extension functions — how they compile (static method with receiver as first arg) ➜ dispatch is **static**: what prints when an extension is defined on both a base and derived class and called via a base reference? 💻 classic ➜ member always wins over extension ➜ extensions on nullable receivers ➜ can you override an extension? ➜ extension properties: why no backing field.
5. `infix` functions — the three rules (member/extension, single param, no default/vararg).
6. Operator overloading — `invoke`, `get/set`, `plus`, `contains`, `compareTo` conventions ➜ where Android/Compose uses `invoke` (use-case classes: `operator fun invoke()`).
7. ⭐ Default + named arguments ➜ interop problem they create ➜ `@JvmOverloads` ➜ classic gotcha: overriding a function with default args — whose defaults apply? (the base declaration's) 💻.
8. Local functions and closures — what exactly is captured? Can a lambda mutate a captured `var` (yes — unlike Java; how is that implemented? Ref wrapper).
9. Function references: `::isOdd`, `String::length`, bound references `x::foo`, constructor references `::Person`.
10. Anonymous functions vs lambdas — `return` semantics and explicit return types.
11. SAM conversion — Kotlin→Java functional interfaces; `fun interface` in Kotlin ➜ why plain Kotlin interfaces with one method don't get SAM conversion without `fun`.
12. `tailrec` — what it does, what qualifies as a tail call, what happens if it isn't one.
13. Labels: `return@map`, `break@outer`, implicit label names.
14. ⭐⭐ Scope functions `let / run / with / apply / also` — build the 2×2 (context object as `it` vs `this`; returns lambda result vs receiver), give the idiomatic use of each, and answer "which would you use to configure an object and return it?" ➜ `takeIf` / `takeUnless` ➜ nesting scope functions: readability hazards (shadowed `it`).
15. How do lambdas compile on JVM? (`FunctionN` interfaces, anonymous classes, `invokedynamic` not used by Kotlin/JVM the way Java does) ➜ when does a lambda allocate vs get inlined ➜ does a non-capturing lambda allocate every call? (singleton instance)
16. Function composition — write `compose`/`andThen` 💻 (filter for functional fluency).
17. Currying / partial application — does Kotlin support it natively? Simulate it 💻.
18. Why are there 23 `Function` types (`Function0..Function22`)? What happens beyond 22 params (`FunctionN`)?
19. Write `myFilter` / `myMap` as extension + higher-order functions from scratch 💻 ⭐ common warm-up.
20. `kotlin.Result` & `runCatching` ⭐ — pitfalls: it catches **everything including `CancellationException`** (coroutine cancellation bug); restrictions on `Result` as return type historically; when to prefer a sealed class instead.

## 4. Classes, Objects & OOP

1. ⭐ Primary vs secondary constructors; `init` blocks ➜ exact execution order of property initializers + multiple `init` blocks + secondary constructor body 💻 predict-the-output favorite.
2. When is the `constructor` keyword mandatory? (annotations/visibility on primary ctor)
3. ⭐⭐ `data class` — everything generated (`equals/hashCode/toString/copy/componentN`); requirements (≥1 primary-ctor param, ctor params must be `val/var`); ➜ gotcha: a property declared in the **body** is excluded from equals/copy 💻 ➜ `copy()` is **shallow** — what breaks with a `MutableList` property 💻 ⭐ ➜ data class with an `Array` property: why `equals` "breaks" (reference compare → `contentEquals`) ⭐ ➜ why data classes can't be `open`/`abstract`/`inner`/`sealed`? (inheritance vs generated equals symmetry) ➜ `copy` vs builder pattern.
4. ⭐ `sealed class` vs `enum class` — state-with-data vs fixed constants; when each ➜ `sealed interface` (multiple inheritance of restrictions) ➜ where can subclasses live (same package + module since 1.5) ➜ how `when` exhaustiveness interacts ➜ model a network result `Loading/Success/Error` 💻 ⭐.
5. `enum class` — constructors, abstract methods per constant, `entries` vs `values()`, why `ordinal` in persistence is a landmine.
6. ⭐ `object` declaration — thread-safe singleton? how (JVM class-init guarantees), is it lazy? (initialized on first access) ➜ serialization caveat ➜ `data object` (1.9) — what it fixes.
7. ⭐ `companion object` — vs Java `static`; it's a real object: can implement interfaces, be passed around; `@JvmStatic`/`@JvmField`; naming; extensions on companion; one per class; initialization timing.
8. Object expressions (anonymous objects) — supertypes, when the type is usable outside the function (only private/local).
9. ⭐ Nested vs `inner` class — implicit outer reference, `this@Outer` ➜ Android relevance: why a non-static inner `Handler` in an Activity leaks 💻 spot-the-leak.
10. ⭐ Visibility modifiers — esp. `internal` (module = compilation unit, what that means in a multi-module Gradle app) ➜ how `internal` looks from Java (public + name mangling!) ➜ no package-private: how do you cope?
11. ⭐ Why are classes/methods `final` by default? (fragile base class; design-for-inheritance-or-prohibit-it) ➜ `open`, `override`, `final override` ➜ what does `all-open`/`kotlin-allopen` plugin exist for (Spring/Mockito-era).
12. Abstract class vs interface ⭐ — state, constructors, `val` with backing field vs interface property (accessor only, no state) ➜ diamond with two default implementations: `super<A>.foo()` 💻.
13. ⭐ Class delegation `by` — implement Decorator/forwarding without boilerplate 💻 (e.g., `class LoggingList<T>(private val inner: MutableList<T>) : MutableList<T> by inner`) ➜ override just one member.
14. ⭐⭐ Property delegates — `lazy` (the three thread-safety modes: SYNCHRONIZED / PUBLICATION / NONE — when each) ⭐, `Delegates.observable`, `vetoable`, `notNull`, map-backed properties, writing a custom `ReadWriteProperty` 💻 (classic: a SharedPreferences-backed property delegate) ➜ `provideDelegate` ➜ how delegation compiles (`prop$delegate` field).
15. ⭐ `value class` (`@JvmInline`) — what it is, when boxing happens anyway (nullable, generic position, used as supertype/interface), use cases (type-safe IDs, units), vs `typealias` (no type safety) and vs data class (allocation).
16. Initialization order across inheritance ⭐ — base-class `init` calling an `open` property overridden in the subclass → reads default/null 💻 famous predict-the-output ("leaking `this`").
17. `equals`/`hashCode` contract ⭐ — symmetric/transitive/consistent; what breaks in `HashSet` if you override only `equals` 💻.
18. Singleton implementations compared: `object` vs lazy holder vs double-checked locking vs enum — and which you'd actually use in Kotlin ⭐.
19. Private constructor + companion `invoke`/factory — when and why.
20. `inner` classes and generics; qualified `this` expressions.
21. `Pair`/`Triple` vs small data classes — readability argument.
22. Interfaces with default implementations — can they have `init`? state? (no) — how default methods land on the JVM (`DefaultImpls` vs Java default methods, `-Xjvm-default`/now default in 2.x — keep it light).
23. Can an interface property be overridden by a constructor parameter? 💻
24. What is the difference between composition and inheritance, and how does Kotlin's `by` change the cost-benefit? ⭐ design question.

## 5. Generics & Variance

1. ⭐⭐ Declaration-site variance: `out` (covariant, producer) and `in` (contravariant, consumer) — explain with `List<out T>` and `Comparator<in T>` ➜ why is `List<String>` assignable to `List<Any>` in Kotlin but `List<String>`→`List<Object>` is illegal in Java ➜ contrast with Java arrays being covariant (and the `ArrayStoreException` it causes).
2. Use-site variance (type projections) `f(list: List<out Number>)` — mapping to Java wildcards `? extends` / `? super` ⭐.
3. Star projection `<*>` — what you can/can't do with `List<*>`; vs `List<Any?>`.
4. ⭐ Why can't you check `x is List<String>`? Type erasure ➜ what survives erasure ➜ how `reified` + `inline` punches through 💻 write `inline fun <reified T> Gson.fromJson(json: String): T`.
5. Generic constraints: `<T : Comparable<T>>`, multiple bounds via `where`.
6. Why is `MutableList<T>` invariant? Construct the unsoundness if it weren't 💻.
7. Variance of function types — is `(Any) -> Int` a subtype of `(String) -> Number`? (params contravariant, return covariant) — senior filter.
8. Generic extension functions + reified inside them.
9. `@UnsafeVariance` — where the stdlib uses it (e.g., `contains`).
10. Raw types from Java interop — what Kotlin sees.

## 6. Collections & Sequences

1. ⭐⭐ `List` vs `MutableList` — read-only ≠ immutable ➜ a Java caller (or an upcast) can still mutate your "read-only" list — how do you actually defend (defensive `toList()`, `kotlinx.collections.immutable`) ➜ why this matters for Compose stability ⭐.
2. What do `listOf`, `mutableListOf`, `arrayListOf`, `emptyList`, `List(n) { }` actually return (concrete types, `EmptyList` singleton).
3. ⭐ `Array<Int>` vs `IntArray` vs `List<Int>` — boxing, memory, when arrays at all.
4. ⭐⭐ `Sequence` vs `Iterable/Collection` — lazy vs eager, vertical vs horizontal evaluation; when sequences win (long chains, large inputs, short-circuiting terminal like `first { }`); when they're slower (tiny lists, `sorted` forces materialization) ➜ what does each step allocate in the eager version ➜ `asSequence().map{...}.filter{...}.first()` — walk evaluation order 💻.
5. `map` vs `flatMap` vs `flatten` ⭐ with a nested-list example 💻.
6. ⭐ `fold` vs `reduce` — initial value, behavior on empty list (exception!), `runningFold`/`scan`.
7. ⭐ `groupBy` vs `associateBy` vs `associateWith` — value types (List vs last-wins) 💻 "group employees by dept".
8. `partition`, `chunked` vs `windowed`, `zip`/`unzip`, `zipWithNext` — give one real use each.
9. ⭐ `first` vs `firstOrNull` vs `single` vs `singleOrNull` — exact failure behavior.
10. `sortedBy` vs `sortBy`; multi-key sorting with `compareBy().thenByDescending()` 💻.
11. `distinct`/`distinctBy` — ordering guarantees and the backing structure.
12. ⭐ `HashMap` vs `LinkedHashMap` vs `TreeMap`/`sortedMapOf` — what does `mutableMapOf` give you and what's its iteration order? (LinkedHashMap — insertion order)
13. Set algebra: `union`, `intersect`, `subtract`; `+`/`-` on collections create **copies** ⭐ perf gotcha in loops.
14. `getOrElse`, `getOrPut`, `withDefault` on maps.
15. `ArrayDeque` ⭐ — your stack & queue for DSA rounds; why not `java.util.Stack`.
16. `buildList` / `buildMap` / `buildString` — what they buy you.
17. `forEachIndexed`, `withIndex`, `indices`.
18. Removing while iterating → `ConcurrentModificationException` ➜ fixes (`iterator.remove`, `removeAll`, `filterTo`).
19. `eachCount` via `groupingBy` 💻 word-frequency one-liner ⭐ common screening question.
20. `binarySearch` on a sorted list — return-value convention for misses (inverted insertion point).
21. Structural equality of lists/maps — how `==` works on collections.
22. `minByOrNull` / `maxByOrNull` / `sumOf` / `average`.
23. `retainAll` vs `removeAll`; `in` operator → `contains`.
24. Implement an LRU cache using `LinkedHashMap(accessOrder = true)` 💻 ⭐ (also a DSA classic — see CS file).
25. Why does `val list = listOf(1,2,3); list += 4` compile when `list` is `var` but not `val`? (plusAssign vs reassignment resolution)
26. `Comparable` vs `Comparator` in Kotlin idioms.

## 7. Coroutines ⭐⭐⭐ (the single most-probed Kotlin topic in Android loops)

1. ⭐⭐ What is a coroutine? Contrast with threads: cost, scheduling (M:N over thread pools), suspension vs blocking ➜ "can 100k coroutines run on one thread?" — explain why.
2. ⭐⭐ What does `suspend` actually do? ➜ how suspend functions compile: Continuation-Passing Style, the extra `Continuation` parameter, the state-machine with labels, `COROUTINE_SUSPENDED` ⭐ senior-level deep dive — be able to sketch the transformed code.
3. Can you call a suspend function from normal code? Bridges: `runBlocking`, launching in a scope, `suspendCoroutine`-based APIs.
4. ⭐⭐ `launch` vs `async` — `Job` vs `Deferred`, fire-and-forget vs result ➜ exception behavior difference (launch: propagates immediately; async: surfaces at `await`... but still cancels the parent unless supervised — explain precisely) ⭐ this nuance separates candidates.
5. ⭐ `runBlocking` — legitimate uses (main(), tests) and why it's banned on the Android main thread.
6. ⭐⭐ `CoroutineScope` vs `CoroutineContext` — context elements (`Job`, `ContinuationInterceptor`/dispatcher, `CoroutineName`, `CoroutineExceptionHandler`), how contexts merge with `+`, what a child inherits vs gets fresh (new Job).
7. ⭐⭐ Structured concurrency — define it; parent-child rules (parent waits, cancel propagates down, failure propagates up) ➜ why `GlobalScope` breaks it ⭐ ➜ what `coroutineScope { }` gives you for parallel decomposition.
8. ⭐⭐ `Job` vs `SupervisorJob` — failure propagation difference ➜ `supervisorScope` vs `coroutineScope` ➜ where Android uses SupervisorJob (`viewModelScope`) and why.
9. ⭐⭐ Dispatchers: `Main` vs `Main.immediate` (skip the post when already on main) vs `IO` vs `Default` vs `Unconfined` — pool sizes, what belongs where ➜ IO and Default share the same scheduler (so `withContext(IO)` from Default may not switch threads) ➜ `limitedParallelism` ➜ what happens if you do blocking I/O on `Default`.
10. ⭐ `withContext` vs `launch` — sequential context switch vs new concurrent coroutine; `withContext(NonCancellable)` for must-finish cleanup.
11. ⭐⭐ Cancellation — it's cooperative: what makes code cancellable (suspension points, `isActive`, `ensureActive()`, `yield()`) 💻 fix a non-cancellable CPU loop ➜ `CancellationException` must be rethrown — show the buggy `try/catch(e: Exception)` that breaks cancellation ⭐⭐ ➜ cleanup in `finally`, `use { }`, `invokeOnCompletion` ➜ does `cancel()` stop a coroutine instantly?
12. ⭐⭐ Exception handling end-to-end: try/catch around suspend calls; `CoroutineExceptionHandler` (only effective on root coroutines / supervised children — why); exceptions in `launch` propagate to parent → classic gotcha: try/catch **around** `launch { throw }` catches nothing 💻; `coroutineScope` rethrows, `supervisorScope` isolates; `async` + `await` + supervisor combinations ➜ design a "one API call failing shouldn't kill the others" flow 💻.
13. ⭐ `viewModelScope` / `lifecycleScope` internals — SupervisorJob + Dispatchers.Main.immediate; when each is cancelled; `repeatOnLifecycle` relationship (full treatment in Android file).
14. ⭐ `delay` vs `Thread.sleep` — what each blocks.
15. `yield()` — both meanings (cancellation check + give up the thread).
16. ⭐ `async` lazy start (`start = CoroutineStart.LAZY`) — when it runs; other `CoroutineStart` modes (UNDISPATCHED — niche).
17. ⭐⭐ 💻 Parallel API calls: fetch user + posts concurrently, combine, fail-fast vs fail-soft variants (`coroutineScope` + two `async` + `awaitAll`; supervisor variant). This is _the_ most common live-coding coroutine task.
18. ⭐ Shared mutable state: `Mutex.withLock` vs `synchronized` (suspending vs blocking), `AtomicInteger`, thread confinement, `StateFlow.update {}` ➜ why `synchronized` around a suspend call is broken.
19. Channels — what they are; vs Flow; capacities (RENDEZVOUS, BUFFERED, CONFLATED, UNLIMITED); `produce`; closing; fan-in/fan-out 💻 producer-consumer with 1 producer / 3 consumers ➜ when you'd still pick a Channel in 2026 (one-shot UI events, pipelines).
20. `select` expression — race two deferreds (rare, senior trivia).
21. ⭐ `withTimeout` vs `withTimeoutOrNull` — what exception, why it's a `CancellationException` subtype and how that interacts with your catch blocks.
22. ⭐⭐ Wrap a callback API as a suspend function with `suspendCancellableCoroutine` 💻 — `resume`, `resumeWithException`, `invokeOnCancellation` (e.g., wrap LocationManager or an OkHttp `Call`). Asked constantly.
23. ⭐ Retry with exponential backoff + jitter as a reusable helper 💻.
24. ⭐ Testing coroutines: `runTest`, virtual time, `StandardTestDispatcher` vs `UnconfinedTestDispatcher`, `advanceUntilIdle`/`advanceTimeBy`, the Main-dispatcher rule, and _why you must inject dispatchers_ instead of hardcoding `Dispatchers.IO` ⭐ (testability) 💻 refactor a hardcoded-dispatcher class.
25. Debugging: coroutine names, `-Dkotlinx.coroutines.debug`, dumping coroutines.
26. Common production bugs round-up ⭐: work launched in `GlobalScope` outliving the screen; catching `CancellationException`; blocking main via `runBlocking`; doing disk I/O on Default; leaking a `Job` you never cancel; using `Dispatchers.Main` in a library without `immediate`.
27. How does the default dispatcher's scheduler work at a high level (work-stealing, CPU-bound sizing = cores)?
28. `runInterruptible` — making blocking Java I/O cancellable.
29. What does `joinAll`/`awaitAll` do differently from looped `join`/`await` w.r.t. failures?
30. Order-of-print questions 💻: `runBlocking { launch { print("A") }; print("B") }`; nested launch + `Unconfined`; `Main.immediate` vs `Main` ordering — practice 4–5 of these.
31. Coroutines vs RxJava ⭐ (still asked at Rx-legacy shops): error handling, backpressure, operator surface, structured concurrency, interop (`asFlow`, `rx*` builders); migration strategy.
32. Coroutines vs WorkManager vs Service — "which tool for which job" decision question (full version in Android file).

## 8. Flow ⭐⭐⭐

1. ⭐⭐ What is a `Flow`? Cold asynchronous stream; vs a suspend function (1 value vs N over time); vs a `List` (lazy emission).
2. ⭐⭐ Cold vs hot streams — definitions; which are hot (StateFlow, SharedFlow, Channels); what "cold" implies: every collector re-runs the producer 💻 demonstrate with a flow that prints on emit ⭐ gotcha question.
3. ⭐ `flow { }` builder rules — emissions must be from the same coroutine (context preservation; "Flow invariant is violated" error) ➜ why that rule exists ➜ `channelFlow` / `callbackFlow` as the escape hatch ⭐ 💻 wrap a listener-based API (location updates, Firebase) with `callbackFlow` + `awaitClose` — forgetting `awaitClose` is the planted bug.
4. ⭐ Operator tour with use-cases: `map`, `filter`, `transform`, `take`, `onStart`, `onEach`, `onCompletion`, `onEmpty`.
5. ⭐⭐ `flatMapLatest` vs `flatMapMerge` vs `flatMapConcat` — semantics + the canonical example for each (search-as-you-type → Latest) 💻.
6. ⭐ `combine` vs `zip` — emission timing, which re-emits on either source ➜ build "form valid = name + email flows" 💻.
7. ⭐⭐ The search-box pipeline 💻: `debounce(300) → filter(length>2) → distinctUntilChanged() → flatMapLatest { repo.search(it) }` — you should be able to write and justify every operator. Single most-asked Flow coding question.
8. ⭐⭐ Backpressure: `buffer()` vs `conflate()` vs `collectLatest { }` — given emitter every 100ms and collector taking 300ms, state exactly what each prints 💻.
9. ⭐⭐ `flowOn` — affects **upstream** only; layering multiple `flowOn`s; vs `withContext` (why `withContext` inside `flow{}` is illegal); does `collect` context come from `flowOn`? (no — collector's context).
10. ⭐ Error handling: `catch` sees only upstream exceptions ➜ exception transparency principle ➜ `retry` / `retryWhen` 💻 retry only on IOException with backoff ➜ where to catch collector-side errors.
11. Terminal operators: `collect`, `first`, `firstOrNull`, `single`, `toList`, `fold`, `launchIn` ➜ idiom `flow.onEach{}.launchIn(scope)` vs `scope.launch { flow.collect{} }`.
12. ⭐⭐ `StateFlow` — must have initial value; conflated; `distinctUntilChanged` built-in (equality-based — consequence for mutable objects ⭐ gotcha); `value` access; atomic `update {}` vs `value =` race 💻.
13. ⭐⭐ `SharedFlow` — `replay`, `extraBufferCapacity`, `onBufferOverflow` (SUSPEND/DROP_OLDEST/DROP_LATEST); `tryEmit` vs `emit` ➜ one-shot UI events: SharedFlow(replay=0) vs Channel(receiveAsFlow) vs the dead SingleLiveEvent — trade-offs (missed events while STOPPED) ⭐ very common design debate.
14. ⭐⭐ `stateIn` / `shareIn` — `SharingStarted.Eagerly` vs `Lazily` vs `WhileSubscribed(5000)` — and _why 5000ms_ (survive configuration change without restarting upstream; not tied to ANR) ⭐ asked verbatim.
15. ⭐⭐ `LiveData` vs `Flow` vs `StateFlow` vs `SharedFlow` — full comparison: lifecycle awareness, initial value, threading, transformations, testability, interop (`asLiveData`).
16. ⭐⭐ Safe collection in UI: `repeatOnLifecycle(STARTED)` / `flowWithLifecycle` — what was wrong with `launchWhenStarted` (suspends, doesn't cancel → upstream keeps running) ⭐ asked constantly since it's a real bug class.
17. `snapshotFlow` — bridging Compose state into flows.
18. `MutableStateFlow` vs `MutableLiveData` `postValue/setValue` — threading model differences.
19. 💻 Build: a countdown timer flow; a ticker emitting every second with pause/resume; a flow that polls an API every 30s while subscribed (`WhileSubscribed` synergy). Frequent machine-coding warmups.
20. `collect` vs `collectLatest` with a slow collector — exact difference 💻.
21. Multiple collectors: cold flow (re-executes), StateFlow (share latest), SharedFlow(replay=n) — predict outputs 💻.
22. `mapLatest`, `transformLatest`, `scan`/`runningFold` (running cart total 💻).
23. `distinctUntilChangedBy`, `sample` vs `debounce` (steady-stream vs quiet-period) ⭐.
24. Testing flows: `runTest` + Turbine (`awaitItem/awaitComplete/expectNoEvents`); testing a `stateIn(WhileSubscribed)` flow (needs a collector!) ⭐ practical trap.
25. Flow completion & cancellation: what cancels a flow; `cancellable()`; cooperative emission.
26. `produceIn`, `consumeAsFlow`, `receiveAsFlow` — Channel↔Flow bridges (receiveAsFlow vs consumeAsFlow multi-collector behavior).
27. Room/Retrofit returning Flow — what dispatcher do they emit on; do you still need `flowOn`?
28. Design question ⭐: "Events vs State" — define each, how you model toasts/navigation vs screen state, process-death implications.
29. Implement a simple `Flow` and `map` operator from scratch (interface + collector) 💻 senior-level "do you really know what a flow is".
30. `firstOrNull` on an infinite flow — what happens to the upstream after it returns? (cancelled)

## 9. Java Interop & JVM Surface

1. ⭐ `@JvmStatic`, `@JvmField`, `@JvmOverloads`, `@JvmName`, `@Throws`, `@JvmInline` — what each changes in the generated bytecode and when you reach for it.
2. Calling Kotlin top-level functions/properties from Java; companion members from Java.
3. How Java getters/setters surface as Kotlin properties; `is`-prefix rule.
4. Platform types (again, from the interop side): designing Kotlin APIs consumed by Java and vice versa.
5. `internal` from Java — visible! (public + mangled name) — security/API-surface implication ⭐.
6. Checked exceptions: Kotlin calling `throws IOException` Java; Java calling a throwing Kotlin function without `@Throws`.
7. SAM conversion both directions; Kotlin `fun interface` from Java.
8. `Unit`/`Nothing` as seen from Java.
9. Collections interop: Kotlin `List` ↔ `java.util.List` (same objects, compile-time view) ➜ how Kotlin fakes immutability over mutable Java types.
10. Why `Int?` boxes; `Integer` caching (−128..127) and the `===` surprise on boxed ints 💻 trivia.

## 10. Compiler, Internals & Modern Kotlin

1. What does the Kotlin compiler target? (JVM bytecode, JS, Native via LLVM, WASM) — and what "Kotlin is 100% interoperable" actually means.
2. ⭐ K2 compiler / Kotlin 2.x — what changed at a high level (new FIR frontend, compile speed, smarter inference); did language semantics change for you day-to-day?
3. ⭐⭐ KAPT vs KSP — why KSP is ~2x faster (no Java stub generation, Kotlin-aware API); which processors you've migrated (Room, Hilt, Moshi, Glide).
4. ⭐ Build a tiny type-safe DSL 💻 — lambdas with receiver + `@DslMarker` (explain what implicit-receiver leak `@DslMarker` prevents); relate to Gradle KTS / Compose / kotlinx.html. Senior favorite.
5. Kotlin contracts — `contract { returns() implies (x != null) }`, `callsInPlace` — how `require`/`checkNotNull`/`run` enable smart casts and definite assignment.
6. How `by lazy` compiles; the `$delegate` field; volatile read in SYNCHRONIZED mode.
7. Inline functions & debugging: stack traces, breakpoints in inlined lambdas.
8. Kotlin Multiplatform (KMP) ⭐ rising: `expect`/`actual`, source sets (commonMain/androidMain/iosMain), what you can share (logic, networking via Ktor, persistence via SQLDelight, now UI via Compose Multiplatform), what stays platform-specific; how Kotlin/Native memory model differences used to bite (new MM since 1.7 — light).
9. Where do closures live? Capture cost; escaping vs non-escaping lambdas; how `inline` eliminates the allocation.
10. String handling: templates vs `StringBuilder` in hot loops; string interning basics.
11. Reflection (`KClass`, `::class` vs `::class.java`, `KProperty`) — cost on Android; why annotation processing/KSP is preferred.
12. Coroutines under the hood part 2 (senior): what `Continuation.resumeWith` does; how the dispatcher intercepts via `ContinuationInterceptor`; what `suspendCoroutineUninterceptedOrReturn` is (recognition-level).
13. Compose compiler is a Kotlin compiler plugin — what does that mean; (post-2.0 it ships with Kotlin itself).
14. `@OptIn` / `@RequiresOptIn` — API-stability mechanism design.
15. `typealias` vs `import as`.
16. Trailing lambdas + multiple lambda params API design (`fold(initial, operation)` styles).
17. Kotlin code style essentials interviewers spot-check: expression bodies, `when` over if-chains, `?:` early returns, no `!!`, immutability-first, data modeling with sealed types.
18. What's new awareness check (keep current): guarded conditions / context parameters / rich errors — know roughly what's coming in 2.x betas; it's fine to say "preview, haven't shipped on it."

## 11. Predict-the-Output / Spot-the-Bug Drills 💻 (write these out and run them)

1. Init order: base class `init` printing an `open val` overridden in child (prints null/default) ⭐.
2. Extension dispatch: `open class A; class B: A()` + `fun A.name()="A"; fun B.name()="B"; val x: A = B(); x.name()` → "A" ⭐.
3. Default args + override: base declares default, child overrides — call through base ref with no arg: whose default? (base's) ⭐.
4. `data class` with `var` in body — two instances equal? `copy()` carries body prop?
5. `data class Box(val items: MutableList<Int>)` — `copy()` then mutate: both change ⭐.
6. `data class A(val arr: IntArray)` — `equals` false for same contents ⭐.
7. `val x: Int? = 128; val y: Int? = 128; x === y` → false (boxing cache) — vs 127.
8. Lambda capturing a loop variable; closure mutating captured `var`.
9. `lazy(NONE)` accessed from two threads — possible double init.
10. `try { launch { throw RuntimeException() } } catch ...` in `runBlocking` — crash anyway ⭐.
11. `runBlocking { launch { println("A") }; println("B") }` → B A.
12. Flow `buffer` vs `conflate` vs `collectLatest` timing table (emit 1..5 @100ms, collector 300ms) ⭐.
13. `var list = listOf(1,2); val ref = list; list += 3` — what does `ref` contain? (1,2 — copies, reassignment).
14. Companion object init timing vs class instance creation order.
15. `myStateFlow.value.mutableField = x` — why collectors don't fire (same reference, equality conflation) ⭐ real-world bug.
16. Catching `Exception` inside a cancelled coroutine loop — why it never stops ⭐.
17. `String.plus` in a 10k loop vs `buildString` — what's the complexity difference (O(n²) vs O(n)).
18. `when` on a sealed type after adding a new subtype — what breaks at compile time (expression vs statement difference).

# 2.  Kotlin Mastery and Idiomatic Code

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

# 3. Coroutines, Flow, and Concurrency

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
