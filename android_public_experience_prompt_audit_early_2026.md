# Android Public Experience Prompt Audit, Early 2026

Companion to `row_level_evidence_precision_audit_early_2026.md`, `android_domain_worked_solution_outlines_early_2026.md`, and the public-experience evidence IDs in `source_evidence_catalog_early_2026.md`.

Purpose: isolate the Android-domain and machine-coding prompts that have the strongest public interview-experience support. This file is not a leak list and not a guarantee of future questions. It is a precision map for what to rehearse first.

## Public Sources Rechecked

| Evidence | Source | What is visible | Precision decision |
| --- | --- | --- | --- |
| `E018` | LeetCode Discuss Google L4 Android thread | A Feb 17, 2026 L4 Android candidate asks whether the Android round is Android design or direct screen coding, after clearing a virtual round, with Bengaluru context. | Direct round-shape signal only. No exact prompt text. |
| `E019` | Reddit Google Android Domain Interview L4 thread | Public thread describes a 45-minute Android coding interview, DSA + algo in another round, Googlyness, and later lists merge intervals, permutations, tree/subdomain style problems, and a nested RecyclerView/Netflix-style Android prompt. | Strongest public Android-domain prompt signal. |
| `E020` | Reddit Google Android prep thread | Public thread shows round breakdown: one Android domain interview, one G&L, two programming/DSA rounds; comments mention lifecycle, Compose lifecycle, architecture, memory leaks, concurrency, Flow, Compose state, recomposition performance, scenario questions, basic DS intuition, and a concrete DSA practice list. | Strong round-shape and topic-priority signal; selected DSA list is direct prep-list support. |
| `E021` | GFG Google Android Core Team experience | Public experience names Android Core Team context, shared Google Doc coding, bidirectional MySQL/SQLite sync, unnecessary-space cleanup, fast power, sorting `Person` by age, search-query splitting, and Snake game data structures. | Strong exact public prompt support, but older and not necessarily the current Android loop. |
| `E029` | Glassdoor Google Android Software Engineer visible page | Public visible prompt families include top-k users/message counts, schedule availability with sorting, and smallest number in a matrix. | Limited direct DSA prompt support only. Hidden rows are not used. |

## Exact And Near-Exact Android Prompt Rows

| Bank row | Public evidence | Precision | Practice priority | Why |
| --- | --- | --- | --- | --- |
| `UI-001` | `E019` | Exact public Android prompt family | P0 | Nested RecyclerView/Netflix-style home page is the clearest Android-domain prompt signal. |
| `MCD-004` | `E019` | Exact public Android prompt family | P0 | Same signal as `UI-001`, translated into machine-coding form. |
| `MCD-018` | `E019` | Exact public DSA prompt family | P0 | Merge intervals was named directly in the public Android-domain report. |
| `MCD-019` | `E019` | Near-exact public DSA prompt family | P1 | Subdomain-visited/tree wording was visible; the bank models the common subdomain-counting variant. |
| `MCD-020` | `E019` | Exact public DSA prompt family | P0 | Permutations of a string was named directly. |
| `MCD-021` | `E021` | Exact public prompt family | P0 | GFG Android Core experience asks for Snake game data structures and code. |
| `MCD-022` | `E021` | Exact public prompt family | P0 | GFG Android Core experience names bidirectional MySQL/SQLite sync. |
| `MCD-023` | `E021` | Exact public prompt family | P1 | GFG Android Core experience gives unnecessary-space cleanup input/output. |
| `MCD-024` | `E021` | Exact public prompt family | P1 | GFG Android Core experience names optimizing `a^b`. |
| `MCD-025` | `E021` | Exact public prompt family | P1 | GFG Android Core experience names sorting a large array of `Person` objects by age. |
| `MCD-026` | `E021` | Exact public prompt family | P1 | GFG Android Core experience asks how to split a search query across machines. |
| `DATA-010` | `E021` | Near-exact Android data-design prompt family | P0 | Data sync on unstable network generalizes the exact MySQL/SQLite sync prompt into a modern Android answer. |
| `DSA-001` | `E029` | Near-exact visible Glassdoor prompt family | P1 | Top-k users/message-counts maps to hash map + top-k practice. |
| `DSA-006` | `E029` | Near-exact visible Glassdoor prompt family | P1 | Availability/sorting maps to interval/scheduling practice. |
| `DSA-021` | `E029` | Near-exact visible Glassdoor prompt family | P2 | Smallest number in a matrix maps to matrix traversal/search practice. |

