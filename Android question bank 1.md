# 02 — Android Question Bank

⭐ = very frequently asked · ➜ = follow-up chain · 💻 = expect to code/whiteboard it · (parentheses) = the point being probed

---

## 1. Platform & App Fundamentals

1. ⭐ Name the four app components and what each is for; which need manifest registration; which can be entry points into your process.
2. ⭐ What is the `Application` class — lifecycle, valid uses, why stuffing init there hurts startup ➜ lazy init / App Startup library.
3. ⭐⭐ Walk through what happens when the user taps your app icon — full chain: Launcher → `startActivity` → system_server/ATMS → Zygote fork ⭐ → app process → `bindApplication` → `ActivityThread.main()` → Looper → Application.onCreate → Activity launch. Senior loops love this.
4. What is Zygote and why fork from it? (preloaded framework classes/resources, copy-on-write memory sharing).
5. ⭐ ART vs Dalvik — AOT vs JIT; modern ART = AOT + JIT + profile-guided compilation (since N) ➜ what baseline profiles plug into ➜ what is dex? dex2oat? `.odex/.vdex/.art` (recognition level).
6. What's inside an APK? (dex, resources.arsc, res/, lib/<abi>/, manifest, META-INF signatures) ➜ AAB vs APK ⭐ — why Play wants bundles (per-device delivery), split APKs, dynamic feature modules.
7. App sandboxing — Linux user per app, internal storage permissions; how two apps can share a process/UID (sharedUserId — deprecated) and data (ContentProvider, FileProvider).
8. ⭐ What is an ANR? Thresholds (5s input dispatch, ~10s broadcast fg, ~20s service fg), what triggers each type, where traces land (`/data/anr`, Play vitals) ➜ how you'd debug one from the field.
9. Process priority/oom_adj buckets: foreground, visible, service, cached — how the Low Memory Killer chooses victims ⭐ ties into "why did my app restart from scratch".
10. What is `system_server`? AMS/ATMS, WMS, PMS at recognition level.
11. 64-bit requirement, ABIs (`arm64-v8a`, `armeabi-v7a`, x86_64) and APK splits.
12. App backup (`allowBackup`, Auto Backup) — security angle.
13. Multi-process apps (`android:process`) — when (rare) and the costs (separate Application instance, no shared statics, SharedPreferences not multi-process safe ⭐ gotcha).
14. What changes when `targetSdkVersion` increases vs `compileSdkVersion` vs `minSdkVersion` ⭐ — define all three and what actually gates behavior changes.

## 2. Activity & Lifecycle

1. ⭐⭐ Full Activity lifecycle — every callback in order; what work belongs in each; which are guaranteed vs not (onDestroy not guaranteed).
2. ⭐⭐ Activity A starts Activity B — exact callback interleaving (A.onPause → B.onCreate/onStart/onResume → A.onStop) ➜ and on back from B ➜ why is A.onPause first? (visible-behind/transition) 💻 ordering question, asked everywhere.
3. ⭐ Home button vs Back button vs `finish()` — lifecycle differences; when is the task preserved.
4. ⭐ Dialog shown over an Activity — which callbacks fire? (none for a `Dialog`; transparent/dialog-themed _Activity_ → onPause only, no onStop) classic trick question.
5. ⭐⭐ Rotation: full callback sequence including `onSaveInstanceState`/`onRestoreInstanceState` ➜ when exactly is onSaveInstanceState called relative to onStop (API 28 changed the order) ➜ what's saved automatically (view hierarchy with IDs) vs what you must save ➜ Bundle size limits (TransactionTooLargeException ~1MB shared binder buffer ⭐).
6. ⭐⭐ Configuration change vs process death — two different beasts: what survives each (ViewModel survives config change but NOT process death; savedInstanceState survives both) ⭐⭐ — and how `SavedStateHandle` bridges it ➜ how do you _test_ process death (terminate via Studio/`adb shell am kill`, "Don't keep activities").
7. `android:configChanges="orientation|screenSize"` — what it actually does, why it's a last resort.
8. ⭐⭐ Launch modes: `standard`, `singleTop`, `singleTask`, `singleInstance`, `singleInstancePerTask` — define + give one legit use each (notifications → singleTop/singleTask; launchers/dialers → singleInstance) ➜ `onNewIntent` (and remember `setIntent`) ➜ taskAffinity ➜ Intent flags `FLAG_ACTIVITY_NEW_TASK`, `CLEAR_TOP`, `SINGLE_TOP`, `CLEAR_TASK`, `NO_HISTORY` — flag vs manifest precedence 💻 scenario: "notification opens detail screen, back should go to home of your app — design the stack."
9. ⭐ Tasks & back stack — what a task is, recents, `Intent.FLAG_ACTIVITY_MULTIPLE_TASK`, `documentLaunchMode` (light).
10. `onRestart` — when does it fire; pull-to-foreground path.
11. ⭐ Activity Result API (`registerForActivityResult`) vs deprecated `onActivityResult` — why the change (decoupling, process-death safety, type-safe contracts) 💻 request a permission + pick an image.
12. `setResult` + finish ordering; getting results across process death.
13. `isFinishing` vs `isDestroyed` — leak-guard checks before UI updates.
14. ⭐ Why must heavy work not run in `onCreate`? Cold-start connection (see perf section).
15. `onUserLeaveHint`, `onTrimMemory` ⭐ (responding to memory pressure levels), `onLowMemory`.
16. Multi-window / picture-in-picture lifecycle: `onPause` but visible — which callback signals "user attention" now? (`onTopResumedActivityChanged`).
17. Predictive back gesture — what it is, opt-in flag, `OnBackPressedDispatcher` vs overriding `onBackPressed` (deprecated) ⭐ modern loops check this.
18. `recreate()` — when you'd call it (theme/locale change).
19. Splash screen: the Android 12 SplashScreen API vs legacy splash Activities ⭐ — keep-on-screen condition, why a dedicated splash Activity is now an anti-pattern.
20. Lifecycle of an Activity in the background being killed: which callbacks do you get? (none beyond what already ran — onDestroy may never fire) ⭐ conceptual filter.

## 3. Fragments

