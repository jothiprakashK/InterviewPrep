# Two Pointers — Complete Study Guide

> Built on the well-known community classification of LeetCode's two-pointers tag: **4 major patterns, ~90 curated problems**. Templates and worked solutions are in **Python**. ★ marks the anchor problems — learn these cold from a blank editor; everything else in the tables is a variation with a hint. Content marked **⊕** is beyond the tag: high-frequency interview patterns the community list omits, folded in after cross-validating against the standard interview canon (Blind 75 / NeetCode 150-style sets and company-frequency staples).

---

## How to use this guide

1. Read **Part 0** once, slowly. The "discard argument" mindset is the entire game — everything after it is application.
2. For each pattern: read the template → hand-trace the worked ★ anchors on paper → re-solve the anchors from scratch → sweep the breadth table, reading a hint only after ~15 minutes of genuine stuckness.
3. Never keep a solution you can't justify. For every pointer move ask: *what candidates did that move discard, and why was discarding them safe?* If you can't answer, you don't own the solution yet.
4. Track progress in **Appendix B**. Re-attempt anything you missed after 3 days, then again after 7 (spaced repetition beats volume).
5. Short on time? Do only the ★ anchors + the "commonly asked" list in Part 8. That's ~20 problems covering ~90% of what interviews actually pull from this tag.

---

# Part 0 — The Mindset

## 0.1 What two pointers actually is

Maintain two indices (or node references) into one or two sequences, and move them under rules that guarantee **each pointer moves monotonically** — it never backtracks. Total pointer movement is therefore at most `n + m` steps, giving **O(n)** time and usually **O(1)** extra space, where brute force would enumerate `O(n²)` pairs.

Speed is never the interesting part, though. Any fool can move two pointers quickly in the wrong direction. The interesting part is *correctness*.

## 0.2 Why it's correct: the discard argument

Brute force examines all `C(n, 2)` pairs because it can't rule anything out. Two pointers is, at its core, **a proof that you can skip almost all of them**.

Every valid two-pointer solution rests on an invariant of this shape:

> *From the current state `(left, right)`, if condition X holds, then every pair involving `left` (or `right`) that we haven't examined yet is provably useless — so we can retire that index forever.*

Retiring one index per step × n indices = O(n) steps. The invariant is what makes the retirement safe.

**The one question to ask on every problem:**

> **"When I move this pointer, exactly which candidates am I ruling out — and why can none of them be (or beat) the answer?"**

If you can answer it, your solution is correct. If you can't, you have a lurking wrong-answer case. Interviewers probe exactly this; saying the discard argument out loud is what separates "memorized the pattern" from "understands the pattern."

## 0.3 The pair matrix — a unifying picture

For sorted-array pair problems, imagine all pairs `(i, j)` with `i < j` laid out as the upper triangle of a matrix whose entry is `nums[i] + nums[j]`. Because the array is sorted, **every row increases left→right and every column increases top→bottom.**

```
            j →
        1    3    5    8   11
   1    ·    4    6    9   12
   3         ·    8   11   14
i  5              ·   13   16
↓  8                   ·   19
  11                        ·
```

The two-pointer walk starts at the **top-right corner** `(i = 0, j = n−1)`:

- sum too small → the whole row `i` is too small (row is increasing and `j` is already max) → **discard row**, `i++`
- sum too big → the whole column `j` is too big → **discard column**, `j--`

Each comparison kills an entire row or column: `≤ 2n` steps instead of `n²`. This is *exactly* the staircase search from "Search a 2D Matrix II" — same theorem, different costume. When a converging-pointer move feels magical, redraw this matrix and the magic disappears.

## 0.4 Recognition signals

| You see in the statement… | Reach for |
|---|---|
| Sorted array (or sortable) + find pair/triplet hitting a target sum | Pattern 1: converging |
| Palindrome check, reverse, swap ends, symmetric processing | Pattern 1: converging |
| Linked list + cycle / middle / k-th from end / palindrome | Pattern 2: fast & slow |
| Array with values in `[1..n]`, find duplicate *without modifying* | Pattern 2: fast & slow on an implicit linked list |
| Contiguous subarray/substring, maximize/minimize/count under a condition | Pattern 2: sliding window (caterpillar) |
| In-place remove / dedupe / compact, "return the new length" | Pattern 2: read/write pointers |
| Two sorted arrays or lists: merge, intersect, compare | Pattern 3: parallel pointers |
| "Is `s` a subsequence of `t`" (in any disguise) | Pattern 3: parallel pointers |
| Rearrange or sort a *linked list* by a criterion | Pattern 4: split & merge |
| Longest / count palindromic substrings; symmetry growing outward from a point | ⊕ Diverging: expand around the center (§1.5) |

## 0.5 The six pointer geometries

The 4 categories of the source classification decompose into five mechanical geometries — plus a sixth, converging's mirror image, that the tag's list omits but interviews love. Naming the geometry first makes the code write itself:

1. **Converging** — start at both ends, walk toward each other. *(Category 1)*
2. **Fast & slow** — same start, different speeds; the fast one feeds information back. *(Category 2)*
3. **Read/write** — same array, writer trails reader, prefix `[0, write)` is the finished output. *(Category 2)*
4. **Caterpillar / window** — both move forward, gap stretches and shrinks; the invariant is about the whole segment `[l, r]`, not just the endpoints. *(Category 2)*
5. **Parallel** — one pointer per sequence, advance whichever is "behind." *(Categories 3 & 4; category 4 first splits one list into two, then goes parallel.)*
6. **⊕ Diverging** — start together at a center, walk *apart* while a symmetry holds. The palindrome-expansion geometry (§1.5).

---

# Part 1 — Converging Pointers (running from both ends)

**Mental model:** pincer movement. The answer (a pair, an area, a palindrome property) lives *between* the pointers; every step provably shrinks the search space from one side.

**Generic template:**

```python
left, right = 0, n - 1
while left < right:
    if found():
        return_or_record()
    elif need_bigger():
        left += 1      # discard: left paired with anything ≤ right is too small
    else:
        right -= 1     # discard: right paired with anything ≥ left is too big
```

The movement rule always comes from **sortedness or some other monotone structure**. No monotone structure → converging pointers have no justification → wrong tool.

One Python nicety used throughout: **tuple swap** — `a[i], a[j] = a[j], a[i]` — no temp variable, no helper function.

## 1.1 The pair-sum family

### ★ Worked: Two Sum II — Input Array Is Sorted (LC 167)

```python
def two_sum(numbers: list[int], target: int) -> list[int]:
    left, right = 0, len(numbers) - 1
    while left < right:
        s = numbers[left] + numbers[right]
        if s == target:
            return [left + 1, right + 1]   # 1-indexed
        if s < target:
            left += 1
        else:
            right -= 1
    return [-1, -1]
```

**Discard argument, spelled out.** Suppose `numbers[left] + numbers[right] < target`. Since the array is sorted, for *every* `r' ≤ right`, `numbers[left] + numbers[r'] ≤ numbers[left] + numbers[right] < target`. So `left` cannot appear in any answer pair we haven't tried — its largest possible partner already failed. Retire `left` forever: `left++`. The `> target` case is the mirror image, retiring `right`. Each iteration retires one index → at most `n − 1` iterations.

**Complexity:** O(n) time, O(1) space.

### Extension: 3Sum (LC 15) — anchor + pair-sum + deduplication

Sort, fix an **anchor** `i`, then run pair-sum on the suffix `(i, n)` with target `-nums[i]`. The new skill here is *emitting unique triplets*:

```python
def three_sum(nums: list[int]) -> list[list[int]]:
    nums.sort()
    res = []
    for i in range(len(nums) - 2):
        if i > 0 and nums[i] == nums[i - 1]:
            continue                   # skip duplicate anchors
        if nums[i] > 0:
            break                      # smallest element positive → no zero-sum possible
        left, right = i + 1, len(nums) - 1
        while left < right:
            s = nums[i] + nums[left] + nums[right]
            if s < 0:
                left += 1
            elif s > 0:
                right -= 1
            else:
                res.append([nums[i], nums[left], nums[right]])
                left += 1; right -= 1
                while left < right and nums[left] == nums[left - 1]:
                    left += 1          # skip dup lefts
                while left < right and nums[right] == nums[right + 1]:
                    right -= 1         # skip dup rights
    return res
```

**Dedup rules to internalize (they generalize to 4Sum and beyond):**
- Skip a duplicate anchor by comparing with the *previous* anchor value (`i > 0 && nums[i] == nums[i-1]`) — comparing with the *next* would skip the first occurrence too.
- After recording a hit, advance **both** pointers, then skip values equal to the ones just used.

**Complexity:** O(n²) time (n anchors × O(n) pair-sum), O(1) extra space beyond output.

### The k-Sum ladder

- **4Sum (LC 18):** two nested anchor loops + pair-sum = O(n³). Dedup at *every* level. Python ints don't overflow, so no `long` gymnastics — but say out loud that four values near ±10⁹ would overflow a 32-bit int, because that follow-up is coming.
- General kSum: recursion peeling one anchor per level until k = 2, then converge. Worth sketching once; interviewers love the "now do 4Sum" follow-up.

### The counting twist: Number of Subsequences That Satisfy the Given Sum Condition (LC 1498)

Converging pointers don't only *find* pairs — they can *count families*. Here: count subsequences where `min + max ≤ target`. After sorting (order inside a subsequence doesn't matter for min/max), if `nums[l] + nums[r] ≤ target`, then **`l` as the minimum works with any subset of the elements in `(l, r]`** — that's `2^(r-l)` subsequences, all counted in O(1):

```python
def num_subseq(nums: list[int], target: int) -> int:
    nums.sort()
    MOD = 1_000_000_007
    n = len(nums)
    pow2 = [1] * n
    for i in range(1, n):
        pow2[i] = pow2[i - 1] * 2 % MOD

    l, r = 0, n - 1
    ans = 0
    while l <= r:                      # note: <= , a single element can pair with itself
        if nums[l] + nums[r] <= target:
            ans = (ans + pow2[r - l]) % MOD
            l += 1
        else:
            r -= 1
    return ans
```

Notice the loop condition became `l <= r` — a lone element is its own min and max. Choosing `<` vs `<=` is never cosmetic; it encodes whether "a pointer pairing with itself" is meaningful (§1.6).

### Greedy pairing: Boats to Save People (LC 881)

Sort. Try to ship the **heaviest** person with the **lightest**; if even the lightest doesn't fit alongside, the heaviest sails alone:

```python
def num_rescue_boats(people: list[int], limit: int) -> int:
    people.sort()
    l, r = 0, len(people) - 1
    boats = 0
    while l <= r:
        if people[l] + people[r] <= limit:
            l += 1                     # lightest joins the heaviest
        r -= 1                         # heaviest always ships this round
        boats += 1
    return boats
```

**Exchange argument** (say this in interviews): the heaviest person must occupy *some* boat. If anyone can share with them, the lightest person can; and "spending" the lightest here never hurts, because the lightest is the most flexible partner — any boat that works for someone works for them. Swap-into-optimal, hence greedy is safe.

### Breadth table — pair-sum family