## Round-Shape Rows With Direct Public Support

| Bank row | Public evidence | Precision | Why it matters |
| --- | --- | --- | --- |
| `META-001` | `E001`, `E018`, `E019`, `E020` | Direct round-shape signal | The candidate should rehearse a 45-minute Android coding/design flow, not only isolated Q&A. |
| `META-002` | `E001`, `E020` | Direct round-shape signal | The public prep thread explicitly shows uncertainty around Android-domain scope, so clarifying questions are not optional. |
| `META-003` | `E001`, `E002`, `E020`, `E021` | Direct round-shape signal | GFG and Reddit both emphasize explaining approach, edge cases, and thought process. |
| `META-004` | `E001`, `E002`, `E021` | Direct round-shape signal | Shared-doc public experience and Google prep both reward getting a compilable core working before refining. |

## Android Topic Families With Public Support

These are not exact prompts, but public discussion repeatedly says to prepare them:

| Topic family | Public evidence | Bank rows affected |
| --- | --- | --- |
| Activity/Fragment lifecycle and rotation/process-state scenarios | `E020` | `AND-001` to `AND-007`, `AND-022`, `AND-030`, `AND-040`, `UI-038` |
| Compose lifecycle, state, stability, and recomposition performance | `E020` | `UI-010`, `UI-011`, `UI-015`, `UI-017`, `UI-019`, `UI-020`, `UI-021` |
| Architecture and scenario-based Android design | `E018`, `E020` | `ARC-001` to `ARC-014`, `ARC-039`, `ARC-040`, `MCD-001` to `MCD-017` |
| Memory leaks and performance | `E020` | `PERF-001` to `PERF-009`, `PERF-022`, `PERF-023` |
| Concurrency and Flow | `E020` | `COR-001` to `COR-045`, especially `COR-030`, `COR-031`, `COR-039`, `COR-040` |
| Basic DSA intuition in Android/domain rounds | `E019`, `E020`, `E029` | `DSA-001` to `DSA-025`, with priority details in `dsa_source_precision_audit_early_2026.md` |

## What Not To Infer

- Do not treat every `MCD-*` row as publicly asked. Many are generated from recruiter scope, Android architecture practice, and prep repos.
- Do not infer hidden Glassdoor prompt text.
- Do not treat LeetCode Discuss `E018` as an exact question source; it is useful because it confirms uncertainty between Android design and direct coding.
- Do not treat Reddit comments as official Google guidance. They are high-value anecdotal signals only.
- Do not stretch the older GFG Android Core experience into proof of the current loop. Use it for exact practice prompts and shared-doc coding style, then answer with modern Android architecture.

## Practice Order From Public Evidence

1. `UI-001` and `MCD-004`: Netflix-style nested home screen.
2. `MCD-022` and `DATA-010`: bidirectional/offline sync.
3. `MCD-021`: Snake data structures.
4. `MCD-018`, `MCD-020`, `MCD-019`: merge intervals, permutations, subdomain counting.
5. `MCD-023`, `MCD-024`, `MCD-025`, `MCD-026`: shared-doc micro-drills.
6. `DSA-001`, `DSA-006`, `DSA-021`: Glassdoor-visible DSA families.
7. `AND-*`, `UI-*`, `COR-*`, `PERF-*` scenario rows supported by `E020`.

## Interview Execution Notes From Public Sources

- Clarify before coding.
- Explain the approach before implementation.
- Start with a simple correct core, then optimize.
- Think out loud around invariants and edge cases.
- Write compilable Kotlin where code is expected.
- Bring Android-specific judgment into the answer: lifecycle, state ownership, threading, performance, and testing.
