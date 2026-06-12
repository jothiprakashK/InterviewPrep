# Kotlin Mastery Day 1 Workout, Early 2026

Focus: `KOT-001` to `KOT-010`.

Goal: sound senior while writing simple Kotlin. For every answer, show that you can connect syntax to production consequences: correctness, state modeling, readability, testability, and lifecycle-safe Android code.

## Interview Frame

Use this four-part answer pattern:

1. Define the Kotlin concept precisely.
2. Say the production rule of thumb.
3. Give a small code example.
4. Name the tradeoff or pitfall.

Example:

> "`val` means the reference cannot be reassigned, but it does not make the object deeply immutable. In Android state, I prefer immutable public state and private mutation, because it makes rendering, testing, and debugging easier. I still use local mutation inside algorithms or caches where it is clearer and contained."

## 75-Minute Session

### 0-10 min: Warm-Up Recall

Answer these out loud without looking:

1. What is the difference between `val` and immutability?
2. Why are sealed UI states better than `isLoading`, `isError`, and nullable data?
3. When would you return null, return a sealed error, or throw?
4. Why is `copy()` on a data class shallow?
5. Why is `List<T>` read-only but not necessarily immutable?

Pass bar: crisp answer in under 90 seconds each, with one Android example.

### 10-30 min: Core Coding Drill

Implement this from scratch:

```kotlin
data class ProductDto(
    val id: String?,
    val title: String?,
    val priceCents: Int?,
    val imageUrl: String?
)

data class Product(
    val id: String,
    val title: String,
    val priceCents: Int,
    val imageUrl: String?
)

sealed interface ParseProductResult {
    data class Success(val product: Product) : ParseProductResult
    data class Invalid(val reasons: List<String>) : ParseProductResult
}
```

Write:

```kotlin
fun ProductDto.toProductResult(): ParseProductResult
```

Requirements:

- `id` and `title` must be non-blank after trimming.
- `priceCents` must be non-null and non-negative.
- Blank `imageUrl` becomes null.
- Return all validation reasons, not just the first one.
- Do not use `!!`.

What the interviewer is checking:

- Boundary validation.
- Nullable DTO to non-null domain mapping.
- Sealed result modeling.
- Clean, readable Kotlin over clever one-liners.

### 30-45 min: Immutable List Drill

Given:

```kotlin
data class CartItem(
    val id: String,
    val name: String,
    val quantity: Int,
    val priceCents: Int
)
```

Write:

```kotlin
fun updateQuantity(items: List<CartItem>, id: String, delta: Int): List<CartItem>
```

Rules:

- Add `delta` to the matching item.
- Remove the item if the new quantity is zero or less.
- Leave unrelated items unchanged.
- Preserve list order.

Then explain:

- Why this is O(n).
- Why O(n) is fine for small UI state.
- What you would do for a very large cart, feed, or database-backed list.

### 45-60 min: Modeling Drill

Model a profile screen state with:

- Loading.
- Empty.
- Content with `Profile`.
- Error with a message and retry action eligibility.

Then write:

```kotlin
fun canRetry(state: ProfileUiState): Boolean
```

Follow-up traps:

- Do not put nullable `Profile?` into every state.
- Do not combine `isLoading`, `isEmpty`, `error`, and `profile` into one data class unless you can prevent invalid combinations.
- Make `when` exhaustive.

### 60-75 min: Hot Seat Questions

Answer each in one minute:

1. When is `!!` acceptable?
2. How do you avoid nullable DTOs leaking into UI code?
3. What exactly does a data class generate?
4. Why can `data class User(val roles: MutableList<String>)` be dangerous?
5. Should a ViewModel expose `MutableStateFlow` or `StateFlow`?
6. How would you explain read-only collections to a Java developer?

## Senior-Level Phrases To Use

- "I want invalid states to be unrepresentable."
- "DTOs mirror the API; domain models encode app invariants."
- "I would validate at the boundary."
- "I prefer immutable public state with private mutation."
- "This `copy()` is shallow, so I need to be careful with nested mutable objects."
- "The simplest readable code is better than forcing a functional style everywhere."

## Red Flags To Avoid

- Using `!!` during normal parsing.
- Saying `val` means immutable.
- Treating `List<T>` as deeply immutable.
- Overusing nested `let` blocks until the code is hard to read.
- Modeling UI as many nullable fields and booleans without preventing contradictory states.
- Forgetting the cost and semantics of rebuilding a list with `map`.

## Completion Bar

You are ready to move to Day 2 when you can:

- Explain `KOT-001` to `KOT-010` without notes.
- Code DTO validation into a sealed result in under 15 minutes.
- Code immutable list update/removal in under 10 minutes.
- Defend your choices with one correctness point and one tradeoff.