| Problem | Key idea |
|---|---|
| ★ Two Sum II | The anchor. Converge; discard argument in full above. |
| 3Sum | Sort → fix anchor → pair-sum suffix → strict dedup discipline. |
| 4Sum | Two anchor loops + pair-sum; dedup at all levels. (Overflow-free in Python; flag the fixed-width risk if porting.) |
| Number of Subsequences… (1498) | Count, don't find: each valid `(l, r)` contributes `2^(r−l)`; precompute powers mod 1e9+7. |
| Two Sum IV (BST) | In-order traversal → sorted array → Two Sum II. Follow-up flex: two BST iterators (forward + reverse) for O(h) space. |
| Sum of Square Numbers | `a` from 0, `b` from `isqrt(c)` (`from math import isqrt`); converge on `a² + b²` vs `c`. |
| Boats to Save People | Sort; (lightest, heaviest) or heaviest alone; exchange argument above. |
| Minimize Maximum Pair Sum | Sort; pair `i` with `n−1−i`; answer = max pair sum. Prove via exchange: crossing any two pairs never decreases the max. |
| 3Sum With Multiplicity | Sort + pair-sum, but jump over *blocks* of equal values: add `cntL × cntR`, or `C(cnt, 2)` when `nums[l] == nums[r]`. Mod arithmetic. |

## 1.2 Area & water — converging with a running max

### Worked: Container With Most Water (LC 11)

```python
def max_area(height: list[int]) -> int:
    left, right = 0, len(height) - 1
    best = 0
    while left < right:
        best = max(best, (right - left) * min(height[left], height[right]))
        if height[left] < height[right]:
            left += 1
        else:
            right -= 1
    return best
```