1. ⭐⭐ Fragment lifecycle — all callbacks including `onAttach`, `onCreateView`, `onViewCreated`, `onDestroyView` vs `onDestroy`, `onDetach`; map them against the host Activity's states.
2. ⭐⭐ Why are there two lifecycles — `lifecycleOwner` vs `viewLifecycleOwner`? What bug does observing LiveData/Flow with the wrong one cause (duplicate observers / leaked view refs after detach) ⭐ real-bug favorite ➜ why view references must be nulled in `onDestroyView` (or use ViewBinding properly) ➜ what happens to a fragment on the back stack (view destroyed, instance retained).
3. ⭐ `add` vs `replace` in transactions — lifecycle effects on the existing fragment; `addToBackStack` semantics with each; `show/hide` vs `detach/attach`.
4. ⭐ `commit` vs `commitNow` vs `commitAllowingStateLoss` — what "state loss" means, when commit after onSaveInstanceState throws, when allowing loss is defensible.
5. ⭐ Why does a Fragment need a public no-arg constructor / why pass data via `arguments` Bundle not constructor params? (recreation by FragmentFactory/reflection on process death) ➜ `FragmentFactory` for constructor injection.
6. ⭐ Fragment↔Fragment and Fragment↔Activity communication options ranked: shared ViewModel (activity-scoped) ⭐, Fragment Result API, callbacks/interfaces (legacy), why not direct references/EventBus.
7. `childFragmentManager` vs `parentFragmentManager` vs activity's `supportFragmentManager` — pick the right one for a fragment hosting a ViewPager2.
8. ViewPager2 + fragments: `FragmentStateAdapter`, offscreenPageLimit, lifecycle of off-screen pages (deprecated `setUserVisibleHint` → `setMaxLifecycle`).
9. Retained fragments (`setRetainInstance`) — why deprecated (ViewModel replaced it); headless fragments historically (e.g., old permission/result patterns).
10. `DialogFragment` — why over raw `Dialog` (lifecycle, rotation survival); `BottomSheetDialogFragment`.
11. Fragment back stack vs Activity back stack vs Navigation component back stack — who handles system Back ⭐ in a single-Activity app.
12. Fragment transactions are async — what does that mean for querying `findFragmentByTag` right after `commit` ➜ `executePendingTransactions`.
13. `onSaveInstanceState` in fragments; `SavedStateHandle` in fragment-scoped ViewModels.
14. Why is the fragment view recreated when returning via back stack and how do you avoid re-fetching data ⭐ (observe from VM; don't load in `onViewCreated` unconditionally).
15. Memory leaks specific to fragments: adapter holding view refs after onDestroyView, RecyclerView adapter set with viewLifecycle mismatch 💻 spot-the-leak.
16. Single-Activity architecture — arguments for/against ⭐ design discussion.

## 4. Intents, IPC & Inter-component Communication

1. ⭐ Explicit vs implicit intents; how the system resolves an implicit intent (intent filters: action/category/data; `queryIntentActivities`) ➜ Android 11 package visibility (`<queries>`) ⭐ post-11 gotcha ➜ disambiguation dialog / `Intent.createChooser`.
2. ⭐ Intent filters — action/category/data scheme-host-path; why `DEFAULT` category matters for activities.
3. ⭐ `PendingIntent` — what it is (token to act as your app), who fires it; mutability `FLAG_IMMUTABLE`/`FLAG_MUTABLE` required since 12 ⭐, `FLAG_UPDATE_CURRENT`, request-code uniqueness bugs (identical PIs overwriting extras) 💻 notification-payload bug.
4. ⭐⭐ Parcelable vs Serializable — why Parcelable on Android (no reflection, no temp GC garbage), `@Parcelize` ➜ when Serializable is fine ➜ can you pass a Bitmap? size limits ➜ what is the Binder transaction buffer (~1MB per process, shared) and `TransactionTooLargeException` ⭐ — strategies (pass IDs, persist + pass key).
5. ⭐ What is Binder? Kernel driver, proxy/stub, how a method call crosses processes; oneway calls; binder threads (default pool ~16) — senior depth ➜ where you use Binder daily without noticing (every framework call, `ServiceConnection`).
6. AIDL — when you actually need it (exported multi-process services), `in/out/inout`, threading (incoming calls on binder pool, not main ⭐).
7. `Messenger` vs AIDL — serialized single-thread queue vs concurrent.
8. ⭐ BroadcastReceiver — manifest-declared vs context-registered; implicit broadcast restrictions since Android 8 ⭐ (which exemptions remain: BOOT_COMPLETED, locale, etc.); ordered broadcasts; `goAsync()` + its ~10s budget; exported receivers + Android 13 `RECEIVER_EXPORTED` flag requirement ⭐ recent.
9. LocalBroadcastManager deprecated — replacements (shared Flow, callbacks) and why.
10. ⭐ ContentProvider — when to build one (sharing data cross-app, SAF/MediaStore integration, also: app-startup trick — how libraries auto-init via providers ⭐ neat internals question); URI matching, permissions per-URI grants; `FileProvider` for sharing files ⭐ (why `file://` URIs throw FileUriExposedException since N).
11. ⭐ Deep links vs Android App Links — `autoVerify`, assetlinks.json, what verification buys (no chooser) ➜ deferred deep links (Play Install Referrer) ➜ security: validating deep-link params ⭐ fintech loops.
12. Sharing data between two of _your_ apps today (signature permissions, ContentProvider, shared Keystore? no —) discuss options.
13. `Intent.ACTION_SEND` / share sheets; `Direct Share`.
14. Sticky broadcasts — why dead. System broadcasts you still rely on (connectivity via callbacks now ⭐ — `NetworkCallback` over CONNECTIVITY_ACTION).

## 5. Services & Background Work

1. ⭐⭐ Started vs Bound services — lifecycles (`onStartCommand` vs `onBind`), can one be both, `START_STICKY` vs `START_NOT_STICKY` vs `START_REDELIVER_INTENT` ⭐ define + use case each.
2. ⭐ Does a Service run on a background thread? (No — main thread ⭐ perennial trap) ➜ so how do you do work in one.
3. ⭐⭐ Foreground services — when justified; `startForeground` 5-second rule; notification requirement; **FGS types mandatory since Android 14** (`mediaPlayback`, `location`, `dataSync`...) + runtime prerequisites ⭐ recent and asked; Android 12 restrictions on launching FGS from background (exemptions).
4. ⭐⭐ WorkManager — when it's the right tool (deferrable + guaranteed); constraints, backoff, unique work + `ExistingWorkPolicy`, chaining with input/output Data, periodic minimum 15min ⭐, expedited work, `CoroutineWorker`, observing via WorkInfo, how it survives reboot (persists to Room DB + schedules via JobScheduler/AlarmManager under the hood ⭐ internals) ➜ long-running workers via `setForeground`.
5. ⭐⭐ Decision matrix: coroutine in ViewModel vs WorkManager vs Foreground Service vs AlarmManager vs JobScheduler vs FCM push — pick per scenario: "sync every hour", "upload must survive app kill", "music playback", "exact 9:00 AM reminder" (exact alarms permission `SCHEDULE_EXACT_ALARM` Android 12+/13 changes ⭐), "server-triggered refresh".
6. ⭐ Doze mode & App Standby (buckets) — what gets deferred, maintenance windows, `setExactAndAllowWhileIdle`, battery optimization exemption ethics/Play policy.
7. Background execution limits since O ⭐ — why `startService` from background throws (`IllegalStateException`), the `startForegroundService` contract.
8. Bound service to an Activity — `ServiceConnection` callbacks, what happens on rotation, binding from Application context.
9. `IntentService` deprecated — what replaced the pattern (WorkManager / coroutines) and why it died (O limits).
10. JobIntentService, Sticky services keeping apps "alive", vendor killers (Chinese OEMs) — pragmatic discussion ⭐ India-market reality question.
11. Music player architecture: MediaSessionService / Media3, notification controls — overview level unless media role.
12. How would you implement "upload 50 photos reliably, pausable, with progress UI" ⭐ mini system-design (WorkManager + foreground type dataSync + notification + Room queue).

## 6. Context

1. ⭐⭐ What is `Context`? Types: Application vs Activity vs Service vs ContextWrapper/ContextThemeWrapper — capabilities table (who can inflate themed UI, show dialogs, start activities without NEW_TASK).
2. ⭐⭐ When to use Application vs Activity context — and the canonical leak: static field / singleton / long-lived object holding an Activity context 💻 spot-and-fix ➜ why a Toast/Glide with Activity context can leak ➜ why dialogs _need_ Activity context (window token, theme).
3. `getApplicationContext()` vs `requireContext()` vs `getBaseContext()` — and Fragment's context nullability windows.
4. `ContextCompat` and what configuration-sensitive things Context carries (resources, locale, theme, display) — why `createConfigurationContext` for per-screen locale.
5. Memory cost of passing Context into utility/singleton classes — DI alternative (`@ApplicationContext` in Hilt) ⭐.

## 7. Views & the Classic UI System

1. ⭐⭐ How does Android render a frame? Vsync + Choreographer → measure → layout → draw → RenderThread/GPU; the 16.6ms (60Hz) budget; what "jank" is technically (missed frames) ➜ where does your code run in that pipeline.
2. ⭐⭐ `onMeasure` — MeasureSpec modes EXACTLY/AT_MOST/UNSPECIFIED, who imposes them, `setMeasuredDimension`; `onLayout` for ViewGroups; `onDraw` rules (no allocation ⭐ why).
3. ⭐ `invalidate()` vs `requestLayout()` vs `postInvalidate()` — which pipeline stages each re-runs; calling from a worker thread.
4. ⭐ Build a custom view 💻 — extend View vs ViewGroup vs compound control; custom XML attrs (`declare-styleable`, `obtainStyledAttributes` + recycle); saving view state (`onSaveInstanceState`/BaseSavedState); classic asks: circular progress, OTP input, rating bar, sliding puzzle tile.
5. ⭐⭐ Touch event pipeline — `dispatchTouchEvent` → `onInterceptTouchEvent` (ViewGroup) → `onTouchEvent`; return values' meaning; `ACTION_DOWN` choosing the target; `requestDisallowInterceptTouchEvent` 💻 scenario: horizontal carousel inside vertical scroll fighting — fix it ⭐; `GestureDetector`; click vs touch ordering; `ACTION_CANCEL` when intercepted.
6. Nested scrolling (NestedScrollingParent/Child), CoordinatorLayout + AppBarLayout behaviors — how collapse-on-scroll works (Behavior system) — mid/senior.
7. ⭐ ConstraintLayout — chains (+styles), barriers, guidelines, dimension ratio, 0dp match_constraint; why flat hierarchies beat nested LinearLayout weights (double taxation ⭐ — explain why nested weights measure twice).
8. `ViewStub`, `<include>`/`<merge>` ⭐ — what `merge` eliminates; lazy inflation.
9. Window/Surface model: what is a Window, DecorView, who is WindowManager; what is a Surface/SurfaceView vs TextureView ⭐ (separate surface composited by SurfaceFlinger vs in-hierarchy texture — video/camera/maps trade-offs).
10. Hardware acceleration — what's GPU-backed, unsupported ops, `LAYER_TYPE_SOFTWARE` uses (some shaders/dashed lines historically).
11. Overdraw — what it is, find it (GPU overdraw debug), fix it (remove backgrounds, clipRect).
12. ⭐ dp / sp / px / dpi — convert 48dp to px at xxhdpi 💻 mental math; why sp for text (user font scale) and the large-font-design implications; density buckets and resource qualifier resolution order ⭐ (how the system picks `values-sw600dp-night-hi`).
13. `View.post()` — why it gives you measured dimensions; `ViewTreeObserver.OnGlobalLayoutListener` (+ remove!), `doOnLayout`.
14. Canvas drawing: Paint, Path, clipping, `saveLayer` cost; draw text centered 💻 micro-task.
15. Property animations vs View animations vs Drawable/Vector animations ⭐ — why ViewPropertyAnimator/ObjectAnimator over the legacy alpha/translate XML (which only moves pixels, not touch targets ⭐ trick); `MotionLayout` (awareness); physics-based (spring) — light.
16. Bitmap in an ImageView: scaleTypes, `adjustViewBounds`; nine-patch.
17. Themes vs styles vs attributes (`?attr/colorPrimary`) ⭐ — theme overlays, Material3 dynamic color awareness; dark theme via `-night` + `AppCompatDelegate`.
18. `ViewBinding` vs `DataBinding` vs `findViewById` vs Kotlin synthetics (dead) ⭐ — costs/benefits; why DataBinding fell out of favor (build time, logic-in-XML).
19. `RemoteViews` — where (widgets, notifications) and its constraints; Glance for widgets (Compose-based) awareness.
20. Accessibility on classic views ⭐ increasingly asked: contentDescription, importantForAccessibility, touch target 48dp, focus order, custom view `AccessibilityNodeInfo` basics; how you'd test with TalkBack.

## 8. RecyclerView (still a core round at most companies)

1. ⭐⭐ RecyclerView vs ListView — ViewHolder enforcement, LayoutManager abstraction, ItemAnimator/Decoration, granular notify.
2. ⭐⭐ Recycling internals — scrap heap vs recycled view pool ⭐, the four-stage view-acquisition path (attached scrap → cache → pool → create); what `setItemViewCacheSize` vs pool size control; when `onCreateViewHolder` vs only `onBindViewHolder` fires ➜ sharing a `RecycledViewPool` across nested horizontal lists ⭐ feed-app optimization.
3. ⭐⭐ DiffUtil — `areItemsTheSame` vs `areContentsTheSame` vs `getChangePayload` 💻 implement for a message list; algorithm name-drop (Eugene Myers) + complexity awareness; why compute on background → `AsyncListDiffer` / `ListAdapter` ⭐ ➜ the classic bug: submitting the **same mutated list instance** so diff sees no change ⭐⭐ — explain and fix (immutability).
4. ⭐ Why `notifyDataSetChanged` is bad (full rebind, kills animations, RV warns) — targeted notifies; payload partial bind 💻 (update only the like-count TextView).
5. ⭐ Multiple view types — `getItemViewType` + sealed list-item model 💻 build a chat (sent/received/date-header) adapter; header/footer via ConcatAdapter ⭐.
6. LayoutManagers: Linear/Grid (spanSizeLookup 💻 "full-width header in grid"), Staggered; orientation; writing a custom one (rarely — recognition).
7. ⭐ Pagination with RV — endless scroll via `addOnScrollListener` threshold 💻 classic machine-coding component; vs Paging 3 (covered later); loading-row pattern; scroll-position restoration (`stateRestorationPolicy`).
8. `setHasFixedSize(true)` — what it actually optimizes (skip requestLayout on item changes when RV size unaffected).
9. ItemDecoration 💻 draw section dividers/sticky header (high-frequency machine-coding garnish); ItemTouchHelper 💻 swipe-to-delete + drag-reorder ⭐.
10. Image-heavy list jank checklist ⭐: oversized bitmaps, sync decoding, nested layouts in item, allocation in onBind, missing `recycle` of listeners, glide `override()`/placeholder strategy.
11. `RecyclerView` inside `NestedScrollView` — why it breaks recycling ⭐ (measures all items) and alternatives (ConcatAdapter, single RV).
12. Click listeners in adapters done right — set in onCreateViewHolder with `bindingAdapterPosition` ⭐ (why not onBind/`adapterPosition` deprecated; NO_POSITION guard) 💻.
13. Stable IDs — what they help (animations) and don't.
14. Memory: holding Context/Activity in adapter, adapter outliving fragment view ➜ leak pattern + fix ⭐.
15. Build from scratch in machine coding 💻: contacts list with alphabetical sticky headers + search filter; two-pane responsive list/detail.

## 9. Jetpack Compose ⭐⭐⭐ (now mandatory in most loops)

### Mental model & recomposition

1. ⭐⭐ Declarative vs imperative UI — what problem Compose solves (state→UI as a function; no view mutation/sync bugs).
2. ⭐⭐ What is recomposition? What triggers it (snapshot state reads); the three phases composition → layout → draw and how Compose skips phases ⭐ (e.g., `offset { }` lambda modifier skips recomposition, only re-layouts — deferred reads) — strong-candidate marker.
3. ⭐⭐ Stability: stable vs unstable types — why `List<T>` parameter makes a composable skippable-or-not; `@Stable` / `@Immutable` contracts; kotlinx-immutable collections; **strong skipping mode** (now default) — what it changed for unstable params & lambdas ⭐ current-events check; compiler metrics/reports to audit skippability.
4. ⭐ Why are lambdas a recomposition hazard (capturing unstable refs / unremembered lambdas) ➜ method references, `remember`-ing lambdas, hoisting.
5. ⭐⭐ `remember` vs `rememberSaveable` — survival matrix (recomposition / config change / process death) ⭐; custom `Saver` 💻; `remember(key1, key2)` invalidation.
6. ⭐⭐ `derivedStateOf` — exactly when (deriving low-frequency state from high-frequency, e.g., `showFab = listState.firstVisibleItemIndex > 0` 💻 ⭐ canonical) vs `remember(key)` (recompute on key change) — interviewers explicitly test you don't conflate these.
7. ⭐ Snapshot state system — `mutableStateOf`, how reads are tracked, `SnapshotStateList/Map` vs `mutableListOf` inside state (why mutating a plain list doesn't recompose ⭐ bug drill 💻).
8. ⭐ What is `MutableState<T>` vs `State<T>`; `by` delegate imports; `rememberUpdatedState` — the stale-lambda-in-long-lived-effect problem 💻.
9. Composition vs Recomposition vs Initial composition; what `key()` does in loops/lists ⭐ (identity, state preservation, animations) 💻 the moving-list-item state bug.

### State & architecture in Compose

10. ⭐⭐ State hoisting — pattern, signature convention (`value` + `onValueChange`), why (single source of truth, reuse, previews/tests) 💻 refactor a stateful TextField composable.
11. ⭐ Stateful vs stateless composables; slot APIs / `content: @Composable () -> Unit` ⭐ design-systems angle.
12. ⭐⭐ Side-effect APIs — `LaunchedEffect` (keys semantics ⭐ — what restarts it; `Unit` key meaning), `DisposableEffect` (+`onDispose`) 💻 register/unregister a listener, `SideEffect` (publish to non-compose), `rememberCoroutineScope` (event-handler launches vs LaunchedEffect ⭐ when each), `produceState` 💻 wrap a flow/callback, `snapshotFlow` 💻 scroll-position analytics. Expect a "which effect API and why" scenario battery.
13. ⭐ Collecting flows: `collectAsStateWithLifecycle` vs `collectAsState` — difference and why the lifecycle one ⭐.
14. ⭐ ViewModel + Compose: `hiltViewModel()`/`viewModel()` scoping (nav-graph scope ⭐), UDF loop (state down, events up), one-shot effects handling in Compose (LaunchedEffect on event flow / effect-state pattern).
15. ⭐ `CompositionLocal` — what it's for (ambient context: theme, density), `staticCompositionLocalOf` vs `compositionLocalOf` (invalidation granularity), why not for passing your repo ⭐ misuse check 💻 define and provide one.
16. ⭐ Navigation in Compose — routes/arguments (type-safe navigation with serializable routes ⭐ current), nested graphs, bottom-bar state preservation (`saveState/restoreState/launchSingleTop`) 💻, passing results back, deep links.

### Layout, lists & modifiers

17. ⭐⭐ Modifier order matters — `padding().background()` vs `background().padding()` 💻 predict the pixels; clickable+padding ripple bounds ⭐; `Modifier` is an ordered chain — explain how it resolves (wrapping).
18. ⭐ Core layouts Row/Column/Box; `weight`, alignment vs arrangement; `BoxWithConstraints`; intrinsics (`IntrinsicSize.Min`) — when and cost.
19. ⭐⭐ Lazy lists — `LazyColumn` vs RecyclerView (no adapter/recycling difference — composition reuse), `items(key=)` ⭐ why keys matter (reuse, animations, scroll position), `contentType`, `rememberLazyListState`, sticky headers, `animateItem`; pagination via Paging-Compose or manual (`derivedStateOf` on layoutInfo 💻); pitfalls: 0-key default = index ⭐, nested scrollable same-direction crash, item height jumps.
20. Custom layout 💻 — `Layout` composable measure/place a simple flow layout (senior live-coding favorite); `SubcomposeLayout` (what LazyColumn/Scaffold use) recognition ➜ why subcompose is expensive.
21. Canvas in Compose 💻 draw a progress ring/chart; `graphicsLayer` for cheap transforms ⭐ (which phase).
22. `Scaffold`, insets/edge-to-edge ⭐ (now default targeting 15 — `WindowInsets`, `imePadding` 💻 keyboard-aware input bar).
23. Animations: `animate*AsState`, `AnimatedVisibility`, `AnimatedContent`, `updateTransition`, `rememberInfiniteTransition` 💻 build a shimmer; gesture + `Animatable`.

### Performance & interop

24. ⭐⭐ Diagnosing recomposition storms — Layout Inspector recomposition counts, composition tracing; fixes checklist: hoist reads down ⭐ (pass lambdas not values), defer reads to lambda modifiers, derivedStateOf, keys, stable models, `@Immutable` UiState, avoid backwards writes ⭐ (writing state you already read — infinite recomposition question).
25. ⭐ Baseline Profiles + Compose — why first-run jank happened, what profiles do (AOT the hot paths), Macrobenchmark to verify ⭐ perf-role loops.
26. `movableContentOf` (move without losing state), `Modifier.Node` API awareness (new perf-friendly custom modifiers) — senior currency check.
27. ⭐ Interop both ways: `AndroidView` (when: MapView, AdView, ExoPlayer PlayerView 💻 wrap one + update block) and `ComposeView` in XML (`ViewCompositionStrategy` ⭐ DisposeOnViewTreeLifecycleDestroyed — fragment leak question).
28. Compose compiler & runtime relationship; what `@Composable` does to a function (composer param, group keys — gap buffer/slot table recognition-level) — senior internals.
29. ⭐ Testing Compose — `createComposeRule`, semantics tree, `testTag`, `onNodeWithText.assertIsDisplayed`, synchronization (idling: Compose auto-syncs via clock), screenshot tests (Roborazzi/Paparazzi awareness).
30. Material3 theming — color scheme/typography/shapes, dynamic color, designing a design-system layer over MaterialTheme ⭐ staff-level discussion.
31. Common Compose bug drills 💻: TextField cursor jump from async state, infinite LaunchedEffect loop via unstable key, list item state reuse without keys, `LaunchedEffect(true)` for one-shot events losing events on rotation, soft-keyboard not closing (focus manager), reading `LocalContext` in a coroutine after dispose.
32. Migration strategy XML→Compose ⭐ leadership question: interop-first, screen-by-screen, theming bridge (Material themes adapter), shared design tokens, measuring perf parity, when NOT to migrate.

## 10. Architecture, ViewModel & Jetpack Libraries

1. ⭐⭐ MVC vs MVP vs MVVM vs MVI — responsibilities, testability, and the real tradeoffs (MVP's interface boilerplate & lifecycle leaks; MVVM's observable state; MVI's single immutable state + unidirectional intents ➜ state-reduction, event vs state ⭐). Expect "which do you use and why" + "draw the data flow for a screen."
2. ⭐⭐ Clean Architecture — layers (presentation/domain/data), the dependency rule (inward only), where entities/use-cases/repos/DTOs live, mapping between layer models ⭐ ➜ "is a use case that just forwards to the repo worth it?" (honest tradeoff answer expected) ➜ package-by-feature vs package-by-layer.
3. ⭐⭐ How does ViewModel actually survive rotation? Internals: `ViewModelStore` retained via `NonConfigurationInstances` / `ViewModelStoreOwner`; why it does NOT survive process death ⭐⭐ ➜ what does (SavedStateHandle ➜ savedInstanceState ➜ system-held Bundle).
4. ⭐ `SavedStateHandle` — getStateFlow/getLiveData, what belongs in it (IDs, query text — not whole lists), size limits, how Hilt injects it (@assisted via SavedStateHandle support).
5. ⭐ `onCleared()` — when it fires, what to clean up; why viewModelScope cancels automatically ➜ ViewModel shared between fragments (activity scope / nav-graph scope ⭐).
6. ⭐ Never pass a `Context`/View into a ViewModel — why (leak across config change); what if you need resources? (AndroidViewModel tradeoffs, inject app context, or resource-provider abstraction).
7. ⭐ LiveData: `setValue` vs `postValue` (main-thread vs posted; postValue coalesces rapid calls ⭐ gotcha), `observe` lifecycle awareness (only delivers in STARTED+), sticky last-value behavior ➜ the single-event problem (Event wrapper / SingleLiveEvent history) ➜ MediatorLiveData/Transformations 💻 combine two sources.
8. ⭐ Why has the ecosystem moved LiveData → StateFlow/SharedFlow? (KMP, operators, no main-thread restriction, testing) — migration mapping table expected.
9. ⭐ Lifecycle library — `LifecycleObserver`/`DefaultLifecycleObserver`, `ProcessLifecycleOwner` (app foreground/background detection 💻 classic "log session start/stop"), `lifecycleScope`, `repeatOnLifecycle`.
10. ⭐⭐ Repository pattern + single source of truth — DB as SSOT, network refreshes DB, UI observes DB ➜ offline-first design ⭐ (write-through, queue + WorkManager sync, conflict policy) — recurring senior design probe.
11. ⭐ Modularization — why (build speed, ownership, enforced boundaries), module types (app/feature/core/data), `api` vs `implementation` ⭐ (recompilation graph), circular-dependency breaking (interface in core, impl bound via DI), dynamic feature modules (awareness).
12. Navigation Component (fragment world) — nav graph, safe-args, popUpTo/inclusive, nested graphs, single-Activity implications, deep links ➜ conditional navigation (login wall) 💻.
13. ⭐ Paging 3 — `PagingSource` (load/refresh keys, invalidation), `RemoteMediator` for network+DB ⭐ (how it coordinates page fetch with Room), `PagingData` in Compose/RV, separators/headers, error/retry states ➜ "design infinite scroll with offline cache" maps here.
14. App Startup library — what it solves (ContentProvider-init pile-up), declaring initializers + dependencies.
15. ⭐⭐ Dagger fundamentals — `@Inject` constructor vs `@Provides` vs `@Binds` (when each; @Binds is abstract & cheaper), `@Module`, components & subcomponents, scopes (`@Singleton` is per-component ⭐ not magic-global), qualifiers (`@Named`/custom), `Lazy<T>` vs `Provider<T>` ⭐, multibindings (`@IntoSet/@IntoMap` — plugin architectures), assisted injection 💻 wire a class with runtime param.
16. ⭐⭐ Hilt — standard components & their lifetimes (SingletonComponent, ActivityRetainedComponent ⭐ survives rotation, ViewModelComponent, ActivityComponent, FragmentComponent), `@InstallIn`, `@AndroidEntryPoint`, `@HiltViewModel`, entry points for non-Android classes, testing replacements (`@TestInstallIn`) ➜ how Hilt differs from vanilla Dagger (codegen of components, monolithic component tree).
17. ⭐ Hilt vs Koin vs manual DI — compile-time vs runtime resolution, error timing, perf, KMP story (Koin works, Dagger doesn't) — "what would you pick for a new project and why."
18. Service locator vs dependency injection — difference (who asks vs who's given), why SL hides dependencies and hurts tests.
19. ⭐ UDF (unidirectional data flow) as the umbrella idea — state down/events up at every layer; immutable UiState data class design (loading/content/error modeling ➜ sealed interface vs single data class with flags ⭐ tradeoff).
20. WorkManager + architecture: where does background sync sit in clean architecture (data layer detail; domain triggers via abstraction).

## 11. Data & Persistence

1. ⭐⭐ SharedPreferences — `apply()` vs `commit()` (async write-behind vs sync; both update in-memory immediately), the famous ANR cause ⭐ (pending apply() writes flushed & awaited at onStop/service callbacks via QueuedWork), not multi-process safe, listener quirks.
2. ⭐⭐ DataStore — Preferences vs Proto; why over SharedPreferences (no UI-thread blocking, Flow API, transactional `updateData`, typed schema with Proto, migration path) ➜ handling `IOException` in flow `catch`; why no runtime-blocking get (and `runBlocking` smell at startup ➜ cache-first design).
3. ⭐⭐ Room — annotations (@Entity/@Dao/@Database), why DAOs return `Flow` (and what triggers re-emission ⭐ — invalidation tracker on table change), suspend DAO functions, `@Transaction` (multi-query atomicity & relation consistency ⭐), `@Insert(onConflict=REPLACE)` semantics with foreign keys (delete+insert gotcha).
4. ⭐⭐ Room relations & embedded: `@Embedded`, `@Relation` (one-to-many, many-to-many with junction) 💻 model orders-with-items; indices (`@Index`, unique) ➜ when to index ⭐ (read-heavy FK joins, ORDER BY columns; write cost).
5. ⭐⭐ Room migrations — `Migration(1,2)` with SQL, `fallbackToDestructiveMigration` (when acceptable), auto-migrations (`@AutoMigration`, `@RenameColumn` specs), testing migrations with `MigrationTestHelper` ⭐ senior must-know.
6. ⭐ TypeConverters (and why storing JSON blobs vs normalized tables is a tradeoff question), prepopulated DB (`createFromAsset`), full-text search (FTS4) awareness, multi-process Room (invalidation across processes — `enableMultiInstanceInvalidation`).
7. ⭐ SQLite under Room — WAL mode (readers don't block writer; one writer at a time ⭐ "why did my second insert wait"), PRAGMA basics, transactions batching for bulk insert perf 💻 "insert 10k rows fast."
8. Raw SQL fluency check — JOINs in DAO `@Query`, GROUP BY/HAVING, parameter binding (`:arg`), `LIKE` with wildcards; SQL injection — why Room/parameterized queries prevent it ⭐.
9. ⭐ Scoped storage — app-specific dirs (no permission), MediaStore for shared media (+ `IS_PENDING` pattern), SAF/document picker for arbitrary files, `MANAGE_EXTERNAL_STORAGE` (why Play rejects most uses) ➜ per-version: 10 opt-out, 11 enforced ⭐ ➜ "migrate a legacy file-path-based app."
10. FileProvider — sharing files via content URIs + temporary grants (`FLAG_GRANT_READ_URI_PERMISSION`) 💻 share a photo to another app; why `file://` URIs throw `FileUriExposedException` (N+).
11. ⭐ Encrypting data at rest — EncryptedSharedPreferences/EncryptedFile (Jetpack Security; note deprecation status & alternatives), SQLCipher for Room (awareness), Keystore-backed keys ➜ what actually needs encrypting (threat model honesty ⭐).
12. Caching strategy design ⭐ — memory (LruCache) → disk (Room/DiskLruCache) → network; stale-while-revalidate; TTL columns + "is cache fresh" queries 💻 design the read path for a feed item.
13. Cursor & ContentResolver basics (legacy literacy): query projection/selection, closing cursors, `CursorLoader` history (recognition).
14. Data export/backup: Auto Backup rules, `dataExtractionRules` (12+), what's excluded (Keystore keys ⭐).

## 12. Networking

1. ⭐⭐ Retrofit internals — it's a dynamic-proxy over annotated interfaces ⭐ (Java `Proxy` + `ServiceMethod` parsing), converter factories (Gson/Moshi/kotlinx) vs call adapters (suspend support, Rx) — what each extension point does ➜ how suspend functions work (`Call.enqueue` under the hood + `suspendCancellableCoroutine`).
2. ⭐⭐ OkHttp interceptors — application vs network interceptor ⭐ (order, who sees redirects/cache hits/rewritten requests) 💻 write: auth-header interceptor, logging, retry-with-backoff, and a cURL-dump interceptor ➜ chain mechanics (`chain.proceed`).
3. ⭐⭐ Token refresh done right — `Authenticator` (fires on 401) vs interceptor; single-flight refresh under concurrency ⭐⭐ (mutex so N parallel 401s → one refresh), avoiding infinite retry loops (check prior `Response.priorResponse`/count), what if refresh token also expired (force logout event) 💻 full implementation is a top machine-coding ask.
4. ⭐ OkHttp connection pooling & keep-alive, HTTP/2 multiplexing over one connection, timeouts (connect/read/write/call ⭐ differences), `Dispatcher` limits (maxRequests/perHost), `Cache` (HTTP cache headers driven) ➜ `cache-control: no-cache vs no-store` ⭐.
5. ⭐ Gson vs Moshi vs kotlinx.serialization — reflection vs codegen, Kotlin defaults/nullability honored ⭐ (Gson's unsafe instantiation skips defaults & null-checks — classic prod-bug question), KMP support, perf ➜ field skipped in JSON: what value lands in a non-null Kotlin field per library?
6. ⭐ Error-handling architecture — sealed `NetworkResult/Either` (success/HTTP error body/IO/serialization), mapping in repository, retry policy ownership 💻 wrap Retrofit with a safe-call function ➜ where do you parse error bodies (errorBody + converter).
7. ⭐ Certificate pinning — what it defends (MITM with rogue/compromised CA), OkHttp `CertificatePinner` (pin SPKI hashes), backup pins & rotation strategy ⭐ (the bricked-app horror story), `networkSecurityConfig` alternative ➜ when NOT to pin.
8. HTTPS/TLS handshake high level + Android trust store; allowing user CAs in debug only (`networkSecurityConfig` debug-overrides) ⭐ "QA can't proxy the app — fix it safely."
9. ⭐ Offline & reachability — `ConnectivityManager.NetworkCallback` (registerDefaultNetworkCallback), capabilities (VALIDATED ⭐ captive-portal trap), exposing connectivity as Flow 💻; never poll.
10. Resumable/chunked upload-download — Range headers, `ETag/If-Match`, multipart vs streaming request body, progress reporting (custom RequestBody 💻), WorkManager for reliability ➜ ties to "design a file uploader" machine-coding round.
11. WebSockets (OkHttp WebSocket listener, reconnect/backoff + heartbeat design 💻), SSE vs long-polling vs sockets ⭐ tradeoffs (battery, proxies), gRPC on Android (protobuf, streaming — awareness), GraphQL (Apollo, over/under-fetching tradeoffs — awareness).
12. ⭐ Mobile-network realities India-loop favorite: 2G/flaky networks — timeouts tuning, payload trimming (gzip, smaller images via CDN params), request coalescing, exponential backoff + jitter ⭐ why jitter (thundering herd).
13. DNS-over-HTTPS in OkHttp (awareness), happy eyeballs/IPv6 (recognition), HTTP/3-QUIC status in Cronet (awareness senior).
14. Download manager vs DIY (system `DownloadManager` tradeoffs), Glide/Coil network stack integration point (OkHttp shared client ⭐ one client per app — why: shared pool/cache/dispatcher).

## 13. Threading, Handler/Looper & Concurrency Primitives

1. ⭐⭐ Handler/Looper/MessageQueue — the full picture: Looper.prepare/loop, per-thread Looper (ThreadLocal), Message pooling (`obtain()` ⭐ why), `post` vs `sendMessage`, `postDelayed` mechanics ➜ why does the main thread's infinite loop not ANR ⭐ (epoll idle wait; ANR is about message-processing latency, not the loop).
2. ⭐ MessageQueue internals — sync barriers + async messages (how Choreographer prioritizes frames ⭐ senior), `IdleHandler` (run-when-idle tricks; startup tasks), `Looper.quitSafely`.
3. ⭐ HandlerThread — what it is (Thread + Looper), use cases (serialized background work, camera callbacks) 💻 build a serial task queue with it ➜ vs single-thread executor vs `Dispatchers.IO.limitedParallelism(1)`.
4. ⭐ Why was AsyncTask deprecated? (rotation leaks, serial-vs-parallel executor history confusion, error handling, lifecycle ignorance) — and map each flaw to the coroutine fix.
5. `runOnUiThread` / `view.post` — what they do; `view.post` before attach gotcha; Main vs `Main.immediate` ⭐ (dispatch-always vs run-inline-if-already-main; the one-frame-flicker question).
6. ⭐ Java memory model on Android — visibility vs atomicity; `volatile` (visibility, no compound atomicity), `synchronized` (monitor, mutual exclusion + happens-before), `AtomicInteger`/CAS ⭐, `ConcurrentHashMap` vs synchronizedMap; double-checked locking needs volatile ⭐ classic.
7. Thread pools — `Executors.newFixedThreadPool` vs cached vs scheduled; queue saturation policies (recognition); thread priority (`THREAD_PRIORITY_BACKGROUND`).
8. ⭐ StrictMode — what it catches (disk/network on main, leaked closables, VM policies), enabling in debug builds; ANR-prevention toolkit summary.
9. Choreographer & frame callbacks 💻 build a simple FPS monitor (frame-time deltas via `Choreographer.FrameCallback`) — ties to perf section.
10. ⭐ "Which threading tool when" matrix expected: coroutine (default in-app async), Handler (message-driven/legacy interop/exact-thread), Executor (Java libs, WorkManager workers), HandlerThread (serial + Looper-needing APIs), RxJava (legacy codebases) — justify in one line each.

## 14. Memory & Performance

1. ⭐⭐ Memory-leak catalog — recite with fixes: static Activity/View reference, non-static inner Handler/Runnable with delayed messages ⭐ (the classic — explain the implicit `this$0` chain), anonymous listeners never unregistered, singleton holding Activity context, uncancelled coroutines/Rx with view refs, ViewBinding in Fragment not nulled in onDestroyView ⭐, ComposeView wrong ViewCompositionStrategy.
2. ⭐⭐ LeakCanary internals ⭐ senior favorite — `ObjectWatcher` + weak references + reference queue (retained check after GC), heap dump + Shark analyzer computing shortest path GC root → leaked object ➜ name the GC roots (static fields, thread stacks/locals, active threads, JNI refs).
3. ⭐ ART GC — generational concurrent copying (young/old), what triggers GC, why allocation churn causes jank (GC pauses small but frequent) ➜ spotting churn in Memory Profiler ➜ object pooling (Message.obtain as the example).
4. ⭐⭐ Bitmap math 💻 compute it live: 4000×3000 ARGB_8888 = ~48MB ⭐; fixes: `inSampleSize` decode bounds first, RGB_565 tradeoff, hardware bitmaps; Glide/Coil cache levels (active resources → memory LRU → disk source+result) and lifecycle-aware request cancellation ⭐ "why Glide takes Activity not appContext."
5. ⭐ OOM on low-end devices playbook — heap limits (`largeHeap` honesty: smell, not fix), image sizing to view dimensions, leak audit, `onTrimMemory` cache eviction, bitmap pooling — structured answer expected.
6. ⭐⭐ Cold/warm/hot start — definitions, what runs in each ⭐, measuring (TTID/TTFD, `reportFullyDrawn`), optimization levers: defer Application init (App Startup/lazy), baseline profiles ⭐ (precompiled hot paths — how they ship via Play), splash-screen API correctness, avoid ContentProvider init pile-up ➜ Macrobenchmark to verify (startupMode COLD).
7. ⭐ Jank diagnosis — systrace/Perfetto reading basics (main-thread track, frame deadline misses), Choreographer skipped-frames log, common causes (measure/layout storms, inflation on demand, sync disk IO, bitmap decode on main) ➜ fix list with tools used to confirm.
8. ⭐ R8/ProGuard — shrinking/optimization/obfuscation/desugaring distinctions, why reflection breaks (keep rules, `@Keep`), missing-class warnings, mapping.txt + retracing crashes ⭐, library consumer rules ➜ "release build crashes, debug fine — debug it."
9. App size — AAB splits, resource shrinking, vector vs PNG, WebP, unused-locale stripping (`resConfigs`), native-lib splits, Play asset delivery (awareness) ➜ APK Analyzer walk-through.
10. ⭐ Battery — wakelock discipline, batching via WorkManager constraints, network radio state awareness (batch requests ⭐ radio tail-time), Doze/App Standby buckets recap, Battery Historian/vitals (excessive wakeups) ➜ "users report drain after your release — investigate."
11. Strict measurement culture — Play Vitals top metrics (ANR rate, crash rate, excessive wakeups, slow cold start) and release-gating on them; Firebase Performance/Crashlytics custom traces 💻 add a trace around checkout.
12. `onTrimMemory` levels & responding; cached-process death vs LMK recap (ties to §1.9).
13. Large lists perf checklist — RV: stable IDs/payloads/pool sizing/prefetch; Compose: keys/contentType/lambda stability — cross-referenced quick-fire round.
14. View inflation cost — `ViewStub`, async layout inflation (awareness), Compose's pay-as-you-go comparison.

## 15. Security

1. ⭐ Android Keystore — hardware-backed keys (TEE/StrongBox), key generation/use without extraction ⭐ the point, user-auth-bound keys (biometric-gated crypto 💻 wire BiometricPrompt + CryptoObject), key attestation (awareness).
2. ⭐ Where do secrets live? — API keys in BuildConfig/strings are extractable ⭐ (apktool reality), NDK hiding is obfuscation-not-security, right answers: backend proxy, per-user tokens, attestation gating ➜ honest threat-model discussion expected.
3. ⭐ Storing tokens — EncryptedSharedPreferences vs Keystore-wrapped storage; never SharedPreferences plaintext on rooted devices reality; token in memory + refresh pattern.
4. ⭐ Exported components — `android:exported` explicit since 12 ⭐, intent-spoofing/confused-deputy risks, permission-protected components, `PendingIntent` mutability (FLAG_IMMUTABLE default 12+ ⭐ why).
5. WebView hardening — `addJavascriptInterface` risks (`@JavascriptInterface` only, API 17+ history), file access flags off, `shouldOverrideUrlLoading` allow-listing, mixed content, safe-browsing ➜ deep-link → WebView open-redirect question ⭐.
6. Network security config — cleartext blocking (P+ default), per-domain rules, debug-overrides; cert pinning recap from §12.7.
7. Tapjacking (`filterTouchesWhenObscured`), `FLAG_SECURE` (screenshots/recents), clipboard hygiene, keyboard cache on sensitive fields (`textNoSuggestions`/importantForAutofill).
8. Root/tamper detection — Play Integrity API (verdicts: device/app/account) vs legacy SafetyNet ⭐ migration, limits of client-side checks (honest answer: raise cost, don't trust client).
9. SQL injection (parameterized queries recap), path traversal in file APIs (validate names from intents/zip entries ⭐ zip-slip), insecure deserialization awareness.
10. OWASP MASVS/MSTG awareness ⭐ name the categories you'd audit: storage, crypto, auth, network, platform interaction, code quality, resilience — fintech loops (Razorpay/CRED/Paytm) probe this hard.
11. App-to-app auth: OAuth2 + PKCE on mobile ⭐ why PKCE (no client secret on device, code interception defense), Custom Tabs vs WebView for auth ⭐ (cookie isolation, autofill, security).
12. ProGuard/R8 as obfuscation layer (limits), `debuggable` false, `allowBackup` decisions, tamper-evident signing (v2/v3 signature schemes, key rotation awareness).

## 16. Build System, Gradle & Tooling

1. ⭐ Gradle phases — initialization/configuration/execution; why configuration time matters (sync speed), configuration cache & build cache ⭐ difference, incremental builds.
2. ⭐ buildTypes vs productFlavors vs variants (matrix), flavor dimensions, `buildConfigField`/`resValue`, per-variant source sets 💻 set up free/paid × dev/prod.
3. ⭐ `implementation` vs `api` ⭐ (ABI leakage, recompilation avalanche), `compileOnly`/`runtimeOnly`, platform/BOM (Compose BOM ⭐, OkHttp BOM), version catalogs (`libs.versions.toml`) ⭐ modern default, convention plugins / buildSrc vs build-logic (composite) — senior build-health talk.
4. Dependency conflict resolution — `resolutionStrategy`, `./gradlew :app:dependencies` reading, exclusions, dependency-insight task 💻 "two libs bring different OkHttp — fix."
5. Manifest merging — priority order (app > libs), merge conflicts, `tools:replace/remove`, placeholders (`${applicationId}`).
6. ⭐ Multidex — the 65k method limit (dex format ⭐ why 65536), modern reality (minSdk 21+ native multidex), method-count dieting.
7. KAPT vs KSP recap (build-speed reasoning) + annotation processors you actually use (Room, Hilt, Moshi, Glide).
8. AGP/Gradle/Kotlin version compatibility triangle (pain awareness), Gradle daemons/parallel/workers tuning, `--profile`/build scans ⭐ "builds got slow — investigate."
9. Static analysis — lint (custom lint rules awareness), detekt/ktlint, Spotless; baseline files strategy.
10. ⭐ CI/CD — typical pipeline (lint→unit→assemble→instrumented on Firebase Test Lab→Play upload via fastlane/Gradle Play Publisher), signing in CI (encrypted keystore/Play App Signing ⭐ what it changes), Play tracks (internal/closed/open/production + staged rollout ⭐ halting a bad rollout).
11. Reproducible builds/build provenance (awareness), splitting debug symbols upload (native crash symbolication, NDK).

## 17. Testing

1. ⭐ Test pyramid on Android — unit (JVM, ms) / integration (Robolectric or instrumented) / UI E2E (Espresso/Compose, emulator) — what belongs where; why inverted pyramids hurt.
2. ⭐ ViewModel unit testing 💻 full setup live: `runTest`, inject `TestDispatcher` (Standard vs Unconfined ⭐ when each), `Dispatchers.setMain` (MainDispatcherRule), fake repository, assert UiState transitions, Turbine for flows ⭐ `awaitItem/expectNoEvents`.
3. ⭐ MockK — `every/coEvery`, `verify(exactly=)`, relaxed mocks (tradeoff), `slot` capture, mocking final classes (Kotlin default-final ⭐ why Mockito needed inline/mockito-kotlin), object/static mocking (`mockkObject` — and why it smells), spies.
4. ⭐ Fakes vs mocks ⭐ philosophy question — in-memory fake repo vs stubbed mock; why fakes scale better for repositories (behavioral fidelity, less brittle verification).
5. Coroutine testing depth — virtual time (`advanceTimeBy/runCurrent`), `backgroundScope` for hot flows in `runTest`, testing `stateIn(WhileSubscribed)` ⭐ (collect or it never starts — classic confusion), debounce tests with virtual time 💻.
6. Robolectric — what it is (JVM Android framework simulation), shadows, when it lies vs instrumented truth; config (sdk=) pinning.
7. ⭐ Espresso — onView/matchers/actions/assertions, why it auto-syncs (main looper idle) and where it doesn't ➜ IdlingResource for custom async ⭐ (OkHttp idling), `ActivityScenario` (lifecycle control 💻 drive recreation to test process-death-ish flows).
8. Compose testing recap (§9.29) + interop test tagging strategy; screenshot testing (Paparazzi — JVM render, Roborazzi) ⭐ design-system regression suites.
9. MockWebServer 💻 enqueue responses, assert recorded requests, simulate 500s/timeouts/slow body — repository integration tests.
10. Hilt testing — `@HiltAndroidTest`, `@TestInstallIn` swap modules, `launchFragmentInHiltContainer` (awareness).
11. Room testing — in-memory DB, DAO tests, migration tests with helper ⭐.
12. Flaky-test discipline ⭐ senior signal — causes (real clocks, animations on, network, ordering assumptions, shared state), fixes (virtual time, disable animations, hermetic fakes, retry-quarantine policy honesty).
13. Coverage honesty — what number means little, mutation testing awareness; testing strategy for a legacy untested app ⭐ "where do you start" (characterization tests around seams).

## 18. Notifications, Permissions & Version-by-Version System Behavior

1. ⭐ Notification channels (O+) — importance set once by user ⭐ (app can't raise later — design implication), groups, `NotificationCompat`, actions/replies (RemoteInput), styles (BigText/Inbox/Messaging ⭐ chat apps), full-screen intents (restrictions 14+).
2. ⭐⭐ FCM — data vs notification messages ⭐⭐ (who renders in fg/bg; why chat apps use data-only), token lifecycle (`onNewToken` → sync to server ⭐ classic bug: stale tokens), collapse keys/TTL, priority (high vs normal ➜ Doze delivery), `onMessageReceived` time budget ➜ heavy work → WorkManager.
3. Notification badges, `setShowWhen`, ongoing/foreground notifs, notification trampolines banned (12+ ⭐ — direct PendingIntent to Activity required).
4. ⭐⭐ Runtime permissions — full flow 💻: check → rationale (`shouldShowRequestPermissionRationale` ⭐ exact semantics: false on first-ever ask AND after don't-ask-again — how to distinguish) → request (Activity Result API) → handle denial gracefully → settings deep-link as last resort; permanently-denied UX expectations.
5. ⭐ Permission timeline literacy: location fg/bg split (10/11 — background needs separate request + Play policy justification ⭐), one-time permissions (11), approximate vs precise location (12), POST_NOTIFICATIONS (13 ⭐ — prompt strategy/timing), partial photo access (14 ⭐ `READ_MEDIA_VISUAL_USER_SELECTED` — UI implications), photo-picker-as-no-permission path ⭐ modern answer.
6. ⭐ Exact alarms — `SCHEDULE_EXACT_ALARM` (12+), `USE_EXACT_ALARM` policy gate, `canScheduleExactAlarms` + settings intent; when WorkManager suffices instead ⭐ decision question.
7. ⭐ Version-by-version behavior-change highlights (rapid-fire round): 8 background-execution + channels; 9 cleartext off; 10 scoped storage opt-in + bg location split + dark theme; 11 scoped enforced + package visibility `<queries>` ⭐ + one-time perms; 12 exported explicit ⭐ + PendingIntent immutable + splash API + approximate location + Material You; 13 notification permission ⭐ + granular media + per-app language + themed icons; 14 FGS types mandatory ⭐ + partial photo access + min installable SDK; 15 edge-to-edge default ⭐ + 16KB pages awareness + private space.
8. Per-app language (13) APIs, in-app locale setting 💻; RTL support checklist (start/end not left/right ⭐).
9. App widgets (Glance awareness), Quick Settings tiles, shortcuts (static/dynamic/pinned) — recognition level unless role-specific.
10. Picture-in-picture, multi-window/foldables ⭐ rising topic — `WindowSizeClass` ⭐ adaptive layouts in Compose, activity embedding awareness, "design your app for a foldable" discussion.

## 19. Scenario & Debugging Drills (compose answers aloud, end-to-end)

1. ⭐⭐ "Rotation during a network call — what happens with your architecture, and where can it go wrong?" (ViewModel survives, flow re-collected via repeatOnLifecycle, double-fetch guard ⭐ — stateIn/cache; what if it was a one-shot event mid-flight).
2. ⭐⭐ "User taps button, leaves screen, response arrives — walk every layer's behavior" (lifecycle-aware collection stops UI updates; coroutine scope choice decides work cancellation ⭐ viewModelScope vs applicationScope for must-finish writes).
3. ⭐ "Memory climbs steadily during a session and never drops — investigate" (Memory Profiler allocation tracking → heap dump diff → LeakCanary paths; suspects: listener accumulation, cache without bounds, bitmap churn).
4. ⭐ "Play vitals shows ANR spike in `SharedPreferences.apply`-related stack on onStop — explain and fix" (QueuedWork flush ⭐; migrate to DataStore / move writes off critical path).
5. ⭐ "Crash only on Samsung Android 12 in release builds" — approach (vitals/Crashlytics retrace ⭐ mapping, OEM-specific framework diffs, R8-stripped reflection, reproduce via Firebase Test Lab device matrix).
6. ⭐ "Cold start regressed from 800ms → 2.5s after last release — audit it" (Macrobenchmark bisect, App Startup graph, new ContentProviders from libs ⭐ sneaky, main-thread IO via StrictMode, baseline profile missing on new release).
7. ⭐ "Scroll jank on the feed" — RV: bind-time work/nested layouts/image sizing; Compose: recomposition counts/unstable lambdas/missing keys; confirm with Perfetto frame track ⭐ name the tool + the metric.
8. "Push notifications don't arrive for some users" — systematic: token staleness ⭐, data-vs-notification type, OEM battery killers (India reality ⭐), Doze high-priority quota, channel disabled by user — ordered triage expected.
9. "App killed in background, user loses a half-filled form" — process-death restoration design (SavedStateHandle + DataStore draft autosave 💻 debounce strategy).
10. "Two screens show the same data and drift out of sync" — SSOT violation diagnosis ➜ repository + DB-as-truth + shared flow refactor sketch.
11. "Your release APK works, but a tester's sideloaded build crashes on launch with missing classes" (split-APK install without all splits ⭐ bundletool universal, or backup-restore across signatures).
12. "Design the offline story for a form-heavy field-agent app" — queue writes (Room outbox ⭐ pattern), WorkManager sync with backoff, conflict resolution policy (server-wins/client-wins/merge — pick and defend), sync-status UI.