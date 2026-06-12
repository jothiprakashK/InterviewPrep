# DSA Kotlin Solution Outlines, Early 2026

Companion to `android_kotlin_interview_question_bank_early_2026.md`.

This sheet turns the DSA question bank into interview-rehearsal notes. For Google-style rounds, practice explaining the brute force first if needed, then the invariant that makes the optimal approach correct, then code in Kotlin with clean edge-case handling.

## Kotlin DSA Toolkit

```kotlin
import java.util.PriorityQueue
import java.util.ArrayDeque

data class ListNode(var value: Int, var next: ListNode? = null)
data class TreeNode(var value: Int, var left: TreeNode? = null, var right: TreeNode? = null)
```

Common snippets:

```kotlin
val minHeap = PriorityQueue<Int>()
val maxHeap = PriorityQueue<Int>(compareByDescending { it })
val queue: ArrayDeque<Int> = ArrayDeque()
val directions = intArrayOf(0, 1, 0, -1, 0)
```

Kotlin traps:

- `ArrayDeque` from Java is fine for queues/stacks; avoid `MutableList.removeAt(0)` in loops.
- `IntArray` avoids boxing for large numeric arrays.
- Use `mutableMapOf<K, Int>()` for counts; `map[key] = (map[key] ?: 0) + 1`.
- Use `Long` when sums/products can overflow `Int`.
- Recursive DFS can overflow for deep graphs/trees; mention iterative alternative if input is large.

## Arrays, Hash Maps, Prefix Sums

| Problem | Pattern | Kotlin cue | Complexity |
| --- | --- | --- | --- |
| Two Sum | Store value -> index while scanning; for each x look for target - x. | `val seen = mutableMapOf<Int, Int>()` | O(n) time, O(n) space |
| Contains Duplicate | Insert into set; duplicate when add fails or value already present. | `if (!seen.add(x)) return true` | O(n), O(n) |
| Valid Anagram | Count chars in first, decrement using second. | `IntArray(26)` if lowercase; map otherwise | O(n), O(1) for fixed alphabet |
| Group Anagrams | Canonical key by sorted chars or char-count signature. | `word.toCharArray().also { it.sort() }.concatToString()` | O(n*k log k) or O(n*k) |
| Top K Frequent Elements | Count then heap of size k or bucket by frequency. | `PriorityQueue<Pair<Int, Int>>(compareBy { it.second })` | O(n log k) heap, O(n) bucket |
| Top K users by message volume | Aggregate words/messages per user, then use sort or size-k min-heap. | `data class UserCount(val user: String, val words: Int)` | O(n log k) heap or O(n log n) sort |
| Product of Array Except Self | Prefix pass then suffix pass; no division. | `val ans = IntArray(nums.size) { 1 }` | O(n), O(1) extra excluding answer |
| Subarray Sum Equals K | Prefix sum count map; count previous sum-k. | `counts[prefix] = ...` | O(n), O(n) |
| Maximum Subarray | Kadane: best ending here vs restart at current. | Track `current` and `best`. | O(n), O(1) |
| Longest Consecutive Sequence | Set; start only at numbers without predecessor. | `if (x - 1 !in set)` | O(n), O(n) |

Interview invariant examples:

- Two Sum: every valid pair is found when the second member is scanned because the first is already in `seen`.
- Prefix sum: subarray `i..j` sums to k when `prefix[j] - prefix[i-1] == k`.
- Kadane: `current` is the best subarray that must end at this index.

## Two Pointers and Sliding Window

| Problem | Pattern | Kotlin cue | Complexity |
| --- | --- | --- | --- |
| Valid Palindrome | Move inward, skipping non-alphanumeric if needed. | `left++`, `right--` | O(n), O(1) |
| 3Sum | Sort; fix i; two pointers for remaining target; skip duplicates. | `nums.sort()` on `IntArray` | O(n^2), O(1) extra |
| Container With Most Water | Two pointers; move smaller height inward. | `best = maxOf(best, area)` | O(n), O(1) |
| Trapping Rain Water | Two pointers with leftMax/rightMax. | Move side with smaller max. | O(n), O(1) |
| Longest Substring Without Repeating Characters | Sliding window with last seen index or set. | `left = maxOf(left, last[c] + 1)` | O(n), O(min(n, alphabet)) |
| Longest Repeating Character Replacement | Window, max frequency, allow `window - maxFreq <= k`. | `IntArray(26)` | O(n), O(1) |
| Minimum Window Substring | Expand to satisfy counts, shrink while valid. | Two maps/arrays and `formed` count. | O(n), O(alphabet) |

