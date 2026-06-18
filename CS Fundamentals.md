# 03 — CS Fundamentals Question Bank

⭐ = very frequently asked · ➜ = follow-up chain · 💻 = expect to code/whiteboard it · (parentheses) = the point being probed

Part A is the DSA problem list organized by pattern — these are the named problems that recur across LeetCode/Glassdoor/company loops (Blind 75 / NeetCode 150 / Striver overlap marked by frequency stars). Part B covers OOP/LLD, OS, DBMS, Networking, and Java/JVM theory rounds.

---

# PART A — DSA, Pattern by Pattern

## A1. Complexity & Foundations

1. ⭐ Big-O / Ω / Θ — define; analyze nested loops, halving loops (log n), recursion via recurrence (Master theorem recognition).
2. ⭐ Amortized analysis — ArrayList/`ArrayList` growth doubling ⭐ why append is O(1) amortized ➜ same idea in HashMap resize.
3. Space complexity incl. recursion stack ⭐ (DFS depth question), in-place definition.
4. ⭐ "Sort is O(n log n) lower bound — why?" (comparison model, decision tree) ➜ how counting/radix beat it (non-comparison).

## A2. Arrays & Strings — Two Pointers / Sliding Window / Prefix

1. ⭐⭐ Two Sum 💻 (hash map one-pass) ➜ Two Sum II sorted (two pointers) ➜ 3Sum ⭐⭐ 💻 (sort + pointers + dedup) ➜ 4Sum / 3Sum closest.
2. ⭐ Container With Most Water 💻; Trapping Rain Water ⭐ (two-pointer or prefix-max) — senior favorite.
3. ⭐⭐ Best Time to Buy/Sell Stock I 💻 (min-so-far) ➜ II (greedy) ➜ with cooldown/fee (DP bridge).
4. ⭐⭐ Maximum Subarray (Kadane) 💻 ➜ return the subarray itself ➜ max product subarray ⭐ (track min too).
5. ⭐⭐ Sliding window set: Longest Substring Without Repeating Characters ⭐⭐ 💻, Minimum Window Substring ⭐ 💻 (need/have counts), Longest Repeating Character Replacement, Max Consecutive Ones III, Permutation in String / Find All Anagrams ⭐, Sliding Window Maximum ⭐ (monotonic deque 💻), fixed-size max-sum warmup.
6. ⭐ Prefix sums: Subarray Sum Equals K ⭐⭐ 💻 (prefix + hashmap — explain why sliding window fails with negatives ⭐), Range Sum Query (immutable/2D), Product of Array Except Self ⭐ 💻 (prefix×suffix, O(1) extra), Continuous Subarray Sum (mod trick).
7. ⭐ In-place array surgery: Move Zeroes 💻, Remove Duplicates from Sorted Array 💻, Rotate Array ⭐ (triple reverse 💻), Sort Colors ⭐ (Dutch national flag 💻), Merge Sorted Array from the end ⭐ 💻.
8. Matrix: Spiral Order ⭐ 💻, Rotate Image ⭐ 💻 (transpose+reverse), Set Matrix Zeroes ⭐ (O(1) marker rows), Search a 2D Matrix I/II ⭐ (staircase 💻).
9. ⭐ Strings: Valid Anagram 💻, Group Anagrams ⭐ 💻 (sorted-key vs count-key), Valid Palindrome (+ II one-delete ⭐), Longest Common Prefix 💻, String to Integer atoi (edge-case drill 💻), Implement strStr ➜ KMP recognition ⭐ (failure function idea, rarely full code), Longest Palindromic Substring ⭐ 💻 (expand around center) ➜ Palindromic Substrings count, String Compression 💻, Roman↔Integer 💻, Reverse Words in a String 💻, zigzag conversion (less common), isomorphic strings / word pattern 💻, first unique character 💻, Rabin–Karp rolling hash recognition ➜ where hashing beats KMP (multiple patterns).
10. Intervals cluster ⭐⭐ (own mini-pattern): Merge Intervals ⭐⭐ 💻, Insert Interval 💻, Non-overlapping Intervals (min removals — greedy by end ⭐ prove it), Meeting Rooms I (can attend) ➜ Meeting Rooms II ⭐⭐ 💻 (min-heap or chronological sweep — both expected), Employee Free Time (senior).

## A3. Hashing

1. ⭐⭐ HashMap internals — array of buckets, hash → index (hash spreading/`(n-1)&hash`), collision via chaining ➜ Java 8 treeification at threshold 8 ⭐ (why red-black beyond 8, back to list at 6), load factor 0.75 ⭐ why, resize/rehash cost ➜ "what makes a good hashCode" ⭐ + equals/hashCode contract (full statement 💻 implement both for a Point class).
2. ⭐ HashMap vs LinkedHashMap (insertion/access order ➜ LRU hook ⭐) vs TreeMap (red-black, sorted, O(log n), floor/ceiling ops); HashSet internals (backed by map).
3. ⭐ Why must keys be immutable in practice (mutated key lost in wrong bucket — predict-the-bug question 💻).
4. Concurrent access: HashMap infinite-loop legend (pre-8 resize race, now data-loss) ➜ ConcurrentHashMap approach (CAS + synchronized bins, no global lock ⭐ vs Hashtable).
5. ⭐ Problems: Contains Duplicate 💻, Two Sum (again, as hashing canonical), Longest Consecutive Sequence ⭐⭐ 💻 (set + only-start-of-run trick), Top K Frequent Elements ⭐ 💻 (heap vs bucket sort O(n) ⭐ both), Valid Sudoku 💻, Encode/Decode Strings (length-prefix design ⭐), Subarray Sum Equals K (re-listed — hashing canonical), Insert Delete GetRandom O(1) ⭐ 💻 (array + map swap-remove design), First Missing Positive ⭐ (index-as-hash trick, O(1) space — senior), LFU cache recognition (senior follow-up to LRU).

## A4. Linked Lists

1. ⭐⭐ Reverse Linked List 💻 iterative AND recursive (asked verbatim everywhere) ➜ Reverse Nodes in k-Group ⭐ (hard variant, senior) ➜ Reverse between positions m..n 💻.
2. ⭐⭐ Detect cycle (Floyd tortoise/hare) 💻 ➜ find cycle start ⭐ (the math — be able to derive why 💻) ➜ why two pointers must meet (relative speed argument).
3. ⭐⭐ Merge Two Sorted Lists 💻 ➜ Merge K Sorted Lists ⭐⭐ (heap O(N log k) vs divide-and-conquer — compare 💻 heap version).
4. ⭐ Middle of list (slow/fast) 💻, Remove Nth From End (one pass, gap pointers 💻), Palindrome Linked List ⭐ 💻 (middle + reverse second half + restore discussion), Intersection of Two Lists ⭐ (length-align or pointer-switch trick), Delete node given only that node (value-copy trick), Odd-Even list 💻, Swap Nodes in Pairs 💻, Remove duplicates (sorted) 💻, Partition list, Sort List ⭐ (merge sort on list O(1) space discussion 💻 senior), Rotate List, Reorder List ⭐ 💻 (middle+reverse+merge — composite drill), Add Two Numbers ⭐ 💻 (+ follow-up: digits in forward order ➜ stack), Copy List with Random Pointer ⭐⭐ 💻 (interleaving O(1) trick vs hashmap — both), Flatten multilevel list 💻.
5. ⭐⭐ LRU Cache 💻💻 (HashMap + doubly-linked list, every op O(1)) — THE most-asked design-coding hybrid; be able to write it in ~15 min cold, then discuss `LinkedHashMap(accessOrder=true)` shortcut ⭐ and thread-safety follow-up ➜ LFU cache (senior stretch).
6. Dummy/sentinel node technique ⭐ articulate when/why (uniform head handling).

