# DSA Source Precision Audit, Early 2026

Companion to `dsa_prep_sheet_crosswalk_early_2026.md`, `dsa_kotlin_solution_outlines_early_2026.md`, and the `DSA-*` rows in `android_kotlin_interview_question_bank_early_2026.csv`.

Purpose: separate exact visible prep-list support from broader pattern-family support. DSA rows are practice targets for the Google loop; this file does not claim every named problem was asked in the Android domain round.

## Source Precision Legend

| Precision | Meaning |
| --- | --- |
| Direct public interview signal | A public interview report mentions the same or very close prompt family. |
| Exact visible prep-list support | A public prep page visibly lists one or more named problems in the same row family. |
| Category support | A public prep page visibly lists the topic category, but not necessarily the exact named problems in the bank row. |
| Dynamic or limited support | The page is public but crawler-visible detail is incomplete. Use only as taxonomy support. |

## Source Facts Checked

| Evidence | Public detail visible | Precision impact |
| --- | --- | --- |
| `E020` Reddit Google Android prep thread | Direct public Android-prep discussion with a concrete DSA practice list for hash maps, prefix sums, two pointers, sliding window, intervals, linked lists, trees, LRU cache, and Big-O. | Direct public prep-list support for selected rows. |
| `E021` GFG Google Android Core experience | Public experience names sorting `Person` objects, MySQL/SQLite sync, string cleanup, power function, search-query split, and Snake game data structures. | Exact public prompt support for selected `MCD-*` rows and nearby DSA families. |
| `E022` GFG Google archive | Google-filtered archive exposes topic filters: arrays, strings, and linked lists. | Category support only. |
| `E023` Striver SDE Sheet | Public page exposes 191 problems, difficulty split, and categories including arrays, linked lists, greedy, recursion/backtracking, binary search, heaps, stack/queue, strings, trees, graphs, dynamic programming, and trie. | Strong category support for most DSA rows. |
| `E024` Blind 75 / Grind 75 author page | Public page visibly lists many named high-yield problems across arrays, strings, linked lists, intervals, trees, graphs, heaps, tries, and dynamic programming; it also says Google still asks DP questions. | Exact visible prep-list support for many named rows. |
| `E025` NeetCode practice index | Public page is largely dynamic in crawler output. | Dynamic taxonomy support only; no exact problem copying. |
| `E029` Glassdoor Android Software Engineer page | Public visible rows include top-k users/message counts, schedule availability with sorting, and smallest number in a matrix. | Direct public experience support for `DSA-001`, `DSA-006`, and `DSA-021`. |

## Row-Level DSA Precision

