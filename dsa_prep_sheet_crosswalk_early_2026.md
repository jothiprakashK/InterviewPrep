# DSA Prep Sheet Crosswalk, Early 2026

Companion to `android_kotlin_interview_question_bank_early_2026.md`, `android_kotlin_interview_question_bank_early_2026.csv`, `dsa_kotlin_solution_outlines_early_2026.md`, and `dsa_source_precision_audit_early_2026.md`.

Purpose: map the 25 DSA pattern rows in the main bank to the prep-sheet families used as evidence: Google recruiter guidance, Google Careers SWE prep, public Android-prep reports, visible Glassdoor prompt families, GFG Google archive, Striver SDE Sheet, Blind 75 / Grind 75, and NeetCode-style pattern practice.

This is a crosswalk, not a claim that every listed problem was asked in the Android domain round. For Google-style prep, patterns matter more than memorized problem titles.

## Source Snapshot

| Evidence ID | Source | Public detail verified | How it is used |
| --- | --- | --- | --- |
| E001 | Recruiter packet | Recruiter prep identified DSA fundamentals as part of the broader loop. | Keeps DSA practice in the plan despite the Android-domain focus. |
| E002 | Google Careers SWE prep | Official Google prep guidance emphasizes coding, data structures, algorithms, and communication. | Supports solving in a real interview style: clarify, code, test, explain complexity. |
| E020 | Reddit Google Android prep thread | Public Android candidate thread includes round breakdown plus a concrete DSA practice list. | Strengthens selected DSA rows beyond generic prep-sheet support. |
| E022 | GFG Google practice archive | Google-tagged archive was reachable but dynamic problem details were limited through crawler output. | Supports weighting arrays, strings, linked lists, and common DSA topic pressure. |
| E023 | Striver SDE Sheet | Public page shows 191 problems and categories including arrays, linked lists, greedy, recursion/backtracking, binary search, heaps, stack/queue, strings, trees, graphs, DP, and trie. | Used as broad topic coverage cross-check. |
| E024 | Blind 75 / Grind 75 | Public page explains Blind 75/Grind 75 background and exposes a multi-week practice schedule with many named high-yield problems. | Used for high-yield problem selection and sequencing. |
| E025 | NeetCode practice index | Public page is mostly dynamic through crawler output. | Used as pattern-taxonomy cross-check, not as copied problem text. |
| E029 | Glassdoor Google Android Software Engineer page | Public page visible on 2026-06-12 exposes limited prompt families around top-k users/message counts, schedule availability, and smallest number in a matrix. | Used only for `DSA-001`, `DSA-006`, and `DSA-021`; hidden/sign-in-gated rows are not inferred. |

## Crosswalk

| Bank ID | Pattern | Representative named problems | Prep-sheet/source families |
| --- | --- | --- | --- |
| `DSA-001` | Arrays/hash map | Two Sum, Contains Duplicate, Valid Anagram, Group Anagrams, Top K Frequent Elements, Top K users by message volume | Blind/Grind, NeetCode, Striver arrays/strings, GFG Google archive, Reddit Android prep list, Glassdoor visible prompt |
| `DSA-002` | Arrays/prefix | Product of Array Except Self, Subarray Sum Equals K, Maximum Subarray | Blind/Grind, NeetCode, Striver arrays, Google prep, Reddit Android prep list |
| `DSA-003` | Two pointers | Valid Palindrome, 3Sum, Container With Most Water, Trapping Rain Water | Blind/Grind, NeetCode, Striver arrays/strings, Reddit Android prep list |
| `DSA-004` | Sliding window | Longest Substring Without Repeating Characters, Longest Repeating Character Replacement, Minimum Window Substring | Blind/Grind, NeetCode, Striver strings, Reddit Android prep list |
| `DSA-005` | Binary search | Binary Search, Search in Rotated Sorted Array, Find Minimum in Rotated Sorted Array, Koko Eating Bananas | Blind/Grind, NeetCode, Striver binary search, Reddit Android prep list |
| `DSA-006` | Intervals | Merge Intervals, Insert Interval, Non-overlapping Intervals, Meeting Rooms II, availability from people schedules | Blind/Grind, NeetCode, Striver arrays/greedy, Reddit Android prep list, Glassdoor visible prompt |
| `DSA-007` | Linked list | Reverse Linked List, Detect Cycle, Merge Two Lists, Remove Nth From End, Reorder List | Blind/Grind, NeetCode, Striver linked-list sections, GFG archive weighting, Reddit Android prep list |
| `DSA-008` | Stack/queue | Valid Parentheses, Min Stack, Daily Temperatures, Evaluate RPN, Sliding Window Maximum | Blind/Grind, NeetCode, Striver stack/queue |
| `DSA-009` | Trees DFS/BFS | Max Depth, Invert Tree, Validate BST, Level Order, LCA, Diameter | Blind/Grind, NeetCode, Striver binary tree/BST, Reddit Android prep list |
| `DSA-010` | Trees advanced | Construct Tree from Traversals, Serialize/Deserialize, Binary Tree Maximum Path Sum | Blind/Grind, NeetCode, Striver binary tree advanced |
| `DSA-011` | Graph traversal | Number of Islands, Clone Graph, Rotting Oranges, Pacific Atlantic Water Flow | Blind/Grind, NeetCode, Striver graph |
| `DSA-012` | Graph topology | Course Schedule, Alien Dictionary, topological sort | Blind/Grind, NeetCode, Striver graph |
| `DSA-013` | Shortest path | Dijkstra, BFS shortest path in unweighted grid, A* conceptually | Striver graph, NeetCode graph patterns, Google prep breadth |
| `DSA-014` | Heap/priority queue | Kth Largest, K Closest Points, Merge K Sorted Lists, Find Median from Data Stream | Blind/Grind, NeetCode, Striver heaps |
| `DSA-015` | Trie | Implement Trie, Word Search II, Add and Search Word | Blind/Grind, NeetCode, Striver trie |
| `DSA-016` | Union find | Connected Components, Graph Valid Tree, Accounts Merge | Blind/Grind optional/premium-style graph set, NeetCode, Striver graph |
| `DSA-017` | Backtracking | Permutations, Subsets, Combination Sum, Word Search | Blind/Grind DP/backtracking week, NeetCode, Striver recursion/backtracking |
| `DSA-018` | Dynamic programming | Climbing Stairs, House Robber, Coin Change, LIS, Word Break, Unique Paths | Blind/Grind week 5, NeetCode DP, Striver DP |
| `DSA-019` | Greedy | Jump Game, Gas Station, Task Scheduler, Partition Labels | Blind/Grind, NeetCode, Striver greedy |
| `DSA-020` | Design | LRU Cache, Time Based Key-Value Store, RandomizedSet, Hit Counter | Reddit Android prep list, Android machine-coding overlap, NeetCode-style design taxonomy; Blind/Striver support is broad data-structure fluency rather than crawler-visible exact design rows |
| `DSA-021` | Matrix | Spiral Matrix, Set Matrix Zeroes, Rotate Image, Search 2D Matrix, smallest number in a matrix | Blind/Grind matrix/data-structures week, NeetCode, Striver arrays/matrix, Glassdoor visible prompt |
| `DSA-022` | Bit manipulation | Single Number, Counting Bits, Reverse Bits, Missing Number | Blind/Grind, NeetCode, Striver misc/arrays |
| `DSA-023` | Math/probability | Pow(x,n), Random Pick With Weight, combinatorics basics | GFG Android Core fast-power signal via `MCD-024`, NeetCode-style math taxonomy, broader prep-list coverage |
| `DSA-024` | Complexity | Big-O, average/worst case, amortized time, memory complexity | Google Careers prep, recruiter packet, all coding sheets, Reddit Android prep list |
| `DSA-025` | Implementation fluency | HashMap basics, BFS/DFS, comparator sorting, priority queue usage in Kotlin | Recruiter packet, Google Careers prep, all coding sheets |