## A5. Stacks, Queues & Monotonic Structures

1. ⭐⭐ Valid Parentheses 💻 (warmup everywhere) ➜ Min Remove to Make Valid 💻 ➜ Longest Valid Parentheses (hard, stack or DP — senior).
2. ⭐ Min Stack 💻 (O(1) getMin — pair stack or delta trick ⭐ discuss both), Implement Queue using Stacks 💻 (amortized analysis ⭐ articulate) ➜ Stack using Queues.
3. ⭐⭐ Monotonic stack family: Next Greater Element I/II (circular 💻), Daily Temperatures ⭐ 💻, Largest Rectangle in Histogram ⭐⭐ 💻 (the canonical hard — sentinel trick) ➜ Maximal Rectangle (matrix reduction to histogram ⭐ senior), Online Stock Span 💻, Remove K Digits 💻 (greedy + monotonic), Sum of Subarray Minimums (contribution counting — senior).
4. Evaluate Reverse Polish Notation 💻, Basic Calculator I/II ⭐ (sign/stack state machine 💻 — string+stack composite, common at Booking/Atlassian-style loops), Decode String ⭐ 💻 (nested k[encoded], two stacks), Simplify Path 💻, Asteroid Collision 💻, Backspace String Compare (O(1) space pointer variant ⭐).
5. Deque problems: Sliding Window Maximum (re-listed ⭐ monotonic deque canonical), design circular queue/deque 💻 (ring buffer — head/tail/size arithmetic ⭐ ties to ArrayDeque internals).

## A6. Trees & BSTs