Key explanation:

- Sliding window works when adding/removing from a contiguous region lets you maintain a validity condition incrementally.
- For 3Sum, sorting gives duplicate control and monotonic pointer movement.

## Binary Search and Intervals

| Problem | Pattern | Kotlin cue | Complexity |
| --- | --- | --- | --- |
| Binary Search | Maintain inclusive or half-open bounds consistently. | `while (lo <= hi)` | O(log n), O(1) |
| Search in Rotated Sorted Array | One half is sorted; decide whether target lies there. | Compare `nums[lo] <= nums[mid]`. | O(log n), O(1) |
| Find Minimum in Rotated Sorted Array | Compare mid to right; min is in unsorted side. | `if (nums[mid] > nums[hi]) lo = mid + 1 else hi = mid` | O(log n), O(1) |
| Koko Eating Bananas | Binary search answer speed; feasibility by total hours. | `hours += (pile + speed - 1) / speed` | O(n log maxPile), O(1) |
| Merge Intervals | Sort by start, merge overlapping with last. | `intervals.sortBy { it[0] }` | O(n log n), O(n) |
| Insert Interval | Add before, merge overlaps, add after. | Three-phase scan. | O(n), O(n) |
| Non-overlapping Intervals | Sort by end; greedily keep earliest-ending interval. | Count removals when start < prevEnd. | O(n log n), O(1) |
| Meeting Rooms II | Sort starts/ends or min-heap end times. | `PriorityQueue<Int>()` | O(n log n), O(n) |
| Availability from schedules | Normalize busy intervals, sort/merge, return gaps inside working bounds. | Represent as `data class Interval(val start: Int, val end: Int)`. | O(n log n), O(n) |

Binary search interview cue:

> I am not searching for an index in every case; sometimes I am searching the smallest feasible answer.

## Linked Lists

| Problem | Pattern | Kotlin cue | Complexity |
| --- | --- | --- | --- |
| Reverse Linked List | Iterative prev/current/next. | `var prev: ListNode? = null` | O(n), O(1) |
| Detect Cycle | Floyd slow/fast pointers. | `slow = slow?.next; fast = fast?.next?.next` | O(n), O(1) |
| Merge Two Sorted Lists | Dummy head, append smaller node. | `val dummy = ListNode(0)` | O(n+m), O(1) |
| Remove Nth From End | Dummy + fast n steps ahead + slow. | Handles removing head. | O(n), O(1) |
| Reorder List | Find middle, reverse second half, merge alternating. | Split before reverse. | O(n), O(1) |
| Merge K Sorted Lists | Min-heap by node value or divide and conquer. | `PriorityQueue<ListNode>(compareBy { it.value })` | O(N log k), O(k) |

Core reverse:

```kotlin
fun reverse(head: ListNode?): ListNode? {
    var prev: ListNode? = null
    var cur = head
    while (cur != null) {
        val next = cur.next
        cur.next = prev
        prev = cur
        cur = next
    }
    return prev
}
```

## Stack, Queue, and Monotonic Structures

| Problem | Pattern | Kotlin cue | Complexity |
| --- | --- | --- | --- |
| Valid Parentheses | Push openings; closing must match top. | `ArrayDeque<Char>()` | O(n), O(n) |
| Min Stack | Keep stack of value/min-so-far pairs or separate min stack. | `data class Entry(val value: Int, val min: Int)` | O(1) ops |
| Daily Temperatures | Monotonic decreasing stack of indices. | While current warmer, pop and set distance. | O(n), O(n) |
| Evaluate RPN | Stack operands; apply operator to last two. | Beware operand order for `-` and `/`. | O(n), O(n) |
| Sliding Window Maximum | Monotonic deque of indices. | Remove out-of-window from front. | O(n), O(k) |