| Bank row | Strongest visible evidence | Precision | Note |
| --- | --- | --- | --- |
| `DSA-001` | `E020`, `E024`, `E029` | Direct public prep + exact prep-list + visible Glassdoor prompt | Hash-map/top-k row is one of the strongest DSA rows. |
| `DSA-002` | `E020`, `E024` | Direct public prep + exact prep-list | Product-except-self, maximum-subarray, and prefix-sum families are directly supported. |
| `DSA-003` | `E020`, `E024` | Direct public prep + exact prep-list | Two-pointer row is directly supported through palindrome/3Sum/container-style practice. |
| `DSA-004` | `E020`, `E024` | Direct public prep + exact prep-list | Sliding-window row is directly supported by longest-substring and minimum-window-style practice. |
| `DSA-005` | `E020`, `E024`, `E023` | Direct public prep + exact prep-list + category support | Rotated-array and binary-search row is well supported. |
| `DSA-006` | `E020`, `E024`, `E029` | Direct public prep + exact prep-list + visible Glassdoor prompt | Interval/scheduling row is one of the strongest DSA rows. |
| `DSA-007` | `E020`, `E024`, `E023`, `E022` | Direct public prep + exact prep-list + category support | Linked-list row is well supported. |
| `DSA-008` | `E024`, `E023` | Exact prep-list + category support | Stack/queue row is prep-list supported; no direct public Android prompt found. |
| `DSA-009` | `E020`, `E024`, `E023` | Direct public prep + exact prep-list + category support | Tree DFS/BFS row is well supported. |
| `DSA-010` | `E024`, `E023` | Exact prep-list + category support | Advanced tree row is visible in Blind/Grind-style practice and Striver tree categories. |
| `DSA-011` | `E024`, `E023` | Exact prep-list + category support | Graph traversal row is well supported. |
| `DSA-012` | `E024`, `E023` | Exact prep-list + category support | Topological-sort row is supported through course-schedule/alien-dictionary-style practice. |
| `DSA-013` | `E023`, `E025` | Category + dynamic taxonomy support | Shortest path remains category-supported rather than exact visible prep-list support in current crawler output. |
| `DSA-014` | `E024`, `E023` | Exact prep-list + category support | Heap/priority-queue row is supported by merge-k and median-stream-style practice. |
| `DSA-015` | `E024`, `E023` | Exact prep-list + category support | Trie row is strongly supported. |
| `DSA-016` | `E024`, `E023` | Exact prep-list + category support | Union-find row is supported by graph-valid-tree/components-style optional practice plus Striver graph categories. |
| `DSA-017` | `E020`, `E024`, `E023` | Direct public prompt/prep + exact prep-list + category support | Backtracking row is supported by public permutations signal and combination/word-search-style practice. |
| `DSA-018` | `E024`, `E023` | Exact prep-list + category support | DP row is strongly supported; public prep source explicitly keeps DP relevant for Google. |
| `DSA-019` | `E024`, `E023` | Exact prep-list + category support | Greedy row is supported by jump-game-style practice and Striver greedy category. |
| `DSA-020` | `E020`, `E025` | Direct public prep + dynamic taxonomy support | LRU/design row is strongly justified by the Android prep thread and Android machine-coding overlap; current Blind/Striver crawler output is not exact for this row. |
| `DSA-021` | `E024`, `E029`, `E023` | Exact prep-list + visible Glassdoor prompt + category support | Matrix row is one of the stronger DSA rows. |
| `DSA-022` | `E024`, `E025` | Exact prep-list + dynamic taxonomy support | Bit manipulation has prep-list support but little Android-specific public prompt signal. |
| `DSA-023` | `E021`, `E025` | Direct public prompt + dynamic taxonomy support | Math row is anchored by the GFG power-function prompt; broader probability/math support is taxonomy-level. |
| `DSA-024` | `E001`, `E002`, `E020` | Recruiter/Google guidance + direct public prep | Complexity communication is a round-execution requirement rather than a single exact problem. |
| `DSA-025` | `E001`, `E002`, `E023`, `E024`, `E025` | Source-family support | Kotlin implementation fluency is a meta-skill across all DSA rows, not an exact public problem. |

## Weakest DSA Rows After Audit

These rows are still useful, but they should be treated as coverage rows rather than high-confidence exact recurrence rows:

- `DSA-013`: shortest path.
- `DSA-020`: design data structures beyond LRU.
- `DSA-022`: bit manipulation.
- `DSA-023`: math/probability beyond fast power.
- `DSA-025`: implementation fluency.

The practical prep decision does not change: keep these rows in the bank, but spend most timed practice on `DSA-001` to `DSA-012`, `DSA-014`, `DSA-017`, `DSA-018`, `DSA-020`, `DSA-021`, and `DSA-024`.

## Corrections To Avoid Overclaiming

- `E025` NeetCode remains taxonomy support because the public page is dynamic through crawler output.
- `E023` Striver is strongest as category coverage, not always exact named problem support.
- `E024` Blind/Grind is strongest where the named problems are visible on the public page.
- `E029` Glassdoor is used only for the three visible prompt families already mapped.
- `E021` GFG Android Core experience is strongest for `MCD-021` to `MCD-026` and nearby DSA families; it should not be stretched to every DSA row as exact evidence.