1. ⭐⭐ Traversals — recursive trivially, then ITERATIVE inorder ⭐ 💻 (explicit stack — very common), iterative preorder 💻, iterative postorder (two-stack/reverse trick), Morris traversal recognition (O(1) space, senior) ➜ level order BFS ⭐⭐ 💻 ➜ zigzag ⭐ 💻 ➜ level averages/right-side view ⭐ 💻 (per-level last node) ➜ vertical order (senior, sort/BFS+cols).
2. ⭐⭐ Recursion drills: Max Depth 💻, Same Tree 💻, Invert Tree ⭐ 💻 (the meme classic), Symmetric Tree 💻, Subtree of Another Tree ⭐ 💻, Merge Two Trees 💻, Path Sum I/II 💻 ➜ Path Sum III (prefix-sum-on-tree ⭐ senior).
3. ⭐⭐ Diameter of Binary Tree 💻 (height side-channel pattern ⭐ — articulate "return one thing, update another") ➜ same skeleton: Balanced Tree check 💻, Longest Univalue Path, Binary Tree Maximum Path Sum ⭐⭐ (hard canonical 💻 — negative pruning).
4. ⭐⭐ Lowest Common Ancestor — binary tree version 💻 (the recursive left/right logic — explain why it works) ➜ BST version ⭐ (value-guided O(h)) ➜ with parent pointers (intersection-style).
5. ⭐⭐ BST toolbox: Validate BST 💻 (min/max bounds ⭐ — the classic wrong-answer is node-vs-child only), Kth Smallest ⭐ 💻 (inorder early-stop ➜ follow-up: frequent inserts? — augment counts), Insert/Delete in BST 💻 (delete's three cases ⭐), Search, floor/ceil, inorder successor ⭐ 💻 (two cases), Convert Sorted Array → height-balanced BST 💻, Trim BST, Two Sum in BST, Recover BST (swapped pair via inorder — senior), range sum of BST 💻.
6. ⭐⭐ Serialize/Deserialize Binary Tree 💻 (preorder + null markers — design-flavored, very common) ➜ serialize BST more compactly ⭐ (bounds reconstruction, no nulls — why BST helps).
7. ⭐ Construct tree from preorder+inorder ⭐ 💻 (index map, recursion bounds) ➜ from inorder+postorder; Flatten tree to linked list ⭐ 💻 (reverse-preorder trick); Populate next right pointers (O(1) space level-walk ⭐); Count Complete Tree Nodes (log² trick — senior); All Nodes Distance K (tree→graph conversion ⭐ pattern); boundary traversal (Indian-loop favorite 💻); count good nodes 💻; house robber III (tree DP bridge ⭐).
8. ⭐ Theory checks: full/complete/perfect/balanced definitions, why BST ops are O(h) and h's range (log n .. n ➜ motivates AVL/red-black ⭐ rotation idea at recognition level — "how does HashMap's treeified bin stay balanced"), B-tree vs BST ⭐ why databases use B+ trees (fan-out, disk pages — bridges to DBMS section), heap vs BST ⭐ (when each).
9. Tries 💻 — Implement Trie (insert/search/startsWith) ⭐⭐ full code, Word Search II ⭐ (trie + DFS pruning — hard canonical), Design Add & Search Words (wildcard DFS 💻), Longest Word in Dictionary, Replace Words; autocomplete design bridge ⭐ (trie + top-k — reappears in system design).

## A7. Heaps / Priority Queues

1. ⭐ Heap internals — array representation (parent/child index math ⭐ 💻 derive), sift-up/down, build-heap O(n) ⭐ (why not n log n — be able to argue), binary heap vs `PriorityQueue` (no decrease-key ⭐ workaround: lazy deletion).
2. ⭐⭐ Kth Largest Element ⭐⭐ 💻 (min-heap of k vs quickselect ⭐ average O(n) — compare, code quickselect partition) ➜ Kth Largest in a Stream (design 💻), K Closest Points ⭐ 💻, Top K Frequent (re-listed), K closest in sorted array (heap vs binary-search+pointers ⭐).
3. ⭐⭐ Find Median from Data Stream 💻 (two-heap balance ⭐ — invariants articulated) ➜ follow-ups: 99% in [0,100] (counting), sliding-window median (recognition).
4. ⭐ Merge K Sorted Lists/Arrays (re-listed — heap canonical), Task Scheduler ⭐ 💻 (max-heap + cooldown math or formula), Reorganize String 💻 (greedy max-heap), Hand of Straights 💻, Last Stone Weight 💻, Meeting Rooms II (re-listed), Single-threaded CPU / process scheduling sims 💻 (sort + heap — also OS-flavored), Ugly Number II (heap or DP pointers).
5. ⭐ Heapsort — in-place mechanics, why O(n log n) worst-case but quicksort still wins in practice (cache locality ⭐, constants) — sorting-theory bridge.

## A8. Graphs

1. ⭐⭐ Representations — adjacency list vs matrix (space/op tradeoffs ⭐), building from edge list 💻 (the 2-min setup you must do fast); directed/undirected/weighted; degree.
2. ⭐⭐ BFS & DFS 💻 both, iterative DFS with stack ⭐, visited-set discipline, connected components count 💻, time/space O(V+E) ⭐ articulate.
3. ⭐⭐ Grid-graph family: Number of Islands ⭐⭐⭐ 💻 (THE most-asked graph problem) ➜ Max Area of Island 💻, Flood Fill 💻, Surrounded Regions (border-first trick ⭐), Pacific Atlantic Water Flow ⭐ (reverse-BFS from oceans), Rotting Oranges ⭐⭐ 💻 (multi-source BFS canonical), 01 Matrix 💻, Shortest Path in Binary Matrix 💻 (BFS=shortest in unweighted ⭐ articulate why), Walls and Gates, Word Search ⭐ 💻 (DFS+backtrack on grid), Island Perimeter 💻, Count Sub-Islands.
4. ⭐⭐ Topological sort — Kahn's BFS in-degree 💻 AND DFS post-order 💻 (both expected) ➜ Course Schedule I (cycle detection ⭐⭐) ➜ Course Schedule II (order output) ⭐ 💻 ➜ Alien Dictionary ⭐ (build-graph-from-constraints, hard canonical) ➜ Minimum Height Trees (leaf-peeling — senior), build-order problems (Gradle/module dependency framing — Android-relevant ⭐).
5. ⭐ Cycle detection — undirected (DFS+parent or union-find 💻) vs directed (colors/rec-stack 💻 ⭐ articulate the difference and why parent-trick fails on directed).
6. ⭐⭐ Union-Find 💻 full implementation (path compression + union by rank ⭐, near-O(1) amortized — name inverse Ackermann at recognition) ➜ Number of Connected Components, Graph Valid Tree ⭐ (n-1 edges + connected), Redundant Connection 💻, Accounts Merge ⭐ (strings→DSU mapping), Most Stones Removed (senior).
7. ⭐ Shortest paths: Dijkstra 💻 (lazy-deletion PQ version ⭐ — code it; why no negative edges ⭐ articulate) ➜ Network Delay Time 💻, Path With Minimum Effort (binary-search hybrid ⭐), Cheapest Flights Within K Stops ⭐ (Bellman-Ford k-rounds or modified BFS — why plain Dijkstra fails ⭐) ➜ Bellman-Ford idea (neg edges, V-1 relaxations), Floyd-Warshall recognition (all-pairs DP); A* recognition (heuristic — maps/games framing).
8. ⭐ MST recognition tier: Kruskal (sort+DSU 💻 — natural after union-find) / Prim (PQ) ➜ Min Cost to Connect All Points 💻 — asked at infra-flavored loops.
9. ⭐ Bipartite check 💻 (BFS 2-coloring ⭐ odd-cycle connection) ➜ Possible Bipartition; Is Graph Bipartite ⭐.
10. ⭐ Word Ladder ⭐⭐ 💻 (BFS on implicit graph, wildcard-bucket neighbor trick ⭐) ➜ bidirectional BFS (senior optimization, articulate the win) ➜ Word Ladder II (path reconstruction — hard); Open the Lock 💻 (same shape); Minimum Genetic Mutation.
11. Clone Graph ⭐ 💻 (hashmap old→new + BFS/DFS), Evaluate Division (weighted DSU or DFS ⭐ senior), Find Eventual Safe States (reverse graph/colors), Reconstruct Itinerary (Hierholzer recognition — senior), Tarjan/bridges recognition only (Critical Connections — senior infra loops).

## A9. Backtracking

1. ⭐⭐ The template ⭐ articulate it cold (choose → explore → unchoose); pruning; complexity honesty (exponential, branch×depth).
2. ⭐⭐ Subsets 💻 ➜ Subsets II (dedup: sort + skip-same-level ⭐ articulate the skip condition) ➜ Permutations ⭐⭐ 💻 ➜ Permutations II (used[] + dedup) ➜ Combinations 💻 ➜ Combination Sum ⭐⭐ 💻 (reuse allowed — start index nuance) ➜ Combination Sum II (no reuse + dedup ⭐ the both-tricks composite) ➜ Combination Sum III.
3. ⭐ Letter Combinations of Phone Number ⭐ 💻 (clean-code check), Generate Parentheses ⭐⭐ 💻 (open/close invariants), Palindrome Partitioning ⭐ 💻 (+ precomputed palindrome table optimization), Word Search (re-listed), Restore IP Addresses 💻, Splitting a String Into Descending Values, Word Break II (backtrack + memo ⭐ senior).
4. ⭐ N-Queens ⭐ 💻 (column/diag sets — the canonical "explain your state encoding") ➜ N-Queens II count; Sudoku Solver ⭐ (constraint propagation discussion, code if time — senior), Knight's tour recognition.
5. Combinatorial-design bridges: generate all valid schedules/assignments (interviewer-invented variants — recognize the subsets/permutations skeleton ⭐).

## A10. Dynamic Programming

1. ⭐⭐ Method articulation expected: identify state → recurrence → base cases → order/memoize → space-optimize ⭐ (the "how do you approach DP" meta-question) ➜ memoization vs tabulation tradeoffs ⭐.
2. ⭐⭐ 1-D ladder: Climbing Stairs ⭐⭐ 💻 (→ Fibonacci space-opt) ➜ Min Cost Climbing Stairs 💻 ➜ House Robber ⭐⭐ 💻 ➜ House Robber II (circular — two-pass trick ⭐) ➜ Decode Ways ⭐ 💻 (edge cases: '0' ⭐) ➜ Jump Game I ⭐ (greedy reach — know it's greedy-beats-DP ⭐) ➜ Jump Game II (greedy BFS-layers 💻).
3. ⭐⭐ Knapsack family — 0/1 knapsack 💻 (2D → 1D rolling, REVERSE iteration ⭐⭐ why — the most common DP follow-up) ➜ Partition Equal Subset Sum ⭐⭐ 💻 (subset-sum reduction) ➜ Target Sum ⭐ (offset/transform to subset-sum) ➜ unbounded: Coin Change ⭐⭐ 💻 (min coins; why forward iteration here ⭐ contrast with 0/1) ➜ Coin Change II ⭐ 💻 (count combinations — loop-order matters: combinations vs permutations ⭐⭐ articulate) ➜ Perfect Squares 💻, Rod Cutting (CLRS classic), Ones and Zeroes (2-dim knapsack — senior).
4. ⭐⭐ LIS ⭐⭐ 💻 O(n²) then patience/binary-search O(n log n) ⭐ (explain tails array semantics — why it's not the LIS itself) ➜ Number of LIS, Russian Doll Envelopes (sort trick + LIS ⭐ senior), Maximum Sum Increasing Subsequence.
5. ⭐⭐ Two-string grid family: LCS ⭐⭐ 💻 (the canonical 2-D — recurrence cold) ➜ Edit Distance ⭐⭐ 💻 ➜ Delete Operation for Two Strings, Min ASCII Delete Sum ➜ Distinct Subsequences (hard), Interleaving String (senior), Shortest Common Supersequence recognition ➜ Longest Palindromic Subsequence ⭐ (LCS with reverse trick 💻) ➜ Longest Palindromic Substring (re-listed — substring≠subsequence ⭐ articulate).
6. ⭐ Word Break ⭐⭐ 💻 (dict DP, the string-DP canonical), Palindrome Partitioning II min cuts (senior), Regular Expression Matching / Wildcard Matching (hard tier — FAANG-style loops ⭐ at least the recurrence).
7. ⭐ Grid DP: Unique Paths ⭐⭐ 💻 (+ combinatorics alt ⭐) ➜ Unique Paths II (obstacles), Minimum Path Sum ⭐ 💻, Triangle 💻 (bottom-up elegance), Maximal Square ⭐ 💻 (min-of-three recurrence), Dungeon Game (reverse DP — senior), Cherry Pickup recognition.
8. ⭐ Stocks as state-machine DP ⭐ (hold/empty states unify all variants) — with cooldown 💻, with fee 💻, at-most-k transactions (senior); articulate the state diagram.
9. ⭐ Sequence/interval DP seniors: Burst Balloons (interval DP canonical — hard), Matrix Chain Multiplication (CLRS/Indian-loop classic ⭐ 💻 recurrence), Stone Game family (game DP/minimax recognition ➜ Predict the Winner 💻), Egg Drop ⭐ (the famous puzzle — DP + binary-search optimization, at least O(k·n²) version), Partition Array for Max Sum.
10. ⭐ Counting/probability DP: Climbing-stairs variants with step sets, Dice Roll target sum 💻, Knight Probability (senior), Decode Ways II recognition.
11. Bitmask DP recognition tier (TSP, assignment problems — senior infra loops); digit DP recognition (rare).
12. ⭐ "Greedy or DP?" meta-question — exchange argument vs optimal substructure with overlapping subproblems; give one example each where the other fails (coin change with arbitrary denominations breaks greedy ⭐ canonical).

## A11. Greedy

1. ⭐ Activity selection / Non-overlapping Intervals (re-listed — earliest-end proof sketch ⭐), Merge/insert intervals (re-listed).
2. ⭐ Jump Game I/II (re-listed — greedy canonical), Gas Station ⭐ 💻 (total-vs-tank reset argument — prove it), Candy 💻 (two passes), Assign Cookies 💻, Lemonade Change 💻.
3. ⭐ Partition Labels ⭐ 💻 (last-occurrence window), Task Scheduler (re-listed), Reorganize String (re-listed), Hand of Straights (re-listed), Valid Parenthesis String (min/max open ⭐ elegant greedy), Boats to Save People 💻 (sort+two-pointer), Two City Scheduling 💻 (delta-sort argument), Minimum Number of Arrows (intervals re-skin).
4. Huffman coding recognition ⭐ (greedy + heap — ties to compression theory question), fractional knapsack (greedy works — contrast 0/1 ⭐).

## A12. Binary Search

1. ⭐⭐ The bug-free template 💻 — lo/hi/mid conventions, `lo + (hi-lo)/2` overflow ⭐, loop-invariant articulation, leftmost/rightmost variants (Find First & Last Position ⭐⭐ 💻).
2. ⭐⭐ Rotated sorted array: Search in Rotated Sorted Array ⭐⭐ 💻 (which half is sorted logic) ➜ with duplicates II (worst-case O(n) ⭐ why) ➜ Find Minimum in Rotated Array ⭐ 💻 ➜ how many rotations.
3. ⭐⭐ Binary search on ANSWER space ⭐ (the pattern interviewers love): Koko Eating Bananas ⭐ 💻, Ship Packages in D Days 💻, Split Array Largest Sum (senior), Minimize Max Distance to Gas Station recognition, Allocate Books / Painter's Partition (Indian-loop classics ⭐ 💻), Square Root 💻 / Pow(x,n) ⭐ 💻 (fast exponentiation, negative n edge).
4. ⭐ Median of Two Sorted Arrays ⭐ (the famous hard — partition argument; at minimum explain the O(log(min(m,n))) idea, code if senior), Kth element of two sorted arrays.
5. Search 2D Matrix (re-listed), Peak Element ⭐ 💻 (why binary search works on unsorted — neighbor argument), First Bad Version 💻, Search Insert Position 💻, Arranging Coins, Time-Based Key-Value Store ⭐ 💻 (design + binary search composite), Random Pick with Weight (prefix + bsearch 💻).

## A13. Sorting

1. ⭐⭐ Quicksort 💻 — Lomuto vs Hoare partition (code one cold ⭐), worst case O(n²) when/why ⭐ (sorted input + bad pivot ➜ randomized/median-of-three fix), in-place, NOT stable ⭐ why.
2. ⭐⭐ Mergesort 💻 — code merge cold, O(n) extra space (➜ on linked lists O(1) extra ⭐ re-listed), stable ⭐, external-sort bridge ("sort 100GB with 1GB RAM" ⭐ k-way merge — recurring senior question).
3. ⭐ Heapsort (re-listed), Insertion/selection/bubble — when insertion sort wins ⭐ (small n, nearly-sorted ➜ why TimSort uses it).
4. ⭐ What does your language actually use? — Java/Kotlin: TimSort for objects ⭐ (stable, merge+insertion hybrid, galloping recognition) vs dual-pivot quicksort for primitives ⭐ (why the split: stability matters for objects only) — very common JVM-literacy check.
5. ⭐ Stability — define 💻 give a two-key sorting example where it matters (sort by name then by dept ⭐).
6. ⭐ Non-comparison: Counting sort 💻 (when: small integer range), Radix (LSD idea), Bucket — beat n log n how/when ⭐ (re-listed from A1).
7. Applications: Sort Colors (re-listed Dutch flag), Largest Number ⭐ 💻 (custom comparator a+b vs b+a — comparator-contract gotcha ⭐), Merge Intervals (re-listed), H-Index 💻, custom comparator fluency in Kotlin (`compareBy`, thenBy) 💻, Wiggle Sort, Pancake Sort recognition.
8. ⭐ Quickselect (re-listed from heaps — partition reuse), intro-sort recognition (what std::sort does — depth-limited quicksort→heapsort).

## A14. Bit Manipulation

1. ⭐ Single Number 💻 (XOR canonical) ➜ Single Number II (bit-count mod 3 — senior) ➜ Single Number III (two uniques — XOR partition trick ⭐).
2. ⭐ Number of 1 Bits 💻 + `n & (n-1)` trick ⭐ (drops lowest set bit — derive it), Counting Bits ⭐ 💻 (DP + lowbit), Power of Two check 💻, Reverse Bits 💻, Missing Number 💻 (XOR or sum), Sum of Two Integers without + ⭐ (carry loop — classic), Hamming Distance 💻, Subsets via bitmask ⭐ 💻 (alternate generation — articulate).
3. ⭐ Operator fluency: signed right shift vs unsigned (`>>` vs `>>>` ⭐ JVM), two's complement (why -n = ~n+1 ⭐ explain), masks get/set/clear/toggle bit 💻, XOR swap (and why not in practice), check opposite signs, multiply/divide by powers of 2.
4. Bit tricks in real systems ⭐ tie-ins: HashMap's `(n-1) & hash` (re-listed), flags/enum-sets in Android (`Intent` flags ⭐ — "why are flags powers of two"), ARGB color packing 💻 extract channels (Android-relevant).

## A15. Math & Misc

1. ⭐ GCD (Euclid 💻), LCM, fast power (re-listed), primes — Sieve of Eratosthenes 💻 ⭐ (complexity n log log n recognition), Count Primes.
2. Happy Number 💻 (cycle detection reuse ⭐ Floyd on functions), Excel Column Number/Title 💻 (base-26 off-by-one gotcha), Palindrome Number (no string 💻), Plus One 💻, Multiply Strings 💻 (manual arithmetic), Add Binary 💻, Factorial Trailing Zeroes ⭐ (count 5s — derive), Integer Roman (re-listed), random: Shuffle an Array ⭐ (Fisher-Yates 💻 + why naive is biased ⭐ articulate), Rand10 from Rand7 (rejection sampling — senior), reservoir sampling ⭐ recognition ("pick random line from huge stream" — proof sketch).
3. Matrix exponentiation recognition (Fibonacci in O(log n) — senior flex), modular arithmetic basics (overflow discipline ⭐ in counting problems).

---

# PART B — Theory Rounds

## B1. OOP & Design Principles

1. ⭐⭐ Four pillars with code-level examples 💻 — encapsulation (and how Kotlin properties embody it ⭐), abstraction (interface vs abstract class ⭐⭐ when each — state? constructor? multiple inheritance of type?), inheritance (and why composition-over-inheritance ⭐⭐ — fragile base class, give a real refactor example), polymorphism (compile-time overload vs runtime override ⭐ + dynamic dispatch mechanics/vtable recognition).
2. ⭐ Overloading vs overriding rules — return-type role (covariant returns ⭐), what can't be overridden, static/extension resolution recap (bridges to Kotlin file §3.5).
3. ⭐⭐ SOLID with Android-flavored examples ⭐⭐ (interviewers want YOUR examples, not definitions): S — god-Activity refactor; O — sealed types + new payment method without touching existing; L — Square/Rectangle classic + a real subtype-contract break you've seen; I — fat listener interfaces → focused ones (View listeners ⭐); D — repository depending on data-source interface, wired by Hilt ⭐ ➜ "show me an SRP violation in code and fix it" 💻.
4. ⭐ Coupling & cohesion, law of Demeter (train-wreck chains), DRY vs premature abstraction ⭐ (rule of three honesty), YAGNI/KISS — judgment questions.
5. ⭐⭐ Design patterns — define + Android mapping + code on demand 💻: Singleton ⭐⭐ (thread-safe variants: object/lazy/DCL+volatile 💻 + why DCL needs volatile ⭐ re-listed; testability downsides ⭐), Factory Method / Abstract Factory (ViewModelProvider.Factory ⭐), Builder ⭐ (OkHttpClient/NotificationCompat/AlertDialog — why Kotlin named args reduce need ⭐), Observer ⭐⭐ (LiveData/Flow/listeners — implement a tiny EventBus 💻), Adapter (RecyclerView.Adapter ⭐ what it adapts), Decorator ⭐ (OkHttp Interceptors/InputStream wrapping), Facade (Retrofit ⭐ over OkHttp), Proxy (Retrofit dynamic proxy ⭐ re-listed), Strategy ⭐ (image-loader transformations, sorting comparators, DiffUtil callbacks), Command (Runnable/undo stacks), Chain of Responsibility (touch-event dispatch ⭐ interceptor chains), Template Method (Activity lifecycle hooks ⭐), Iterator (Kotlin sequences), Composite (View/ViewGroup ⭐⭐ the canonical), Flyweight (Message.obtain/String pool), Memento (savedInstanceState ⭐), State (media-player states 💻), Mediator (recognition), Repository ⭐ (not GoF but expected cold).
6. ⭐ Anti-pattern literacy — god object, anemic model, singleton abuse, service-locator-everywhere, callback hell — name, smell, fix.
7. ⭐⭐ LLD machine-coding question list (45–90 min, OOP-modeling heavy — code interfaces/classes + 1–2 flows): Parking Lot ⭐⭐ (the canonical — vehicle types, spot allocation strategy, ticketing, pricing strategy pattern), Elevator System ⭐ (scheduling strategy, state machine), Tic-Tac-Toe ⭐ 💻 full playable + winner check ➜ N×N generalization, Snake & Ladder ⭐ 💻, Chess (class model + move validation sketch — senior), Splitwise ⭐⭐ (balances, simplify-debt graph algorithm ⭐), BookMyShow ⭐ (seat locking ⭐ concurrency — pessimistic vs optimistic + TTL hold), Library Management, Hotel Booking, Vending Machine ⭐ (state pattern canonical), ATM (state + chain for cash dispense), Logger framework ⭐ (levels, appenders, async queue 💻, chain-of-responsibility), Rate Limiter ⭐⭐ 💻 (token bucket vs sliding window — code token bucket cold; thread-safety), Pub-Sub/EventBus ⭐ 💻 (topics, subscribers, delivery threading), LRU/LFU (re-listed), Cab Booking (matching strategy), Food Delivery (order state machine ⭐), Notification Service (channels/retry/dedup — bridges to system design), URL Shortener LLD flavor (encoding + collision policy ⭐), Task Scheduler with dependencies (topo-sort reuse ⭐), Cricket/Fantasy Scoreboard ⭐ (observer + live updates — directly relevant to fantasy-sports domain interviews 💻).
8. ⭐ LLD process expectations — clarify requirements → core entities → relationships (is-a vs has-a ⭐) → interfaces/APIs → pick 1-2 flows to code → call out patterns used → extensibility question ("now add X" ⭐ they ALWAYS add X — design for the pivot).
9. Immutability as design tool ⭐ (thread-safety, reasoning), value semantics vs identity; defensive copies.
10. Interface default methods / diamond problem resolution (Kotlin/Java rules 💻 predict which implementation wins).

## B2. Operating Systems

1. ⭐⭐ Process vs thread ⭐⭐ — address space, what's shared (heap/code/files) vs private (stack/registers/PC), creation cost, failure isolation ➜ Android mapping ⭐: app process, main thread, `android:process`, Zygote fork (re-listed from Android §1).
2. ⭐ Context switch — what's saved, why expensive (cache/TLB pollution ⭐ not just register copy), process vs thread switch cost difference.
3. ⭐ fork() — semantics, copy-on-write ⭐⭐ (how Zygote exploits it — the Android-loop crossover answer), exec(), zombie/orphan processes, wait().
4. ⭐ Scheduling — preemptive vs cooperative, algorithms (FCFS/SJF/SRTF/Round Robin 💻 compute avg waiting time — Indian-loop staple, priority + starvation ➜ aging ⭐, MLFQ recognition), Linux CFS recognition; Android: main-thread priority, `THREAD_PRIORITY_BACKGROUND`, cgroups recognition.
5. ⭐⭐ Mutex vs semaphore ⭐⭐ (ownership! mutex has it, semaphore doesn't — the one-liner they want) ➜ binary semaphore ≠ mutex why ⭐, counting semaphore use (resource pool 💻 connection pool), spinlock vs mutex ⭐ (when spinning wins — short critical sections, multicore), monitor concept (synchronized = monitor ⭐ bridge to Java).
6. ⭐⭐ Classic synchronization problems 💻 (pseudo-code expected): Producer-Consumer ⭐⭐ (semaphores: empty/full/mutex — order of acquires ⭐ why mutex inside; then BlockingQueue/Channel version), Readers-Writers ⭐ (writer starvation discussion), Dining Philosophers ⭐ (deadlock demo + fixes: ordering/odd-even/waiter), Barber Shop recognition.
7. ⭐⭐ Deadlock — four Coffman conditions ⭐⭐ recite cold (mutual exclusion, hold-and-wait, no preemption, circular wait) ➜ prevention (break each — lock ordering ⭐ the practical one 💻 show a real two-lock deadlock and fix), avoidance (Banker's algorithm 💻 run it on a small instance — Indian-loop staple), detection (wait-for graph cycle ⭐ — graph reuse), recovery; livelock vs deadlock vs starvation ⭐ distinguish.
8. ⭐⭐ Virtual memory — why (isolation, overcommit, contiguity illusion ⭐), pages/frames, page table walk, TLB ⭐ (what it caches, miss cost), multi-level page tables why, page fault handling sequence ⭐ articulate end-to-end ➜ demand paging.
9. ⭐ Page replacement — FIFO (+ Belady's anomaly ⭐ definition), LRU 💻 (re-listed — "implement LRU" is also an OS question), Optimal (theoretical baseline), Clock/second-chance recognition; thrashing ⭐ (definition, working set, what you'd observe).
10. ⭐ Paging vs segmentation, internal vs external fragmentation ⭐ which-causes-which, swap; mmap recognition (and where Android uses it — ART, Binder).
11. ⭐ User vs kernel mode, system call mechanics (trap ⭐), interrupts vs polling, signal handling recognition.
12. IPC mechanisms survey ⭐ — pipes, shared memory (+sync needed ⭐), message queues, sockets, signals ➜ Android Binder as the IPC answer ⭐ (re-listed — why not plain sockets: zero-ish-copy, identity, refcounting).
13. ⭐ Memory layout of a process — text/data/bss/heap/stack 💻 label a diagram, where globals/statics/locals/malloc live ⭐, stack overflow vs heap exhaustion, why stack frames make recursion costly (re-listed A1).
14. File systems light — inode concept, buffering/page cache (why fsync exists ⭐ — bridges to SQLite WAL durability), hard vs soft links recognition.
15. ⭐ "What happens when memory runs low" — OS: swap/OOM-killer; Android: oom_adj/LMK cascade ⭐ (the crossover narrative — tell it as one story).

## B3. DBMS & SQL

1. ⭐ Keys — primary/candidate/super/foreign/composite/surrogate vs natural ⭐ tradeoffs, unique vs PK (nullability).
2. ⭐⭐ Normalization — 1NF/2NF/3NF/BCNF with ONE running example 💻 (build it: orders table → decomposed), partial vs transitive dependency ⭐ precise definitions, when to denormalize ⭐⭐ (read-heavy, join cost, reporting — expect a debate; mobile/SQLite angle: denormalized read models for list screens).
3. ⭐⭐ Joins 💻 write them cold — INNER/LEFT/RIGHT/FULL/CROSS/SELF ⭐ (self-join: employees-manager ⭐ canonical 💻), join vs subquery, ON vs WHERE for outer joins ⭐ (the filter-kills-outer-join gotcha 💻 predict rows).
4. ⭐⭐ SQL drills 💻 (write on whiteboard/editor): Nth-highest salary ⭐⭐ (DENSE_RANK and correlated-subquery versions — both), 2nd highest without LIMIT/TOP ⭐, duplicate rows find+delete ⭐ 💻, department-wise max/top-3 ⭐ (window functions 💻 ROW_NUMBER/RANK/DENSE_RANK differences ⭐⭐), employees earning more than their manager 💻, customers with no orders (LEFT JOIN IS NULL / NOT EXISTS ⭐ + NOT IN null-trap ⭐), GROUP BY + HAVING vs WHERE ⭐ (execution-order articulation: FROM→WHERE→GROUP→HAVING→SELECT→ORDER ⭐⭐), consecutive-days/gaps-and-islands recognition (senior), running totals (window SUM 💻), pivot-ish conditional aggregation 💻 (CASE WHEN inside SUM).
5. ⭐⭐ Indexes — B+ tree ⭐⭐ (why B+ over BST/hash for disk ⭐ — fan-out/page-sized nodes/range scans; data in leaves + linked leaves), clustered vs non-clustered ⭐⭐ (table-order-defining vs pointer/rowid lookup ➜ secondary-index → PK indirection in InnoDB recognition), composite index column order ⭐ (leftmost prefix rule 💻 which queries use index (a,b)?), covering index ⭐, when indexes hurt (write amplification, low cardinality ⭐), why is my indexed query slow ⭐ (function-on-column, leading wildcard LIKE, type mismatch, stale stats) — debug-flavored.
6. ⭐⭐ Transactions & ACID ⭐⭐ — define each letter with a transfer example 💻; how atomicity+durability are implemented (WAL/redo-undo logging ⭐ — bridge to SQLite WAL from Android §11.7).
7. ⭐⭐ Isolation levels ⭐⭐ — read uncommitted/committed/repeatable read/serializable × anomalies matrix (dirty read/non-repeatable read/phantom ⭐ define each with a two-session story 💻 walk one aloud); default levels recognition (PG read-committed, MySQL repeatable-read); snapshot isolation/MVCC ⭐ (readers don't block writers — how versions work at concept level) ➜ write skew recognition (senior).
8. ⭐ Locking — shared vs exclusive, row vs table, intent locks recognition, optimistic vs pessimistic ⭐⭐ (version-column CAS pattern 💻 write the UPDATE ... WHERE version=? — also the BookMyShow seat answer ⭐), deadlock in DB (ordering fix re-listed; how DBs detect+kill ⭐).
9. ⭐ SQL vs NoSQL ⭐⭐ — schema flexibility, scaling model (vertical+read-replicas vs horizontal-native), transactions story, when each ⭐ structured debate; types: document (Mongo/Firestore ⭐ mobile-relevant), KV (Redis), wide-column (Cassandra), graph — one use case each ➜ CAP theorem ⭐⭐ (precise statement — partition forces C-vs-A choice; CP vs AP examples ⭐) ➜ BASE/eventual consistency ⭐ (and the mobile offline-first tie-in: client as AP replica ⭐ — interview gold for Android-system-design crossover).
10. ⭐ Scaling survey — replication (sync/async, replica lag ⭐ read-your-writes problem + fixes), sharding ⭐ (hash vs range, hotspot/celebrity problem ⭐, resharding pain ➜ consistent hashing ⭐ concept + why it minimizes movement), partitioning vs sharding terminology, connection pooling why ⭐.
11. ⭐ Query performance — EXPLAIN reading basics (seq scan vs index scan ⭐), N+1 query problem ⭐⭐ (ORM/Room context — detect+fix with join/`@Relation` ⭐ the Android crossover), pagination: OFFSET vs keyset/cursor ⭐⭐ (why OFFSET degrades; cursor = WHERE id > last ⭐ — also the API-design answer 💻 write both).
12. Stored procedures/triggers/views (+ materialized views ⭐ refresh tradeoff) — one-liners; ORM tradeoffs honesty.
13. ⭐ SQLite specifics worth volunteering in mobile loops — single-writer/WAL recap, type affinity quirk ⭐, no ALTER COLUMN (migration implications ⭐ — re-listed Room §11.5), in-memory mode for tests.

## B4. Computer Networks

1. ⭐⭐ "What happens when you type a URL and hit enter" ⭐⭐⭐ — THE question; rehearse a 3–4 min layered narrative: cache checks → DNS resolution ⭐ (stub→recursive resolver→root→TLD→authoritative; caching/TTL) → TCP 3-way handshake ⭐ → TLS handshake ⭐ → HTTP request → server → response → render — then survive drill-downs into EVERY step below.
2. ⭐ OSI 7 vs TCP/IP 4–5 layers — name layers + one protocol/device each 💻; encapsulation walk-through ⭐ (segment/packet/frame terms); which-layer-is-X rapid fire (ARP? DNS? TLS? ⭐ tricky ones).
3. ⭐⭐ TCP — 3-way handshake ⭐⭐ (SYN/SYN-ACK/ACK + what state each side holds; why 3 not 2 ⭐ articulate), 4-way teardown + TIME_WAIT ⭐ (why it exists — late segments; who holds it), sequence/ack numbers, retransmission (RTO, dup-ACK fast retransmit ⭐), flow control vs congestion control ⭐⭐ (receiver window vs network — the distinction they probe; slow start/AIMD/congestion window ⭐ concept), Nagle recognition, head-of-line blocking ⭐ (sets up HTTP/2-vs-3), SYN flood recognition.
4. ⭐⭐ TCP vs UDP ⭐⭐ — guarantees table + when UDP wins (DNS/voice/video/games/QUIC ⭐) ➜ "design a protocol for live cricket-score push: TCP, UDP, or?" (the domain-flavored follow-up — answer: TCP/WebSocket or QUIC, lossy-tolerant deltas ⭐).
5. ⭐⭐ HTTP evolution ⭐⭐ — 1.0 (conn per request) → 1.1 (keep-alive, pipelining's HOL failure ⭐) → 2 (multiplexing streams over one TCP ⭐, header compression HPACK, but TCP-level HOL remains ⭐ the gotcha) → 3/QUIC ⭐ (UDP-based, per-stream loss recovery, 0-RTT, connection migration ⭐ — the mobile-network killer feature: WiFi→cellular handoff); which does OkHttp speak ⭐ (h2; h3 via Cronet recognition).
6. ⭐ HTTP mechanics — methods + idempotency ⭐⭐ (PUT vs POST vs PATCH ⭐; why idempotency matters for retries 💻 design an idempotency-key for payments ⭐ — fintech-loop favorite), status codes rapid-fire ⭐ (301 vs 302, 304's machinery, 401 vs 403 ⭐⭐, 429 + Retry-After ⭐, 502 vs 503 vs 504 ⭐ gateway semantics), headers you must know (Authorization, Content-Type, Cache-Control, ETag ⭐).
7. ⭐⭐ HTTP caching ⭐ — Cache-Control directives (max-age, no-cache vs no-store ⭐⭐ the classic confusion, private/public, stale-while-revalidate ⭐), validators ETag/If-None-Match + Last-Modified ⭐ 304 flow 💻 trace it, where caches live (browser/OkHttp ⭐/CDN/proxy) — ties to Android §12.4.
8. ⭐⭐ HTTPS/TLS ⭐⭐ — handshake narrative (1.3: hello + key share, 1-RTT ⭐; what's symmetric vs asymmetric and WHY both ⭐⭐ — asymmetric to exchange, symmetric for bulk), certificates & chain of trust ⭐ (leaf→intermediate→root; what the CA signs; how the client verifies 💻 walk it), SNI, session resumption/0-RTT recognition, mTLS recognition; cert pinning recap ⭐ (Android §12.7 — tell it from the TLS side here).
9. ⭐ DNS deeper — record types ⭐ (A/AAAA/CNAME/MX/TXT/NS one-liner each), TTL/propagation, recursive vs iterative ⭐, DNS-over-HTTPS privacy angle, DNS load balancing/GeoDNS recognition ➜ "how does a CDN actually intercept your request" ⭐ (DNS-based steering + anycast recognition).
10. ⭐ CDN — what it caches, edge/origin, cache keys, push vs pull, invalidation pain ⭐; why image-heavy apps care (resize-at-edge params ⭐ — Android perf crossover).
11. ⭐⭐ Realtime transport tradeoffs ⭐⭐ — short polling vs long polling vs SSE vs WebSocket ⭐⭐ (connection model, proxy friendliness, battery on mobile ⭐, reconnection/backfill design 💻 design the reconnect+missed-messages protocol — pairs with chat/live-score system design) ➜ WebSocket handshake (Upgrade ⭐ over HTTP), heartbeats/ping-pong why.
12. ⭐ REST vs GraphQL vs gRPC ⭐ — over/under-fetching, schema/contract, streaming, binary vs text, mobile pros/cons each (gRPC: protobuf size/speed vs tooling/debug pain ⭐; GraphQL: flexible queries vs cache complexity ⭐) — opinionated-but-balanced answer expected.
13. ⭐ Addressing & plumbing — IP/subnets/CIDR light 💻 ("how many hosts in /24" ⭐ level), public vs private IP, NAT ⭐ (why; why inbound is hard → relays/TURN recognition; carrier-grade NAT mobile reality ⭐), DHCP one-liner, ARP one-liner ⭐, ports/sockets (what a socket IS ⭐ — 5-tuple; how one server port serves many clients ⭐ classic), localhost/loopback (adb reverse crossover recognition).
14. ⭐ Mobile-network specifics (India-loop differentiator ⭐) — radio state machine & battery (batching recap), latency profile of 4G/5G vs WiFi, connection migration pain (NAT rebinding → QUIC answer ⭐ re-listed), happy-eyeballs IPv4/6 racing recognition, captive portals (VALIDATED capability recap ⭐ Android §12.9).
15. Load balancing survey — L4 vs L7 ⭐, algorithms (RR/least-conn/IP-hash ⭐ sticky sessions implication), health checks; reverse proxy vs forward proxy ⭐ one-liner each.
16. Security extras — CORS ⭐ (what problem, preflight; "why doesn't my app hit CORS but web does" ⭐ — browser-enforced, classic mobile-dev gotcha), XSS/CSRF one-liners (WebView relevance), SYN-flood/DDoS recognition, VPN concept.

## B5. Java & JVM (still asked in Android loops)

1. ⭐ JVM vs JRE vs JDK; bytecode + JIT; how ART differs ⭐ (AOT+JIT+profiles recap — tell it comparatively).
2. ⭐⭐ JVM memory areas 💻 diagram — heap (young: eden+survivors / old ⭐), stack (frames), metaspace (vs PermGen history ⭐), code cache; what lives where ⭐ (objects vs references vs statics vs locals) ➜ `OutOfMemoryError` vs `StackOverflowError` ⭐ cause each 💻 write code that triggers each.
3. ⭐ GC — generational hypothesis ⭐ (most objects die young — why minor GCs are cheap), mark-sweep-compact vs copying, stop-the-world, collectors recognition (G1/ZGC names; ART's concurrent copying recap ⭐), GC roots ⭐⭐ (re-listed from LeakCanary — enumerate them cold), `finalize` deprecated why ➜ try-with-resources/`use` ⭐.
4. ⭐ References — strong/soft/weak/phantom ⭐ one-liner + use each (weak: caches/LeakCanary ⭐ crossover; soft: memory-sensitive cache honesty — why LruCache instead on Android ⭐).
5. ⭐⭐ String internals — immutability why ⭐ (pooling, security, hashCode cache, thread-safety), string pool + `intern()` ⭐, `==` vs `equals` ⭐⭐ (+ the `new String("a")` 💻 predict-output set, integer cache -128..127 ⭐ re-listed), StringBuilder vs StringBuffer vs concat-in-loop ⭐ 💻 what the compiler does.
6. ⭐⭐ equals/hashCode contract ⭐⭐ full statement + the broken-HashMap demo 💻 (equal objects, different hashCodes → lookup fails — code it), why override both, mutating a key after insert (re-listed A3.3).
7. ⭐ Exceptions — checked vs unchecked ⭐ (+ Kotlin's stance recap ⭐ crossover), `Error` vs `Exception`, try-finally + return gotcha 💻 predict output, custom exceptions design taste, exception cost recognition (stack-trace fill).
8. ⭐ Generics & erasure recap from JVM side ⭐ — bridge methods recognition, `List<String>` vs `List<Integer>` same class 💻 prove via reflection, wildcards `? extends/super` ↔ Kotlin `out/in` mapping ⭐ (PECS ⭐ — say it both languages).
9. ⭐⭐ Concurrency (JVM canon) — thread lifecycle states ⭐ 💻 name all six, `synchronized` (object vs class lock ⭐ 💻 two-method quiz, reentrancy ⭐), `volatile` ⭐⭐ (visibility + ordering, NOT atomicity 💻 the `count++` race — demonstrate), happens-before ⭐ (the relationships that establish it: lock, volatile, thread start/join), `wait/notify` vs `sleep` ⭐ (lock release! + spurious wakeup → while-loop ⭐) 💻 producer-consumer with wait/notify (the JVM version of B2.6), `Atomic*`/CAS ⭐ (+ ABA recognition), `ConcurrentHashMap` how ⭐ (re-listed), `CopyOnWriteArrayList` when ⭐ (listener lists — Android crossover), `ThreadLocal` ⭐ (+ Looper crossover ⭐ — where Android uses it), Executors recap, `Callable/Future` vs coroutines framing, deadlock demo 💻 (re-listed — write it in Java/Kotlin here).
10. ⭐ Collections framework map 💻 draw it — List/Set/Queue/Map families, ArrayList vs LinkedList ⭐ (honest answer: ArrayList almost always — cache locality ⭐), HashSet/TreeSet/LinkedHashSet, fail-fast vs fail-safe iterators ⭐ (ConcurrentModificationException 💻 trigger + fix properly), Comparable vs Comparator ⭐ 💻, immutable collections (`List.of`) vs Kotlin read-only recap ⭐.
11. ⭐ Object class methods rundown (equals/hashCode/toString/clone ⭐ shallow-copy trap + why clone is avoided/getClass/wait-notify family); marker interfaces (Serializable ⭐ + serialVersionUID why).
12. static/final/finally/finalize disambiguation rapid-fire ⭐ (Indian-loop staple), pass-by-value ALWAYS ⭐⭐ (references passed by value — the eternal question 💻 predict-output swap attempt), autoboxing costs ⭐ (re-listed; `Integer` in loops), nested/inner/anonymous classes + the implicit reference ⭐ (leak crossover re-listed).
13. Java 8+ features literacy — lambdas/functional interfaces (↔ Kotlin SAM ⭐), streams vs Kotlin sequences ⭐ comparison, Optional vs Kotlin null-safety ⭐ (why Optional is rare in Android), records vs data classes ⭐, var/sealed/switch-patterns recognition.
14. ⭐ Class loading — loaders hierarchy + parent delegation ⭐ (why you can't spoof java.lang.String), static-init order 💻 predict-output (re-listed Kotlin §11 — do the Java version too), reflection cost+uses (Gson crossover ⭐), dynamic proxy ⭐ (Retrofit crossover re-listed — explain `Proxy.newProxyInstance` shape 💻).

---


# DSA Question Bank for Google-Style Rounds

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

****