Invariant:

- Monotonic stack/deque stores candidates that have not yet found a better next element.

## Trees

| Problem | Pattern | Kotlin cue | Complexity |
| --- | --- | --- | --- |
| Max Depth | DFS returns `1 + max(left, right)`. | Base null -> 0. | O(n), O(h) |
| Invert Tree | Swap left/right recursively or BFS. | `val tmp = node.left` | O(n), O(h) |
| Validate BST | DFS with low/high bounds. | Use `Long?` bounds for Int extremes. | O(n), O(h) |
| Level Order | BFS queue by level size. | `repeat(queue.size) { ... }` | O(n), O(w) |
| Lowest Common Ancestor BST | Use BST ordering; move left/right. | For binary tree, recurse both sides. | O(h), O(1) for BST iterative |
| Diameter | DFS height; update best with left+right. | Return height, mutate `best`. | O(n), O(h) |
| Construct Tree from Traversals | Preorder root, inorder index map splits left/right. | Map value -> inorder index. | O(n), O(n) |
| Serialize/Deserialize | Preorder with null markers or BFS. | Use `StringBuilder`, queue/tokens. | O(n), O(n) |
| Binary Tree Maximum Path Sum | DFS max gain; global best through node. | Gain cannot be negative. | O(n), O(h) |
| Subtree of Another Tree | Match at each node, or serialize with markers. | Recursive `sameTree`. | O(n*m) simple |
| Kth Smallest in BST | Inorder traversal count. | Iterative stack avoids recursion. | O(h+k), O(h) |

Core DFS pattern:

```kotlin
fun maxDepth(root: TreeNode?): Int {
    if (root == null) return 0
    return 1 + maxOf(maxDepth(root.left), maxDepth(root.right))
}
```

## Graphs and Grids

| Problem | Pattern | Kotlin cue | Complexity |
| --- | --- | --- | --- |
| Number of Islands | DFS/BFS flood fill over grid. | Mutate visited or separate BooleanArray. | O(mn), O(mn) worst stack/queue |
| Clone Graph | DFS/BFS with original -> clone map. | `mutableMapOf<Node, Node>()` | O(V+E), O(V) |
| Rotting Oranges | Multi-source BFS by minutes. | Enqueue all rotten first. | O(mn), O(mn) |
| Pacific Atlantic Water Flow | Reverse DFS/BFS from oceans using non-decreasing heights. | Intersect reachable sets. | O(mn), O(mn) |
| Course Schedule | Topological sort via indegree or DFS colors. | Queue nodes with indegree 0. | O(V+E), O(V+E) |
| Alien Dictionary | Build char graph from adjacent words; topo sort. | Detect invalid prefix case. | O(total chars + edges) |
| Graph Valid Tree | Union find or DFS: connected and edges == n-1. | `if (edges.size != n - 1) return false` | O(V+E) |
| Connected Components | Union find or DFS over adjacency. | Count roots or visited starts. | O(V+E) |
| Shortest Path in Grid | BFS for unweighted grid. | Store row/col/distance. | O(mn), O(mn) |
| Dijkstra | Min-heap by distance; relax edges. | Skip stale heap entries. | O((V+E) log V) |

Grid BFS skeleton:

```kotlin
fun bfs(grid: Array<IntArray>, startRow: Int, startCol: Int): Int {
    val rows = grid.size
    val cols = grid[0].size
    val seen = Array(rows) { BooleanArray(cols) }
    val queue: ArrayDeque<Pair<Int, Int>> = ArrayDeque()
    queue.add(startRow to startCol)
    seen[startRow][startCol] = true
    var count = 0

    while (queue.isNotEmpty()) {
        val (row, col) = queue.removeFirst()
        count++
        val dirs = intArrayOf(0, 1, 0, -1, 0)
        for (i in 0 until 4) {
            val nr = row + dirs[i]
            val nc = col + dirs[i + 1]
            if (nr in 0 until rows && nc in 0 until cols && !seen[nr][nc]) {
                seen[nr][nc] = true
                queue.add(nr to nc)
            }
        }
    }
    return count
}
```

## Heap and Priority Queue

