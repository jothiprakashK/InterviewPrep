# Android / Kotlin / CS Interview Question Bank — Master Index

A consolidated question bank built from the recurring question pool across public interview experiences (Glassdoor, LeetCode Discuss, GeeksforGeeks company archives), well-known prep repositories (Outcome School / Amit Shekhar's android-interview-questions, NeetCode 150, Blind 75, Striver's SDE sheet), official Kotlin & Android documentation, and conference/blog material (ProAndroidDev, droidcon, KotlinConf) — current as of early 2026.

## Files

| File                                            | Contents                                                                 | Approx. size             |
| ----------------------------------------------- | ------------------------------------------------------------------------ | ------------------------ |
| [[Kotlin Question Bank]]                        | Language, coroutines, Flow, internals                                    | ~240 questions           |
| [[Android Question bank]]                       | Framework, Compose, architecture, perf, security, testing                | ~360 questions           |
| [[CS Fundamentals]]                             | DSA (pattern-wise problem list), OOP/LLD, OS, DBMS, networking, Java/JVM | ~330 questions/problems  |
| [[Machine Coding & Mobile System Design]]       | machine-coding specs, mobile system design bank, behavioral,             | ~60 build/design prompts |
| [[Interview Structures, Company Wise patterns]] | Round structures, company-wise patterns,prep plan                        |                          |
| [[Behavioral Round, Resume Based Round ]]       | Behavioral Round, Resume Based questions from Projects, experience.      |                          |
| [[Prep Resources]]                              |                                                                          |                          |
## The 8-Week Plan (≈2 hrs weekdays, 4–5 hrs weekend days)

1. **Week 1 — Kotlin core + arrays/strings.** File 01 §1–6 (write every 💻), A2 two-pointers/sliding-window dailies (2/day ⭐). Weekend: build the scaffold template repo (§6.7 ⭐⭐).
2. **Week 2 — Coroutines/Flow + hashing/linked lists.** File 01 §7–8 deep (run code for the timing tables ⭐), A3–A4 problems, LRU 💻 from memory. Weekend: machine-coding run §3.3 (debounced search, timed).
3. **Week 3 — Lifecycle/Fragments/RecyclerView + stacks/trees-1.** File 02 §1–8, A5 + A6.1–6.4. Weekend: §3.2 infinite feed (timed 120 min ⭐⭐) + self-review against the spec.
4. **Week 4 — Compose + trees-2/heaps.** File 02 §9 fully (build the 💻 ones in your scaffold), A6.5–6.9 + A7. Weekend: §3.21 live-score widget ⭐ (your domain demo — polish this one into a portfolio piece).
5. **Week 5 — Architecture/DI/persistence/networking + graphs.** File 02 §10–13, A8 (islands/topo/Dijkstra/union-find 💻 each once). Weekend: §3.8 token-refresh layer with the MockWebServer test ⭐ + §3.5 offline notes started.
6. **Week 6 — Perf/security/testing + backtracking/DP-1.** File 02 §14–17, A9 + A10.1–10.5 (knapsack family cold ⭐). Weekend: finish offline notes; OS section B2 (⭐ items aloud).
7. **Week 7 — System design week ⭐.** §4 framework until automatic; do §4.2, §4.3, §4.5 ⭐ (your domain), §4.10 as full 45-min whiteboard runs aloud (record yourself ⭐); DP-2 + binary search (A10.6–12, A12). Weekend: DBMS B3 + Networking B4 ⭐ items; SQL drills 💻.
8. **Week 8 — Integration + behavioral + gaps.** Write all STAR stories (§5 ⭐ aloud ×2 each); file 02 §18–19 scenario drills aloud; Java/JVM B5 ⭐ skim; redo every problem you failed once ⭐; one full mock loop weekend (DSA 45 + machine coding 90 + design 45 + behavioral 30 — simulate the real day ⭐⭐). Light review only the final 2 days — rest beats cramming ⭐.

**Daily non-negotiables:** 1–2 DSA problems (spaced repeat of failures ⭐), 10 flash-questions from the ⭐⭐ pool answered aloud, one 💻 item actually typed.




## Legend (used in all files)

- ⭐ — asked very frequently; treat as non-negotiable. ⭐⭐ means it shows up in almost every loop.
- ➜ — typical follow-up chain. Interviewers rarely ask one question; they pull the thread. Practice answering the whole chain.
- 💻 — expect to write code for it (whiteboard, IDE, or machine-coding round).
- (hints in parentheses) — the key point the interviewer is fishing for, not a full answer.

## How to use this bank

1. **Don't read it linearly.** Pick a topic, attempt every question out loud or on paper _before_ looking anything up. Active recall beats re-reading by a wide margin.
2. **Answer the chains.** When you see ➜, keep going until you run out of depth. Where you stop is where the interviewer stops being impressed.
3. **Tier by experience:**
    - 0–2 yrs: Kotlin basics/null-safety/collections, Activity/Fragment lifecycle, RecyclerView, ViewModel/LiveData, DSA arrays→trees, OOP pillars.
    - 2–5 yrs: everything starred in coroutines/Flow, Compose recomposition & state, Hilt/Dagger, memory/perf, full DSA list, machine coding, LLD.
    - 5+ yrs / lead: internals (CPS, Binder, Looper, recomposition mechanics, ART), mobile system design, modularization, build & CI, trade-off questions.
4. **Time-box mock loops.** Simulate: 1 DSA (45 min) + 1 machine coding (90–120 min) + 1 Android deep-dive (60 min) + 1 system design (60 min).
5. **Generate model answers on demand.** Any question here can be expanded into a full model answer with code — ask for a section and a depth level.

## Honest caveats

- This is a synthesis of widely-reported questions up to early 2026, not a live crawl — company processes drift, so verify the latest loop structure for a specific company on Glassdoor/LeetCode Discuss the week before you interview.
- Frequency stars reflect aggregate reports for Indian product companies + global tech, weighted toward Bangalore-market Android roles.
- Version-specific facts (Compose, AGP, Android 15/16 behavior) move fast; cross-check anything version-sensitive against developer.android.com.