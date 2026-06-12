# Android / Kotlin / CS Interview Question Bank — Master Index

A consolidated question bank built from the recurring question pool across public interview experiences (Glassdoor, LeetCode Discuss, GeeksforGeeks company archives), well-known prep repositories (Outcome School / Amit Shekhar's android-interview-questions, NeetCode 150, Blind 75, Striver's SDE sheet), official Kotlin & Android documentation, and conference/blog material (ProAndroidDev, droidcon, KotlinConf) — current as of early 2026.

## Files

| File                                                    | Contents                                                                                                        | Approx. size             |
| ------------------------------------------------------- | --------------------------------------------------------------------------------------------------------------- | ------------------------ |
| [[Kotlin Question Bank]]                                | Language, coroutines, Flow, internals                                                                           | ~240 questions           |
| [[Android question bank 1]]                               | Framework, Compose, architecture, perf, security, testing                                                       | ~360 questions           |
| `03-cs-fundamentals-question-bank.md`                   | DSA (pattern-wise problem list), OOP/LLD, OS, DBMS, networking, Java/JVM                                        | ~330 questions/problems  |
| `04-interview-patterns-machine-coding-system-design.md` | Round structures, company-wise patterns, machine-coding specs, mobile system design bank, behavioral, prep plan | ~60 build/design prompts |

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