| Problem | Pattern | Kotlin cue | Complexity |
| --- | --- | --- | --- |
| Kth Largest Element | Min-heap size k or quickselect. | `PriorityQueue<Int>()` | O(n log k), O(k) |
| K Closest Points | Max-heap size k by distance, or sort. | Compare squared distance. | O(n log k), O(k) |
| Find Median from Data Stream | Max-heap lower half, min-heap upper half. | Rebalance sizes. | O(log n) add, O(1) median |
| Task Scheduler | Count frequencies; greedy formula or max-heap simulation. | Formula: idle slots based on max frequency. | O(n), O(1) for alphabet |

Median invariant:

- Lower heap has same size as upper or one extra.
- Every lower value <= every upper value.

## Trie

| Problem | Pattern | Kotlin cue | Complexity |
| --- | --- | --- | --- |
| Implement Trie | Node with children map/array and terminal flag. | `Array<TrieNode?>(26) { null }` for lowercase. | O(length) ops |
| Add and Search Word | Trie + DFS for `.` wildcard. | Recurse over children on dot. | O(26^dots * length) worst |
| Word Search II | Trie of words + DFS board pruning. | Mark visited in-place; collect terminal words. | O(mn * 4^L) worst, pruned |

Trie node:

```kotlin
class TrieNode {
    val children = mutableMapOf<Char, TrieNode>()
    var word: String? = null
}
```

## Union Find

| Problem | Pattern | Kotlin cue | Complexity |
| --- | --- | --- | --- |
| Number of Connected Components | Union each edge; count successful root merges. | Parent and rank arrays. | Near O(E alpha V) |
| Graph Valid Tree | Edges == n-1 and all unions succeed. | Cycle if union returns false. | Near O(E alpha V) |
| Accounts Merge | Union emails belonging to same account. | Map email -> id/name. | Near O(n alpha n) plus sorting |

Core union find:

```kotlin
class UnionFind(size: Int) {
    private val parent = IntArray(size) { it }
    private val rank = IntArray(size)

    fun find(x: Int): Int {
        if (parent[x] != x) parent[x] = find(parent[x])
        return parent[x]
    }

    fun union(a: Int, b: Int): Boolean {
        var ra = find(a)
        var rb = find(b)
        if (ra == rb) return false
        if (rank[ra] < rank[rb]) {
            val tmp = ra
            ra = rb
            rb = tmp
        }
        parent[rb] = ra
        if (rank[ra] == rank[rb]) rank[ra]++
        return true
    }
}
```

## Backtracking

| Problem | Pattern | Kotlin cue | Complexity |
| --- | --- | --- | --- |
| Permutations | Choose unused element, recurse, unchoose. | `BooleanArray(nums.size)` | O(n*n!), O(n) path |
| Subsets | At each index include/exclude, or append from start loop. | Add `path.toList()`. | O(n*2^n), O(n) path |
| Combination Sum | Recurse with same index allowed; sort optional. | Stop when remaining < 0. | Exponential |
| Word Search | DFS from each cell with visited marking. | Temporarily replace char or BooleanArray. | O(mn*4^L) |

Backtracking template:

```kotlin
fun subsets(nums: IntArray): List<List<Int>> {
    val result = mutableListOf<List<Int>>()
    val path = mutableListOf<Int>()

    fun dfs(index: Int) {
        if (index == nums.size) {
            result.add(path.toList())
            return
        }
        dfs(index + 1)
        path.add(nums[index])
        dfs(index + 1)
        path.removeAt(path.lastIndex)
    }

    dfs(0)
    return result
}
```

## Dynamic Programming

