⭐ = very frequently asked · ➜ = follow-up chain · 💻 = expect to code it · (parentheses) = the point being probed

This file covers how Android/Kotlin loops are actually structured, commonly reported company patterns, full machine-coding specs to practice against a timer, mobile system-design prompts with probe points, behavioral prep, resources, and an 8-week plan.

> Honesty note: company patterns below are synthesized from widely reported interview experiences (Glassdoor, LeetCode Discuss, Blind, prep communities) up to early 2026. Loops change by team, level, and quarter — always cross-check recent Glassdoor/LeetCode Discuss posts for the specific company + role + month before your interview.

---

## 1. Machine Coding Specs (practice against a 90–120 min timer)

Rules of the game ⭐: clarify scope in first 5 min → cut to MVP feature list aloud → architecture skeleton first (modules/classes, 10 min) → core flow working end-to-end before polish ⭐⭐ (a working demo with 70% features beats 100% architecture with nothing running) → narrate tradeoffs as you code → keep a "if I had more time" list for the debrief ⭐.

1. ⭐⭐ **Image loading library (mini-Glide)** — API: `lib.load(url).placeholder(d).error(d).into(imageView)`. Requirements: memory LRU cache + disk cache (size-bounded), request cancellation when view recycled ⭐ (the core judged behavior — tag the view), de-dupe in-flight requests for same URL ⭐, main-thread delivery, downsample to view size ⭐ (bitmap math from 02§14.4), concurrency cap. Follow-ups: lifecycle awareness, priority queue, GIF support stub.
2. ⭐⭐ **Infinite-scroll feed app** — given a paginated API (or fake repo): list with images + text, pagination with loading footer ⭐, pull-to-refresh, error + retry states per page ⭐, scroll-position survival across rotation ⭐⭐ (ViewModel + state restore), DiffUtil/ListAdapter or LazyColumn keys ⭐, offline cache last page (Room, stretch). The single most common spec — have this cold 💻.
3. ⭐⭐ **Debounced search (typeahead) screen** — TextField → 300ms debounce ⭐ → cancel stale requests (flatMapLatest ⭐ — they're testing exactly this) → min-2-chars filter → loading/empty/error states → recent-searches list (DataStore/Room) → highlight matched substring (stretch). Pure Flow-operator judgment round 💻.
4. ⭐ **File downloader manager** — queue multiple downloads, concurrency limit (e.g. 3) ⭐, pause/resume per item (Range headers — at least design it), progress notifications + in-app progress, retry with backoff ⭐, persist queue across process death (Room + WorkManager ⭐ the architecture answer), cancel. Probes: foreground service vs WorkManager decision ⭐ (02§5.6).
5. ⭐⭐ **Offline-first notes app** — CRUD notes locally (Room as SSOT ⭐), sync to fake/real API when online (outbox pattern ⭐⭐ — pending-ops table), conflict policy stated explicitly ⭐ (last-write-wins acceptable if argued), sync status per note in UI, WorkManager periodic + connectivity-triggered sync. The offline-first probe in app form.
6. ⭐⭐ **LRU cache with TTL (library, no UI)** 💻 — generic `Cache<K,V>` with capacity eviction (LRU) + per-entry TTL expiry, O(1) get/put, thread-safe ⭐ (Mutex or synchronized — justify), expiry strategy (lazy-on-read vs sweeper coroutine ⭐ discuss both), unit tests expected ⭐. Pure-Kotlin judged round; pairs with A4.5.
7. ⭐ **Analytics SDK (mini)** — API: `Analytics.log(event, props)`. Requirements: batching (size N or T seconds, whichever first ⭐ 💻 the Flow `chunked`/manual-buffer logic), disk persistence before send ⭐ (events survive crash), retry with backoff + dedupe (event IDs ⭐), session ID handling, thread-safe public API, app-background flush (ProcessLifecycleOwner ⭐). Design probes: payload schema, PII hygiene.
8. ⭐⭐ **Networking layer with token refresh** 💻 — Retrofit/OkHttp setup, auth interceptor, **single-flight refresh on 401 ⭐⭐** (N concurrent calls → one refresh, others wait — Mutex inside Authenticator), refresh-token-expired → logout event, tests with MockWebServer ⭐ (assert exactly one refresh call under concurrency — the money test). Directly from 02§12.3.
9. ⭐ **EventBus (mini)** 💻 — `subscribe(type, scope) / publish(event)`, type-safe via reified generics ⭐, main/background delivery option, lifecycle-scoped auto-unsubscribe ⭐ (no leaks — they check), sticky events (stretch), backed by SharedFlow ⭐ (discuss replay/buffer choices) or hand-rolled registry+weak refs.
10. ⭐⭐ **Rate limiter (pure Kotlin)** 💻 — token bucket: capacity, refill rate, `tryAcquire(): Boolean`, thread-safe, time injectable for tests ⭐ (Clock abstraction — testability signal). Follow-ups: sliding-window-log version, per-key limiter map ⭐, suspend `acquire()` that waits.
11. ⭐⭐ **Parking lot (LLD)** 💻 — entities (Lot/Floor/Spot types/Vehicle/Ticket), allocation strategy (nearest/first — Strategy pattern ⭐), entry/exit flow + fee calculation (pluggable pricing ⭐), spot-availability display. Code the model + 2 flows; they WILL add "now support EV charging spots" ⭐ — design for the pivot.
12. ⭐ **Tic-Tac-Toe / Snake & Ladder (playable, console fine)** 💻 — clean model (Board/Player/Game/Rules), win detection generalized to N×N (TTT ⭐), dice/snakes/ladders config-driven (S&L), turn engine; judged on OOP cleanliness + extensibility ("add a bot player" ⭐).
13. ⭐⭐ **Splitwise (LLD)** 💻 — users/groups/expenses, split types (equal/exact/percent — Strategy ⭐), balance sheet computation, **simplify debts ⭐ (min-cash-flow greedy/heap algorithm — the algorithmic core, practice it 💻)**, `showBalances(user)` API. Top-3 most-reported LLD.
14. ⭐ **Elevator system (LLD)** — state machine per car ⭐ (idle/moving/door), request scheduling strategy (nearest-car/scan — pluggable ⭐), internal vs external requests, multi-car dispatch; code the scheduler + simulate a request sequence.
15. ⭐ **Logger framework (LLD)** 💻 — levels, multiple appenders (console/file/remote — Observer/Strategy), async write queue ⭐ (Channel + consumer coroutine — don't block callers), formatter pluggable, log rotation (stretch), chain-of-responsibility for level filtering ⭐.
16. ⭐⭐ **BookMyShow seat booking (LLD)** — shows/screens/seat map, **concurrent seat locking ⭐⭐ (the entire point: pessimistic lock with TTL hold vs optimistic version-check — implement TTL hold 💻)**, booking flow (lock → pay window → confirm/release), seat-map query. Fintech/commerce loops love this.
17. ⭐ **Stopwatch / Pomodoro timer app** — start/pause/reset/lap, survives rotation ⭐ (where does ticking live — ViewModel + flow ticker 💻 from 01§8), survives process death (elapsed-anchor timestamp in SavedState/DataStore ⭐ not a counter — the insight judged), notification while backgrounded (FGS decision ⭐).
18. ⭐ **Currency converter / calculator app** — rates from API + cached (stale-while-revalidate ⭐), offline works with last rates + staleness label ⭐, conversion logic unit-tested 💻, input edge cases (locale decimal separators — stretch). Take-home favorite: judged on tests + README.
19. ⭐ **Multi-step form / quiz app** — N steps with validation per step, state machine for navigation ⭐, answers survive process death ⭐⭐ (SavedStateHandle + DataStore draft — the judged behavior), progress indicator, summary + edit-from-summary, timer per question (quiz variant 💻 ticker again).
20. ⭐ **Chat screen (UI-focused)** — message list (multi-view-type ⭐ from 02§8.5), send with optimistic local echo ⭐ (pending→sent→failed states + retry tap), day separators (DiffUtil/keys care), input bar with ime padding (Compose ⭐), fake socket emitting incoming messages (Flow). Pairs with §4.3 design.
21. ⭐⭐ **Live cricket score widget / contest leaderboard (fantasy-domain)** 💻 — score header updating from a fake stream (StateFlow ⭐), ball-by-ball event list, leaderboard with rank-change animations (DiffUtil payloads ⭐ / Compose keys), reconnect + backfill on app resume ⭐ (the design judged: last-event-ID → replay), offline shows last-known + staleness timestamp ⭐. Walk in with this one pre-thought — it's your domain story.
22. **JSON parser or expression evaluator (pure logic)** 💻 — recursive-descent mini-parser or infix calculator (shunting-yard/two-stack ⭐ from A5.4); appears at companies testing raw coding under structure.

---

## 2. Mobile System Design Prompts (45–60 min each)

**The framework ⭐⭐ (rehearse until automatic):** (1) Requirements 5 min — functional (3–5 bullets max, cut scope aloud ⭐) + non-functional (offline? realtime? scale? battery? low-end devices? ⭐ ask these — asking IS the signal). (2) API contract — endpoints/payloads, pagination style (cursor ⭐ B3.11), realtime channel choice (B4.11 table). (3) Client architecture — layers diagram (UI→ViewModel→Repo→sources ⭐), module boundaries, DI mention. (4) Data & caching — SSOT, Room schema sketch ⭐, cache policy (TTL/SWR), image strategy. (5) Sync/realtime — push vs pull, WebSocket lifecycle (reconnect/backoff/heartbeat/backfill ⭐⭐), outbox for writes ⭐, conflict policy. (6) Edge cases ⭐⭐ — process death mid-flow, rotation, poor network (timeout/retry/jitter), low memory, token expiry mid-session, clock skew (where relevant). Volunteering these unprompted is what "senior" sounds like. (7) Perf/metrics — startup, scroll, payload size; what you'd instrument (vitals + funnel events ⭐). (8) Tradeoff summary — 30-sec recap of the 2–3 decisions and their costs ⭐.

1. ⭐⭐ **Design an image loading library** — the SDK-design canonical (caching levels, cancellation, dedupe, downsampling, API ergonomics ⭐, lifecycle integration); machine-coding spec §3.1 is its little sibling — be ready in both formats.
2. ⭐⭐ **Design a news/social feed** — cursor pagination ⭐, Room-backed SSOT + RemoteMediator ⭐, image prefetch policy, like/comment optimistic writes + outbox ⭐, ad/heterogeneous items (multi-type), feed ranking refresh vs scroll-position preservation tension ⭐ (probe: "user pulls to refresh — what happens to their position?"), prefetch-ahead distance, jank budget (02§14.7).
3. ⭐⭐ **Design a chat app (1:1 + groups)** — WebSocket lifecycle ⭐⭐ (connect/auth/heartbeat/reconnect-with-jitter/backfill via last-message-ID), message states (sending/sent/delivered/read ⭐ receipts fan-out), local-first send (outbox + idempotency keys ⭐⭐ — dedupe on server), ordering (server timestamps vs sequence numbers ⭐ clock-skew probe), pagination of history, encryption recognition (E2EE complexity honesty ⭐), push when socket dead (FCM data messages ⭐ 02§18.2), group fan-out cost awareness.
4. ⭐⭐ **Design offline-first sync (notes/docs/tasks)** — the architecture purity test: Room SSOT ⭐, outbox with op-log vs state-sync tradeoff ⭐, conflict strategies (LWW vs field-merge vs CRDT recognition ⭐ — pick LWW and defend, name CRDTs for collaborative text), sync triggers (connectivity callback + periodic + push-nudge ⭐), tombstones for deletes ⭐ (the probe everyone forgets), schema versioning across app updates.
5. ⭐⭐ **Design a live sports score app (your domain ⭐ — expect this at Dream11/MPL/any RMG loop)** — fan-out architecture: source feed → backend → clients via WebSocket vs SSE vs FCM vs adaptive polling ⭐⭐ (tier it: live-match screen = socket; backgrounded = FCM high-priority; list screen = 30s poll — the tiered answer wins ⭐), payload design: full state vs deltas ⭐ (delta + periodic full-state checkpoint for resync), reconnect → last-event-ID backfill ⭐, spike handling at toss/wicket moments (connection storms → jittered reconnect, CDN-cached snapshot fallback ⭐), leaderboard consistency (eventual ⭐ — points settle, show "calculating"), battery (socket only while screen on ⭐), low-end devices + 2G (compressed deltas), contest-join concurrency (server-side; client shows optimistic + reconcile ⭐). Prepare to contrast with what ParlayPlay/DFS actually does — real stories beat theory ⭐⭐.
6. ⭐ **Design push notifications end-to-end** — FCM pipeline (token lifecycle ⭐⭐ register/rotate/sync-to-server — the most-probed detail, 02§18.2), data vs notification messages decision ⭐, dedupe (notification IDs), deep-link routing + back-stack ⭐ (02§2.8 scenario), delivery tracking funnel (sent→delivered→opened ⭐ what's measurable), channels/preferences sync, OEM-killer reality ⭐, quiet hours/rate limiting per user.
7. ⭐⭐ **Design an analytics SDK** — §3.7 at design scale: API surface (typed events vs free-form ⭐ schema governance), batching/compression, disk queue durability ⭐ (crash-safe before-send persistence), backpressure (drop policy when queue full ⭐ — oldest? sampled?), exactly/at-least-once honesty ⭐ (at-least-once + server dedupe), clock skew (client vs server time ⭐ send both), session definition ⭐ (30-min background timeout convention), SDK constraints: tiny size, no crashes propagate ⭐, thread-safety, privacy/consent gates ⭐.
8. ⭐ **Design a video streaming app (mini-YouTube/Reels)** — ABR/HLS-DASH concept ⭐ (manifest + segments + quality ladders — recognition depth), ExoPlayer/Media3 integration points, preload next-N strategy (reels ⭐ — aggressive prefetch vs data cost tradeoff), player pooling for feed (1–2 instances reused ⭐), cache (downloaded segments LRU), watch-position sync, audio focus + PiP, DRM recognition (Widevine levels), metrics: startup-to-first-frame ⭐, rebuffer ratio ⭐.
9. ⭐⭐ **Design live location sharing / ride tracking (Uber-style)** — driver side: FusedLocationProvider intervals vs battery ⭐⭐ (adaptive: high-accuracy on-trip, coarse idle — THE tradeoff of this question), FGS with location type ⭐ (02§5.4 policy), batching + dead-reckoning/interpolation on rider's map ⭐ (smooth animation between 4s updates 💻 concept), transport: socket up + FCM fallback, map-matching/snap-to-road recognition, offline driver (queue points, backfill ⭐), geofencing for arrival, privacy (precise vs approximate, trip-scoped consent ⭐).
10. ⭐⭐ **Design a payments/UPI flow (fintech loops ⭐)** — idempotency keys end-to-end ⭐⭐ (client-generated per attempt; retry-safe — the round hinges here), state machine: initiated→pending→success/failure/REVERSED ⭐ (pending is a real state with UI ⭐ — never infer success from timeout), polling vs push for status ⭐ (poll with backoff + push nudge), double-tap/double-debit prevention (client debounce + server idempotency ⭐ both layers), security stack: pinning, Keystore, no-screenshot, root signals (02§15), webhooks vs client-poll reconciliation, offline queue? (NO for payments — explain why queuing money mutations differs from notes ⭐⭐ the judgment probe), audit trail.
11. ⭐ **Design a feature-flag / A-B experiment SDK** — flag fetch + cache (startup race: cached-then-refresh vs block ⭐ — never block cold start, define staleness budget), bucketing (deterministic hash(userId+salt) ⭐ 💻 sticky assignment client-side vs server-assigned), exposure logging ⭐ (log at evaluation — the analytics tie-in), targeting rules eval, kill-switch flags (polling cadence vs FCM push for emergencies ⭐), offline defaults ⭐ (code-shipped fallbacks), gradual rollout %, SDK API ergonomics (`flags.isEnabled("x")` sync-from-cache ⭐).
12. ⭐⭐ **Design an app for 2G / low-end devices (Meesho/Tier-2 India classic ⭐)** — payload diet: gzip/protobuf, image pipeline (WebP, CDN resize params ⭐, quality ladders by network class ⭐ — NetworkCapabilities-based), aggressive caching + offline browse ⭐, skeleton screens + progressive render, APK size (AAB, on-demand features ⭐), memory (low RAM: trim caches, no big bitmaps), request coalescing + batch APIs ⭐, retry with jitter, lite-mode toggle ⭐, measure: TTI on a real low-end device matrix ⭐ (name it as your success metric).
13. ⭐ **Design search with typeahead (app-side)** — §3.3 at design scale: debounce + cancel ⭐, suggest API contract (prefix → ranked suggestions; cursor for full results), client cache of recent/popular (trie in memory ⭐ A6.9 crossover), result caching with SWR, analytics on query funnels, spell-correct/recognition, pagination + filters state machine, voice input recognition.
14. ⭐ **Design Stories (Instagram-style)** — prefetch policy ⭐ (next user's first story while viewing — the core question: how far ahead vs data cost), media cache eviction, segment progress + gestures state machine, seen-state sync (batched ⭐ not per-view), 24h expiry (client clock vs server ⭐ — server-authoritative + local hide), upload pipeline (transcode → chunked upload §4.16 ⭐ crossover), viewer-list scale recognition.
15. ⭐ **Design a crash reporting SDK** — catching: `Thread.UncaughtExceptionHandler` ⭐ (chain the default! ⭐ — the implementation detail they probe) + ANR detection (watchdog thread ⭐ 5s main-ping concept) + native (signal handlers, recognition), persist crash to disk synchronously-ish before death ⭐ (process is dying — minimal-IO format), upload next launch ⭐ (never in crash handler), symbolication (mapping.txt upload at build ⭐ 02§14.8 crossover), dedupe/grouping (stack fingerprint ⭐), breadcrumbs ring buffer ⭐, sampling + privacy, SDK-must-never-crash-the-app ⭐ (catch-all + disable switch).
16. ⭐ **Design a chunked resumable file uploader** — chunking (size tradeoff ⭐), parallel vs sequential chunks (mobile: 2–3 parallel ⭐), resume protocol (server returns received-chunk-set / offset ⭐ — design the handshake 💻), integrity (per-chunk + final checksum ⭐), WorkManager orchestration (constraints, backoff, survives reboot ⭐⭐ the Android-architecture core), progress aggregation to UI across process death, WiFi-only constraint option, dedupe by content hash (stretch).
17. **Design app startup architecture for a super-app** (senior/staff flavor) — module init graph (App Startup ⭐), lazy feature loading, baseline profiles strategy, startup budget enforcement in CI (Macrobenchmark gate ⭐), DI graph cost, splash-to-interactive funnel metrics.

---


## 3. Mobile System Design and Machine Coding Prompts

For each prompt, practice for 45 minutes: 5 min clarify, 5 min approach, 5 min classes, 25 min Kotlin, 5 min hardening.

| ID | Priority | Mode | Prompt | Must cover |
| --- | --- | --- | --- | --- |
| MCD-001 | H | CODE/DESIGN | LRU memory cache with capacity and thread safety. | O(1), eviction, synchronization, tests. |
| MCD-002 | H | CODE/DESIGN | Image loading library for feed. | Cache hierarchy, request cancellation, dedupe, lifecycle, placeholders. |
| MCD-003 | H | CODE/DESIGN | Offline-first news/feed app. | DB SSOT, repository, refresh, pagination, errors. |
| MCD-004 | H | CODE/DESIGN | Netflix-style home screen with nested carousels. | Section model, RecyclerView/Compose, image loading, performance. |
| MCD-005 | H | CODE/DESIGN | Instant search with debounce and recent searches. | Flow, cancellation, cache, UI states. |
| MCD-006 | H | CODE/DESIGN | File downloader with pause/resume/progress. | WorkManager/foreground, persistence, retries. |
| MCD-007 | H | CODE/DESIGN | Upload queue with unreliable network. | Offline queue, backoff, idempotency, progress. |
| MCD-008 | M | CODE/DESIGN | Analytics SDK. | Event queue, batching, privacy, flush policy. |
| MCD-009 | M | CODE/DESIGN | Logging SDK. | Levels, sinks, rotation, redaction. |
| MCD-010 | H | CODE/DESIGN | Rate limiter for API calls. | Window/token bucket, concurrency, tests. |
| MCD-011 | H | CODE/DESIGN | Token refresh manager. | Single-flight refresh, retry original, logout state. |
| MCD-012 | M | CODE/DESIGN | In-app notification center. | Local cache, read state, pagination, sync. |
| MCD-013 | M | CODE/DESIGN | Chat screen. | Local-first messages, websocket, ordering, paging. |
| MCD-014 | M | CODE/DESIGN | Location sharing feature. | Permission, battery, foreground service, privacy. |
| MCD-015 | M | CODE/DESIGN | Feature flag client. | Defaults, cache, targeting, refresh, failure modes. |
| MCD-016 | M | CODE/DESIGN | A/B experiment assignment. | Stable bucketing, cache, analytics, privacy. |
| MCD-017 | H | CODE | View hierarchy traversal. | DFS/BFS over views/tree nodes, filters, complexity. |
| MCD-018 | H | CODE | Merge intervals in Kotlin. | Sort, merge invariant, O(n log n). |
| MCD-019 | H | CODE | Count subdomain visits. | String parsing, hash map aggregation. |
| MCD-020 | H | CODE | Generate permutations of a string. | Backtracking, duplicates, complexity. |
| MCD-021 | H | CODE/DESIGN | Design and code the core data structures for Snake game. | Deque for body, set for occupied cells, collision, growth, O(1) move. |
| MCD-022 | H | DESIGN | Design bidirectional sync between local SQLite and remote MySQL/server DB. | Local outbox, server version, idempotency, conflict policy, WorkManager, offline states. |
| MCD-023 | M | CODE | Remove unnecessary spaces from a string of words. | Tokenization or single-pass write, trimming, O(n), edge cases with leading/trailing spaces. |
| MCD-024 | M | CODE | Implement fast power `a^b`. | Exponentiation by squaring, negative exponent if needed, overflow discussion. |
| MCD-025 | M | CODE/DESIGN | Sort a very large array of `Person` objects by age. | Comparator/counting sort if bounded age, memory tradeoffs, stable sort if required. |
| MCD-026 | M | DESIGN | Split a search query across multiple machines. | Tokenization, sharding, fan-out/fan-in, ranking merge, latency, partial failure. |


## 4. High-Yield Android Domain Mock Scripts

### Mock 1: Offline feed

Prompt: "Build a feed screen that shows cached posts immediately, refreshes from network, supports pull-to-refresh, and works offline."

Expected direction:

- Clarify pagination, freshness, failure UI, authentication, data size.
- Classes: `PostDto`, `PostEntity`, `Post`, `FeedUiState`, `FeedRepository`, `RemoteDataSource`, `PostDao`, `FeedViewModel`.
- DB is source of truth. UI collects DAO Flow through repository. Refresh writes DB. Network errors become UI effects/state without clearing cached content.
- Mention WorkManager for background sync, Room migrations, retry policy, and tests.

### Mock 2: Image loader

Prompt: "Design and implement a simple image loading library for a scrolling list."

Expected direction:

- API: `load(url, targetSize): Flow<ImageResult>` or suspend + callback.
- Memory cache, disk cache, network source.
- Deduplicate in-flight requests by key.
- Cancel request when ViewHolder is recycled or Composable leaves composition.
- Downsample before caching; avoid decoding full-size bitmap.
- Thread safety and memory pressure hooks.

### Mock 3: Search

Prompt: "Implement search with debounce, cancellation, empty state, recent searches, and retry."

Expected direction:

- `MutableStateFlow(query)`.
- `debounce`, `distinctUntilChanged`, `flatMapLatest`.
- Repository maps API/DB results into domain.
- Recent searches local store; cache results by query.
- Tests with virtual time.

### Mock 4: Nested carousel home

Prompt: "Implement a home page similar to Netflix with vertical rows and horizontal items."

Expected direction:

- Data model: `HomeSection(id, title, items)`.
- RecyclerView: outer `ListAdapter`, inner `ListAdapter`, shared view pool, image cancellation, stable IDs.
- Compose: `LazyColumn`, `items(key=...)`, nested `LazyRow`, stable immutable models.
- Pagination at section and item level if needed.
- Discuss jank prevention.

### Mock 5: Background upload

Prompt: "Users can upload files. Upload must continue when app is backgrounded, show progress, retry on network loss, and support cancel."

Expected direction:

- WorkManager or foreground service depending immediacy/user visibility.
- Persist job state.
- Progress observation via WorkInfo/DB.
- Constraints, retry/backoff, idempotent upload token.
- Notification for long-running foreground work.