## Priority Interpretation

For exact-vs-category source strength, see `dsa_source_precision_audit_early_2026.md`. That audit marks `DSA-013`, `DSA-020`, `DSA-022`, `DSA-023`, and `DSA-025` as useful but weaker than the rows with direct public prep-list, Glassdoor-visible, or exact named-problem support.

High priority:

- `DSA-001` to `DSA-012`
- `DSA-014`
- `DSA-017` to `DSA-018`
- `DSA-024` to `DSA-025`

These are the patterns most likely to appear as a standard Google coding interview or as a small coding component inside a mobile-domain prompt.

Medium priority:

- `DSA-013`
- `DSA-015` to `DSA-016`
- `DSA-019` to `DSA-023`

These round out coverage, especially if the loop includes a separate DSA round.

## Kotlin-Specific Execution Notes

- Arrays: prefer `IntArray` for large numeric inputs to avoid boxing.
- Maps: use `mutableMapOf<K, Int>()` for counts; avoid double lookup where clarity allows.
- Queues/stacks: use `java.util.ArrayDeque`; avoid `MutableList.removeAt(0)` in loops.
- Heaps: use `PriorityQueue<T>(compareBy { ... })` or `compareByDescending`.
- Sorting: use `sortBy`, `sortedWith(compareBy<T> { ... }.thenBy { ... })`, or explicit comparator when needed.
- Recursion: mention stack depth risk for deep trees/graphs; know iterative DFS/BFS.
- Overflow: use `Long` for prefix sums, products, and midpoint calculations where needed.

## 10-Day DSA Pass For This Android Loop

| Day | Focus | Rows | Output |
| ---: | --- | --- | --- |
| 1 | Hash maps, arrays, prefix sums | `DSA-001`, `DSA-002` | Solve 5 easy/medium; explain invariants. |
| 2 | Two pointers and sliding window | `DSA-003`, `DSA-004` | Solve 4 medium; write window condition aloud. |
| 3 | Binary search and intervals | `DSA-005`, `DSA-006` | Solve 4; include answer-space binary search. |
| 4 | Linked lists and stacks | `DSA-007`, `DSA-008` | Solve 5; avoid pointer panic. |
| 5 | Trees | `DSA-009`, `DSA-010` | Solve DFS/BFS plus one advanced tree problem. |
| 6 | Graphs | `DSA-011`, `DSA-012`, `DSA-013` | Solve islands, topo sort, shortest-path grid. |
| 7 | Heaps, trie, union find | `DSA-014`, `DSA-015`, `DSA-016` | Solve one from each; know when each structure fits. |
| 8 | Backtracking and DP | `DSA-017`, `DSA-018` | Solve permutations/subsets plus coin change or word break. |
| 9 | Greedy, design, matrix, bit/math | `DSA-019` to `DSA-023` | Touch every lower-frequency pattern. |
| 10 | Interview simulation | `DSA-024`, `DSA-025` | 2 timed mediums in Kotlin, with complexity and test walkthrough. |

## Completion Criteria

You are ready enough for the DSA part when:

- You can solve one medium in 25-35 minutes in Kotlin.
- You can explain brute force, optimized invariant, complexity, and edge cases.
- You can write BFS/DFS, binary search, heap usage, sorting comparator, and map counting without lookup.
- You can recover after a wrong first idea by naming the violated invariant.
- You can connect `MCD-018`, `MCD-020`, `MCD-023`, and `MCD-024` back to DSA patterns under mobile-domain pressure.