| Problem | Pattern | Kotlin cue | Complexity |
| --- | --- | --- | --- |
| Climbing Stairs | Fibonacci recurrence. | Two variables. | O(n), O(1) |
| House Robber | At each house: rob or skip. | `prev2`, `prev1`. | O(n), O(1) |
| House Robber II | Circular: max of rob range excluding first or last. | Helper over index range. | O(n), O(1) |
| Coin Change | `dp[amount] = min coins`; initialize infinity. | `IntArray(amount + 1) { amount + 1 }` | O(amount * coins), O(amount) |
| Longest Increasing Subsequence | Patience sorting tails. | Binary search insert position. | O(n log n), O(n) |
| Word Break | DP over prefix; check dictionary words. | `BooleanArray(s.length + 1)` | O(n^2) typical |
| Unique Paths | Grid DP; ways from top/left. | One-dimensional DP. | O(mn), O(n) |
| Decode Ways | DP with one/two digit validity. | Watch leading zero. | O(n), O(1) |
| Jump Game | Greedy farthest reachable. | `if (i > farthest) return false` | O(n), O(1) |
| Combination Sum | Backtracking, sometimes listed under DP. | Reuse index to allow same number. | Exponential |

DP explanation:

- Define state.
- Define transition.
- Define base case.
- Define iteration order.
- State complexity.

Coin Change skeleton:

```kotlin
fun coinChange(coins: IntArray, amount: Int): Int {
    val inf = amount + 1
    val dp = IntArray(amount + 1) { inf }
    dp[0] = 0

    for (value in 1..amount) {
        for (coin in coins) {
            if (value >= coin) {
                dp[value] = minOf(dp[value], dp[value - coin] + 1)
            }
        }
    }

    return if (dp[amount] == inf) -1 else dp[amount]
}
```

## Design Problems

| Problem | Pattern | Kotlin cue | Complexity |
| --- | --- | --- | --- |
| LRU Cache | Hash map + doubly linked list, or LinkedHashMap if allowed. | Android domain cache can use `LinkedHashMap(accessOrder=true)`. | O(1) get/put |
| Time Based Key-Value Store | Map key -> sorted list of timestamp/value; binary search. | `data class Entry(val time: Int, val value: String)` | O(log n) get |
| RandomizedSet | Array list + value->index map; remove by swapping last. | `MutableList<Int>` and `MutableMap<Int, Int>`. | O(1) average |
| Hit Counter | Queue timestamps or circular buckets. | Remove hits older than 300 sec. | O(n) cleanup or O(1) buckets |

RandomizedSet invariant:

- Map always stores the current index of each value in the list.
- Removing swaps target with last so list deletion is O(1).

## Matrix, Bit, and Math

| Problem | Pattern | Kotlin cue | Complexity |
| --- | --- | --- | --- |
| Spiral Matrix | Maintain top/bottom/left/right boundaries. | Shrink after each direction. | O(mn), O(1) |
| Set Matrix Zeroes | Use first row/col as markers. | Track first row/col zero separately. | O(mn), O(1) |
| Rotate Image | Transpose then reverse rows, or layer-by-layer cycle. | In-place swaps. | O(n^2), O(1) |
| Search 2D Matrix | Treat as flattened sorted array. | `row = mid / cols`, `col = mid % cols`. | O(log mn), O(1) |
| Smallest number in matrix | If unsorted, scan every cell; if row/column sorted, exploit ordering only after clarifying. | Guard empty matrix before indexing. | O(mn) unsorted, O(1) space |
| Single Number | XOR all numbers. | `ans = ans xor x` | O(n), O(1) |
| Counting Bits | `dp[i] = dp[i shr 1] + (i and 1)`. | `IntArray(n + 1)` | O(n), O(n) |
| Reverse Bits | Shift result and consume input bits. | Use unsigned shift if needed. | O(32), O(1) |
| Missing Number | XOR or sum formula. | Beware overflow; XOR is safe. | O(n), O(1) |
| Pow(x, n) | Fast exponentiation; handle negative n using Long. | Convert exponent to `Long`. | O(log n), O(1) |
| Random Pick With Weight | Prefix sums + binary search random target. | Use `Random.nextInt(total) + 1`. | O(log n) pick |

## Google-Style Interview Checklist

Before coding:

- Restate input/output.
- Clarify constraints and duplicates/nulls/empty cases.
- Give brute force if optimal is not immediate.
- Name the pattern.

While coding:

- Use simple names: `left`, `right`, `count`, `seen`, `queue`, `visited`.
- Keep invariants visible in code structure.
- Avoid overusing Kotlin one-liners when loops are clearer.

Before final answer:

- Walk one normal case and one edge case.
- State time and space.
- Mention how the approach changes if constraints change.