**Why moving the shorter side is safe.** Say `height[left] < height[right]`. Any container keeping `left` but using a *nearer* right wall has strictly smaller width, and its height is still capped by `height[left]` (the min can't exceed the shorter wall). So every unexamined container involving `left` is ≤ the one we just measured → retire `left`. Moving the *taller* side instead would discard candidates that might be better — that's the classic wrong answer.

### ★ Worked: Trapping Rain Water (LC 42)

Ground truth: water above cell `i` = `min(maxLeft(i), maxRight(i)) − height[i]`, where `maxLeft`/`maxRight` are the tallest bars to each side (inclusive). The O(n)-space DP precomputes both arrays. The two-pointer version computes the same thing in O(1) space by settling, at each step, **the side whose current bar is shorter**:

```python
def trap(height: list[int]) -> int:
    left, right = 0, len(height) - 1
    left_max = right_max = 0
    water = 0
    while left < right:
        if height[left] < height[right]:
            if height[left] >= left_max:
                left_max = height[left]
            else:
                water += left_max - height[left]
            left += 1
        else:
            if height[right] >= right_max:
                right_max = height[right]
            else:
                water += right_max - height[right]
            right -= 1
    return water
```

**The invariant that makes it legal.** When we settle the left cell, we use `leftMax` as if it were the binding constraint — i.e., we assume `min(maxLeft, maxRight) = leftMax`. Why is that guaranteed? Because **the left pointer only ever advanced past a bar when a strictly taller bar existed on the right at that moment** (that's the branch condition). So whenever we're in the left branch, somewhere to the right stands a bar `≥ height[right] > height[left]`, and by the same historical argument, a bar at least as tall as `leftMax`. The right side can't be the bottleneck; `leftMax` is. Mirror argument for the right branch.

That two-sentence justification is the difference between passing and failing the follow-up "why is this correct?" — practice saying it.

**Complexity:** O(n) time, O(1) space. Know the DP-with-two-arrays version too (same formula, O(n) space) — deriving the two-pointer version *from* it is a great interview narrative.

## 1.3 Next Permutation — converging as a rearrangement tool

### ★ Worked: Next Permutation (LC 31)

Four steps, each with a reason:

```
nums = 1  5  8  4  7  6  5  3  1
             ^  └────────────────┘
           pivot   non-increasing suffix
```

1. **Find the pivot:** scan from the right for the first `i` with `nums[i] < nums[i+1]`. The suffix after `i` is non-increasing — it's already the *largest* arrangement of those values, so the "increment" must happen at `i`.
2. **Find the successor:** scan from the right for the first (i.e., smallest-in-suffix) `j` with `nums[j] > nums[i]`. That's the smallest value that can replace `nums[i]` and still make the result bigger.
3. **Swap** `nums[i]` and `nums[j]`. The suffix is *still* non-increasing (you swapped in something smaller-or-equal at `j`'s spot — check this yourself once, it's a nice exercise).
4. **Reverse the suffix** — converging pointers! — turning the largest arrangement into the smallest. Result: the minimal permutation that is strictly greater. If no pivot exists (whole array non-increasing), the array is the last permutation: reversing yields the first.

```python
def next_permutation(nums: list[int]) -> None:
    i = len(nums) - 2
    while i >= 0 and nums[i] >= nums[i + 1]:      # 1. pivot
        i -= 1
    if i >= 0:
        j = len(nums) - 1
        while nums[j] <= nums[i]:                 # 2. rightmost strictly-greater
            j -= 1
        nums[i], nums[j] = nums[j], nums[i]       # 3. swap
    reverse(nums, i + 1, len(nums) - 1)           # 4. minimize suffix

def reverse(nums: list[int], l: int, r: int) -> None:
    while l < r:
        nums[l], nums[r] = nums[r], nums[l]
        l += 1; r -= 1
```

| Problem | Key idea |
|---|---|
| ★ Next Permutation | The 4-step algorithm above; know *why* each step, not just the steps. |
| Next Greater Element III | Next-permutation on the digit list; the result must still fit a 32-bit int (the problem's bound) — return −1 if it exceeds 2³¹ − 1, even though Python itself wouldn't overflow. |
| Minimum Adjacent Swaps to Reach the Kth Smallest Number | Apply next-permutation `k` times to a copy; then count adjacent swaps to transform original → target: for each position, find the matching digit ahead and bubble it forward, adding the distance. |

## 1.4 Reverse / swap / partition

The humblest converging move — swap the ends, step inward — plus its three-pointer big sibling.

### ★ Template: Reverse String (LC 344)

```python
def reverse_string(s: list[str]) -> None:
    l, r = 0, len(s) - 1
    while l < r:
        s[l], s[r] = s[r], s[l]
        l += 1; r -= 1
```

### Worked: Valid Palindrome II (LC 680) — the branch-on-first-mismatch trick

You may delete at most one character. Converge normally; at the **first mismatch**, the deleted character must be one of the two mismatching ends — try both:

```python
def valid_palindrome(s: str) -> bool:
    def is_palin(l: int, r: int) -> bool:
        while l < r:
            if s[l] != s[r]:
                return False
            l += 1; r -= 1
        return True

    l, r = 0, len(s) - 1
    while l < r:
        if s[l] != s[r]:
            return is_palin(l + 1, r) or is_palin(l, r - 1)
        l += 1; r -= 1
    return True
```

Still O(n): one main scan plus at most two straight scans. The generalization "delete at most k" becomes recursion/DP — good to mention as the follow-up.

### Worked: Sort Colors (LC 75) — Dutch National Flag, three pointers

Region invariant: `[0, low)` = 0s, `[low, mid)` = 1s, `[mid, high]` = unknown, `(high, n)` = 2s. `mid` is the reader chewing through the unknown zone:

```python
def sort_colors(nums: list[int]) -> None:
    low = mid = 0
    high = len(nums) - 1
    while mid <= high:
        if nums[mid] == 0:
            nums[low], nums[mid] = nums[mid], nums[low]
            low += 1; mid += 1
        elif nums[mid] == 1:
            mid += 1
        else:
            nums[mid], nums[high] = nums[high], nums[mid]
            high -= 1                  # do NOT advance mid!
```

**The classic gotcha:** after swapping with `high`, the value that just arrived at `mid` came from the *unknown* region — it could be anything, so `mid` must inspect it again. After swapping with `low`, the arriving value came from `[low, mid)`, which the invariant says is a 1 (or `low == mid`, swapping with itself) — safe to advance. If you can recite *why* the asymmetry exists, you own DNF.

### Breadth table — reversing / swapping / partitioning

| Problem | Key idea |
|---|---|
| ★ Reverse String | The template. Muscle memory. |
| Valid Palindrome | Converge; each side skips non-alphanumerics; compare lowercased. |
| Valid Palindrome II | Branch on first mismatch (worked above). |
| Reverse Vowels of a String | Converge; each side skips non-vowels; swap. |
| Reverse Only Letters | Same skeleton, skipping non-letters. |
| Remove Element | Writer keeps values `≠ val` — really a read/write problem (see §2.4); the tag lists it here. |
| Sort Colors | DNF (worked above). |
| Flipping an Image | Per row, converge: if `row[l] == row[r]`, flip both (else swap+invert cancels out — leave them). Flip the middle cell when `l == r`. Flip = `xor 1`. |
| Squares of a Sorted Array | Largest *magnitudes* sit at the ends: converge comparing `|nums[l]|` vs `|nums[r]|`, fill the output array from the back. |
| Sort Array By Parity | Order-free partition: writer collects evens, or converge-and-swap. |
| Sort Array By Parity II | Pointer `e` over even indices, `o` over odd indices; advance each to a misplaced element; swap them. |
| Pancake Sorting | Selection sort by prefix reversals: flip current max to the front, then flip it into its final slot. Each reversal = converging swap. |
| Reverse Prefix of Word | Find first occurrence of `ch`; reverse `[0..idx]`. |
| Reverse String II | For each `2k` block, reverse its first `min(k, remaining)` characters. |
| Reverse Words in a String | Interview version: reverse the whole char array, then re-reverse each word while compacting spaces with a writer — fully in place. |
| Reverse Words in a String III | Reverse each space-delimited segment in place. |

### Breadth table — other converging problems

| Problem | Key idea |
|---|---|
| Bag of Tokens | Sort. Play the cheapest token face-up for score; when stuck, cash the most expensive face-down for power — but only if it enables ≥ 1 more play. |
| DI String Match | Greedy counters `lo = 0`, `hi = n`: on `'I'` emit `lo++`, on `'D'` emit `hi--`; emit the last remaining value at the end. |
| Minimum Length of String After Deleting Similar Ends | While `s[l] == s[r]` and `l < r`: consume the *entire run* of that character from both ends. Answer `r − l + 1`. |
| Sentence Similarity III | Split to word arrays; match the longest common prefix from the left and suffix from the right; valid iff prefix + suffix cover the shorter sentence. |
| Find K Closest Elements | Shrink from both ends: while window size > k, drop whichever end is *farther* from `x` (ties drop the right). O(n); the fancy O(log(n−k)) binary-searches the window start. |
| Shortest Distance to a Character | Two sweeps: L→R distance from last seen `c`, then R→L taking the min. |
| ⊕ Kth Largest Element in an Array (quickselect) | Hoare/Lomuto partition is DNF's two-region cousin: converge-and-swap around a pivot, then recurse into *one* side — average O(n). The partition loop is pure Pattern 1; saying "quickselect" out loud is worth points on its own. |

## 1.5 ⊕ Diverging pointers — expand around the center

*Beyond the tag.* Converging's mirror image: the pointers start **together** and walk **apart** while a symmetry holds. It never appears in the source list's 90 problems, yet Longest Palindromic Substring is one of the most-asked interview questions in existence — the geometry has to be in your kit.

The discard argument flips too: converging pointers *shrink* a search space from the outside in; diverging pointers *grow* a certified answer from the inside out, stopping at the first index pair where the certificate (the symmetry) breaks — everything beyond that is unreachable *through this center*, so this center is done.

### ⊕ Worked: Longest Palindromic Substring (LC 5)

Every palindrome has a center: a character (odd length) or a gap between two characters (even length) — `2n − 1` centers in all. Expand each while the ends match:

```python
def longest_palindrome(s: str) -> str:
    best_l = best_r = 0                    # [best_l, best_r] inclusive

    def expand(l: int, r: int) -> None:
        nonlocal best_l, best_r
        while l >= 0 and r < len(s) and s[l] == s[r]:
            l -= 1
            r += 1
        # the loop overshot by one on each side → palindrome is s[l+1 .. r-1]
        if (r - 1) - (l + 1) > best_r - best_l:
            best_l, best_r = l + 1, r - 1

    for c in range(len(s)):
        expand(c, c)                       # odd-length: single-char center
        expand(c, c + 1)                   # even-length: gap center
    return s[best_l : best_r + 1]
```

**The two classic bugs:** forgetting the even centers (`expand(c, c + 1)`), and the overshoot off-by-one — the loop exits having just *broken* the symmetry, so the real palindrome is `(l, r)` exclusive. O(n²) worst case (think `"aaaa…"`), O(1) space. Manacher's algorithm does O(n); knowing it *exists* is enough — expand-around-center is the expected interview answer.

| Problem | Key idea |
|---|---|
| ⊕ Palindromic Substrings (LC 647) | Same expander, but return *how many steps it survived*; answer = Σ over all `2n − 1` centers. Counting instead of maximizing — the LC 1498 move in a new costume. |
| Valid Palindrome / Valid Palindrome II | The converging duals (§1.4): *checking* a given span is converging; *discovering* the best span is diverging. Being able to say which is which is the point. |

## 1.6 Pattern 1 pitfalls

- **`left < right` vs `left <= right`** is a semantic decision: may a pointer pair with itself / process the middle cell alone? (Pairs of distinct indices → `<`. Counting where a singleton is valid, like LC 1498, or DNF's unknown region → `<=`.)
- **Overflow:** not a Python problem — ints are arbitrary-precision. Still *name* the risk when sums of 2–4 values near ±10⁹ appear: interviewers probe it, and the same code in Java/Kotlin/C++ silently wraps.
- **Dedup ordering:** record the hit *first*, then skip duplicates; and compare against the *previous* value when skipping anchors.
- **Moving the wrong pointer on a tie:** in Container With Most Water, when heights are equal, moving either is fine — but be able to say why (both ends are the bottleneck; neither can improve with a narrower partner).
- **Greedy pairings need exchange arguments.** "Sort and pair ends" is only correct if you can show any other pairing can be swapped into yours without getting worse. Practice verbalizing it for Boats and Minimize Max Pair Sum.
- **Termination:** every branch of the loop body must move a pointer. A branch that can execute without movement = infinite loop.

---

# Part 2 — Fast & Slow Pointers (same direction, different speeds)

**Mental model:** the fast pointer scouts ahead and *feeds information back* — "there's a cycle," "you're now k behind the end," "here's the next value worth keeping."

## 2.1 Floyd's cycle detection

### ★ Worked: Linked List Cycle (LC 141)

```python
def has_cycle(head) -> bool:
    slow = fast = head
    while fast and fast.next:
        slow = slow.next
        fast = fast.next.next
        if slow is fast:                 # is : reference identity, not value equality
            return True
    return False
```

**Why they must meet:** once both are inside the cycle (length `λ`), each step closes the gap by exactly 1 (relative speed = 1). A gap that shrinks by 1 per step over a finite ring hits 0 within `λ` steps. No cycle → `fast` hits null in ≤ n/2 iterations.

### ★ Worked: Linked List Cycle II (LC 142) — finding the entry, with the math

Let `μ` = distance head → cycle entry, `λ` = cycle length, and say the pointers meet `b` steps past the entry (inside the cycle).

```
 head ──μ──► [entry] ──b──► [meeting point]
                ▲                │
                └───── λ − b ────┘
```

- slow has traveled `μ + b`
- fast has traveled `2(μ + b)`, which must also equal `μ + b + kλ` for some k ≥ 1 (same spot, k extra laps)

So `μ + b = kλ`, i.e. **`μ = (k−1)λ + (λ − b)`**. Read it aloud: *walking `μ` steps from the meeting point lands exactly on the entry* (you cover `λ − b` to reach the entry, plus whole laps). Therefore:

```python
def detect_cycle(head):
    slow = fast = head
    while fast and fast.next:
        slow = slow.next
        fast = fast.next.next
        if slow is fast:                 # met inside the cycle
            p = head
            while p is not slow:         # both walk speed 1; meet at entry
                p = p.next
                slow = slow.next
            return p
    return None
```

Interviewers ask for this derivation constantly. Reproduce the `μ + b = kλ` line on paper until it's automatic.

## 2.2 The gap technique (positional fast pointer)

### ★ Worked: Remove Nth Node From End of List (LC 19)

Give `fast` a head start of `n + 1` from a **dummy**, then march both until `fast` falls off. `slow` lands exactly *before* the victim:

```python
def remove_nth_from_end(head, n: int):
    dummy = ListNode(0)
    dummy.next = head
    fast = slow = dummy
    for _ in range(n + 1):
        fast = fast.next
    while fast:
        fast = fast.next
        slow = slow.next
    slow.next = slow.next.next
    return dummy.next
```

**Why the dummy:** deleting the head is otherwise a special case. Dummy nodes erase "first element" special cases across all list-surgery problems — make them a reflex.

**Middle of a list** (used by Reorder List, Palindrome List, Sort List):

```python
slow = head
fast = head        # fast = head.next instead → slow stops at END of first half (even length)
while fast and fast.next:
    slow = slow.next
    fast = fast.next.next
# slow = middle (the second middle when length is even)
```

The `fast = head` vs `fast = head.next` choice controls which middle you get — decide *per problem* which half-split you need, and test on a 2-node list.

**⊕ The third primitive — reverse in place** (LC 206). Middle-finding and reversal compose into half the linked-list interview canon, so make the three-step rewire a reflex:

```python
def reverse_list(head):
    prev = None
    cur = head
    while cur:
        nxt = cur.next         # save
        cur.next = prev        # rewire
        prev, cur = cur, nxt   # advance
    return prev
```

Middle + reverse + parallel compare/merge = Reorder List and Palindrome Linked List in the table below — each is just these primitives in a different order.

| Problem | Key idea |
|---|---|
| ★ Linked List Cycle | Floyd; `is` identity comparison. |
| Linked List Cycle II | Meet, then `μ = kλ − b` walk from head (worked above). |
| Remove Nth From End | Gap of `n + 1` from a dummy (worked above). |
| Rotate List | Get length, link tail→head into a ring, walk `n − k % n` steps, break the ring. |
| Reorder List | Middle (fast/slow) → reverse the second half → interleave-merge the two halves. Three primitives you already own. |
| Palindrome Linked List | Middle → reverse second half → parallel compare (restore the list afterward if asked — mention it unprompted). |
| ⊕ Reverse Nodes in k-Group | Gap-probe `k` ahead to confirm a full block exists; reverse the block with the primitive above; stitch the previous tail to the new head; repeat. The reversal primitive, industrialized — a famous hard that is 90% pointer bookkeeping. |

## 2.3 Implicit linked lists — cycles without nodes

### ★ Worked: Find the Duplicate Number (LC 287)

`n + 1` values in range `[1, n]`, read-only, O(1) space. The trick: treat the array as a **functional graph** — from index `i`, the "next pointer" is `nums[i]`. Index 0 is outside `[1, n]`, so nothing points back to it: it's the head. A duplicated value = two indices pointing at the same node = a cycle whose **entry is the duplicate**. Floyd, verbatim:

```python
def find_duplicate(nums: list[int]) -> int:
    slow = fast = nums[0]
    while True:                        # do-while: must step at least once before comparing
        slow = nums[slow]
        fast = nums[nums[fast]]
        if slow == fast:
            break

    slow = nums[0]
    while slow != fast:
        slow = nums[slow]
        fast = nums[fast]
    return slow
```

The transferable lesson: **any "value at index points to another index" structure is a linked list in disguise**, and every linked-list tool applies.

| Problem | Key idea |
|---|---|
| ★ Find the Duplicate Number | `i → nums[i]` functional graph; duplicate = cycle entry; Floyd (worked above). |
| Circular Array Loop | Fast/slow launched from each unvisited start; a valid cycle must keep one sign (direction) and have length > 1; mark dead paths (e.g., zero them out) to stay O(n) overall. |
| ⊕ Happy Number | The digit-square-sum sequence is an implicit functional graph too: `n → f(n)`. Floyd (or a seen-set) detects the inevitable loop; happy ⟺ the loop is the fixed point 1. The cutest possible demo that cycle detection needs no linked list. |

## 2.4 Read / write pointers — in-place compaction

**The contract:** `[0, write)` is the finished output; `read` scans the input; `write ≤ read` always, so you never overwrite unread data. Define what the prefix *means* before typing anything — the code falls out of the contract.

### ★ Worked: Remove Duplicates from Sorted Array (LC 26) — and the k-generalization

```python
def remove_duplicates(nums: list[int]) -> int:
    write = 1
    for read in range(1, len(nums)):
        if nums[read] != nums[read - 1]:
            nums[write] = nums[read]
            write += 1
    return write
```

Now the version worth showing off — **keep at most `k` copies of each value** (k = 2 is LC 80, k = 1 is LC 26):

```python
def remove_duplicates_at_most_k(nums: list[int], k: int) -> int:
    write = 0
    for x in nums:
        if write < k or nums[write - k] != x:
            nums[write] = x
            write += 1
    return write
```

One comparison does everything: accept `x` unless the element `k` slots back in the *output* already equals it (sorted → k-back equal means k copies already kept). This single function answering both LC 26 and LC 80 is a great "I see the general structure" moment in interviews.

### ★ Worked: String Compression (LC 443)

Reader measures runs; writer emits `char + count-digits`. Writer can never overtake the reader because a run of length L collapses to at most `1 + digits(L) ≤ L` characters:

```python
def compress(chars: list[str]) -> int:
    write = read = 0
    n = len(chars)
    while read < n:
        ch = chars[read]
        count = 0
        while read < n and chars[read] == ch:
            read += 1
            count += 1
        chars[write] = ch
        write += 1
        if count > 1:
            for d in str(count):       # multi-digit runs: one char per digit
                chars[write] = d
                write += 1
    return write
```

### Worked: Duplicate Zeros (LC 1089) — writing *backward* with a shadow index

Forward duplication clobbers unread data. Instead: count zeros, then copy **right to left** into a virtual array of length `n + zeros`, discarding writes that land past the real end:

```python
def duplicate_zeros(arr: list[int]) -> None:
    n = len(arr)
    zeros = arr.count(0)
    i = n - 1                  # read (real array)
    j = n + zeros - 1          # write (virtual array)
    while i >= 0:
        if j < n:
            arr[j] = arr[i]
        if arr[i] == 0:
            j -= 1
            if j < n:
                arr[j] = 0     # the duplicated zero
        i -= 1
        j -= 1
```

Backward writing so the writer never clobbers the reader is a recurring trick — it reappears as the back-fill in Merge Sorted Array (§3.1) and Squares of a Sorted Array.

| Problem | Key idea |
|---|---|
| ★ Remove Duplicates from Sorted Array | Writer contract (worked above); know the at-most-k generalization. |
| Remove Duplicates from Sorted Array II | `k = 2` of the generalization: accept unless `nums[write − 2] == x`. |
| Remove Duplicates from Sorted List II | Linked-list flavor: dummy + `prev`; on detecting a run of equal values, splice the *entire* run out (`prev.next` jumps past it). |
| Duplicate Zeros | Backward shadow write (worked above). |

## 2.5 Sliding window — the caterpillar

Two same-direction pointers where the invariant covers the **whole segment `[l, r]`**, not just the endpoints. It stretches (advance `r`) and contracts (advance `l`) like a caterpillar. Sliding window is a full topic of its own; here are the four canonical shapes, the problems from this tag's list, and — because interviews lean on them hardest — the ⊕ stateful heavy-hitters the tag omits.

**(a) Fixed size k** — advance `r`; once `r − l + 1 > k`, advance `l`. One element enters, one leaves.

**(b) Longest window satisfying P** (P breaks when you over-expand):

```python
l = best = 0
for r in range(len(a)):
    include(a[r])
    while not valid():                 # shrink until legal again
        exclude(a[l])
        l += 1
    best = max(best, r - l + 1)
```

**(c) Shortest window satisfying P** — mirror: expand until valid, then shrink *while still valid*, recording each time.

**(d) Counting windows — the `atMost` subtraction**, worked below.

### ★ Worked: Number of Subarrays with Bounded Maximum (LC 795)

Count subarrays whose max is in `[low, high]`. Exact-range conditions are awkward; **at-most conditions are monotone and easy**. So count twice and subtract:

`answer = atMost(high) − atMost(low − 1)`

where `atMost(b)` counts subarrays with all elements ≤ b. Within a stretch of legal elements, every subarray **ending at i** is valid, and there are `i − start + 1` of them:

```python
def num_subarray_bounded_max(nums: list[int], low: int, high: int) -> int:
    def at_most(bound: int) -> int:
        count = 0
        start = 0
        for i, x in enumerate(nums):
            if x > bound:
                start = i + 1          # wall: window restarts after i
            count += i - start + 1     # subarrays ending at i
        return count
    return at_most(high) - at_most(low - 1)
```

Two ideas to bank permanently: **(1)** "count subarrays ending at each index" turns window counting into a running sum; **(2)** `exactly(k) = atMost(k) − atMost(k−1)` converts any exact-constraint count into two monotone ones. These two tricks solve a shocking number of medium/hard counting problems.

| Problem | Key idea |
|---|---|
| ★ Number of Subarrays with Bounded Maximum | `atMost` subtraction (worked above). |
| Find K-th Smallest Pair Distance | **Binary search the answer** `d`; feasibility check = count pairs with diff ≤ `d` in O(n) via a window over the sorted array. The BS-on-answer + two-pointer-counter combo is a named weapon — expect it in hards. |
| Moving Stones Until Consecutive II | Sort. Max moves = `max(pos[n−1] − pos[1], pos[n−2] − pos[0]) − (n − 2)`. Min = slide a window of *positional width n*, answer `n − bestCovered`; special case: `n − 1` already consecutive + one outlier → 2. |
| Count Pairs of Nodes | Sort a copy of degrees; converge to count `deg[u] + deg[v] > q`; then a correction pass per edge where shared edges make the true incident count drop to ≤ `q`. |
| Count Binary Substrings | Run-length groups; answer = Σ `min(adjacent group lengths)`. Grouping itself is a read-pointer scan. |
| K-diff Pairs in an Array | Sort; caterpillar `l < r`: diff < k → `r++`; diff > k → `l++`; equal → count, advance `l` past duplicates. Watch the `l == r` collision (bump `r`). |

### ⊕ Beyond the tag — stateful windows, the interview heavy-hitters

The tag's list stops at windows whose validity check is *stateless* (compare against a bound, restart at a wall). Real interviews overwhelmingly ask the **stateful** kind: the window carries a set, a `Counter`, or a running sum, updated in O(1) as each element enters and leaves. The four shapes above don't change at all — only `include` / `exclude` / `valid` get bodies. These three cover the family:

### ⊕ Worked: Longest Substring Without Repeating Characters (LC 3)

Shape (b) with a set as state — arguably the single most-asked interview question anywhere:

```python
def length_of_longest_substring(s: str) -> int:
    seen = set()
    l = best = 0
    for r, ch in enumerate(s):
        while ch in seen:              # shrink until the duplicate leaves
            seen.remove(s[l])
            l += 1
        seen.add(ch)
        best = max(best, r - l + 1)
    return best
```

The discard argument, window edition: while `ch` is already in the window, *no* window containing both copies is valid, so every start position up to and including the first copy is dead — retire them all. (Optimization to mention: store each char's last index and jump `l` there directly instead of stepping.)

### ⊕ Worked: Minimum Window Substring (LC 76)

Shape (c) — the canonical hard. State = a `need` counter plus one integer `missing`, so the validity check is O(1) instead of re-scanning every key:

```python
from collections import Counter

def min_window(s: str, t: str) -> str:
    need = Counter(t)
    missing = len(t)                   # required chars still absent (with multiplicity)
    best = (float('inf'), 0, 0)        # (length, l, r)
    l = 0
    for r, ch in enumerate(s):
        if need[ch] > 0:
            missing -= 1
        need[ch] -= 1                  # surplus counts go negative
        while missing == 0:            # valid → shrink while still valid
            if r - l + 1 < best[0]:
                best = (r - l + 1, l, r)
            need[s[l]] += 1
            if need[s[l]] > 0:         # just evicted a required char
                missing += 1
            l += 1
    return "" if best[0] == float('inf') else s[best[1] : best[2] + 1]
```

The negative-count trick is the whole ballgame: surplus characters sit at negative `need`, so an eviction only re-raises `missing` when a *required* copy leaves. And note where recording happens — **inside** the shrink loop. Shortest-window problems record while valid; longest-window problems record after restoring validity. Mixing those up is the classic shape (b)/(c) confusion.

### ⊕ Worked: Max Consecutive Ones III (LC 1004) — the budget window

State can be a single integer — a *budget* of allowed violations:

```python
def longest_ones(nums: list[int], k: int) -> int:
    l = zeros = best = 0
    for r, x in enumerate(nums):
        zeros += x == 0
        while zeros > k:               # over budget → shrink
            zeros -= nums[l] == 0
            l += 1
        best = max(best, r - l + 1)
    return best
```

"Longest window with ≤ k violations" is a template unto itself — character replacement, k-distinct, and cost budgets all reduce to it.

| Problem | Key idea |
|---|---|
| ⊕ Minimum Size Subarray Sum | Shape (c), state = running sum: expand, then shrink while `sum ≥ target`, recording each time. Follow-up they love: the O(n log n) prefix-sums + binary-search version. |
| ⊕ Longest Repeating Character Replacement | Budget check: `window_len − max_freq ≤ k`. Subtlety: `max_freq` may go stale and that's *fine* — the answer window never needs to shrink below the best found, so use the never-shrinking variant and say why it's safe. |
| ⊕ Fruit Into Baskets / At Most K Distinct | Budget on `len(counter)`: shrink while distinct count exceeds 2 (or k), deleting keys that hit zero. |
| ⊕ Permutation in String / Find All Anagrams | Shape (a): fixed window of `len(p)` + count array; track how many of the 26 letters currently match so the per-step check is O(1). |
| ⊕ Binary Subarrays With Sum / Count Nice Subarrays | `exactly(k) = atMost(k) − atMost(k − 1)` — §2.5's subtraction, now with a stateful window inside `atMost`. |
| ⊕ Subarrays with K Different Integers | The hard version of the same subtraction, with distinct-count windows. Derive it from LC 795's idea and windows are done. |
| ⊕ Sliding Window Maximum | **Not** plain two pointers — a window *max* isn't O(1)-maintainable with counters; it needs a monotonic deque. Knowing where the window pattern ends is part of knowing the pattern. |

## 2.6 Rotation & string scans (grab-bag from the tag)

| Problem | Key idea |
|---|---|
| ★ Rotating the Box | Per row, scan right→left with a writer at the rightmost free slot: stone `#` falls to the writer; obstacle `*` resets the writer just below it. Then transpose 90°. Pure read/write with gravity. |
| Rotate Array | Reverse the whole array, reverse the first `k % n`, reverse the rest. Three converging reversals, O(1) space. |
| ★ String Compression | Worked in §2.4. |
| Last Substring in Lexicographical Order | Two *candidate* pointers `i < j` with lookahead `k`: compare `s[i+k]` vs `s[j+k]`; tie → `k++`; loser jumps past the entire compared block (`i = max(i + k + 1, j)` / `j += k + 1`), reset `k = 0`. Amortized O(n), no suffix arrays needed. Genuinely hard — attempt only after the rest. |

## 2.7 Remaining Pattern-2 problems

| Problem | Key idea |
|---|---|
| Statistics from a Large Sample | You get `count[0..255]`. Min/max = first/last nonzero; mean via Σ value·count; median = walk cumulative counts to the middle rank(s) — two cursors from both ends works nicely. |
| Partition Labels | Precompute last index of each char; grow the current window's `end = max(end, last[c])`; cut a partition when `i == end`. Greedy window. |
| Magical String | The string generates itself: a read pointer tells you the next run length, a write pointer appends that many alternating 1s/2s. Count 1s among the first n. |
| Friends Of Appropriate Ages | Condition: `0.5·x + 7 < y ≤ x`. Sort ages and window-count per `x` (minus self), or bucket by age (≤ 120). |
| Longest Mountain in Array | One pass tracking `up`/`down` run lengths; reset on flats or a new ascent after descending; record when both > 0. |
| Shortest Subarray to be Removed to Make Array Sorted | Longest sorted prefix `[0..i]` and suffix `[j..n−1]`. Baseline = drop everything outside one of them; then for each prefix end, advance the suffix start until `a[i] ≤ a[j]` and minimize the removed gap. Two monotone pointers over two *pieces of the same array* — a bridge toward Pattern 3. |

## 2.8 Pattern 2 pitfalls

- **`is`, not `==`, for node identity** — it states the intent and is immune to any `__eq__` a node class might define. (LeetCode's `ListNode` defines none, so `==` happens to work — until the day it doesn't.)
- **Guard the fast pointer:** `while fast and fast.next:` covers both odd and even lengths and licenses `fast.next.next` in the body. Test mentally on lists of size 0, 1, 2.
- **Dummy nodes** for anything that might delete/replace the head.
- **DNF asymmetry:** never advance `mid` after swapping with `high` (§1.4).
- **Writer contract first, code second.** State in one sentence what `[0, write)` means; every bug in these problems is a violated contract.
- **Windows need monotone predicates.** Shrinking must only ever help (or only ever hurt) validity. If the predicate isn't monotone in window growth, a plain sliding window is wrong — that's when you reach for `atMost` subtraction or different tools.

---

# Part 3 — Parallel Pointers (two arrays / two lists, one cursor each)

The geometry changes: instead of two pointers on *one* structure, you keep **one cursor per structure** and advance whichever cursor the comparison tells you to. The core skill is writing the *advance rule* — a single `if`/`elif` chain that decides which pointer moves — and proving that every element gets its fair look exactly once.

Almost everything here is O(m + n) time. Sorting first (when inputs aren't sorted) is usually the intended preprocessing, not a hack.

## 3.1 Merging sorted arrays

### ★ Worked: Merge Sorted Array (LC 88)

`nums1` has `m` real elements then `n` empty slots; merge `nums2` (size `n`) into it, in place.

Merging forward overwrites unread `nums1` elements. So merge **backward** — largest first, into the free space at the tail:

```python
def merge(nums1: list[int], m: int, nums2: list[int], n: int) -> None:
    i = m - 1              # last real element of nums1
    j = n - 1              # last element of nums2
    k = m + n - 1          # last slot of the buffer
    while j >= 0:
        if i >= 0 and nums1[i] > nums2[j]:
            nums1[k] = nums1[i]; i -= 1
        else:
            nums1[k] = nums2[j]; j -= 1
        k -= 1
```

**The invariant that makes it safe:** at every step `k = i + j + 1`. The write cursor `k` can only collide with the read cursor `i` when `j = 0`... at which point `k > i` still holds, so **a write can never destroy an unread `nums1` value**. Say this sentence in an interview and the in-place merge is fully justified.

**Why `while j >= 0` alone suffices:** if `nums2` runs out first, the remaining `nums1` prefix is already sorted *and already in position*. If `nums1` runs out first, the `i >= 0` guard makes the copy default to `nums2`. Two loops become one.

Back-filling from the tail is a general trick for "merge/expand in place with free space at the end" — you already met it in Duplicate Zeros (§2.4).

### Breadth table — sorted-array walks

| Problem | Key idea |
|---|---|
| Heaters | Sort both. For each house (ascending), advance the heater pointer while the *next* heater is no farther: `while h + 1 < len(heaters) and abs(heaters[h+1] - house) <= abs(heaters[h] - house): h += 1`. Answer = max over houses of that min distance. Radius = max of mins — a pattern worth naming. |
| Find the Distance Value Between Two Arrays | Sort `arr2`. For each `a` in `arr1`, check no element of `arr2` lies in `[a−d, a+d]` — binary search the insertion point, or sort `arr1` too and walk both with a lagging pointer. |
| ⊕ Assign Cookies | Sort both; the child cursor advances only when the current cookie satisfies it, the cookie cursor always advances. The gentlest greedy parallel walk — still deserves its exchange argument. |
| ⊕ Median of Two Sorted Arrays | The O(m+n) answer is a parallel walk to the middle rank — pure Pattern 3, acceptable at many companies. The expected optimal is binary-search *partition* of the shorter array, O(log min(m, n)): know the walk cold, know the partition exists and roughly how it works. |

## 3.2 Intersections — the pointer-switching trick

### ★ Worked: Intersection of Two Linked Lists (LC 160)

Find the node where two lists merge, O(1) space, without lengths.

```python
def get_intersection_node(headA, headB):
    a, b = headA, headB
    while a is not b:
        a = headB if a is None else a.next
        b = headA if b is None else b.next
    return a
```

**Why it works:** let A's exclusive part have length `a`, B's have `b`, shared tail `c`. Pointer one walks `a + c` then restarts on B; pointer two walks `b + c` then restarts on A. After exactly `a + c + b` steps each, both stand on the intersection node simultaneously — the path lengths equalize because *each pointer walks both exclusive parts once*.

**The no-intersection case terminates too:** with `c = 0`, both pointers hit `None` at step `a + b` together, `a is not b` becomes `None is not None` = `False`, return `None`. The algorithm handles it with zero special-casing — that's the elegance to point out.

**Python note:** `is not` (identity), not `!=`. LeetCode's `ListNode` has no `__eq__`, so `!=` *happens* to compare identity here — but `is not` makes the intent explicit and survives node classes that do define equality. Same story as Floyd's in §2.1.

### ⊕ Worked: Interval List Intersections (LC 986) — advance the earlier end

*Beyond the tag*, and a modern screening staple. Two sorted, internally-disjoint interval lists; return every intersection. A parallel walk with a *new advance rule* worth naming:

```python
def interval_intersection(first, second):
    res = []
    i = j = 0
    while i < len(first) and j < len(second):
        lo = max(first[i][0], second[j][0])
        hi = min(first[i][1], second[j][1])
        if lo <= hi:                       # overlap = [max of starts, min of ends]
            res.append([lo, hi])
        if first[i][1] < second[j][1]:     # the earlier end can't touch anything later
            i += 1
        else:
            j += 1
    return res
```

**Discard argument:** the interval that ends first cannot intersect any *later* interval in the other list — those all start after its end — so retire it. "Advance the earlier end" joins "advance the smaller value" in your advance-rule vocabulary; it reappears across the meeting-rooms/scheduling family.

| Problem | Key idea |
|---|---|
| Intersection of Two Arrays | Sort both, walk two cursors: equal → record + advance both past duplicates; else advance the smaller. (A `HashSet` also works; the two-pointer version is the O(1)-extra-space answer after sort.) |
| Intersection of Two Arrays II | Same walk but *count* multiplicity: equal → emit once, advance both by one. Follow-up they love: if `nums2` is on disk, sort/stream it and keep a count map of the smaller array. |

## 3.3 Subsequence & string matching

The primitive underneath half this section:

```python
def is_subsequence(s: str, t: str) -> bool:   # is s a subsequence of t?
    i = 0
    for c in t:
        if i < len(s) and s[i] == c:
            i += 1
    return i == len(s)
```

Greedy matching is optimal here: matching `s[i]` at the *earliest possible* position in `t` never hurts, because anything a later match could reach, an earlier match can also reach. One sentence, full proof.

| Problem | Key idea |
|---|---|
| ★ Find the Index of the First Occurrence in a String (the artist formerly known as Implement strStr) | Naive two-cursor scan: for each start `i` in `haystack`, walk `j` over `needle`; O(nm) passes. Mention KMP/rolling-hash as the O(n+m) upgrade if asked — but write the naive one first, correctly. |
| Longest Word in Dictionary through Deleting | Run `isSubsequence(word, s)` per candidate; keep the longest, tie-break lexicographically smallest. No sorting needed — just track the best. |
| Long Pressed Name | Cursors `i` (name), `j` (typed): match → both advance; else if `typed[j] == typed[j-1]` → `j++` (a long press); else false. At the end `i` must have consumed all of `name`, and any leftover `typed` must be repeats. Edge: leading garbage (`typed[0] != name[0]`) fails immediately since `j-1` doesn't exist. |
| Longest Uncommon Subsequence II | Sort by length descending; a string is the answer if it's not a subsequence of any *other* string (watch duplicates — a string equal to another disqualifies both). Reuses `isSubsequence` as a subroutine, n² calls. |
| Compare Version Numbers | Two cursors parse integer chunks between dots (skip leading zeros by parsing as `Int`); a missing chunk is 0 — `1.0` == `1`. Compare chunk by chunk. |
| Camelcase Matching | Pointer over pattern: lowercase query chars may be skipped, uppercase must match the pattern exactly. When the pattern is exhausted, the rest of the query must contain no uppercase. |
| Expressive Words | Run-length encode both strings on the fly with two cursors: group chars must match, and either the group lengths are equal, or `s`'s group is ≥ 3 and ≥ word's group. Count words that survive. |
| ⊕ Valid Word Abbreviation | Cursor on `word`, cursor on `abbr`: letters must match; digits parse into a skip count (reject leading zeros!). Famously the highest-frequency screening question at Meta — five minutes to learn, embarrassing to fumble. |
| ⊕ Backspace String Compare | Scan **both strings from the end** with skip counters: a `#` banks a skip, a char either burns a skip or is the next surviving char to compare. Backward scanning turns the O(n)-space stack build into O(1). |

## 3.4 Counting against a sorted anchor

### Worked: Valid Triangle Number (LC 611)

Count triples that can form a triangle. Sort; fix the **largest** side `nums[k]`, then converge `l, r` inside `[0, k)`:

```python
def triangle_number(nums: list[int]) -> int:
    nums.sort()
    count = 0
    for k in range(len(nums) - 1, 1, -1):      # nums[k] = largest side
        l, r = 0, k - 1
        while l < r:
            if nums[l] + nums[r] > nums[k]:
                count += r - l                 # ← the batch-count trick
                r -= 1
            else:
                l += 1
    return count
```

**The `count += r − l` trick:** with `r` fixed, if the *smallest* candidate `nums[l]` already satisfies `nums[l] + nums[r] > nums[k]`, then every index in `(l, r)` does too — that's `r − l` valid pairs claimed in O(1). This is the same batching as LC 1498's `2^(r−l)` (§1.1), and it's the difference between O(n²) and O(n² log n) or worse.

Fixing the **largest** element (not the smallest) is what makes the remaining condition (`a + b > c`) monotone and two-pointerable. When a 3-element condition stalls, try pinning a different role.

### Worked: 3Sum Closest (LC 16)

Same skeleton as 3Sum, but track the best sum instead of collecting triples:

```python
def three_sum_closest(nums: list[int], target: int) -> int:
    nums.sort()
    best = nums[0] + nums[1] + nums[2]
    for i in range(len(nums) - 2):
        l, r = i + 1, len(nums) - 1
        while l < r:
            s = nums[i] + nums[l] + nums[r]
            if abs(s - target) < abs(best - target):
                best = s
            if s < target:
                l += 1
            elif s > target:
                r -= 1
            else:
                return s               # exact hit can't be beaten
    return best
```

No dedup needed — duplicates can't change the best distance, only re-verify it.

## 3.5 Median Finder — two pointers on the value axis

Find Median from Data Stream (LC 295) looks out of place in a two-pointers list until you see the picture: keep the stream split into a **smaller half** and a **larger half**, and the median is pinched between the two *tops*.

```python
import heapq

class MedianFinder:
    def __init__(self):
        self.lo = []          # max-heap via negation: smaller half
        self.hi = []          # min-heap: larger half

    def addNum(self, num: int) -> None:
        heapq.heappush(self.lo, -num)
        heapq.heappush(self.hi, -heapq.heappop(self.lo))       # give hi lo's max
        if len(self.hi) > len(self.lo):
            heapq.heappush(self.lo, -heapq.heappop(self.hi))   # keep len(lo) ∈ {len(hi), len(hi)+1}

    def findMedian(self) -> float:
        if len(self.lo) > len(self.hi):
            return float(-self.lo[0])
        return (-self.lo[0] + self.hi[0]) / 2
```

`heapq` is min-heap only — negating on the way in and out is the standard Python max-heap idiom. Forgetting one of the two negations is the classic slip.

The add-then-rebalance dance (push to `lo`, move its max to `hi`, restore size) is worth memorizing verbatim — it correctly routes an element to either half without any explicit comparison against the current median. O(log n) per insert, O(1) per query.

## 3.6 Meet-in-the-middle — two pointers over exponential halves

When `n ≤ 40` and the task smells like subset-sum (NP-ish), split the array in half, enumerate **all subset sums of each half** (2²⁰ each, not 2⁴⁰), then run two pointers across the two sorted sum-lists.

### Worked: Closest Subsequence Sum (LC 1755)

Minimize `|goal − subsequenceSum|`, `n ≤ 40`, values up to ±10⁷.

```python
def min_abs_difference(nums: list[int], goal: int) -> int:
    n = len(nums)
    a = sorted(subset_sums(nums[: n // 2]))
    b = sorted(subset_sums(nums[n // 2 :]))
    best = float('inf')
    i = 0                     # walks a forward  (small → large)
    j = len(b) - 1            # walks b backward (large → small)
    while i < len(a) and j >= 0:
        s = a[i] + b[j]
        best = min(best, abs(s - goal))
        if s == goal:
            return 0
        if s < goal:
            i += 1            # need bigger
        else:
            j -= 1            # need smaller
    return best

def subset_sums(vals: list[int]) -> list[int]:
    out = [0]
    for v in vals:
        out += [s + v for s in out]    # each element doubles the list
    return out
```

Three things to notice. **(1)** The convergence loop is *exactly* Two Sum II — one array ascending, one descending, chasing a target — just over generated sums instead of input values. **(2)** The `out += [s + v for s in out]` doubling builds all 2^k sums in 2^k appends — each element doubles the list, no bit tricks needed. **(3)** In Java/Kotlin/C++ you'd now audit these sums against fixed-width int limits; Python's arbitrary-precision ints erase that bug class — one less thing to hold in your head mid-derivation.

### ★ Worked: Partition Array Into Two Arrays to Minimize Sum Difference (LC 2035)

Split `2n` elements (`n ≤ 15`) into two halves of **exactly n each**, minimizing the difference of sums. The size constraint is what breaks naive meet-in-the-middle — and grouping by size is what fixes it.

Pick `k` elements from the left half (sum `x`); you must pick exactly `n − k` from the right half (sum `y`). Difference = `|total − 2(x + y)|`, so you want `2y` as close as possible to `total − 2x`.

```python
def minimum_difference(nums: list[int]) -> int:
    n = len(nums) // 2
    total = sum(nums)
    left = [[] for _ in range(n + 1)]      # left[k] = sums of k-subsets of first half
    right = [[] for _ in range(n + 1)]
    for mask in range(1 << n):
        sl = sr = k = 0
        for b in range(n):
            if mask >> b & 1:
                sl += nums[b]
                sr += nums[n + b]
                k += 1
        left[k].append(sl)
        right[k].append(sr)

    best = float('inf')
    for k in range(n + 1):
        a = sorted(left[k])                # pick k from the left half...
        b = sorted(right[n - k])           # ...which forces n − k from the right half
        i, j = 0, len(b) - 1
        while i < len(a) and j >= 0:       # Two Sum II over generated sums, again
            diff = total - 2 * (a[i] + b[j])
            best = min(best, abs(diff))
            if diff > 0:                   # chosen sum too small → grow it
                i += 1
            else:
                j -= 1
    return best
```

**The transferable lesson:** when meet-in-the-middle has a *side constraint* (subset size here), index the precomputed halves **by that constraint** so each pairing only searches compatible partners. Complexity: 2¹⁵ enumeration + per-`k` sorting ≈ 2¹⁵ · 15 — trivial.

A `bisect`-based variant works too (search each left sum against the sorted `right[n − k]`). If you go that way, remember closest-value lookups always have **two** candidates — check the insertion point *and* the slot before it. Forgetting `pos − 1` is the classic bug.

| Problem | Key idea |
|---|---|
| Ways to Split Array Into Three Subarrays | Prefix sums. For each first-cut `i`, valid second cuts `j` form a contiguous range: `lo` = first `j` with `mid ≥ left`, `hi` = last `j` with `right ≥ mid`. Both bounds only move forward as `i` grows → three monotone pointers, O(n). Answer Σ `(hi − lo + 1)`, mod 1e9+7. |
| 3Sum Closest | Worked in §3.4 — the "track best, no dedup needed" variant. |
| Valid Triangle Number | Worked in §3.4 — the `count += r − l` batch. |

## 3.7 Remaining Pattern-3 problems

| Problem | Key idea |
|---|---|
| Shortest Unsorted Continuous Subarray | Left→right pass tracking running max: the *last* index that dips below it is the right boundary. Mirror pass with running min for the left boundary. Two independent sweeps, O(1) space. |
| Most Profit Assigning Work | Sort jobs by difficulty and workers ascending. One pointer over jobs maintains `bestProfitSoFar` as each worker's ability admits more jobs. Classic offline two-array sweep. |
| Largest Merge of Two Strings | Greedy: at each step take the head of the **lexicographically larger remaining suffix** (compare `word1[i:]` vs `word2[j:]` — Python compares strings lexicographically out of the box). Taking from the larger suffix first is provably never worse — exchange argument. |
| Swap Adjacent in LR String | `L` slides left through `X`, `R` slides right. Two cursors skip `X`s: the non-X sequences must match char-for-char, and each matched `L` must satisfy `startIdx ≥ endIdx`, each `R` `startIdx ≤ endIdx`. |

## 3.8 Pattern 3 pitfalls

- **State the advance rule out loud.** "Equal → both, else move the smaller" (intersection), "move the one that helps the target" (2-sum-style). If you can't phrase it in one sentence, the invariant isn't clear yet.
- **Exhaustion handling.** After the shared `while i < m and j < n` loop, one array usually has a tail. Decide *before coding* whether the tail matters (merge: yes; intersection: no; subsequence check: only `s`'s remainder matters).
- **Closest-value binary searches have two candidates** — check the insertion point `pos` *and* `pos − 1`.
- **Identity, not equality, on nodes:** `is` / `is not`.
- **Backward merges need the slack invariant** (`k = i + j + 1`) said explicitly, or the in-place claim is hand-waving.

---

# Part 4 — Split & Merge (divide, then two-pointer the pieces back)

The smallest category — two problems — but the pattern is the skeleton of merge sort, so it punches above its weight in interviews. The shape: **break one structure into two by some rule, then recombine with a parallel-pointer merge (Part 3 skill).**

## 4.1 ★ Worked: Partition List (LC 86)

Stable-partition a linked list around `x`: all `< x` nodes first, order preserved within groups.

Build **two separate chains** with dummy heads, then splice:

```python
def partition(head, x: int):
    before_head = ListNode(0)
    after_head = ListNode(0)
    before, after = before_head, after_head
    cur = head
    while cur:
        if cur.val < x:
            before.next = cur
            before = cur
        else:
            after.next = cur
            after = cur
        cur = cur.next
    after.next = None                  # ← sever the tail. Forget this → cycle.
    before.next = after_head.next
    return before_head.next
```

**The one bug everyone writes:** omitting `after.next = null`. The last node appended to `after` may still point at some earlier node from the original list, silently creating a cycle. *Any* rewiring problem ends with the question "does every chain terminate?"

Note what makes this trivially stable: nodes are appended to each chain in original scan order. Contrast with Sort Colors (§1.4), the *array* partition, where swapping destroys stability. Same task, different structure, different trade-offs — a nice compare-and-contrast to volunteer in an interview.

⊕ The identical two-chain skeleton also solves **Odd Even Linked List** (chains keyed by position parity instead of value) and any other "stable-split a list by a predicate" question. One skeleton, several problems.

## 4.2 ★ Worked: Sort List (LC 148) — merge sort on a linked list

O(n log n) time, and the linked structure makes the merge O(1) extra space (no scratch array, unlike array merge sort).

Three skills you already have, composed: **find-middle** (fast/slow, §2.2) → **recurse** → **merge two sorted lists** (§3.1's advance rule):

```python
def sort_list(head):
    if head is None or head.next is None:      # 0 or 1 node: sorted
        return head
    # Split — fast starts at head.next so slow stops at the LEFT middle
    slow, fast = head, head.next
    while fast and fast.next:
        slow = slow.next
        fast = fast.next.next
    second = slow.next
    slow.next = None                           # sever the halves
    a = sort_list(head)
    b = sort_list(second)
    return merge_two(a, b)

def merge_two(l1, l2):
    dummy = ListNode(0)
    tail = dummy
    while l1 and l2:
        if l1.val <= l2.val:
            tail.next = l1
            l1 = l1.next
        else:
            tail.next = l2
            l2 = l2.next
        tail = tail.next
    tail.next = l1 or l2                       # splice the survivor — O(1), no loop
    return dummy.next
```

**Why `fast = head.next`, not `head`:** on a 2-node list, starting both at `head` leaves `slow` on node 2, splitting into `[1,2] + []` — infinite recursion. Starting `fast` one ahead lands `slow` on the *left* middle, guaranteeing both halves shrink. This is the §2.2 fast-start subtlety with real teeth.

**`<=` in the merge keeps the sort stable** (equal elements keep list order). And if the interviewer pushes on the O(log n) recursion stack: the bottom-up variant merges runs of size 1, 2, 4, … iteratively for true O(1) space — describing it convincingly is usually enough.

## 4.3 The takeaway

Split & Merge isn't a new pointer trick — it's **composition**: fast/slow finds the seam, dummy-headed chains hold the pieces, a parallel-pointer merge reassembles. If Parts 2 and 3 are solid, Part 4 is free. That's also the meta-lesson of the whole taxonomy: the ~90 problems are a small set of invariants wearing different costumes.

---

# Part 5 — Which pattern? A decision walkthrough

Run these questions in order the moment a problem smells like two pointers:

```
Q1. One structure or two?
    Two arrays/lists/strings ......................... Pattern 3 (parallel cursors)
    One ................................................ continue

Q2. Is it a linked list?
    Cycle / middle / k-from-end / reorder ............ Pattern 2 (fast & slow / gap)
    "Split it, then recombine" ....................... Pattern 4 (split & merge)

Q3. Is the array sorted (or can I sort it for free)?
    Pair/triple with a SUM or target condition ....... Pattern 1 (converge from ends)
    Extremes interact (widest, tallest, pair max+min)  Pattern 1

Q4. Palindrome or symmetry growing outward from a point?
    ................................................... ⊕ Diverge from the center (§1.5)

Q5. In-place rewrite? (remove / compact / move / compress)
    Keep-prefix contract ............................. Pattern 2 (read/write pointers)

Q6. Contiguous subarray/substring with a constraint?
    Constraint monotone in window size ............... Pattern 2 (sliding window, §2.5)
    "Exactly k" / bounded-range counting ............. atMost(hi) − atMost(lo−1)

Q7. n ≤ 40 and subset-sum flavored?
    ................................................... Pattern 3 (meet-in-the-middle)

Q8. Value-range search where counting ≤ x is easy?
    ................................................... Binary search the answer +
                                                         two-pointer counter (LC 719)
```

Two refinements worth internalizing:

- **"Sorted" is a hint, not a requirement.** Half of Pattern 1 problems arrive unsorted and expect you to sort first (3Sum, Boats, Triangle Number). The question is whether *order* unlocks a discard argument, not whether the input happens to be ordered.
- **When a converging scan stalls, change what you pin.** Triangle Number stalls if you fix the smallest side, works if you fix the largest. 3Sum fixes one element and converges the other two. The degrees of freedom you *don't* pin must form a monotone condition.

# Part 6 — Cross-cutting pitfalls (all patterns)

**Loop-boundary discipline**

- `while l < r` vs `while l <= r`: use `<` when a pair needs two *distinct* indices; use `<=` when a single leftover element still needs processing (binary-search-like scans). Decide from the invariant, never by testing until it passes.
- `range(a, b)` and slices are **half-open**: `range(0, n - 1)` *excludes* `n − 1`. Off-by-ones hide in the difference between `range(n)` and `range(n - 1)` — both read plausible.
- Every pointer move must be *justified by a discard argument* — "I move `l` because no solution can still use `nums[l]`". If you can't finish that sentence, the move is a guess.

**Arithmetic**

- Python ints never overflow — an entire bug class gone. Keep the habit anyway: note where sums of 10⁹-scale values or 10⁵ × 10⁵ prefix products *would* overflow 32/64-bit ints, because interviewers ask and ports to Java/Kotlin/C++ bite.
- Modular counting (LC 1498, 1712): take mod at every addition, precompute power tables, and never subtract without `+ MOD`.

**Python-specific**

- `is` / `is not` for node identity; `==` invokes `__eq__` when a class defines one.
- Never build strings with `+=` in a loop (O(n²) from immutability) — collect pieces in a list and `''.join(parts)` once at the end.
- `heapq` is min-heap only: push negated values for a max-heap (see Median Finder, §3.5).
- No `?.` safe-call operator: guard chained hops in the loop condition itself — `while fast and fast.next:` licenses every `.next` in the body.
- Tuple swap `a[i], a[j] = a[j], a[i]` — no temp variable, and it reads as the invariant it implements.

**Edge cases to test mentally, every time**

Empty input · single element · two elements · all elements equal · already sorted / reverse sorted · answer at the extreme ends · no valid answer exists · duplicates everywhere. For linked lists: 0, 1, 2 nodes, and cycle-of-one.

# Part 7 — Complexity cheat sheet

| Pattern / technique | Time | Space | Canonical example |
|---|---|---|---|
| Converge from both ends | O(n) (+ O(n log n) sort) | O(1) | Two Sum II, Container |
| ⊕ Expand around center | O(n²) worst | O(1) | Longest Palindromic Substring |
| k-Sum ladder | O(n^(k−1)) | O(1) extra | 3Sum, 4Sum |
| Floyd cycle detection | O(n) | O(1) | LC 141/142/287 |
| Gap technique | O(n), one pass | O(1) | Remove Nth From End |
| Read/write compaction | O(n) | O(1) | Remove Duplicates, String Compression |
| Sliding window (incl. ⊕ stateful) | O(n) amortized | O(1)–O(Σ) | Bounded Maximum, LC 3/76 |
| atMost subtraction | O(n) | O(1) | exactly-k counting |
| Parallel merge/walk | O(m + n) | O(1) | Merge Sorted Array, LC 160 |
| Meet-in-the-middle | O(2^(n/2) · n) | O(2^(n/2)) | LC 1755, 2035 |
| BS-answer + window count | O(n log V) | O(1) | Kth Smallest Pair Distance |
| List merge sort | O(n log n) | O(log n) stack | Sort List |

The amortized argument, once, so you own it: in a sliding window each pointer moves only forward, at most n steps each, so the *total* work is ≤ 2n regardless of how uneven individual iterations are. Any "while inside a for" you write is O(n) iff some monotone quantity (a pointer) never decreases.

# Part 8 — A 4-week plan

Anchors (★) first, then breadth. Re-derive every anchor from a blank editor on day 3 and day 7 after first solving it — recall, not recognition, is the skill under interview pressure.

**Week 1 — Converging (Part 1).** Two Sum II → 3Sum → Reverse String → Valid Palindrome II → Sort Colors → Container → Trapping Rain Water → Next Permutation. Then 6–8 from the §1.1/§1.4 tables. Exit test: write 3Sum with clean dedup, first try, no editor red.

**Week 2 — Fast & slow (Part 2).** Cycle I/II (with the μ + b = kλ derivation on paper) → Reverse Linked List → Remove Nth → Find the Duplicate → Remove Duplicates I/II → String Compression → Bounded Maximum → the ⊕ stateful-window trio: LC 3, LC 76, LC 1004. Exit test: explain *why* the cycle meeting point works to a rubber duck, then code LC 287 and LC 76 in one pass each.

**Week 3 — Parallel + split/merge (Parts 3–4).** Merge Sorted Array → Intersection of Lists → isSubsequence family (3–4 problems) → Triangle Number → 3Sum Closest → Partition List → Sort List. Exit test: Sort List from scratch, including the `fast = head.next` split, no reference.

**Week 4 — Hard + synthesis.** Median Finder → LC 2035 → LC 1755 → Kth Smallest Pair Distance → Last Substring in Lexicographical Order → Shortest Subarray to be Removed. Then sweep Appendix B for unchecked boxes in your weak subcategories.

**Only have one week?** Two Sum II, 3Sum, Trapping Rain Water, Sort Colors, Cycle II, Remove Nth, Remove Duplicates, Bounded Maximum, Longest Substring Without Repeating Characters, Longest Palindromic Substring, Merge Sorted Array, Intersection of Lists, Triangle Number, Sort List. Those fourteen cover every invariant in this guide.

# Part 9 — Interview playbook

**The 30-second opening.** Classify out loud: "Sorted array, pair condition — converging pointers should work; let me state why moving each pointer is safe." Naming the pattern *and the proof obligation* immediately signals depth.

**Narrate invariants, not mechanics.** Weak: "l goes up, r goes down." Strong: "`[0, write)` holds the answer so far; everything in `[read, n)` is unprocessed; the middle is garbage." The second version also debugs itself — any bug is a violated clause.

**Justify every discard.** The interviewer's real question behind "why is this correct?" is the discard argument (§0.2). Practice the one-liner for each anchor: *Two Sum II* — "sum too small means `nums[l]` can't pair with anything, its best partner just failed." *Trapping* — "the smaller wall bounds its own side, so its answer is already known." *Boats* — "if the heaviest can't share with the lightest, it can't share with anyone."

**When stuck, say the recognition checklist aloud.** "It's one array, unsorted, but the condition only involves the max… sorting doesn't break subarray-ness… so maybe window + counting." Interviewers reward visible, structured search — silence reads as flailing.

**Standard escalations to expect.** "Do it in one pass" (gap technique) · "O(1) space" (Floyd instead of HashSet; bottom-up merge instead of recursion) · "What if it's a stream?" (Median Finder's heaps) · "What if k can be huge?" (mod arithmetic, `k %= n`) · "Duplicates?" (dedup rules, `count += r − l` batching).

**Test before declaring done.** Run the two smallest inputs (n = 0, 1), one duplicate-heavy case, and the no-answer case — out loud, tracing pointers. Thirty seconds of this catches the `<`/`<=` class of bug that otherwise costs the round.

---

# Appendix A — Template quick reference

```python
# 1. CONVERGE (sorted, pair target)
l, r = 0, n - 1
while l < r:
    s = a[l] + a[r]
    if s == target:
        return l, r
    if s < target:
        l += 1
    else:
        r -= 1

# 2. FLOYD (cycle detect + entry)
slow = fast = head
while fast and fast.next:
    slow = slow.next
    fast = fast.next.next
    if slow is fast:                   # cycle; now find entry
        p = head
        while p is not slow:
            p = p.next
            slow = slow.next
        return p

# 3. GAP (k-th from end)
lead = lag = dummy
for _ in range(k + 1):
    lead = lead.next
while lead:
    lead = lead.next
    lag = lag.next
# lag.next is the k-th from end

# 4. READ/WRITE (in-place compaction; invariant: [0, write) = answer)
write = 0
for read in range(n):
    if keep(a[read]):
        a[write] = a[read]
        write += 1

# 5. WINDOW (max length under monotone predicate)
left = best = 0
for right in range(n):
    add(a[right])
    while not valid():
        remove(a[left])
        left += 1
    best = max(best, right - left + 1)

# 6. EXACTLY-K COUNT
def at_most(k):
    ...                                # window counting: total += right - left + 1
exactly_k = at_most(k) - at_most(k - 1)

# 7. PARALLEL WALK (two sorted arrays)
i = j = 0
while i < m and j < n:
    if a[i] == b[j]:
        record(); i += 1; j += 1       # hit
    elif a[i] < b[j]:
        i += 1
    else:
        j += 1

# 8. BACKWARD MERGE (in-place, free space at tail)
i, j, k = m - 1, n - 1, m + n - 1
while j >= 0:
    if i >= 0 and a[i] > b[j]:
        a[k] = a[i]; i -= 1
    else:
        a[k] = b[j]; j -= 1
    k -= 1

# 9. LIST MERGE (dummy + tail splice)
dummy = ListNode(0)
tail = dummy
while p and q:
    if p.val <= q.val:
        tail.next = p; p = p.next
    else:
        tail.next = q; q = q.next
    tail = tail.next
tail.next = p or q
```

---

# Appendix B — Full problem checklist (89 tag problems + 24 ⊕ add-ons)

★ = anchor problem for its subcategory: solve these first. Check boxes as you go; revisit anchors from a blank editor on day 3 and day 7.

## Category 1 — Converging pointers (36)

**Pair-sum family**
- [ ] ★ Two Sum II — Input Array Is Sorted — https://leetcode.com/problems/two-sum-ii-input-array-is-sorted/
- [ ] 3Sum — https://leetcode.com/problems/3sum/
- [ ] 4Sum — https://leetcode.com/problems/4sum/
- [ ] Number of Subsequences That Satisfy the Given Sum Condition — https://leetcode.com/problems/number-of-subsequences-that-satisfy-the-given-sum-condition/
- [ ] Two Sum IV — Input Is a BST — https://leetcode.com/problems/two-sum-iv-input-is-a-bst/
- [ ] Sum of Square Numbers — https://leetcode.com/problems/sum-of-square-numbers/
- [ ] Boats to Save People — https://leetcode.com/problems/boats-to-save-people/
- [ ] Minimize Maximum Pair Sum in Array — https://leetcode.com/problems/minimize-maximum-pair-sum-in-array/
- [ ] 3Sum With Multiplicity — https://leetcode.com/problems/3sum-with-multiplicity/

**Trapping water**
- [ ] ★ Trapping Rain Water — https://leetcode.com/problems/trapping-rain-water/
- [ ] Container With Most Water — https://leetcode.com/problems/container-with-most-water/

**Next permutation**
- [ ] ★ Next Permutation — https://leetcode.com/problems/next-permutation/
- [ ] Next Greater Element III — https://leetcode.com/problems/next-greater-element-iii/
- [ ] Minimum Adjacent Swaps to Reach the Kth Smallest Number — https://leetcode.com/problems/minimum-adjacent-swaps-to-reach-the-kth-smallest-number/

**Reversing / swapping**
- [ ] Valid Palindrome — https://leetcode.com/problems/valid-palindrome/
- [ ] ★ Reverse String — https://leetcode.com/problems/reverse-string/
- [ ] Reverse Vowels of a String — https://leetcode.com/problems/reverse-vowels-of-a-string/
- [ ] Valid Palindrome II — https://leetcode.com/problems/valid-palindrome-ii/
- [ ] Reverse Only Letters — https://leetcode.com/problems/reverse-only-letters/
- [ ] Remove Element — https://leetcode.com/problems/remove-element/
- [ ] Sort Colors — https://leetcode.com/problems/sort-colors/
- [ ] Flipping an Image — https://leetcode.com/problems/flipping-an-image/
- [ ] Squares of a Sorted Array — https://leetcode.com/problems/squares-of-a-sorted-array/
- [ ] Sort Array By Parity — https://leetcode.com/problems/sort-array-by-parity/
- [ ] Sort Array By Parity II — https://leetcode.com/problems/sort-array-by-parity-ii/
- [ ] Pancake Sorting — https://leetcode.com/problems/pancake-sorting/
- [ ] Reverse Prefix of Word — https://leetcode.com/problems/reverse-prefix-of-word/
- [ ] Reverse String II — https://leetcode.com/problems/reverse-string-ii/
- [ ] Reverse Words in a String — https://leetcode.com/problems/reverse-words-in-a-string/
- [ ] Reverse Words in a String III — https://leetcode.com/problems/reverse-words-in-a-string-iii/

**Others**
- [ ] Bag of Tokens — https://leetcode.com/problems/bag-of-tokens/
- [ ] DI String Match — https://leetcode.com/problems/di-string-match/
- [ ] Minimum Length of String After Deleting Similar Ends — https://leetcode.com/problems/minimum-length-of-string-after-deleting-similar-ends/
- [ ] Sentence Similarity III — https://leetcode.com/problems/sentence-similarity-iii/
- [ ] Find K Closest Elements — https://leetcode.com/problems/find-k-closest-elements/
- [ ] Shortest Distance to a Character — https://leetcode.com/problems/shortest-distance-to-a-character/

## Category 2 — Fast & slow pointers (28)

**Linked list operations**
- [ ] ★ Linked List Cycle — https://leetcode.com/problems/linked-list-cycle/
- [ ] Linked List Cycle II — https://leetcode.com/problems/linked-list-cycle-ii/
- [ ] Remove Nth Node From End of List — https://leetcode.com/problems/remove-nth-node-from-end-of-list/
- [ ] Rotate List — https://leetcode.com/problems/rotate-list/
- [ ] Reorder List — https://leetcode.com/problems/reorder-list/
- [ ] Palindrome Linked List — https://leetcode.com/problems/palindrome-linked-list/

**Cyclic detection**
- [ ] ★ Find the Duplicate Number — https://leetcode.com/problems/find-the-duplicate-number/
- [ ] Circular Array Loop — https://leetcode.com/problems/circular-array-loop/

**Sliding window / caterpillar**
- [ ] ★ Number of Subarrays with Bounded Maximum — https://leetcode.com/problems/number-of-subarrays-with-bounded-maximum/
- [ ] Find K-th Smallest Pair Distance — https://leetcode.com/problems/find-k-th-smallest-pair-distance/
- [ ] Moving Stones Until Consecutive II — https://leetcode.com/problems/moving-stones-until-consecutive-ii/
- [ ] Count Pairs of Nodes — https://leetcode.com/problems/count-pairs-of-nodes/
- [ ] Count Binary Substrings — https://leetcode.com/problems/count-binary-substrings/
- [ ] K-diff Pairs in an Array — https://leetcode.com/problems/k-diff-pairs-in-an-array/

**Rotation**
- [ ] ★ Rotating the Box — https://leetcode.com/problems/rotating-the-box/
- [ ] Rotate Array — https://leetcode.com/problems/rotate-array/

**String**
- [ ] ★ String Compression — https://leetcode.com/problems/string-compression/
- [ ] Last Substring in Lexicographical Order — https://leetcode.com/problems/last-substring-in-lexicographical-order/

**Remove duplicates**
- [ ] ★ Remove Duplicates from Sorted Array — https://leetcode.com/problems/remove-duplicates-from-sorted-array/
- [ ] Remove Duplicates from Sorted Array II — https://leetcode.com/problems/remove-duplicates-from-sorted-array-ii/
- [ ] Remove Duplicates from Sorted List II — https://leetcode.com/problems/remove-duplicates-from-sorted-list-ii/
- [ ] Duplicate Zeros — https://leetcode.com/problems/duplicate-zeros/

**Others**
- [ ] Statistics from a Large Sample — https://leetcode.com/problems/statistics-from-a-large-sample/
- [ ] Partition Labels — https://leetcode.com/problems/partition-labels/
- [ ] Magical String — https://leetcode.com/problems/magical-string/
- [ ] Friends Of Appropriate Ages — https://leetcode.com/problems/friends-of-appropriate-ages/
- [ ] Longest Mountain in Array — https://leetcode.com/problems/longest-mountain-in-array/
- [ ] Shortest Subarray to be Removed to Make Array Sorted — https://leetcode.com/problems/shortest-subarray-to-be-removed-to-make-array-sorted/

## Category 3 — Parallel pointers over two arrays / lists (23)

**Sorted arrays**
- [ ] ★ Merge Sorted Array — https://leetcode.com/problems/merge-sorted-array/
- [ ] Heaters — https://leetcode.com/problems/heaters/
- [ ] Find the Distance Value Between Two Arrays — https://leetcode.com/problems/find-the-distance-value-between-two-arrays/

**Intersections / LCA-like**
- [ ] ★ Intersection of Two Linked Lists — https://leetcode.com/problems/intersection-of-two-linked-lists/
- [ ] Intersection of Two Arrays — https://leetcode.com/problems/intersection-of-two-arrays/
- [ ] Intersection of Two Arrays II — https://leetcode.com/problems/intersection-of-two-arrays-ii/

**Substring / subsequence matching**
- [ ] ★ Find the Index of the First Occurrence in a String (Implement strStr) — https://leetcode.com/problems/implement-strstr/
- [ ] Longest Word in Dictionary through Deleting — https://leetcode.com/problems/longest-word-in-dictionary-through-deleting/
- [ ] Long Pressed Name — https://leetcode.com/problems/long-pressed-name/
- [ ] Longest Uncommon Subsequence II — https://leetcode.com/problems/longest-uncommon-subsequence-ii/
- [ ] Compare Version Numbers — https://leetcode.com/problems/compare-version-numbers/
- [ ] Camelcase Matching — https://leetcode.com/problems/camelcase-matching/
- [ ] Expressive Words — https://leetcode.com/problems/expressive-words/

**Median finder**
- [ ] ★ Find Median from Data Stream — https://leetcode.com/problems/find-median-from-data-stream/

**Meet-in-the-middle / binary search**
- [ ] ★ Partition Array Into Two Arrays to Minimize Sum Difference — https://leetcode.com/problems/partition-array-into-two-arrays-to-minimize-sum-difference/
- [ ] Closest Subsequence Sum — https://leetcode.com/problems/closest-subsequence-sum/
- [ ] Ways to Split Array Into Three Subarrays — https://leetcode.com/problems/ways-to-split-array-into-three-subarrays/
- [ ] 3Sum Closest — https://leetcode.com/problems/3sum-closest/
- [ ] Valid Triangle Number — https://leetcode.com/problems/valid-triangle-number/

**Others**
- [ ] Shortest Unsorted Continuous Subarray — https://leetcode.com/problems/shortest-unsorted-continuous-subarray/
- [ ] Most Profit Assigning Work — https://leetcode.com/problems/most-profit-assigning-work/
- [ ] Largest Merge of Two Strings — https://leetcode.com/problems/largest-merge-of-two-strings/
- [ ] Swap Adjacent in LR String — https://leetcode.com/problems/swap-adjacent-in-lr-string/

## Category 4 — Split & merge (2)

- [ ] ★ Partition List — https://leetcode.com/problems/partition-list/
- [ ] ★ Sort List — https://leetcode.com/problems/sort-list/

## ⊕ Beyond the tag — cross-validated interview add-ons (24)

These don't appear in the community tag list, but cross-checking against the standard interview canon (Blind 75 / NeetCode 150-style sets and company-frequency staples) shows they are the highest-frequency two-pointer questions missing from it. Deliberately left out as rare outliers (the ~5–10%): monotonic-stack hybrids beyond Sliding Window Maximum, premium one-offs like One Edit Distance / 3Sum Smaller, Push Dominoes, and exotic string scans.

**Stateful windows (§2.5 ⊕)**
- [ ] Longest Substring Without Repeating Characters — https://leetcode.com/problems/longest-substring-without-repeating-characters/
- [ ] Minimum Window Substring — https://leetcode.com/problems/minimum-window-substring/
- [ ] Max Consecutive Ones III — https://leetcode.com/problems/max-consecutive-ones-iii/
- [ ] Minimum Size Subarray Sum — https://leetcode.com/problems/minimum-size-subarray-sum/
- [ ] Longest Repeating Character Replacement — https://leetcode.com/problems/longest-repeating-character-replacement/
- [ ] Fruit Into Baskets — https://leetcode.com/problems/fruit-into-baskets/
- [ ] Permutation in String — https://leetcode.com/problems/permutation-in-string/
- [ ] Find All Anagrams in a String — https://leetcode.com/problems/find-all-anagrams-in-a-string/
- [ ] Binary Subarrays With Sum — https://leetcode.com/problems/binary-subarrays-with-sum/
- [ ] Count Number of Nice Subarrays — https://leetcode.com/problems/count-number-of-nice-subarrays/
- [ ] Subarrays with K Different Integers — https://leetcode.com/problems/subarrays-with-k-different-integers/
- [ ] Sliding Window Maximum (boundary awareness: monotonic deque) — https://leetcode.com/problems/sliding-window-maximum/

**Expand around center (§1.5 ⊕)**
- [ ] Longest Palindromic Substring — https://leetcode.com/problems/longest-palindromic-substring/
- [ ] Palindromic Substrings — https://leetcode.com/problems/palindromic-substrings/

**Linked-list primitives & implicit graphs (§2.2–§2.3 ⊕)**
- [ ] Reverse Linked List — https://leetcode.com/problems/reverse-linked-list/
- [ ] Reverse Nodes in k-Group — https://leetcode.com/problems/reverse-nodes-in-k-group/
- [ ] Odd Even Linked List — https://leetcode.com/problems/odd-even-linked-list/
- [ ] Happy Number — https://leetcode.com/problems/happy-number/

**Parallel-walk add-ons (§3 ⊕)**
- [ ] Interval List Intersections — https://leetcode.com/problems/interval-list-intersections/
- [ ] Median of Two Sorted Arrays — https://leetcode.com/problems/median-of-two-sorted-arrays/
- [ ] Valid Word Abbreviation — https://leetcode.com/problems/valid-word-abbreviation/
- [ ] Backspace String Compare — https://leetcode.com/problems/backspace-string-compare/
- [ ] Assign Cookies — https://leetcode.com/problems/assign-cookies/

**Converging partition (§1.4 ⊕)**
- [ ] Kth Largest Element in an Array (quickselect) — https://leetcode.com/problems/kth-largest-element-in-an-array/

---

*Built for Python-first interview prep. Anchors → invariants → breadth. Good hunting.*
