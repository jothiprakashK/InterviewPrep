# Kotlin Snippet Verification, Early 2026

Companion to `kotlin_interview_snippets_early_2026.kt`.

Purpose: record the current verification status for the standalone pure-Kotlin practice snippets and keep the remaining compile-check gap precise.

## Current Tooling Status

Checked in this workspace:

| Tool | Result |
| --- | --- |
| `java` | Available at `/usr/bin/java` |
| `kotlinc` | Not available on `PATH`; Android Studio bundled compiler found at `/Applications/Android Studio.app/Contents/plugins/Kotlin/kotlinc/bin/kotlinc` |
| `gradle` | Not available on `PATH` |

Because Android Studio bundles `kotlinc`, the standalone snippets can be compiler-verified in this workspace without Gradle.

## Smoke Harness Added

`kotlin_interview_snippets_early_2026.kt` now includes a `main` function with `check(...)` smoke tests for:

- `LruCache`
- `SlidingWindowRateLimiter`
- `SnakeGame`
- `normalizeSpaces`
- `fastPow`
- `sortPeopleByAge`
- `sortPeopleByAgeCounting`
- `planShardQueries`
- `twoSum`
- `productExceptSelf`
- `mergeIntervals`
- `longestSubstringWithoutRepeatingChars`
- `isValidBst`
- `numIslands`
- `coinChange`
- `topKFrequent`
- `searchRotated`
- `permutations`
- `subdomainVisits`

## Static Review Changes Made

- Replaced `ArrayDeque.first` property-style access with explicit `peekFirst()` calls to reduce compiler-version ambiguity around Java `Deque` interop.
- Updated `permutations` to sort input and skip duplicate choices, so duplicate characters do not produce duplicate permutation strings.
- Added command comments at the top of the Kotlin file for future compile/run verification.
- Avoided Android framework imports; the file remains pure Kotlin/JVM plus Java standard library collections.

## Compile And Run Command Used

```bash
'/Applications/Android Studio.app/Contents/plugins/Kotlin/kotlinc/bin/kotlinc' kotlin_interview_snippets_early_2026.kt -include-runtime -d /tmp/kotlin_interview_snippets.jar
java -jar /tmp/kotlin_interview_snippets.jar
```

Observed result:

- The compile command exited `0`.
- The run command exited `0`.
- No output was emitted, which is expected because every `check(...)` assertion passed.

## Status

Current status: compiler-verified and smoke-test verified in this workspace using the Android Studio bundled Kotlin compiler.

Future maintenance: rerun the commands above after changing `kotlin_interview_snippets_early_2026.kt`.
