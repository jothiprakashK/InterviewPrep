# Mock Interview Drill — EXTENDED EDITION (480+ Q&A)

## 40 questions per section · 10 experience bullets + 2 projects · answers included

**Legend:** [YS] = plug in YOUR SPECIFICS. ⚠️ = highest-drill-risk sections. Answers are deliberately compact — they're the _spine_ of what you say, expand naturally when speaking.

---

# SECTION 1 — AI-Powered Navigation (HERE SDK, Kotlin Coroutines/Flow, 40%/20%)

### Architecture & Design

**Q1.** Walk me through the end-to-end architecture. A: Layers: AAOS UI (MVVM, StateFlow) → Navigation service (separate process, owns HERE session, AIDL contract) → data layer (VHAL for SoC/range, backend for chargers via REST/MQTT) → AI layer (energy prediction + stop optimization). Guidance events flow service→UI as callback-to-Flow. [YS]

**Q2.** Why is navigation a separate service rather than in-app logic? A: Lifecycle independence (guidance must survive UI death), single owner of HERE session across multiple client surfaces (cluster, app, Auto), failure isolation, independent release cadence.

**Q3.** What state does the nav service own vs the UI? A: Service: route, guidance state, reroute logic, energy model — the source of truth. UI: presentation state only (camera mode, expanded panels). Rule: any state needed after process death lives in the service.

**Q4.** How do multiple clients (cluster + app) share one route session? A: Service is singleton owner; clients register AIDL callbacks; events fan out via RemoteCallbackList; client-specific view state stays client-side. Late joiners get a snapshot-then-stream (current state immediately, deltas after).

**Q5.** What happens to active guidance if your service process is killed by LMK? A: START_STICKY/foreground service to resist LMK; on restart, route persisted (Room/proto) and re-hydrated, guidance resumes from current GPS fix; clients' DeathRecipient triggers rebind + snapshot resync.

### HERE SDK

**Q6.** Why HERE over Google Maps SDK/Mapbox? A: Offline maps, EV routing with consumption models, automotive licensing, turn-by-turn customization rights Google doesn't grant, vehicle-attribute routing. Licensing/commercial fit is a legitimate engineering input.

**Q7.** Which HERE engines did you use? A: [YS] Typically: RoutingEngine (EV options), NavigationManager/VisualNavigator (guidance events), SearchEngine (chargers/POI), offline MapDownloader regions.

**Q8.** How does offline map management work — what did you have to handle? A: Region download/update lifecycle, storage budgeting on embedded flash, map version vs SDK compatibility, update scheduling on Wi-Fi/charging, partial-region routing failures at boundaries. [YS]

**Q9.** How did HERE EV routing consume your vehicle's parameters? A: EV consumption model parameters: battery capacity, consumption per km curves (speed-dependent), auxiliary draw, charging curve; supplied per-vehicle [YS]. Route response includes SoC-at-waypoint predictions you validate against your own model.

**Q10.** HERE gives you a route polyline; the rider deviates. What's the reroute flow? A: NavigationManager detects off-route (map-matched deviation threshold) → emits event → you debounce (avoid GPS-noise reroutes) → request recalculation preserving stop constraints → atomically swap route in state, emit new guidance. In-flight recalcs cancelled on newer deviation.

**Q11.** GPS is noisy in urban canyons. What did the stack do about it? A: Map matching (HERE's road-snapping), sensor fusion if available (speed from CAN beats GPS speed at low velocity — tie to S8), dead-reckoning between fixes, tunnel handling via extrapolation. Know what HERE gave free vs what you added. [YS]

### Coroutines & Flow

**Q12.** Concretely, where did Flow improve this system? A: Guidance events as callbackFlow→shareIn; route state as StateFlow; `combine(position, soc, route)` to trigger re-planning; collectLatest for recalc cancellation; conflation for position so UI never processes stale fixes.

**Q13.** callbackFlow internals — what does awaitClose do and what if you forget it? A: awaitClose suspends the producer until the flow is cancelled and is where you unregister the listener; forgetting it → IllegalStateException at runtime if the channel is callback-based, or listener leak — and the flow completes immediately if no awaitClose/suspension exists.

**Q14.** Listener emits 10 Hz, collector renders at 1 Hz. What happens, what do you do? A: Buffer fills (default 64) then trySend drops/fails. For state-like data: conflate() or buffer(1, DROP_OLDEST) — latest wins. For must-not-lose events: buffered channel + monitoring, or redesign to state.

**Q15.** SharedFlow vs StateFlow — decision rule here? A: StateFlow: conflated, always-has-value, value comparison dedupe — current position, route state. SharedFlow: configurable replay/buffer, events that aren't state — maneuver announcements (replay=0 so late subscribers don't re-announce).

**Q16.** What scope did the service coroutines live in, and why SupervisorJob? A: Service-lifecycle CoroutineScope(SupervisorJob() + Dispatchers.Default + CEH). Supervisor so one child failure (e.g., charger fetch) doesn't cancel guidance siblings; CoroutineExceptionHandler routes to telemetry instead of crashing the process.

**Q17.** Difference between cancelling a coroutine and it actually stopping? A: Cancellation is cooperative — sets isActive false, throws CancellationException at suspension points. CPU-bound loops must check ensureActive()/yield(). HERE SDK blocking calls need cancellation bridged (close engine call / withTimeout).

**Q18.** withContext(Dispatchers.IO) vs Dispatchers.Default — which for route calculation? A: If HERE calc is its own native thread + callback: neither — wrap in suspendCancellableCoroutine. If blocking call: IO (blocking-tolerant, elastic pool). Default is for CPU work sized to cores; blocking it starves computation.

**Q19.** How do you expose a suspend API over AIDL? AIDL doesn't know coroutines. A: AIDL oneway request + callback interface; client wraps in suspendCancellableCoroutine, resumes in callback, cancellation sends a cancel RPC or ignores late result. Mention idempotent request IDs for matching.

### The "AI" layer & metrics

**Q20.** What precisely was the AI? Model class, features, target? A: [YS — mandatory]. Strong shape: gradient-boosted/regression energy-per-segment predictor; features: slope, speed profile, traffic, temperature, rider history; target: Wh per segment. Stop placement = search over candidate chargers minimizing total time subject to SoC ≥ reserve.

**Q21.** Why not just trust HERE's EV consumption model? A: Generic model ≠ your vehicle + Indian riding conditions; you have ground-truth CAN energy data to learn from; hybrid: HERE for route shape, your model for SoC prediction and stop decisions. [YS]

**Q22.** How was the energy model trained and validated? A: Logged rides (CAN energy + GPS segments) → supervised regression → validation: MAE/MAPE of predicted vs actual Wh per segment, sliced by terrain/temperature; online check: predicted vs actual SoC at arrival. [YS numbers]

**Q23.** Define "charging-related delay" and the 40% exactly. A: [YS — one sentence, memorized]. Template: "Sum of (queue + detour + suboptimal-stop time) vs ideal plan; measured over N routes; baseline = nearest-charger heuristic; A/B or before/after — name which and the confound you checked."

**Q24.** Define the 20% route-accuracy KPI. A: [YS]. Template: "Median ETA error |pred−actual|/actual fell from X%→Y%" or "SoC-at-arrival prediction error reduced 20%."

**Q25.** Could the 40% be seasonality or charger-network growth rather than your system? A: Pre-empt: control comparison (concurrent control group, or normalize by charger density per route), state the limitation honestly if before/after. Interviewers reward acknowledged confounds over defended perfection.

**Q26.** Model says 15% SoC at arrival; rider arrives at 4%. What's your incident process? A: Telemetry flags large residuals → bucket cause (headwind/temp? new accessory load? model staleness? bad charger data) → guardrail: dynamic reserve margin inflated when recent residuals high → retrain cadence. Shows production-ML maturity.

### Failure modes & edge cases

**Q27.** Network dies mid-route. Exactly what degrades? A: Routing/guidance: unaffected (offline maps). Charger live availability: cached + staleness badge + TTL [YS]. Traffic: drops to historical. Re-plan uses static charger DB. UI honestly communicates degraded confidence.

**Q28.** The planned charger is occupied/broken on arrival. Then what? A: Real-time availability where supported; arrival fallback: next-best precomputed alternative (you keep top-k stops, not one), one-tap re-plan; report-back loop marks charger unreliable for future planning.

**Q29.** Two near-simultaneous reroute triggers (deviation + SoC drop). Race handling? A: Single re-plan pipeline: triggers enqueue into one conflated channel; latest trigger wins; in-flight calc cancelled via collectLatest; route swap is atomic on the state holder. Serialization point = determinism.

**Q30.** Rider starts navigation with 5% battery and no reachable charger. UX/logic? A: Reachability check before guidance start: max-range isochrone vs nearest charger; if unreachable, degrade gracefully — eco-mode routing suggestion, nearest-anything guidance, explicit warning. Never silently start a failing plan.

**Q31.** How do you keep the energy model from draining the battery it's predicting? A: It's trivial compute (ms per re-plan); real cost is GPS+screen+modem. Mention duty-cycling charger refresh, batched telemetry, and that you profiled power [YS if true].

### Testing & ops

**Q32.** How do you test guidance without riding? A: GPS trace replay (mock location provider feeding recorded rides), HERE simulation mode, deterministic seed routes in CI; energy model unit-tested against logged ground truth; fault injection: GPS jump, network drop, charger-API 500s.

**Q33.** What did a regression test for "reroute correctness" assert? A: Given trace T deviating at point P with state S: a recalculation is requested exactly once (debounce), new route contains mandatory charging stop, old guidance events stop, new ones begin, total-time estimate within tolerance.

**Q34.** What telemetry did you ship and what dashboards mattered? A: Reroute rate, ETA error distribution, SoC residuals, charger-arrival success, offline-mode time share, crash-free guidance sessions. The metric you watched weekly: [YS].

**Q35.** A rider reports "navigation froze." Debug path? A: Logs/trace for the session: main-thread ANR? (Perfetto/ANR trace) guidance Flow stopped emitting? (HERE listener dead — re-register logic) binder death between UI and service? GPS provider stalled? Reproduce via trace replay. Layered isolation, S8-style.

### Traps & design escalations

**Q36.** "Microservices on Android isn't a thing." Respond. A: "Multi-process modular services with versioned AIDL contracts and independent deployment — the discipline of microservices, not HTTP. Happy to use 'multi-process service architecture' if you prefer." Define terms, don't defend buzzwords.

**Q37.** Why not run stop-optimization in the cloud? A: Connectivity reality + latency for re-plans mid-ride + privacy of location streams; cloud used for what it's good at — charger data freshness, model retraining. Hybrid split is the senior answer (mirrors S2 Q9).

**Q38.** Design: add multi-stop trip planning (3 destinations) to your system. A: TSP-lite ordering (n small — exact), charging constraints across whole chain (SoC feasibility per leg), re-optimization on deviation only for remaining legs, UI contract changes versioned in AIDL (S3 Q3).

**Q39.** Design: share one route to a friend's vehicle. What breaks? A: Route serialization (HERE handle vs polyline portability), different vehicle energy model → recompute stops on their side, permissioning, map-version mismatch. Tests interface thinking.

**Q40.** What would you redo in this system today? A: [YS]. Strong shape: "Earlier investment in trace-replay CI — most field bugs were reproducible in replay; and a cleaner separation between HERE types and domain types — SDK types leaked into the contract and made SDK upgrades painful."

---

# SECTION 2 — On-Device ML / Edge AI (TFLite, INT8, Snapdragon) ⚠️

### Conversion pipeline

**Q1.** Full path PyTorch→vehicle. Every step. A: PyTorch → ONNX export (fixed shapes, opset pin) → TFLite conversion (onnx→tf→tflite or ai-edge-torch) → PTQ INT8 with representative dataset → accuracy gate vs FP32 → on-target benchmark (latency/memory/thermal) → delegate selection → app integration (Interpreter, direct ByteBuffers) → CI artifact with version + checksum.

**Q2.** What breaks in ONNX export, in your experience? A: Dynamic shapes, unsupported/custom ops, control flow (loops/ifs), opset mismatches, NCHW assumptions, training-mode layers (dropout/BN not folded). Fixes: trace with fixed input, rewrite ops, export eval-mode.

**Q3.** Why does layout (NCHW vs NHWC) matter for TFLite? A: TFLite kernels are NHWC-optimized; conversion inserts transposes if the graph stays NCHW — each transpose costs real latency. You verify the converted graph has none on the hot path (Netron inspection).

**Q4.** What is a representative dataset for PTQ and how big? A: Unlabeled samples covering deployment distribution (lighting, scenes) used to calibrate activation ranges; typically 100–500 samples suffice; diversity > size. Bad calibration = clipped activations = silent accuracy loss.

**Q5.** Per-tensor vs per-channel quantization — why per-channel for conv weights? A: Conv output channels have very different weight ranges; one tensor-wide scale wastes INT8 dynamic range on small channels. Per-channel scales recover most PTQ accuracy at zero runtime cost (weights only).

**Q6.** Symmetric vs asymmetric quantization? A: Symmetric: zero-point=0, range ±max — standard for weights (cheaper kernels). Asymmetric: nonzero zero-point captures skewed activation ranges (post-ReLU is [0,max]) — standard for activations.

**Q7.** What stays FP32 in a "full integer" model and when do you force it? A: Optionally I/O tensors (quantize/dequantize at edges); you force first/last layers FP when they dominate accuracy loss. Trade: delegate compatibility — some NPUs require pure INT8 graphs.

**Q8.** PTQ vs QAT — when do you escalate to QAT? A: When PTQ accuracy drop exceeds gate after calibration tuning. QAT inserts fake-quant in training so weights adapt to quantization noise; costs a training pipeline + time. State your gate, e.g., <1–2% [YS].

**Q9.** What is quantization "fusing/folding"? A: BatchNorm folded into preceding conv weights at conversion; activation (ReLU/ReLU6) fused into the conv kernel — fewer ops, fewer intermediate tensors, mandatory for fast INT8.

**Q10.** How do you debug a model that converts fine but outputs garbage on-device? A: Layer-by-layer diff vs reference: same input through PyTorch and TFLite, compare intermediate tensors (TFLite intermediate output access), find divergence layer; usual suspects — preprocessing mismatch (normalization, BGR/RGB), quantization of a sensitive layer, transpose error. Preprocessing parity is bug #1.

### Runtime & delegates

**Q11.** Which delegates exist on Snapdragon and which did you use? A: CPU XNNPACK (baseline), GPU delegate (OpenCL — FP16 strength), NNAPI (deprecated), QNN/Hexagon (Qualcomm NPU/DSP — best INT8 perf/watt). [YS + measured numbers per delegate.]

**Q12.** NNAPI is deprecated — what replaced it and why was it killed? A: Vendor delegates (QNN, etc.) + LiteRT/Play-services runtime. NNAPI failed on driver fragmentation: same model, wildly different behavior/perf per vendor driver; direct vendor delegates give predictable contracts.

**Q13.** What happens when a delegate doesn't support an op? A: Graph partitioning: unsupported ops fall back to CPU, creating delegate↔CPU boundaries with tensor copies — partition count matters more than op count. You inspect partitioning logs and rewrite ops to keep one big partition.

**Q14.** Interpreter threading — what did you set and why? A: setNumThreads for CPU (≈ big-core count; more threads ≠ faster on LITTLE cores), single interpreter instance reused, inference serialized on a dedicated thread — multiple interpreters/threads thrash cache and thermals.

**Q15.** How are model weights stored in memory at runtime? A: Flatbuffer mmap'd — weights are page-cache-backed, shared, not Java heap; arena allocator pre-plans activation tensor reuse. Implication: model "load" is cheap; first-inference cost is delegate compilation.

**Q16.** Delegate initialization is slow (GPU shader compile). How do you hide it? A: Warm-up at app start off critical path (S7 lazy-init tension — schedule after first frame), serialized delegate cache (GPU/QNN support compiled-artifact caching), keep process alive between uses.

**Q17.** ByteBuffer.allocateDirect vs heap arrays for I/O — why? A: Direct buffers avoid JNI copy into native; reused per inference (no per-frame allocation); order(nativeOrder()). Measurable ms-level saving at camera frame sizes.

### Measurement

**Q18.** Proper latency benchmarking protocol? A: On-target, release build, warm-up runs excluded, p50/p90/p99 over hundreds of invokes, realistic concurrent system load, fixed thermal start + sustained-run measurement, TFLite benchmark tool + Perfetto ATrace around invoke.

**Q19.** Why does p99 matter more than mean for your use case? A: Safety/UX is governed by worst-case staleness; means hide scheduler preemption, thermal dips, GC pauses. Budgets are set on p95/p99.

**Q20.** Thermal throttling: how did it show up and what did you do? A: Sustained load → SoC hot → CPU/GPU clocks drop → latency creep over minutes. Mitigations: DSP/NPU offload (better perf/watt), duty cycling/frame skipping, sustained-performance mode APIs, measuring after 10-min soak not first minute. [YS observed numbers]

**Q21.** How do you measure the model's memory footprint properly? A: Model file size ≠ runtime cost: arena size (interpreter reports), delegate workspace, page-cache for weights; observe PSS delta + dmabuf/Gfx for GPU delegates (S7 Q5 buckets).

**Q22.** Accuracy gate: what exactly did CI check before a model shipped? A: Eval metric vs FP32 baseline on frozen test set (delta < gate), per-slice metrics (night/rain — P1 Q7), latency budget on target HW, numerical parity smoke test (golden inputs→expected outputs hash). [YS]

### Safety & production

**Q23.** "Safety-critical paths" — define yours and the safety posture. A: [YS — mandatory]. Posture: ML is advisory; deterministic fallback always exists; deadline watchdog discards late inferences; output sanity-gating (range/rate-of-change checks); hard real-time safety lives on MCU, Android side is QM with safety mechanisms. Don't improvise ISO 26262 depth.

**Q24.** Inference watchdog — how implemented? A: Deadline per request; invoke on dedicated thread; if deadline passes, result dropped and consumer uses fallback/last-good-with-staleness-flag; repeated misses → degrade feature + telemetry alarm. Never block the consumer on inference.

**Q25.** Model produces a confident wrong answer. What guards exist? A: Out-of-distribution heuristics (input stats vs training stats), output plausibility gates, temporal consistency (single-frame outlier suppressed — P1 aggregation), confidence calibration awareness (softmax confidence ≠ probability; temperature/calibration if thresholds matter).

**Q26.** How were models versioned and updated in the field? A: [YS]. Strong shape: model registry, semantic version + checksum, bundled or OTA-downloaded with signature verification, staged rollout with telemetry gates, instant rollback path, schema-versioned pre/post-processing pinned to model version.

**Q27.** Preprocessing lives in app code; model expects specific normalization. How do you stop drift? A: Preprocessing parameters shipped as metadata with the model (TFLite metadata / sidecar config), parity tests with golden vectors in CI, one shared preprocessing implementation across training-export and runtime.

**Q28.** What telemetry do you collect from on-device inference, respecting privacy? A: Latency/thermal/fallback-rate aggregates, confidence distributions, _not_ raw inputs; sampled hard-case uploads only with consent (P1 Q9 flywheel); on-device aggregation before upload.

### Trade-offs & design

**Q29.** Cloud vs edge inference — give the decision framework. A: Latency requirements, connectivity reality, cost at scale, privacy, model size vs device capability, update agility (cloud wins), determinism. Your nav/content split [tie to DFS-style async API reasoning]: real-time perception on-device; heavy, non-latency-critical inference via async API.

**Q30.** FP16 vs INT8 — when is FP16 the right call? A: GPU-delegate-friendly, near-zero accuracy loss, no calibration needed — good when GPU is free and NPU absent; INT8 wins on DSP/NPU perf/watt and memory. You pick per-delegate, not ideologically.

**Q31.** Pruning and distillation — when would you add them to this pipeline? A: When quantization alone misses the budget: structured pruning (channel-level, hardware-real speedup) then fine-tune; distillation to a smaller architecture (P2 Q3). Order: architecture choice > distillation > pruning > quantization is the typical leverage ranking.

**Q32.** Batch size on-device — why is it almost always 1? A: Latency-driven, frames arrive serially; batching adds queueing delay for marginal throughput; activation memory scales with batch. Exception: offline/bulk processing.

**Q33.** How would you run two models (detection + NLU) concurrently on one SoC? A: Different accelerators (detector on DSP, NLU on CPU/GPU), priority scheduling with the safety-relevant one owning its deadline, memory arenas sized together, measure interference — co-running changes both latencies; never assume isolation.

**Q34.** What's the cost of JNI in your inference path and how did you minimize it? A: Per-call overhead small but copies are the killer: direct buffers, no per-frame Java allocations, batch JNI crossings (single invoke vs per-tensor calls), reuse output buffers.

**Q35.** Android ML runtimes: TFLite vs ONNX Runtime Mobile vs ExecuTorch — how do you choose today? A: TFLite/LiteRT: maturity + delegates. ORT Mobile: ONNX-native, good if your stack is ONNX-first. ExecuTorch: PyTorch-native path, growing. Choose by delegate quality on your silicon + team's training stack; be conversant, not dogmatic.

**Q36.** GPU delegate gave wrong results vs CPU. Possible causes? A: FP16 accumulation differences, unsupported-op partition mismatch, uninitialized buffer reuse, driver bugs (vendor-specific), NHWC assumptions; debug via per-layer diff and partition inspection (Q10, Q13).

**Q37.** How do you keep inference from janking the UI on the same device? A: Inference on background threads bound to specific cores if needed, never main thread; frame drops over queue growth; GPU contention awareness (UI render vs GPU delegate — consider DSP for ML to leave GPU for UI). Tie to S7 Q6.

**Q38.** Estimate: 5 MB INT8 model, 224×224 input — ballpark inference cost on a mid Snapdragon? A: Reasoning answer: ~MobileNet-class ≈ 300–600 MMACs → single-digit-to-tens of ms on NPU, tens on CPU. They're testing estimation discipline: parameters→MACs→hardware throughput, plus "I'd verify on target."

**Q39.** What would convince you to move a feature OFF-device to the cloud? A: Model outgrew silicon (accuracy need), update cadence (daily retrains), input already needs the network, fleet-level aggregation required; with mitigations for latency/offline. Symmetric reasoning to Q29 shows you're not edge-dogmatic.

**Q40.** Hardest on-device-ML bug you fixed? A: [YS — prepare a 90-second STAR story with a number at the end. Best candidates: preprocessing parity bug, delegate partition regression, thermal-induced p99 blowup, calibration-set accuracy cliff.]

---

# SECTION 3 — Platform Migration: Monolith → Microservices (13% CI/CD)

### Motivation & strategy

**Q1.** What concrete pain justified the migration? A: Coupled release trains (any change rebuilt everything), whole-IVI crash blast radius, team ownership collisions, untestable boundaries, slow CI. Quantify one: build time / regression scope / crash propagation. [YS]

**Q2.** Who decided, and what was the business case? A: [YS]. Frame: engineering-led proposal with cost (N quarters of dual-track work) vs benefit (release decoupling, crash isolation, team velocity); leadership sign-off with milestone gates.

**Q3.** Big-bang vs incremental — which and why? A: Incremental strangler pattern: extract one service at a time behind a stable contract while the monolith keeps shipping; big-bang on a vehicle platform is indefensible risk. Order chosen by (decoupling value ÷ extraction risk).

**Q4.** Why were Bluetooth and Navigation the modules you owned/extracted? A: Clear hardware ownership (BT radio, GPS/HERE), distinct lifecycles, high change-frequency (good ROI on decoupling), natural AIDL surface. [YS]

**Q5.** How did you decide service boundaries in general? A: Domain + lifecycle + failure isolation + data ownership: a service owns its hardware/data and exposes a versioned contract; no shared mutable state; if two "services" must share a DB, they're one service.

**Q6.** What did you explicitly decide NOT to split? Why? A: [YS]. Senior answer exists here: splitting has memory/IPC/complexity costs (Q31); tightly-coupled chatty components stayed together. Naming a non-split is more impressive than naming splits.

### AIDL contracts & versioning

**Q7.** How do you evolve an AIDL interface without breaking shipped clients? A: Additive-only (positional transaction codes — never reorder/remove), frozen versions with hashes (stable AIDL, AOSP-style), getInterfaceVersion() feature detection, deprecate-don't-delete, contract repo with review gate.

**Q8.** What is stable AIDL / @VintfStability and when does it matter? A: Compiler-enforced frozen interface versions with compatibility checking — mandatory for system↔vendor (HAL) boundaries surviving independent partition updates; same discipline valuable for your service contracts.

**Q9.** Client on contract v1 calls a v2 server. What happens? Reverse case? A: v1→v2 server: fine (superset). v2 client→v1 server: unknown transaction → exception/false return; client must feature-detect via version query before calling new methods. Defensive defaults in Parcelables.

**Q10.** How do you version Parcelable payloads? A: Append-only fields with defaults, explicit version int in the parcel, or move to stable AIDL parcelables which handle this; never reorder writes/reads — parceling is positional too.

**Q11.** Why might you choose a ContentProvider over AIDL for some data? A: Cross-process queryable data with URI permissions, change notifications, batch/cursor semantics, and SQL-ish access for settings/profile-style data; AIDL for verbs, Provider for shared nouns.

### Binder mechanics

**Q12.** What is Binder, below the AIDL syntax? A: Kernel driver (/dev/binder) doing capability-passing IPC: object references (handles) with reference counting across processes, scatter-gather copy of parcels (one-copy via kernel), thread pool dispatch, death notification, and credential passing (calling uid/pid).

**Q13.** Binder transaction size limit — number, scope, and what hits it? A: ~1 MB per process shared across all concurrent transactions (async transactions effectively halved). Big Parcelables, bitmap passing, batch lists hit it → TransactionTooLargeException. Fix: SharedMemory/fd passing, pagination, ids-not-objects.

**Q14.** Synchronous binder call from main thread — consequences? A: Caller blocks until server returns → ANR risk if server slow/dead(ish); priority inversion possible (binder has priority inheritance but server work queues may not). Rule: AIDL off main thread, oneway+callback for slow ops.

**Q15.** oneway — semantics and gotchas? A: Async fire-and-forget, calls serialized per-binder-object in order, no return/exception propagation, buffer can fill (async space) → transaction failure under burst; errors must flow via callback.

**Q16.** On which threads do incoming AIDL calls execute server-side? A: Binder thread pool (default max ~15) — concurrent, not your main thread, not one fixed thread. Server must be thread-safe or serialize onto an internal handler (S4 Q6 pattern).

**Q17.** linkToDeath vs binderDied — how do you build robust rebind logic? A: Client registers DeathRecipient on the service binder; on death: clear cached proxies, exponential-backoff rebind, re-register callbacks idempotently, resync via snapshot (S1 Q4); server symmetric cleanup via RemoteCallbackList.

**Q18.** How does Binder enforce security? How did your services authorize callers? A: Kernel-provided calling uid/pid (unforgeable) → checkCallingPermission / signature permissions / uid allowlists; per-method enforcement at the Stub entry; SELinux additionally gates who can even find/call the service (S8 Q7).

**Q19.** Service discovery: how do clients find your services? A: ServiceManager for system services (addService — needs platform privileges + sepolicy), or bindService with explicit intents for app-level services; you used [YS]; mention isolatedProcess/exported hygiene.

### Process & lifecycle

**Q20.** Startup ordering: Nav needs BT telemetry, BT needs system services. Solution? A: No hard ordering dependencies — reactive connection with retry/backoff, degraded-mode operation, readiness signals (sticky state via StateFlow snapshot on connect). If genuinely required: init.rc class ordering / persistent services. [YS]

**Q21.** Which services were persistent vs on-demand, and why? A: Persistent: safety/always-needed (vehicle data, BT for instant phone reconnect). On-demand with idle teardown: heavy, occasional (e.g., diagnostics). Driven by memory budget vs cold-bind latency.

**Q22.** How does LMK/oom_adj interact with your service processes? A: Foreground/perceptible/service/cached buckets via oom_score_adj; persistent system apps pinned; you sized "what must survive memory pressure" deliberately and verified kill/restart behavior (S1 Q5).

**Q23.** One service crash-loops. What contains the damage? A: Process isolation (others unaffected), supervisor restart with backoff (crash-loop detection → degraded mode flag), client-side circuit breaking on repeated death, watchdog telemetry. The monolith version of this bug = full IVI reboot — your strongest "why we migrated" anecdote.

**Q24.** Shared code across services — how managed without re-coupling? A: Versioned internal libraries (contracts repo + common utils), no shared mutable singletons, dependency direction rules (services depend on contracts, never on each other's internals).

### CI/CD & the 13%

**Q25.** Define the 13% precisely. A: [YS — one sentence]. Template: "Median pipeline time per merge fell 13% via changed-module-only build/test graph" or "release turnaround." Know baseline, measurement window.

**Q26.** How did the pipeline change structurally? A: Per-module pipelines (build+test only affected modules via dependency graph), contract-compatibility check stage (frozen AIDL hash diff), integration suite on merged image nightly, artifact versioning per service.

**Q27.** How do you integration-test multi-process interactions in CI? A: Emulator/device farm running composed image; contract tests (consumer-driven: each client's expectations run against service); bound-service tests with real binder; fault injection (kill service mid-call, assert client recovery).

**Q28.** Canary/rollback story for an individual service update? A: [YS]. Shape: staged rollout flags, health metrics per service (crash rate, ANR, binder latency), automatic halt on regression, previous-APK rollback path.

### Trade-offs & traps

**Q29.** Each process costs an ART runtime. Justify on embedded hardware. A: Acknowledged cost (tens of MB baseline each) → mitigation: few coarse services not backend-style dozens, on-demand lifecycle, and the memory work elsewhere (S7) funded the headroom. Trade-off was paid consciously.

**Q30.** IPC latency vs in-process calls — did anything get slower? A: Yes — chatty interfaces hurt; fixed by coarsening calls (batch APIs, snapshot+delta streams instead of N getters). Binder round-trip ~tens of µs uncontended, but serialization + wakeups add up at high frequency.

**Q31.** When is a modular monolith the better answer? A: Small team, single release train, no failure-isolation need, memory-tight target: enforce module boundaries at build time (Gradle modules, api/impl split) without process cost. Showing you'd argue _against_ your own migration in other contexts = senior.

**Q32.** How did debugging get harder, and what tooling fixed it? A: Cross-process traces: Perfetto binder tracking (transaction slices across processes), correlation IDs through AIDL calls, unified logging tags, systrace-aware code markers. Single-process stack traces died; trace-first debugging replaced it.

**Q33.** ANR appears in a client; root cause is your service. Walk the diagnosis. A: ANR trace shows client main thread in BinderProxy.transact → identify target service via binder tracking → server-side trace: binder threads blocked on what (lock? IO? downstream call?) → fix + add client-side timeout/async. Cross-process ANR triage is a favorite question.

**Q34.** What is priority inheritance in binder and why care? A: Server binder thread can inherit caller priority (and with caveats, scheduling boost) so a foreground client isn't stuck behind background work; matters when your service serves both cluster-critical and background clients — mention separating QoS classes.

**Q35.** How would you add a brand-new service today, end to end? A: Contract first (AIDL repo + review), service skeleton with health/dump hooks, sepolicy + permissions, manifest/init declaration, module pipeline, contract tests, dashboards, staged rollout. A checklist answer proves you actually did this repeatedly.

**Q36.** dumpsys: what did you implement in dump() and why it matters? A: State snapshot (connections, versions, queues, last errors) for field debugging via bugreport; on-vehicle issues are diagnosed from bugreports, not debuggers — services without dump() are blind.

**Q37.** Config distribution across services? A: [YS]. Shape: central config service/provider with versioned schema, push notification of change, local cached fallback, no service reading another's config files directly.

**Q38.** How did team structure map to services (Conway's law)? A: Ownership per service with on-call + review rights; contracts as the negotiation surface between teams; your BT/Nav ownership story. Interviewers probe whether architecture matched org reality.

**Q39.** What metric proved the migration worked, beyond the 13%? A: [YS]. Candidates: crash blast-radius (full-IVI crashes ↓), lead time per module change, regression-test scope per change, parallel team throughput.

**Q40.** Biggest mistake during migration and what you changed? A: [YS — STAR, 90 seconds. Strong candidates: a chatty interface that had to be coarsened, a contract broken by Parcelable reorder, underestimated process-memory cost forcing service consolidation.]

---

# SECTION 4 — Bluetooth Middleware (BLE/Classic, AIDL) ⚠️

### Fundamentals

**Q1.** BLE vs Classic — physical/protocol differences, not just use cases. A: Classic BR/EDR: 79 channels, connection-oriented links, SCO/eSCO for voice, profiles atop RFCOMM/L2CAP. BLE: 40 channels (3 advertising), connection events with intervals, ATT/GATT atop L2CAP, designed for duty-cycled low power. Different radios logically; shared antenna/controller.

**Q2.** Which profiles did you handle and what does each do? A: HFP (call control + SCO voice), A2DP (unidirectional hi-quality audio), AVRCP (media control/metadata), MAP (message access), PBAP (phonebook), GATT-based custom services for telemetry/companion. [YS exact set]

**Q3.** Two-wheeler topology vs car — what changes? A: No cabin speakers: audio relays to rider's helmet headset — phone may keep the audio link while cluster does control/metadata; multipoint puzzles (phone↔cluster + phone↔headset); pairing UX without a big touch screen.

**Q4.** Explain GATT precisely. A: Server: services→characteristics→descriptors (UUIDs). Characteristic properties: read/write/write-no-response/notify/indicate. Notifications unacked, indications acked. CCCD write enables them. ATT MTU default 23 (20 payload), negotiable to 512.

**Q5.** Send 2 KB over BLE — options and trade-offs? A: MTU negotiation + chunked characteristic writes with seq/ack scheme; or L2CAP CoC (connection-oriented channel) for stream semantics; or many notifications. Throughput math: MTU × packets-per-connection-event × event frequency.

**Q6.** Connection interval, slave latency, supervision timeout — what do they trade? A: Interval: latency/throughput vs power. Slave latency: peripheral may skip N events (power) at response-latency cost. Supervision timeout: how long until "dead" declared. You tuned these for [YS use case].

**Q7.** BLE advertising: types and what you used? A: Connectable/non-connectable, scannable, directed; legacy 31-byte payload vs extended advertising; advertising interval vs discovery-latency/power. [YS]

**Q8.** Pairing vs bonding; pairing methods and their security. A: Pairing = key establishment; bonding = persisting LTK for silent reconnection. Just Works (no MITM protection), Passkey, Numeric Comparison (MITM-resistant, needs display+confirm), OOB. LE Secure Connections = ECDH (P-256) vs legacy pairing's weaker key exchange.

**Q9.** What attack does Just Works permit and did that matter for you? A: Active MITM during pairing — attacker relays and owns the link. Risk decision by data sensitivity [YS]; anything personal (contacts/messages via PBAP/MAP) demands MITM-protected pairing.

**Q10.** What is SCO/eSCO and why is it special? A: Synchronous reserved-slot links for voice (HFP) — fixed bandwidth, low latency, lossy-tolerant codecs (CVSD/mSBC); contends with A2DP/ACL bandwidth; eSBC retransmission window. Voice quality bugs live here.

**Q11.** A2DP codecs — negotiation and what you supported? A: SBC mandatory; AAC/aptX/LDAC optional by both-sides support; negotiated at AVDTP stream setup; codec choice trades quality/latency/CPU. [YS]

**Q12.** AVRCP versions matter — why? A: 1.3+ metadata, 1.4 browsing, 1.6 cover art; absolute volume coupling with A2DP; phone-side inconsistencies across versions are an interop minefield (Q35).

### Architecture & AIDL middleware

**Q13.** Draw your middleware's place in the stack. A: Apps/clients → your middleware service (policy, state machines, arbitration; AIDL surface) → Android BT framework (BluetoothAdapter/profiles) → stack (Fluoride/Gabeldorsche) → HCI → controller. You own policy, not the stack. (Pre-empts S4-classic trap "which layer were you really at.")

**Q14.** Why centralize in middleware instead of apps using BluetoothAdapter directly? A: Single owner of connection policy and profile state; arbitration across clients (who gets focus); consistent retry/error handling; permission funneling; testable seam; multi-process clients need an IPC surface anyway (S3).

**Q15.** Sketch your AIDL surface for connection management. A: [YS] Shape: `connect(device, profileMask)`, `disconnect`, `getConnectionState`, `registerCallback(IBtCallback)`, oneway event callbacks (state, focus, errors), version query (S3 Q7). Verbs + event stream, no chatty getters.

**Q16.** RemoteCallbackList — what does it solve? A: Auto-unregisters dead client callbacks via linkToDeath, thread-safe broadcast iteration (beginBroadcast/finishBroadcast), keyed registration; hand-rolling this is a classic source of leaks/crashes.

**Q17.** Threading model of the middleware? A: AIDL entry on binder pool → immediately post to single-threaded state-machine handler (serialization = determinism) → effects dispatched back via callbacks; never block binder threads on radio operations; per-profile state machines modeled on AOSP StateMachine.

**Q18.** Why a single-threaded state machine instead of locks? A: Eliminates lock-ordering bugs and interleaving nondeterminism; every transition has a total order → reproducible logs ("deterministic handling" — your resume word, this is its definition); throughput is irrelevant at BT event rates.

**Q19.** Show me a state machine you owned — states and a nasty transition. A: [YS — mandatory rehearsal]. Template: HFP: Disconnected→Connecting→SLC_Connected→Audio_On; nasty: disconnect during SCO setup → must cancel SCO, roll back focus, emit one consistent terminal event (no zombie Audio_On).

### The arbitration story

**Q20.** Incoming call during A2DP music — full deterministic sequence. A: Call event (HFP) → middleware requests transient audio focus → A2DP pause (AVRCP pause to phone + local stream handling) → SCO setup → UI priority switch to call → on end: SCO teardown → focus release → A2DP resume policy (auto vs user) → events in fixed order so outcome is identical every time.

**Q21.** Navigation prompt during a call — what wins? A: Policy table: call audio > nav prompt > media; nav during call → duck or suppress-with-visual; you encoded priorities in one arbitration module, not scattered ifs. [YS policy]

**Q22.** Audio focus: which focus types and how misuse bites? A: GAIN, GAIN_TRANSIENT(_MAY_DUCK), delayed focus; bugs: not handling focus loss (app keeps playing over call), not re-requesting after transient loss, ducking implemented as pause. On AAOS: car audio contexts/zones complicate further [YS exposure].

**Q23.** Phone disconnects mid-call (rider walks away). Recovery? A: Supervision timeout → link loss event → state machine: tear down SCO/call UI to safe state, retain bond, reconnection policy (page attempts with backoff), resume context on reconnect where sensible; user messaging honest about cause.

**Q24.** Multipoint: phone connected to cluster AND helmet headset. Who routes call audio? A: [YS — real two-wheeler problem]. Discussion: HFP can't be active two places; policy decides (headset takes voice; cluster does signaling/UI via... or cluster relays); document the chosen topology and its failure modes — interviewers love this scenario.

### Reliability & interop

**Q25.** Pairing fails intermittently with specific phone models. Process? A: Repro matrix (phone × OS version), HCI snoop log analysis (btsnoop), bisect by pairing stage (inquiry/page/SMP), known-quirk database (vendor IOP lists), workaround flags per device where forced. Name one real quirk you hit. [YS]

**Q26.** How do you read an HCI snoop log — what are you looking for? A: Wireshark on btsnoop_hci.log: command/event pairs, SMP pairing exchange, L2CAP/AVDTP signaling, disconnect reason codes (0x08 supervision timeout, 0x13 remote terminated, 0x16 local terminated...). Reason codes are the diagnosis.

**Q27.** Reconnection storms: phone and cluster both initiate. What breaks, how fixed? A: Crossed page attempts → connection collisions → failures/duplicate states; fix: role policy (one side initiates, other page-scans), randomized backoff, dedupe by transaction, idempotent connect handling.

**Q28.** Wi-Fi coexistence — symptoms and mitigations? A: 2.4 GHz contention → A2DP stutter during Wi-Fi traffic (Android Auto projection over Wi-Fi! — S5 tie-in); mitigations: coex signaling in controller, AFH, 5 GHz projection, scheduling/QoS. You diagnosed via [YS].

**Q29.** RF/EMI on a vehicle — did the environment bite? A: [YS if real: motor/ignition EMI, antenna placement, shielding]. If not your layer: say precisely "HW team owned RF; I consumed link-quality (RSSI/LQ) telemetry for diagnostics" — boundary honesty (S4 trap).

**Q30.** Bond keys: where stored, what clears them, multi-user implications? A: Stack persists per-device keys (config storage); factory reset/unpair clears; your profile framework (S6) ties bonded phone → rider profile; security: keys in protected storage, wipe-on-profile-delete policy [YS].

### Testing & quality (BT-specific)

**Q31.** Unit-testing a profile state machine — how? A: Pure-logic SM with injected interfaces (transport, timer, clock); feed event sequences, assert state + emitted commands; property-style tests for "no transition leaves zombie audio"; deterministic time via test scheduler. (S9 Q1 tie.)

**Q32.** Integration testing with real phones — what matrix and what it caught? A: Top-N phone models × OS versions × profile scenarios scripted; caught: [YS one real interop bug — mandatory story]. Mention nightly device-lab runs if true.

**Q33.** How do you make BT bugs reproducible? A: Always-on btsnoop + middleware state logs with shared timestamps, scripted radio scenarios (airplane-mode toggles, RSSI attenuation rigs if available), record exact phone build; "couldn't repro" usually = missing snoop log.

**Q34.** What did dump() expose for BT (S3 Q36 applied)? A: Active connections+profiles, SM states, last N transitions ring buffer, bond list (redacted), focus owner, error counters — enough to diagnose from a field bugreport alone.

### Traps & depth checks

**Q35.** Hardest interop bug you fixed? A: [YS — STAR with snoop-log detail. E.g., a phone's AVRCP volume race, SCO codec negotiation failure with brand X, A2DP suspend/resume duplicate stream.]

**Q36.** Which layer did you actually touch — framework APIs, stack config, or stack code? A: Precise boundary [YS]: e.g., "service layer atop framework + AOSP config/overlay changes; read Fluoride code for diagnosis, didn't modify it." Saying "read but didn't modify" is credible and safe.

**Q37.** GATT server or client on your side — which, and a subtle ATT gotcha? A: [YS]. Gotchas worth knowing either way: one pending GATT operation at a time on Android (queue your reads/writes!), 0x85/133 status as generic failure needing retry strategy, service-changed/cache invalidation.

**Q38.** Android 12+ BT runtime permissions — what changed and how it affected you? A: BLUETOOTH_CONNECT/SCAN/ADVERTISE runtime permissions replaced legacy + location coupling for scans (neverForLocation flag); middleware centralizes permission handling so client apps don't each break. [YS AAOS handling]

**Q39.** Latency: tap "answer" to hearing voice — budget the pipeline. A: UI event → AIDL (µs–ms) → SM transition → HFP ATA → SCO setup (~100–300 ms typical) → audio path open; you measured [YS] and attacked the dominant stage. Budget-thinking is the point.

**Q40.** Redesign your middleware today — what changes? A: [YS]. Strong shape: "Earlier investment in the interop device lab; codifying the arbitration policy as a declarative table from day one — it started as scattered conditionals; and contract-first AIDL with frozen versions from v1 (we learned via one breakage)."

---

# SECTION 5 — Android Auto Integration (India's first AA two-wheeler)

### The fundamentals (trap zone)

**Q1.** Android Auto vs Android Automotive OS — 15-second answer. A: AAOS: Android IS the vehicle OS; apps run on the head unit. Android Auto: projection — phone runs apps, streams UI to vehicle display. Ours: AAOS-based cluster software that also acts as an Android Auto projection receiver. Nail this or the hour goes badly.

**Q2.** "You wrote XML layouts for Android Auto — but projected UI renders on the phone." Resolve it. A: My XML/native UI = the AAOS-side surfaces around projection: launcher integration, entry/exit flows, status overlays, screens coexisting with the projected surface, plus receiver-side surface integration. The projected pixels come from the phone; the experience around them is ours.

**Q3.** Third option: Android Auto _apps_ (car app library) — did you touch that side? A: [YS]. Know the landscape: CarAppLibrary templates (nav/POI/IoT categories) run on phone, render via host; distinct from both receiver work and AAOS apps — being able to place all three shows command.

**Q4.** What's the projection protocol doing under the hood? A: Transport (USB AOA or Wi-Fi, with BT for session setup/handoff) → protocol handshake/auth → channel negotiation (video, audio in/out, input, sensors, microphone) → H.264 video stream decoded to the receiver surface; input events travel back; sensor data (GPS, speed) can flow phone-ward.

**Q5.** USB vs Wireless projection — trade-offs and what you shipped? A: USB: reliable, powers phone, but a cable on a two-wheeler is hostile. Wireless: 5 GHz Wi-Fi needed for bandwidth, BT for discovery/session, coexistence pain (S4 Q28), battery drain on phone. [YS choice + why]

**Q6.** Session establishment fails intermittently. Triage tree? A: Stage isolation: BT discovery/RFCOMM setup ok? → Wi-Fi direct/AP association ok? (band, DFS channels) → protocol handshake logs → certificate/time issues → phone-model matrix (same interop discipline as S4 Q25). Name the dominant failure class you saw [YS].

### Two-wheeler-specific engineering

**Q7.** Top 3 hardest two-wheeler-vs-car problems you solved? A: [YS — must own 3]: handlebar input mapping to AA input events (no touch while riding), sunlight-readable small display (density/UI buckets), helmet audio routing over BT instead of cabin speakers, glance-time constraints stricter than cars, vibration/thermal.

**Q8.** Handlebar controls → projected UI: how does input injection work? A: Physical switches → vehicle MCU → (CAN/LIN, S8) → AAOS input service → mapped to AA protocol input events (rotary/DPAD semantics) → phone navigates projected UI. The projected UI must be fully driveable by rotary/DPAD — you validated the input grammar.

**Q9.** Audio routing: where does AA audio go on a two-wheeler? A: Decision topology [YS]: e.g., AA audio streams → cluster → BT to helmet headset (re-encoding hop, added latency), or phone routes directly to headset while cluster handles video/input — each has latency/control trade-offs; know yours and the latency number for nav prompts.

**Q10.** Display: what density/resolution did you present to AA and why does it matter? A: Receiver advertises display config (resolution, density, fps); phone renders accordingly; wrong density = unreadable touch targets at glance distance; margins/safe-insets for cluster bezels; you tuned for sunlight legibility (contrast themes). [YS]

**Q11.** Day/night mode — how is it driven? A: Receiver signals day/night (ambient sensor / headlamp state from CAN — S8 tie-in!) → AA switches theme; you wired vehicle state into projection environment. Small answer, great cross-stack flex.

**Q12.** Speed-based UX restrictions — how enforced? A: Vehicle speed (VHAL property) → driving-state restrictions: AA host enforces driver-distraction rules; AAOS side: CarUxRestrictions for native screens — keyboard disabled in motion, list lengths capped. You fed real speed, not parked-state spoofing.

### Certification & partnership

**Q13.** What did Google certification involve at your level? A: [YS precise exposure]: compatibility test suites for the receiver, UX/driver-distraction review, partner engineering review cycles; if logistics were another team's, say "I fixed what failed; program team ran the process" — exact and credible.

**Q14.** A certification test fails: projected video latency exceeds limit. Debug? A: Pipeline budget: decode (HW codec config — is H.264 going through MediaCodec HW path?), surface path (SurfaceView direct vs TextureView composition cost), display refresh, Wi-Fi retransmits; measure per-stage with timestamps; classic fix: ensure zero-copy decoder→display path.

**Q15.** What does "India's first" actually mean you proved that others hadn't? A: The integration problems above (input, audio, display class) had no two-wheeler reference design — you defined the receiver-side patterns. One concrete first-of-its-kind decision you made: [YS — prepare it].

### Native AAOS UI work (the XML side)

**Q16.** Your cluster screens: what UI stack and constraints? A: XML layouts on AAOS [YS components], glanceability rules (type size, contrast), no scrolling content for rider screens, state-driven (MVVM/StateFlow from S1), strict overdraw/jank budget on modest GPU (S7 Q6).

**Q17.** How did launcher/projection handoff UX work? A: Entry: phone connect → projection available signal → user/auto entry policy; exit: disconnect/cable-pull → graceful return to native UI with state preserved; mid-ride drop handled without dead screens (always a native fallback surface).

**Q18.** Vehicle data shown alongside projection (speed overlay etc.) — compositing approach? A: Native overlays composited above/beside projection surface (window layering); strict separation: projected surface untouched (compliance), native layers for vehicle-critical info — cluster never depends on the phone for safety info.

**Q19.** What happens to navigation if rider's phone battery dies mid-ride? A: Projection drops → native AAOS nav (S1) takes over — your dual-stack story: projection for phone-centric users, native HERE nav as the always-available path. This question showcases the whole architecture; invite it.

**Q20.** RotaryController/focus handling in native screens — pain points? A: Focus order definition for rotary, focus highlighting visibility in sunlight, custom views needing focusability work, parity testing touch-vs-rotary. [YS]

### Protocol/system depth

**Q21.** Which side initiates AA over wireless — discovery flow? A: Phone and receiver discover via BT (RFCOMM service) → credentials/Wi-Fi params exchanged → phone joins receiver's 5 GHz AP (or P2P) → TCP session → protocol start. Battery/UX policy decides auto-start behavior [YS].

**Q22.** Video pipeline on receiver: components involved? A: Stream demux → MediaCodec H.264 HW decode → output to Surface (SurfaceView/SurfaceControl) → display. Watch: decoder latency mode (low-latency flag), buffer count, avoiding GPU composition hop.

**Q23.** Audio focus between AA audio and native sources (S4 Q22 applied)? A: AA streams map to car audio usages; arbitration via the same central policy: native call/alerts > AA nav prompt > AA media; receiver enforces focus, phone responds to focus loss correctly — and you tested misbehaving apps.

**Q24.** Microphone path for "Hey Google" on a moving two-wheeler? A: Mic source decision (helmet headset BT mic vs cluster mic) [YS], SCO/voice channel to phone, wind-noise reality → push-to-talk affordance often beats hotword (P2 Q5 parallel).

**Q25.** Multi-display: could projection and cluster info share/split displays? A: AAOS multi-display model (display per zone), projection bound to one display; your hardware [YS]; know CarOccupantZone basics if multi-display existed.

### Reliability

**Q26.** Wi-Fi drops for 3 seconds mid-projection. User experience? A: Video freeze detection → reconnect grace window with overlay state ("reconnecting") → session resume without renegotiation if within timeout, else clean teardown to native UI; never a black screen at speed — fallback surface mandate.

**Q27.** Projection-related field crash arrives in a bugreport. What do you pull? A: Receiver service logs + dump(), MediaCodec errors, Wi-Fi state timeline, BT snoop (session setup), tombstone if native; correlate via timestamps; phone-side logs unavailable → design receiver logging to be self-sufficient.

**Q28.** Thermals: sustained decode + Wi-Fi + display at 45°C ambient. Issues? A: SoC throttling → decode jank; mitigation: HW decode mandatory, fps/resolution negotiation down under thermal pressure, thermal telemetry tied to session quality metrics. [YS observations]

**Q29.** How did you regression-test projection across phone updates? (Google ships monthly.) A: Phone-lab matrix on a cadence, canary phones on beta AA versions, protocol-level smoke suite (session up, video flowing, input round-trip), alerting on session-success-rate telemetry from the field.

**Q30.** Session success rate — what was the metric and number? A: [YS define: sessions reaching video / attempts]. If you didn't own the dashboard, name who did and what you consumed — metric literacy still lands.

### Design & traps

**Q31.** Why support projection at all if you have native AAOS apps? A: User's apps/accounts/content live on the phone; projection = zero-friction familiarity; native = no-phone availability + vehicle integration. Dual-stack rationale; cost = doing both well.

**Q32.** Would CarPlay change your receiver architecture? A: Shared: transport, decode, input, audio plumbing → abstract a projection-receiver layer with protocol plugins; differences in session/auth/UI rules isolated. Tests abstraction instinct.

**Q33.** What would break if you put AA video through TextureView instead of SurfaceView? A: TextureView = GPU-composited into view hierarchy (extra copy, latency, power) vs SurfaceView's separate layer (overlay path); at 60fps decode the difference is measurable jank/thermal — concrete graphics-path knowledge.

**Q34.** Glance time: how long may a rider look at the screen, and how did that shape UI? A: Stricter than car guidance (~1–2 s glances); drove font sizes, max info density, audio-first prompts, banned interactions in motion (Q12). Safety-aware design talk lands well in automotive interviews.

**Q35.** Legal/branding: what couldn't you customize about AA, and how did you find out? A: Projection UI is Google's — receivers can't restyle it; customization limited to surround/entry; learned via partner guidelines [YS]. Shows you know where the contract boundary sits.

**Q36.** Input latency target tap-to-response through projection — budget it. A: Input event → protocol uplink (~ms) → phone processing/frame render (a frame or two) → encode+downlink+decode (~tens of ms) → display; total target <~100–150 ms perceptible threshold; measured via high-speed-camera or instrumented timestamps [YS].

**Q37.** If Google asked for one protocol improvement for two-wheelers, what? A: [YS opinion — prepare one: e.g., codified rotary/handlebar input grammar profile, low-bandwidth degraded video mode for thermal events, helmet-audio routing hints in protocol.]

**Q38.** How did you prove the system safe enough to demo at Bharat Mobility Expo? A: Demo-hardening: scripted scenarios, failure drills (cable pull, phone death, Wi-Fi jam), fallback verification, soak tests; the discipline difference between "works" and "demos under lights with VIPs" — good story material [YS].

**Q39.** One bug from this integration you're proudest of fixing? A: [YS — STAR, protocol/log detail included.]

**Q40.** Where does projection go in 5 years and what does that mean for receivers? A: Reasoned take: deeper vehicle-data integration, app streaming evolution, possibly AAOS+phone hybrid sessions; receivers should invest in clean protocol abstraction + telemetry. Opinion questions test whether you think beyond tickets.

---

# SECTION 6 — Personalization Framework (45% interaction reduction)

### Data model & storage

**Q1.** What is a "profile" concretely — schema sketch? A: identity (id, auth binding), preferences (UI/audio/nav defaults — typed key-values), ride history aggregates (not raw traces), learned features (action frequencies/recency), device bindings (paired phone IDs — S4 Q30). [YS]

**Q2.** Where stored, and why that choice? A: Local-first Room (offline-capable vehicle), cloud sync for multi-vehicle handoff [YS]; raw events local + aggregated before any upload (privacy + bandwidth).

**Q3.** Sync conflict: vehicle and cloud both changed a preference. Resolution? A: Per-field last-writer-wins with hybrid clocks for simple prefs; merge rules for additive data (history union); never whole-profile LWW (clobbers). Know your actual rule [YS].

**Q4.** Schema migration on a vehicle fleet — how? A: Room migrations versioned + tested (MigrationTestHelper), forward-compatible cloud schema (additive fields), staged rollout with migration telemetry; failed migration → safe-default profile, never boot-loop the cluster.

**Q5.** Multi-user on one vehicle: data isolation mechanism? A: Per-profile DB partitioning (profile_id scoping or separate DBs), contacts/messages strictly active-profile-scoped, guest mode = ephemeral profile, Android multi-user vs app-level profiles — say which yours was [YS] (AAOS has real multi-user; app-level is common for clusters).

**Q6.** Rider identification: how does the vehicle know who you are? A: [YS mechanism]: paired-phone BLE proximity (RSSI threshold + bonded identity), or explicit selection, or key fob. Discuss spoofing surface for proximity-based ID and why your data sensitivity tier tolerated it.

**Q7.** Two bonded phones present (couple sharing vehicle). Tie-break? A: Policy: last-active default + explicit switch UI, RSSI tie-break unreliable (say so), per-ride confirmation for sensitive surfaces; deterministic and explainable beats clever.

**Q8.** What data did you deliberately NOT collect? A: Senior privacy answer [YS]: raw GPS traces beyond N days, message content, continuous audio; aggregates over raws; collection minimization as a design principle, not an afterthought.

### The "AI" / behavioral modeling

**Q9.** What was the model, actually? A: [YS — concrete]: e.g., frequency-recency scoring with time-of-day priors for next-action prediction (destination at key-on, contact surfacing, media resume); or a small ranking model. "Calibrated simple model beating a fancy one at this data size" is a winning frame.

**Q10.** Features and label for next-destination prediction? A: Features: time-of-day/day-of-week, location cluster at key-on, recent destinations, day-type patterns; label: actual destination chosen; eval: top-k hit rate. Cold start: population priors → personal data takeover after N rides.

**Q11.** Why not deep learning here? A: Per-user data is tiny (tens–hundreds of rides); interpretability for trust/debugging; on-device µs inference; DL shines with pooled cross-user training, which raises privacy machinery you didn't need. Reasoned restraint > buzzword compliance.

**Q12.** On-device vs server-side learning split? A: [YS]: per-user adaptation on-device (counts/recency updates trivially local); any pooled model trained server-side on consented aggregates, shipped via S2 Q26 pipeline. Mention you know what federated learning is, and why it was/wasn't justified.

**Q13.** How do predictions surface without being annoying? A: Suggestion UI (one-tap accept) never auto-action for consequential things; confidence threshold below which UI stays default; dismiss = negative signal; cap suggestions per session. UX of ML is half the feature.

**Q14.** A prediction is wrong at a bad moment (suggests ex-partner's home). Mitigations? A: Deletion/forget controls per item, decay on negative signals, sensitive-destination heuristics, easy profile data reset; the "right to be forgotten" applied at feature level — interviewers increasingly probe this.

### The 45% metric

**Q15.** Define the 45% precisely. A: [YS — one sentence]: "Median manual interactions (taps/scrolls) to complete top-N tasks per session, instrumented, before vs after, across M users over W weeks."

**Q16.** Novelty effect / selection bias challenge — defend. A: Measurement window past novelty (weeks), task-completion not engagement (gaming-resistant), population = all active users not opt-ins; if before/after, named confounds + stable cohort. Honest limitation statement included.

**Q17.** Which single feature drove most of the 45%? A: [YS — know the decomposition]: e.g., key-on destination prediction killed the deepest interaction path. If you can't decompose, the number sounds inherited, not owned.

**Q18.** Counter-metric you watched (what could 45% have broken)? A: Wrong-action rate, suggestion dismiss rate, task-completion time (fewer taps but slower?), feature opt-outs; improvements need a guardrail metric — say yours.

### Engineering

**Q19.** Where did the framework sit in the S3 architecture? A: Profile service (separate or co-located [YS]) exposing AIDL/ContentProvider; consumers: launcher, nav (S1 destination prediction!), media, BT (device-profile binding S4 Q30); contract-versioned like everything else (S3 Q7).

**Q20.** Latency budget for "personalized state ready at key-on"? A: Cluster boot → profile resolution (phone proximity may lag BT bring-up!) → staged loading: defaults instantly, personalization applied as resolved (no blocking boot on identity); measured [YS] ms to personalized-ready.

**Q21.** Interaction-event instrumentation pipeline? A: Structured events (screen, action, task-id) → local batching → upload policy (Wi-Fi/ignition-off) → backend aggregation; schema versioned; sampling for high-frequency events; this pipeline is itself the 45%'s evidence base.

**Q22.** Room specifics: one query pattern you optimized? A: [YS]: e.g., recency-weighted frequency query with proper indices vs in-memory aggregation; Flow-returning DAO driving reactive UI (S1 Q12 patterns); WAL mode on embedded flash.

**Q23.** Preferences fan-out: a pref changes; ten consumers must react. Mechanism? A: Single source of truth + reactive observation (Room invalidation/Flow or ContentObserver), no polling, no per-consumer caches without invalidation; ordering guarantees for dependent consumers (theme before screens redraw).

**Q24.** Backup/restore & factory reset behavior? A: Cloud-synced profiles restorable on sign-in; local-only data declared lost honestly; factory reset wipes keys/bonds + profile store (S4 Q30); tested the reset path — it's a cert/privacy requirement, not an afterthought.

### Privacy/security depth

**Q25.** Ride history is location data. Retention and consent posture? A: [YS]: explicit consent surface, retention N days raw → aggregates after, regional compliance (DPDP Act awareness for India deployments), user-visible delete-all. Have the retention number ready.

**Q26.** Threat model: who could misuse this data and what defends? A: Other riders (profile isolation, guest mode), app-layer attackers (permission-gated provider, signature perms), physical extraction (encrypted storage, keys in Keystore/hardware-backed), cloud breach (minimization — aggregates not traces).

**Q27.** Did legal/privacy review change the design? How? A: [YS — even one example: a field dropped, retention shortened, consent screen added]. "Yes, here's what changed" signals real-product maturity; "never talked to them" is a yellow flag — frame honestly.

**Q28.** Contacts/messages from the phone (PBAP/MAP — S4) intersecting profiles: rules? A: Phone-sourced PII cached per-profile only, purged on unpair/profile switch, never synced to cloud, access behind the same arbitration the call UI uses; cross-section answer that ties S4+S6 impressively.

### Design escalations & traps

**Q29.** Scale: 100k vehicles, profile sync infra — sketch the backend. A: Auth (vehicle+user identity), profile store (per-user doc DB), sync protocol (dirty-flag + version vectors or simpler LWW per field), push channel (MQTT — S10!), conflict policy from Q3, regional data residency.

**Q30.** Family fleet: one user, three vehicles, different capabilities. What breaks naive sync? A: Capability-dependent prefs (vehicle A has feature X, B doesn't) → schema must scope prefs by capability profile, not blind copy; learned models per vehicle-class vs per-user split. Nuanced sync thinking.

**Q31.** "45% fewer interactions" vs driver distraction regulations — connection? A: Fewer glances/taps in motion is a _safety_ claim too; you framed personalization as distraction reduction (S5 Q34 tie); guardrail: suggestions themselves must not add glance load.

**Q32.** A/B testing on vehicles — harder than on phones. Why, and your approach? A: Small N, fleet heterogeneity, OTA cadence slow, per-vehicle = per-user confound; approach: within-user before/after + matched cohorts, longer windows, conservative significance claims. [YS what you actually had]

**Q33.** Cold start for a brand-new rider — experience on ride one? A: Sensible population defaults, quick-setup wizard (only high-value questions), aggressive early learning with visible adaptation ("learns fast" perception), no creepy day-one predictions.

**Q34.** When personalization and safety conflict (user prefers tiny fonts), who wins? A: Safety floors are non-negotiable clamps on preference ranges; preference space is bounded by the distraction/readability envelope; one concrete clamped pref [YS].

**Q35.** GDPR-style data export request — could your system answer it? A: [YS honest]: per-profile export tooling or the gap you'd close; knowing the requirement exists and the cost of retrofitting it is the point.

**Q36.** What telemetry told you the framework was healthy in the field? A: Profile-resolution success rate at key-on, sync failure rate, suggestion acceptance/dismiss, migration success, data-size growth curves; one incident a dashboard caught [YS].

**Q37.** Hardest bug in this framework? A: [YS — STAR. Good candidates: sync clobber bug, profile mis-resolution with two bonded phones, migration failure in the field.]

**Q38.** What did you over-engineer or under-engineer? A: [YS honest reflection — e.g., "over: configurable sync engine when LWW sufficed; under: instrumentation, retrofitted for the 45% study."]

**Q39.** How would LLMs change this framework today? A: Natural-language preference setting, richer intent inference — but: on-device cost, hallucinated actions vs deterministic prefs, privacy of prompts; you'd keep deterministic core + LLM as an interface layer (consistent with P2 Q2 reasoning).

**Q40.** Pitch this framework's business value in 30 seconds to a VP. A: "Riders get a vehicle that knows them: fewer taps, faster starts, safer glances — 45% less manual interaction, measurable retention/brand differentiation, with privacy-by-design that survives regulator scrutiny." Numbers + risk story in one breath.

---

# SECTION 7 — Performance Engineering (27% cold-start, 13% memory, Perfetto) ⚠️

### Cold start anatomy

**Q1.** Everything that happens in cold start, in order. A: Launch request → zygote fork → ART binds APK, class loading → ContentProvider.onCreate (BEFORE Application.onCreate — hidden cost #1) → Application.onCreate → Activity ctor → onCreate/onStart/onResume → first measure/layout/draw → TTID; async content → reportFullyDrawn → TTFD.

**Q2.** Cold vs warm vs hot start — exact definitions? A: Cold: process not alive — full sequence. Warm: process alive, activity recreated (onCreate onward, no app init). Hot: activity resumed only (onResume + redraw). You quote which your 27% measured [YS — should be cold].

**Q3.** Why does ContentProvider init hurt and how do you fix it? A: Libraries auto-init via manifest-merged providers running pre-Application; serially on main thread. Fix: App Startup library / remove provider + manual lazy init, audit merged manifest for stowaways.

**Q4.** TTID vs TTFD — why report both? A: TTID: first frame (system reports). TTFD: app declares actually-usable via reportFullyDrawn. Optimizing TTID while content spinners for 3 s = lying with metrics; you tracked TTFD for honesty.

**Q5.** What's zygote and why does it make Android startup viable? A: Preforked process with framework classes/resources preloaded; apps fork from it sharing those pages copy-on-write — saves both time and memory; relevant to your multi-process cost discussion (S3 Q29: shared zygote pages are why N processes ≠ N× full cost).

### The 27% — AOT & lazy loading

**Q6.** What did "AOT compilation" concretely mean in your build? A: Profile-guided compilation: Baseline Profiles shipped so hot startup paths are AOT-compiled at install instead of interpreted/JIT first-run; or platform-side compile filter (speed-profile / speed for preinstalled AAOS apps — dex2oat at build). [YS which]

**Q7.** speed vs speed-profile vs verify compile filters — trade-offs? A: speed: AOT-everything — max code size/storage, best steady perf. speed-profile: AOT hot paths per profile — balanced (default-ish). verify: minimal, JIT does the rest — small, slow first runs. Embedded storage budget drove your pick [YS].

**Q8.** How do Baseline Profiles get generated and shipped? A: Macrobenchmark/profile-collection runs record hot methods/classes → human-readable rules → compiled into APK (profileinstaller) → dex2oat uses them at install; CI regenerates on release; staleness = silent regression.

**Q9.** Name three things you lazy-loaded and the mechanism each. A: [YS — mandatory]: e.g., HERE SDK init deferred post-first-frame (S1), DI graph scoping so startup path builds minimal components (Hilt component boundaries), ViewStub/AsyncLayoutInflater for heavy panes, on-demand service binds (S3 Q21).

**Q10.** Lazy loading's failure mode — what did you guard? A: First-use latency cliff (deferred cost lands on user tap) → pre-warm during idle (post-startup window), and deferred-init crash paths (component used before init) → init-state guards/futures.

**Q11.** Dagger/Hilt at startup — what's the cost and your mitigation? A: Component graph construction + eager singletons on main thread; mitigations: @Singleton audit (lazy provision), component scoping per feature, no reflection-heavy modules; measured via trace slices around inject points.

**Q12.** Did R8/ProGuard affect startup, or just size? A: Both: shrinking reduces classes to load/verify, inlining shortens hot paths; aggressive obfuscation can break reflection (crash ≠ fast); you ran startup benchmarks on release-minified builds only — debug-build numbers are fiction.

### Measurement methodology

**Q13.** Your exact 27% measurement protocol? A: Release build, device thermally settled post-boot, page cache cold (reboot or evict), N≥20 runs, am start -W TotalTime or Perfetto startup metric, median compared, same firmware. [YS the numbers: X ms → Y ms]

**Q14.** am start -W fields — what do they each mean? A: ThisTime: this activity's launch. TotalTime: process start → first frame of final activity. WaitTime: includes system overhead before process start. You compare TotalTime medians.

**Q15.** Why medians not means; when do you look at p95? A: Outliers (GC, scheduler) skew means; median = typical user. p95 matters for "sometimes it's awful" complaints — bimodal distributions reveal a conditional bug (e.g., cache-state dependent path).

**Q16.** How do you get a truly cold page cache? A: Reboot between runs (gold standard) or drop_caches + kill; otherwise mmap'd dex/resources are warm and you measure a fake "cold" start; this question separates people who measured from people who read about measuring.

**Q17.** Startup regression lands in CI — how does it get caught? A: Macrobenchmark suite in CI on real devices, startup budget gates (fail PR over threshold), trend dashboards, bisect via per-commit runs; [YS if you had it; if not, design it — they accept "here's what I'd build"].

### Perfetto fluency

**Q18.** Open a startup trace: first three things you look at? A: App main-thread track during bindApplication→firstFrame (long slices = your code's cost), thread state colors (Running vs Runnable vs Sleeping), binder transactions on the critical path (sync IPC stalls during init).

**Q19.** Runnable-but-not-running vs Sleeping — diagnosis difference? A: Runnable: wants CPU, not scheduled → CPU contention (other processes/cores busy, cpuset/affinity issues). Sleeping: blocked — lock wait, IO, binder reply. Completely different fixes; reading this off a trace is the perf-engineer bar.

**Q20.** How did you add custom trace points and why they matter? A: Trace.beginSection/endSection (androidx.tracing) around suspect inits, async sections for cross-thread spans; turns "main thread busy 400 ms" into "HERE engine init 280 ms" — attribution is everything.

**Q21.** A 200 ms slice shows in bindApplication with no child slices. Next move? A: Add tracepoints / use simpleperf or method tracing (ART) over that window for stack attribution, check class-loading counters (verifier), suspect: static init blocks, provider init, disk IO (check IO trace track).

**Q22.** Perfetto SQL — ever queried a trace? Example? A: trace_processor queries: e.g., total main-thread time grouped by slice name, frame-deadline misses count, binder latency percentiles; batch-comparing 20 traces beats eyeballing. [YS honest level]

**Q23.** Systrace vs Perfetto — relationship? A: Systrace = legacy frontend over ftrace; Perfetto = its successor: protobuf traces, long traces, SQL processor, system+app+custom sources unified. You used Perfetto; mention systrace only as history.

### Memory — the 13%

**Q24.** PSS vs RSS vs USS — define and which you tracked. A: RSS: resident incl. full shared pages (overcounts). PSS: shared pages divided among sharers — the fair per-process number, sums correctly system-wide. USS: private only — what dies with the process. Tracked PSS, sliced via meminfo categories.

**Q25.** dumpsys meminfo top categories — what lives in each? A: Java heap (ART), native heap (malloc — JNI, decoders), code (dex/so mappings), graphics (EGL/GL, dmabuf attribution), stack, private other; your 13% came from [YS which buckets] — bucket-level attribution or the number is hollow.

**Q26.** Concrete sources of your 13% — name three. A: [YS]: e.g., duplicate image caches across processes consolidated, bitmap downsampling to view size (inSampleSize/Coil sizing), leak fixes (LeakCanary in CI), service residency tightening (S3 Q21), R8 shrink of code pages.

**Q27.** "Tightened resource boundaries between services" — concretely? A: [YS — your bullet's phrase, must own it]: e.g., each service capped caches via onTrimMemory tiers, shared read-only data moved to mmap'd files (one copy of page-cache across processes) instead of per-process heap copies, on-demand teardown.

**Q28.** onTrimMemory levels — how did services respond? A: RUNNING_MODERATE/LOW/CRITICAL: progressive cache eviction; UI_HIDDEN: drop UI-related allocations; BACKGROUND/COMPLETE: minimal footprint before LMK consideration; per-service trim policy documented + tested by simulated pressure.

**Q29.** Detecting a leak in a long-running cluster process? A: LeakCanary (debug) for activity/fragment leaks; field: PSS trend telemetry per uptime, heap dumps via dumpsys/MAT or Perfetto heap profiler (heapprofd) for native; one real leak story [YS — e.g., listener never unregistered in a callback list, the classic].

**Q30.** Native memory leak (JNI/decoder) — Java tools see nothing. Approach? A: heapprofd (native allocation profiling via Perfetto), malloc debug options, attribution by callstack; usual suspects: forgotten ReleaseXXXElements, unclosed MediaCodec/Image buffers (P1 Q6 tie).

**Q31.** GC: which collector, and when did GC actually matter for you? A: ART concurrent copying (CC) collector, generational; matters at: allocation storms (per-frame garbage → minor GC churn → jank), large-object allocations; fix allocation rate, not "tune GC" — Android gives few knobs.

### Jank & frames

**Q32.** Define jank precisely and how Perfetto shows it. A: Frame missing its vsync deadline (16.6 ms @60 Hz) → dropped/late frame; Perfetto frame timeline shows expected vs actual per frame with blame (app vs SF); janky-frame % is the dashboard metric.

**Q33.** Choreographer#doFrame breakdown — stages? A: input → animation → traversal (measure/layout/draw) → then RenderThread (sync, GPU commands) → SurfaceFlinger composition; identify which stage overruns before fixing anything.

**Q34.** Overdraw: what, why it hurts on embedded GPU, how found/fixed? A: Pixels drawn multiple times per frame (stacked backgrounds); embedded GPUs are fill-rate-limited; found via overdraw debug overlay/GPU profiler; fixed: remove redundant backgrounds, clipping, flatten hierarchies.

**Q35.** RecyclerView jank on bind — common causes you fixed? A: Heavy onBind work (move to async/precompute), nested measure storms, missing stable IDs, sync image decode on bind, allocation per bind; [YS one concrete fix].

### Traps & escalations

**Q36.** "Your 27% — from what baseline? Maybe the baseline was just bad." A: Own it: "Baseline was X ms — yes, partly accumulated debt; the value is the method (measure→attribute→fix→gate) which then held the line via CI budgets, not the one-time win." Method over trophy.

**Q37.** Startup fast on bench, slow in vehicles in the field. Why might that be? A: Field deltas: thermal soak, storage aging (flash slowdown when full), more user data (DB size), background services from full image, different compile state (post-OTA dexopt pending). Field telemetry vs lab gap awareness.

**Q38.** Post-OTA first boot is slow fleet-wide. Explain and mitigate. A: dexopt/profile recompilation after update + caches cold; mitigate: A/B updates with background dexopt before reboot-switch, staged install windows, user messaging; AAOS-specific OTA literacy scores points.

**Q39.** You have 2 weeks and one engineer to cut memory 10% on the whole IVI. Plan? A: Day 1–2 measure (PSS by process/bucket, top offenders), attack top-3 buckets only (Pareto), quick wins: bitmap sizing, cache caps, leak sweep, service residency; gate with regression budget; report honest attribution. Prioritization discipline is the answer they want.

**Q40.** Hardest performance bug — full story. A: [YS STAR — best genres: bimodal startup tied to cache state, priority-inversion jank via binder, native leak via unclosed buffers, thermal p99 creep. End with the number and the regression-gate you added.]

---

# SECTION 8 — Vehicle Data: CAN/LIN, Vehicle HAL, SELinux ⚠️⚠️

### Hardest-drilled section. Rehearse one real signal end-to-end (ID → bytes → scaling → VHAL property → permission → UI) before every interview.

### CAN fundamentals

**Q1.** CAN frame fields, in order. A: SOF · identifier (11-bit std / 29-bit ext) · RTR · IDE/control (DLC) · data (0–8 B classic) · 15-bit CRC + delimiter · ACK slot + delimiter · EOF (+IFS). CAN FD: up to 64 B data, dual bit-rate (arbitration vs data phase), different CRC.

**Q2.** Arbitration mechanics — two nodes, bit by bit. A: Wired-AND bus: dominant 0 beats recessive 1. Nodes transmit ID while monitoring; read-dominant-while-sending-recessive = lost arbitration → back off, retry after frame. Non-destructive, priority = lower ID. Whiteboard this fluently.

**Q3.** What do dominant/recessive mean electrically? A: Dominant: differential voltage driven (CANH–CANL ≈ 2 V); recessive: bus floats to common mode (≈0 differential) via termination. Hence wired-AND: any driver forcing dominant wins the wire.

**Q4.** Why 120 Ω termination at both ends? A: Matches characteristic impedance → kills reflections; two parallel 120s = 60 Ω load; missing/wrong termination = error frames at higher bit rates — and a classic bench-debug story (Q33).

**Q5.** Bit stuffing — what and why? A: After 5 identical bits, opposite bit inserted (removed by receivers) to guarantee edges for resynchronization (NRZ has no clock); stuff-bit errors are a distinct error type on the bus.

**Q6.** CAN error handling: error frames and bus-off — explain the state machine. A: TEC/REC counters per node: error-active (normal, sends active error flags) → error-passive (≥128: passive flags, extra waits) → bus-off (TEC≥256: node silent; recovery after 128×11 recessive bits / controller reset). A babbling node self-removes — the elegance interviewers want you to articulate.

**Q7.** Classic CAN max payload and bit rates; CAN FD's change? A: Classic: 8 bytes, up to 1 Mbps (500 kbps common). FD: 64 bytes, arbitration phase at classic rate, data phase faster (2–8 Mbps); needs FD controllers/transceivers fleet-wide on that bus.

**Q8.** RTR/remote frames — used in practice? A: Request mechanism for a data frame by ID; largely avoided in modern designs (cyclic broadcast instead); knowing it exists + knowing it's avoided = real-world signal.

**Q9.** How do you compute bus load, and why care? A: Σ(frame bits incl. stuffing × frequency)/bit rate; >~70–80% load risks starvation of low-priority IDs and latency jitter; schedule design (cycle times) manages it. [YS your bus's load if known]

**Q10.** Multiplexed signals in a CAN message — what's that? A: A selector field in the payload switches interpretation of remaining bytes (one ID carries many signal sets); DBC supports multiplexing; decoding must branch on the selector.

### LIN

**Q11.** LIN protocol model — how does it fundamentally differ? A: Single master polls slaves per a fixed schedule table; one wire, ~20 kbps max; frame = break + sync + PID, then a node (per schedule) supplies data + checksum. No arbitration — determinism by schedule.

**Q12.** Can a LIN slave speak unprompted? A: No (except wake-up pulse). Event-triggered frames allow slaves to answer a shared slot with collision resolution by subsequent polling — know this nuance; it's the favorite LIN follow-up.

**Q13.** LIN checksum variants? A: Classic (data only) vs enhanced (data+PID) — LIN 2.x enhanced except for diagnostic frames; mismatched checksum config = silent comm failure, a classic bring-up bug.

**Q14.** Why is LIN on the vehicle at all (vs CAN everywhere)? A: Cost: cheap transceivers, no crystal needed on slaves (sync via break/sync field), one wire; for switches/lights/actuators that tolerate 20 kbps and master-polled latency. Two-wheeler BOM pressure amplifies this.

**Q15.** A LIN-connected control is laggy. Where do you look? A: Schedule table slot frequency for that frame (polling rate bounds latency), master schedule contention, slave response timeouts/error counters, then wiring; latency is designed, not emergent — read the schedule first.

### Signals & decoding

**Q16.** DBC file — what's in it? A: Messages (ID, DLC, sender) → signals: start bit, length, byte order (Motorola/Intel), signed/unsigned, factor, offset, min/max, unit, receivers; plus value tables (enums) and multiplexing. The contract between ECU and consumer.

**Q17.** Motorola vs Intel byte order in signal extraction — why does everyone get this wrong once? A: Bit numbering schemes differ (MSB-first big-endian layout vs LSB-first little-endian) and DBC start-bit conventions are confusing; symptom: plausible-but-wrong values (scaled garbage). Your war story slot [YS].

**Q18.** Raw→physical conversion? A: physical = raw × factor + offset, clamped to min/max, enum-mapped via value table; e.g., raw 0x5DC × 0.1 = 150.0 km/h. Have YOUR real signal memorized: [YS — ID, bytes, factor, property].

**Q19.** Where did decode happen in your stack and why there? A: [YS]: typically MCU/vehicle-daemon decodes (DBC lives below Android) → VHAL exposes typed properties; keeps Android free of raw-bus knowledge, isolates DBC churn. If Android-side decode existed, justify it.

**Q20.** Signal freshness/validity — how represented up the stack? A: Timeout supervision per message (missed N cycles → invalid), validity flags or sentinel values propagated into VehiclePropValue status (AVAILABLE vs UNAVAILABLE/ERROR), UI renders stale-state honestly (S1 Q27 pattern). Freshness is half of "vehicle data integration."

### Vehicle HAL

**Q21.** VHAL property model — full description. A: Properties defined by VehiclePropConfig: property ID (type + area type + vendor bit encoded in the ID), access (R/W/RW), changeMode: STATIC / ON_CHANGE / CONTINUOUS (min/max sample rate), area configs (GLOBAL, SEAT, WINDOW... with per-area values). Values move as VehiclePropValue (timestamp, areaId, status, typed payload).

**Q22.** Full path: CAN frame → app callback. A: CAN → MCU/gateway → transport to AP (SPI/UART/Ethernet [YS]) → vehicle daemon → VHAL service (AIDL HAL) → property event → CarService (PropertyHalService) → CarPropertyManager callback → your service/app (permission-checked at CarService). Say it in one breath.

**Q23.** ON_CHANGE vs CONTINUOUS subtleties? A: ON_CHANGE: event only when value changes (no event ≠ stale — pair with heartbeat/status for safety data). CONTINUOUS: sampled at subscriber-requested rate within config bounds regardless of change. Choosing wrong = either event storms or false-staleness (your S8 debugging scenario Q34).

**Q24.** Define a custom vendor property end-to-end. A: Vendor-range property ID (VENDOR group bit), VehiclePropConfig in VHAL impl (type/area/changeMode/sampling), plumbing from daemon signal, permission mapping in CarService for vendor props, client reads via CarPropertyManager with that permission, sepolicy for the HAL reachability. Your real one: [YS — non-negotiable rehearsal].

**Q25.** VHAL is AIDL now (was HIDL) — what's the migration story? A: HIDL (HAL interface definition language, Treble-era) frozen; new development on AIDL HALs with stable versioning (S3 Q8); default VHAL reference impl is AIDL; you state which yours was [YS] and that the property model is the same concept across both.

**Q26.** What does CarPropertyManager give clients vs raw VHAL? A: Permission enforcement, type-safe API, subscription multiplexing (many app callbacks over one HAL subscription per rate), lifecycle handling, error conventions; apps never bind VHAL directly — also enforced by sepolicy (Q28).

**Q27.** Property write path: app sets HVAC-like property — what can fail where? A: Permission check (CarService) → HAL set → vehicle daemon → actuation on bus → confirmation comes asynchronously as a property change event (set ≠ done!); failures: permission, HAL NOT_AVAILABLE, bus NACK/timeout → status ERROR event. "Set returns before the vehicle acts" is the key insight.

### SELinux

**Q28.** Read this denial and fix it properly: avc: denied { call } scontext=u:r:myservice:s0 tcontext=u:r:hal_vehicle_default:s0 tclass=binder. A: myservice domain lacks binder call rights to the VHAL domain. Fix: ensure myservice has its own domain (file_contexts labels binary, init.rc/seapp assigns), add minimal rules: allow myservice hal_vehicle_default:binder call; plus servicemanager find rules for the HAL service name (service_contexts), rebuild policy. Never global-permissive.

**Q29.** audit2allow — how used responsibly? A: Generates allow rules from denial logs — as a _hint_: review every suggested rule for over-breadth (it happily allows everything denied), map to the minimal class/perm set, prefer existing attributes/macros (binder_use, hal_client_domain).

**Q30.** What are sepolicy attributes and the hal_client_domain pattern? A: Attributes group domains (rules written once against the attribute); hal_client_domain(mydomain, hal_vehicle) macro wires standard client rules to a HAL — idiomatic AOSP policy instead of hand-rolled allows; using the macro vocabulary signals real exposure.

**Q31.** neverallow — what and why it constrains you? A: Compile-time assertions in platform policy forbidding rule classes (e.g., app domains writing system files, vendor domains binding platform internals); CTS enforces; your vendor policy must route around them by design, not exception.

**Q32.** Per-domain permissive vs enforcing — bring-up workflow? A: permissive mydomain during bring-up logs would-be denials without blocking → collect full denial set → write minimal policy → flip enforcing → CI boots with zero new denials gate. Shipping permissive fails cert + security review.

**Q33.** Beyond binder: what else did your service's policy need? A: [YS shape]: file access (its data dir type), property_contexts for any system properties read/set, service_contexts entry to register with servicemanager, possibly socket/vndbinder rules; policy is a profile of everything the process touches.

### Debugging & scenarios

**Q34.** SoC updates at 10 Hz on the bus, UI shows stale values intermittently. Isolate it. A: Bus first (candump/PCAN: frames present + fresh?) → daemon decode logs → VHAL emitting events? (dumpsys car_service / VHAL dump, check changeMode + subscription rate) → CarService delivery (callback thread blocked? binder backpressure) → client conflation/UI throttle. One layer at a time with evidence; this answer IS the "extensively worked on" proof.

**Q35.** Bench setup: what tools did you use against the bus? A: [YS]: candump/cansend (SocketCAN) or PCAN/Vector tooling, DBC-aware viewers, replay of recorded bus logs into the bench rig, signal injection for fault tests; describe your actual rig honestly.

**Q36.** Replay attack/spoofed CAN frames — what's the exposure and mitigation landscape? A: Classic CAN has no auth — any node can send any ID; mitigations: gateway filtering/firewalling domains, SecOC (authenticated messages with fresh-ness counters + MACs), intrusion detection heuristics; your stack's posture [YS — even "gateway isolation, no SecOC" is a fine honest answer].

**Q37.** A property must be both fast (10 Hz UI) and trustworthy (safety display). Tension? A: Separate paths: cluster-critical telltales often rendered by MCU/safety core, not Android (Android is QM — S2 Q23 echo); Android shows convenience copy with staleness handling; articulate the ASIL/QM split without overclaiming 26262 depth.

**Q38.** OEM adds a new ECU; your IVI must show its data next release. Process? A: DBC delta review → daemon decode + tests → VHAL property design review (reuse standard property if exists! vendor prop only if not) → permission/sepolicy → CarService/client API → bench validation against ECU simulator before vehicle time. Process answers prove production exposure.

**Q39.** Standard vs vendor property — why prefer standard? A: Standard properties get framework/ecosystem support (existing permissions, apps, CTS), survive platform updates, no custom client plumbing; vendor props are maintenance debt — justify each one. (Q24's counterweight.)

**Q40.** Your single rehearsed end-to-end story — tell it. A: [YS — THE answer of this section: real signal, ID, decode, property, permission, consumer, one bug you fixed along that path, one number. 3 minutes, out loud, before every automotive interview.]

---

# SECTION 9 — Quality & Delivery (JUnit/Mockito/Espresso, Agile, AOSP builds)

### Test strategy

**Q1.** Your test pyramid for the BT middleware — shape and numbers. A: Broad unit base (state machines as pure logic, ms-fast), thin integration (bound-service AIDL tests, real binder), thinner UI/instrumentation (Espresso, critical flows on hardware), hardware-in-loop phone matrix at the top. Rough ratio [YS]; the pyramid argument: cost/flakiness rises with realism.

**Q2.** What makes a state machine "testable as pure logic"? A: No framework imports: inputs = events, outputs = (new state, emitted commands), dependencies (clock, timers, transport) injected as interfaces; tests feed sequences and assert transitions — deterministic, exhaustive, fast.

**Q3.** Mocking BluetoothAdapter/CarPropertyManager (final, framework) — approach? A: Don't mock the framework — wrap it: thin adapter interfaces you own, faked in tests (ports & adapters). Fallbacks: mockito-inline for finals, Robolectric for framework behavior on JVM. The design answer (own the seam) is the senior one.

**Q4.** Fakes vs mocks vs stubs — when each? A: Fake: working lightweight impl (in-memory repo) — best for stateful collaborators. Mock: interaction verification (was disconnect() called on event X) — for protocol/contract checks. Stub: canned answers. Overuse of mocks couples tests to implementation; you bias to fakes for state, mocks for protocols.

**Q5.** Test names/structure convention you enforced? A: given_when_then or method_condition_expectation; one behavior per test; arrange-act-assert blocks; no logic in tests (loops/ifs smell); failure message readable without opening the test.

**Q6.** Coroutine testing: runTest, dispatchers, virtual time — explain. A: runTest gives TestScope with virtual time (delay() skips instantly); inject dispatchers (never hardcode Dispatchers.IO) replaced by StandardTestDispatcher (queued, advance manually) vs UnconfinedTestDispatcher (eager); advanceTimeBy/runCurrent for timeout/debounce logic — your reroute-debounce test (S1 Q33) lives here.

**Q7.** Testing Flows — tools and the trap with StateFlow? A: Turbine for emission assertions with timeouts; StateFlow conflates — intermediate values may never be observed (test final states or use SharedFlow in the seam); shareIn/stateIn need a TestScope-controlled scope or the test hangs.

**Q8.** Flaky test policy? A: Quarantine fast (don't let red become noise), root-cause within SLA — usual causes: real concurrency bug (a gift!), time/ordering assumptions, shared state between tests, emulator variance; rerun-until-green is banned; track flake rate as a health metric.

**Q9.** AIDL service integration test — setup sketch? A: androidTest with ServiceTestRule binding the real service, real binder calls, callback latch/Turbine assertions, death-and-rebind scenario test (kill service process, assert client recovery — S3 Q17 verified by test).

**Q10.** Espresso on AAOS — what differs from phone testing? A: Slow emulators/real benches, rotary input simulation (not just taps — S5 Q20), system UI differences, vehicle-state preconditions (mock VHAL properties for driving-state tests), longer idling for service-heavy screens; flake control matters double.

**Q11.** How did you test against vehicle state without a vehicle? A: Mock/fake VHAL (reference VHAL supports injected values; emulator VHAL props), bench rig with bus simulation (S8 Q35), recorded-trace replay; CI uses injected properties, hardware lab nightly. [YS your mix]

**Q12.** Idling resources — when did Espresso need them? A: Async service binds/Flows updating UI: register IdlingResource (or use launchActivity + awaitility patterns) so Espresso waits for quiescence instead of sleep(); sleeps in tests were ban-listed.

**Q13.** Contract tests between services (S3) — what did one assert? A: Consumer-driven: each client's expectations of the AIDL contract (method semantics, event ordering, error codes) run against the service build; plus frozen-AIDL hash check in CI so contract drift fails the PR, not the integration lab.

**Q14.** Mutation testing or coverage — what did you actually gate on? A: Honest answer [YS]: coverage as a trend not a gate (gaming risk), critical-module thresholds, review-enforced "new logic ships with tests"; if you used neither formally, say what you'd adopt (e.g., diff coverage).

**Q15.** A bug escaped to the field. What's the loop back into tests? A: Every field bug → reproducing test first (fails) → fix (passes) → test stays forever; postmortem asks "which test layer should have caught this" and that layer gets the investment; one example [YS].

### AOSP build & platform workflow

**Q16.** Daily AOSP workflow — commands and cycle. A: source build/envsetup.sh → lunch <target> → m / mm / mma for module-scoped builds → adb sync or flash via fastboot to bench → iterate; full-image builds in CI, module builds locally; ccache and incremental discipline for sanity.

**Q17.** Android.mk vs Android.bp — differences that bit you? A: bp = Soong, declarative, no conditionals (use soong config vars / select), strict visibility/deps; mk = legacy GNU make, being phased out; mixed-tree gotchas: namespace visibility errors, converting a module mid-stream [YS one concrete].

**Q18.** What's in a lunch target name (e.g., aosp_x_userdebug)? A: product (device/board config) + build variant: user (release, secured), userdebug (root + debuggable, prod-ish — your bench default), eng (everything debug, fast iteration); shipping = user; sepolicy/debug behavior differs by variant (relevant to S8 Q32 testing).

**Q19.** System vs vendor partition — why does Treble split matter to your work? A: System (framework/AOSP) updates independently of vendor (HALs, SoC bits) across the VINTF boundary (stable HAL interfaces — S3 Q8); your code's partition placement dictates its update path, sepolicy rules, and which interfaces it may use.

**Q20.** Overlay/RRO customization — did you use it and for what? A: Runtime Resource Overlays for product theming/config without forking apps [YS]; knowing config customization idioms (overlays, config.xml, sysprops) vs code forks separates platform devs from app devs.

**Q21.** How did CI build/flash/test the platform image? A: [YS shape]: per-merge module builds + unit tests; nightly full image → bench-device flash farm → integration/Espresso suites → boot-health and zero-new-sepolicy-denial gates (S8 Q32); artifacts versioned per build.

**Q22.** A change builds locally, breaks the CI image build. Common causes? A: Missing dep declaration (worked via stale local state), visibility rules, mk/bp interaction, prebuilt mismatch, dirty local tree; fix-forward discipline: reproduce with clean full build before debugging CI.

**Q23.** adb essentials you used daily beyond install/logcat? A: adb shell dumpsys (your services' dump() — S3 Q36), setprop/getprop, cmd car_service commands, screenrecord for repro evidence, bugreport collection/parsing, logcat -b all with tags; bugreport literacy is the field-debug superpower.

**Q24.** Reading a bugreport: first three sections for a service issue? A: dumpsys output for your service (state snapshot), event/system log around timestamp, ANR/tombstone traces if present; then binder transaction info and meminfo as needed; you can diagnose most field issues from a single bugreport if dump() was designed well.

### Agile, reviews, delivery

**Q25.** Your sprint mechanics — what actually happened? A: [YS honestly]: 2-week sprints, Jira stories with acceptance criteria, standup/refinement/retro cadence, Confluence for design docs (your real workflow), definition-of-done including tests + dump() + dashboards for new services.

**Q26.** Story writing: what made a good story in your team? A: User/system outcome framing, acceptance criteria testable, dependencies and contract changes flagged (AIDL review needed?), sized to land in one sprint, links to design doc; you wrote the Jira story for the Dockerfile/LLM-removal refactor exactly this way — concrete example ready.

**Q27.** What do you block a code review on vs let go? A: Block: correctness, concurrency (binder threading!), contract breaks, missing tests for state logic, permission/sepolicy widening, perf on hot paths. Let go: style the linter owns, naming taste, micro-prefs. Review SLA + small-PR norms; comment tone: questions over commands.

**Q28.** A teammate pushes back hard on your review comment. Walk the resolution. A: Restate their position, identify if disagreement is fact (benchmark/test it) or taste (defer to owner/convention), timebox, escalate to a third reviewer only with a crisp question; relationship > being right on style. [YS one real instance]

**Q29.** Conventional commits / branch discipline — your actual scheme? A: Branches jothiprakash/<short_desc_feature>, atomic commits with conventional prefixes (feat/fix/refactor/test), PR per story, squash vs merge policy [YS]; your Claude-Cowork workflow's Plan→Test-Cases→Code gating — a genuinely distinctive answer about AI-assisted discipline; tell it.

**Q30.** How do you use AI tools in your dev loop without quality risk? A: Your real workflow: mandatory plan + test cases written and reviewed BEFORE code generation, generated code held to the same review bar, per-feature summary docs; AI accelerates the typing, gates protect the thinking. This answer is current-market gold — rehearse it.

**Q31.** Release process for your module — gates from merge to vehicle? A: [YS shape]: merge gates (build/tests/contract checks) → nightly image + integration lab → release candidate soak on bench fleet → staged OTA with health metrics + rollback triggers (S3 Q28); know your rollback story cold.

**Q32.** Hotfix path when production breaks — how does it differ? A: Minimal-diff fix branch from release tag, expedited but never zero review, targeted regression tests + the new reproducing test (Q15), risk-assessed direct-to-RC, postmortem after. Speed with guardrails.

**Q33.** Definition of "done" you'd defend? A: Code + tests green, contract review if AIDL touched, sepolicy clean, dump()/telemetry updated, docs (Confluence) updated, feature flag default decided, dashboards show healthy in staging. "Merged" ≠ done.

**Q34.** Estimation: your stories ran over. What did you change? A: [YS honest]: spikes for unknowns (interop, sepolicy land), splitting integration tails into separate stories, tracking estimate-vs-actual in retro; predictability over optimism.

**Q35.** Onboarding a new engineer to your module — your 2-week plan? A: Day 1 build+flash+run, guided bugreport reading, first PR = a quarantined flaky test fix (teaches test infra), pair on one state-machine change, owns dump() improvement by week 2; docs exist because you wrote summary.md per feature — say so.

### Traps & depth checks

**Q36.** "Your Espresso suite passes but users hit bugs daily. Why might that be?" A: UI tests cover scripted happy paths; field reality = state-space (timing, interop, vehicle states) → invest in state-machine unit exhaustiveness, fault-injection integration, field telemetry as the real top of the pyramid. Testing humility + strategy.

**Q37.** Test code quality — same bar as prod? A: Same review bar, slightly different virtues: clarity over DRY (some duplication fine), no logic, fast; shared test fixtures/builders maintained like prod libs; rotting tests get deleted or fixed, never ignored.

**Q38.** How do you test sepolicy changes (S8 tie)? A: Boot with zero new denials gate in CI (dmesg/logcat avc scan), CTS neverallow checks, negative tests (assert the denied path actually denies), bench scenario run with full feature exercise under enforcing.

**Q39.** Metrics: how did you know quality was improving quarter over quarter? A: [YS pick real ones]: escaped-defect rate, crash-free sessions, ANR rate, flake rate, mean-time-to-reproduce (bugreport tooling), regression-caught-in-CI share; one metric you moved and how.

**Q40.** A release is due Friday; integration suite found a 1-in-50 crash Wednesday. Call? A: Severity/exposure analysis (crash where? recoverable? safety-adjacent?), reproduce → root cause if hours, else: feature-flag off / scope cut / slip — vehicle software bias: never ship a known unexplained crash in a safety-adjacent path; show the decision framework + who you'd involve. Judgment question; framework answer.

---


#  SECTION 10 — Connectivity & IPC (REST/GraphQL/MQTT; AIDL/Broadcast/Messenger; 12%/22%)

### Protocol selection

**Q1.** Justify each protocol in one sentence with a real payload. A: REST: request/response CRUD (profile sync, charger static data). MQTT: telemetry up + server push down on flaky links (vehicle events, commands). GraphQL: aggregated flexible reads in one round trip (dashboard composite on slow networks). [YS real payloads — mandatory]

**Q2.** When is GraphQL the wrong choice? A: Simple stable resources (REST is cheaper), file/binary transfer, server-side complexity/caching pain (per-query shapes defeat HTTP caching), unbounded query cost without depth/complexity limits. Arguing against your own stack = senior.

**Q3.** REST API versioning and compatibility — your scheme? A: [YS]: URL or header versioning, additive-only within a version, deprecation windows, client capability negotiation; mirrors your AIDL discipline (S3 Q7) — say that explicitly, it's a strong unifying theme.

**Q4.** Retry strategy for mobile REST calls? A: Idempotency first (safe retries need idempotent endpoints / idempotency keys), exponential backoff + jitter, retry budget (no storms), distinguish retryable (timeout, 503) vs not (400, 401), circuit breaker per host.

**Q5.** TLS on flaky vehicle links — costs and mitigations? A: Handshake RTTs (full vs resumption), reconnect storms re-handshaking; mitigations: session resumption/tickets, TLS 1.3 (1-RTT, 0-RTT with replay caution), connection reuse/H2, certificate pinning trade-offs (rotation risk vs MITM defense [YS stance]).

**Q6.** HTTP/2 vs HTTP/1.1 for your REST traffic — does it matter? A: H2 multiplexing kills head-of-line at HTTP layer (still TCP HOL under loss — QUIC/H3 fixes that), header compression helps chatty APIs, one connection saves radio wakeups/battery; on lossy cellular H3/QUIC is the modern answer — show you know the ladder.

### MQTT depth

**Q7.** QoS 0/1/2 — semantics, cost, your mapping. A: 0 at-most-once (fire/forget): high-rate non-critical telemetry. 1 at-least-once (PUBACK, duplicates → dedupe by ID): commands/events that must arrive. 2 exactly-once (4-way): rarely worth it. [YS mapping]

**Q8.** Retained messages and Last Will — how used for vehicles? A: Retained: last-known state delivered to new subscribers instantly (vehicle status topic). LWT: broker publishes "offline" on ungraceful disconnect → fleet presence without polling. LWT-for-presence is the answer that lands.

**Q9.** Persistent session / clean start — what survives a disconnect? A: Persistent (cleanStart=false + session expiry): subscriptions + queued QoS1/2 messages held by broker for offline clients — vehicles in dead zones receive missed commands on reconnect; size/expiry limits matter at fleet scale.

**Q10.** Topic design for a vehicle fleet — sketch yours. A: [YS shape]: vehicles/{vin}/telemetry/{type}, vehicles/{vin}/cmd/{...}, fleet-wide broadcast topics; wildcards for backend consumers (+/#), ACL per credential so a vehicle can only pub/sub its own VIN subtree — topic ACLs are the security answer.

**Q11.** Keep-alive tuning — what trades against what? A: Short: fast dead-peer detection, more radio wakeups/battery/NAT churn; long: cheap but slow failure detection; align with cellular NAT timeouts; vehicle ignition states change the right answer (active vs parked profile [YS]).

**Q12.** MQTT auth/security posture? A: TLS + per-device credentials (cert-based ideally, [YS]), topic ACLs, no shared fleet secrets, credential rotation story, broker-side rate limits per client.

**Q13.** Message arrives twice (QoS1). Where's dedupe and how? A: Consumer-side idempotency: message IDs + seen-window store, or naturally idempotent handlers (set-state not increment); never assume broker dedupes; this is the QoS1 follow-up everyone fumbles.

**Q14.** MQTT vs WebSocket vs SSE vs FCM push — decision rules? A: MQTT: bidirectional pub/sub, QoS, LWT, fleet-scale fan-out. WebSocket: point-to-point custom protocols. SSE: server→client only, simple. FCM: battery-optimal phone push but no delivery semantics you control; embedded/AAOS without Play services → MQTT wins. [YS reasoning you actually used]

**Q15.** Backpressure: vehicle generates telemetry faster than uplink. Policy? A: Priority queues per data class, aggregation/downsampling at source, store-and-forward with bounded buffer + drop policy (oldest non-critical first), upload scheduling (Wi-Fi/ignition-off bulk — S6 Q21 tie); never unbounded queue (P1 Q6 echo: drop, don't die).

### GraphQL specifics

**Q16.** N+1 problem — what is it server-side and why should a client engineer care? A: Resolvers fanning per-item queries (1 list + N child fetches); fixed by dataloader/batching; client-side care: your "efficient" single query can be a server cost bomb → query complexity budgets, persisted queries.

**Q17.** Fragments/persisted queries — did you use them? A: [YS]: fragments for shared shapes across screens; persisted queries (ID instead of full query string) cut payload + enable allow-listing (security) + CDN cacheability.

**Q18.** Error handling in GraphQL vs REST — the partial-failure wrinkle? A: GraphQL can return data + errors together (per-field nulls with error entries) — clients must handle partial results explicitly; REST is all-or-nothing per call; your UI policy for partial dashboards [YS].

### Android IPC depth

**Q19.** AIDL vs Messenger vs Broadcast — crisp decision table. A: AIDL: typed concurrent RPC + callbacks — service contracts. Messenger: serialized message queue over one binder — simple sequential channels, no concurrency control needed. Broadcast: one-to-many system events, no reply, unordered, expensive — last resort. (S3 covers binder depth; expect cross-reference.)

**Q20.** Ordered broadcasts — semantics and why you avoided them anyway? A: Sequential delivery by priority, receivers can abort/modify — looks like a pipeline, but: slow (serialized across processes), fragile (any receiver stalls chain), background delivery restrictions; explicit service calls replaced every use you had.

**Q21.** Manifest-declared vs context-registered receivers — modern constraints? A: Implicit broadcast restrictions (Android 8+): most manifest receivers for implicit broadcasts don't fire; context-registered tied to component lifecycle; exported flags now explicit (12+); on AAOS you still respect the same hygiene.

**Q22.** Sticky broadcasts — why deprecated, what replaced the pattern? A: Insecure (anyone reads/modifies last value) and unordered state; replaced by: StateFlow/LiveData in-process, ContentProvider+observer or service snapshot+events cross-process (your S1 Q4 snapshot-then-stream pattern).

**Q23.** PendingIntent — what is it really, and the mutability flag story? A: A token wrapping an Intent that lets another process fire it with YOUR identity later; hijack risk if mutable + implicit → FLAG_IMMUTABLE default (Android 12+), explicit intents inside; misuse = classic security finding.

**Q24.** SharedMemory/ashmem — when did you use fd-passing over binder payloads? A: Anything near the 1 MB binder ceiling or high-frequency bulk (frames, large lists): SharedMemory created, fd passed via AIDL, both sides map; lifecycle: close + unmap discipline, version/seqlock if writer updates live [YS use].

**Q25.** HardwareBuffer / Surface passing — where does zero-copy actually apply? A: GPU/camera-resident buffers shared across processes without CPU copies (camera→ML, decoder→display — S5 Q22, P1 pipeline); AHardwareBuffer over binder; knowing where zero-copy is real vs marketing = strong graphics/IPC signal.

**Q26.** UDS (Unix domain sockets) vs binder — when sockets? A: Streaming bulk data, native↔native without binder ceremony, existing socket protocols (your vehicle daemon transport? [YS]); binder wins for typed RPC, security (uid), lifecycle; you can articulate both.

**Q27.** ContentProvider as IPC — when it beat AIDL for you? A: Queryable shared nouns with URI permission grants + change notifications (S6 profile data); batch/transaction semantics; AIDL stayed for verbs/events; "nouns vs verbs" framing wins this question.

### The 12% / 22% numbers

**Q28.** Define the 12% latency number. A: [YS — one sentence, e.g.]: "p50 end-to-end vehicle-event→UI latency, measured by correlation-ID timestamps across the IPC chain, X ms→Y ms after replacing broadcast fan-out with targeted AIDL callbacks."

**Q29.** Define the 22% memory number. A: [YS — e.g.]: "Aggregate PSS across IVI processes after IPC payload restructuring: shared read-only data via one mmap'd region + fd passing instead of N per-process Parcelable copies; measured via summed dumpsys meminfo before/after."

**Q30.** What was the single biggest IPC latency win mechanically? A: [YS — candidates]: broadcast→direct AIDL (delivery + wakeup cost), payload slimming under binder buffer pressure, coalescing chatty getters into snapshot+delta (S3 Q30), moving bulk to shared memory (copy elimination).

**Q31.** How did you measure cross-process latency credibly? A: Correlation IDs + monotonic timestamps at each hop (same clock domain!), Perfetto binder transaction tracing aligning sender/receiver slices, p50/p95 over real workloads not synthetic pings.

### Scenarios & traps

**Q32.** Send a 5 MB camera frame between processes. Options ranked? A: HardwareBuffer/Surface (zero-copy, GPU-resident — best for frames) > SharedMemory fd (one mapping, CPU access) > file fd > NEVER chunked binder parcels. Rank + reasons, 30 seconds.

**Q33.** Backend pushes a command; vehicle is offline 2 hours. Delivery design? A: MQTT persistent session + QoS1 queued at broker (expiry bounds), command TTL semantics (stale commands must expire — open trunk 2 h late is a bug), idempotent execution + acknowledgment topic, audit trail. TTL-on-commands is the detail that separates answers.

**Q34.** Your service's binder calls slow down 10× under load. Hypotheses? A: Binder thread pool exhaustion (long-running calls hogging threads → bump pool/async), lock contention inside service (S3 Q33 path), priority inversion (background callers starving), oneway buffer saturation, GC churn from parcel garbage; trace first (S7 Q19 discipline).

**Q35.** Design vehicle↔cloud sync for poor connectivity from scratch. A: Local-first store + outbox pattern (queued mutations with IDs), MQTT for liveness/push + REST bulk for catch-up, server reconciliation (versions/idempotency), conflict policy per data class (S6 Q3), backoff + scheduling by power/network state. This is the S10 capstone — rehearse as a 5-minute whiteboard.

**Q36.** Why not gRPC everywhere instead of your trio? A: gRPC: strong contracts/streaming, but HTTP/2 infra needs, proxy/CDN friction, mobile battery considerations vs MQTT's minimal keep-alive; honest answer: ecosystem fit + existing backend [YS]; show you evaluated, not inherited blindly.

**Q37.** Serialization: Parcelable vs protobuf vs JSON across your boundaries? A: Parcelable: binder-fast, Android-only, positional fragility (S3 Q10). Protobuf: cross-platform, schema'd, compact — network + storage. JSON: human-debuggable REST edges. Rule: binder→Parcelable, wire→proto/JSON; never JSON over binder (size+parse cost).

**Q38.** Security review of your IPC surface — top findings categories? A: Exported components audit, permission enforcement at every Stub method (not just "first call"), PendingIntent mutability, broadcast data leaks, fd-passing validation (received fds are untrusted), uid-spoof assumptions; one finding you fixed [YS].

**Q39.** Network state handling: how did the app layer react to connectivity churn? A: ConnectivityManager network callbacks (not deprecated polling), per-transport policies (metered vs Wi-Fi), request queueing with the outbox, UI truthfulness about sync state (S1 Q27 consistency); no "retry spinner forever" states.

**Q40.** Your hardest distributed/IPC bug? A: [YS — STAR. Strong genres: duplicate MQTT command execution (QoS1 + non-idempotent handler), binder pool exhaustion ANR cascade, broadcast ordering assumption broken by OS update, fd leak across processes.]

---

# SECTION 11 — PROJECT: Road Condition Monitoring (YOLOv11, 89.3% precision, 800 ms) ⚠️

### Data

**Q1.** Dataset: sources, size, classes — exact numbers. A: [YS mandatory: N images, classes (pothole/crack/debris/...), source mix — public (RDD2022/IDD-class) + self-collected dashcam]. Without these numbers the project reads theoretical.

**Q2.** Labeling protocol — who, tool, QA? A: [YS]: bounding boxes per class, labeling guide (min size, occlusion rules, crack-extent convention), inter-annotator agreement spot checks, second-pass review on a sample; "label quality ceiling-bounds model quality" framing.

**Q3.** Train/val/test split — how did you prevent leakage? A: Split by ride/road-segment/day, NOT random frames — consecutive frames are near-duplicates; random-frame split inflates metrics massively. If you did it wrong first and fixed it, that's a _great_ honest story.

**Q4.** Class imbalance (cracks ≫ debris) — handling? A: Weighted loss / oversampling minority, per-class metrics reported separately (never one blended number for the decision), augmentation targeted at rare classes, hard-negative mining for confusers (shadows, tar lines, manhole covers).

**Q5.** Augmentations used and one you avoided? A: Used: photometric (brightness/contrast for lighting), motion blur (vehicle reality), scale/crop, weather-ish. Avoided/careful: vertical flips (roads have gravity priors), aggressive hue shifts (tar vs shadow semantics). Reasoned augmentation beats recipe recitation.

**Q6.** Indian-road domain specifics that broke generic models? A: Unmarked speed bumps, mixed surfaces, tar-patch repairs (look like cracks), shadows from trees/wires, dust/haze, two-wheeler camera height/vibration vs car datasets; you fine-tuned on self-collected data for exactly this gap.

**Q7.** How much data was enough — how did you know? A: Learning-curve check: train on 25/50/75/100% subsets, plot val metric; plateau = data-sufficient for this architecture, slope = collect more; this answer signals ML maturity beyond "we used what we had."

### Model & training

**Q8.** Why YOLOv11; what's actually new in it vs older YOLOs? A: Single-stage anchor-free detection, decoupled head, refined backbone/neck (C3k2-class blocks), better small-object handling, export-friendly; honest framing: "chose the family for the speed/accuracy frontier + tooling; v11 was current with measurable val gains over v8 on my data [YS]."

**Q9.** Anchor-based vs anchor-free — explain the difference. A: Anchor-based: predefined box priors per cell, predictions are offsets — needs anchor tuning per dataset. Anchor-free: direct center/size regression (or keypoints) — simpler, fewer hyperparameters, current YOLOs are anchor-free. Know which your model is.

**Q10.** Loss components in modern YOLO training? A: Classification (BCE/VFL), box regression (CIoU/DFL — distribution focal loss for box edges), objectness folded into cls in decoupled heads; label assignment (TAL — task-aligned) decides which predictions learn which targets — name TAL and you're past 90% of candidates.

**Q11.** Input resolution choice — what did you pick and why? A: [YS, e.g., 640]: trade small-object recall (distant potholes are tiny) vs latency; you tested 2–3 resolutions and chose by val-metric-per-ms; mention letterboxing aspect handling.

**Q12.** Training setup: epochs, hardware, time, hyperparameters touched? A: [YS]: transfer learning from COCO weights, frozen-then-unfrozen schedule or full fine-tune, LR + schedule, batch size, early stopping on val mAP; honesty about "mostly defaults + targeted tuning" is fine and credible.

**Q13.** Overfitting signals you watched and acted on? A: Train/val mAP divergence, per-class val collapse, qualitative val review (confusion gallery); actions: more augmentation, more data on weak slices, earlier stop; the confusion-gallery habit (eyeballing FPs/FNs weekly) is the practitioner tell.

### Metrics — the 89.3%

**Q14.** Precision at what confidence and IoU threshold? And recall? A: [YS — THE mandatory numbers]: "89.3% precision at conf=T, IoU=0.5, recall was R%." Then the operating-point story: chosen on the PR curve for the consumer's FP tolerance.

**Q15.** mAP@0.5 vs mAP@0.5:0.95 — difference, and yours? A: mAP@0.5: lenient localization. 0.5:0.95: averaged over IoU thresholds — rewards tight boxes. [YS both numbers]. For "is there a pothole here" use, 0.5 is the operative metric; say why.

**Q16.** Why precision-optimized rather than recall? A: Consumer-dependent: rider alerts → FPs destroy trust → precision-weighted; municipal mapping → missed potholes worse → recall-weighted. Yours: [YS which + the threshold decision]. If asked "what if both consumers exist": two operating points from one model — thresholds are free.

**Q17.** Per-class performance — which class was worst and why? A: [YS, typically debris (open-set variety) or fine cracks (thin-structure boxes fit poorly)]; per-class fluency proves you actually ran the evals.

**Q18.** How does NMS work, its complexity, and class-aware vs class-agnostic? A: Sort by confidence, greedily keep top, suppress overlaps > IoU threshold; O(n²) worst case; class-aware (suppress within class) standard — but pothole-vs-crack overlapping boxes may both be "road damage": you chose [YS]. Bonus: Soft-NMS / DIoU-NMS awareness.

**Q19.** Confidence calibration — is 0.9 from your model a probability? A: No — softmax/sigmoid confidences are typically over/under-confident; if thresholds carry meaning across conditions, check calibration (reliability diagrams) or per-condition thresholds; ties to S2 Q25 sanity-gating.

**Q20.** Evaluation slices — which did you report beyond global? A: Lighting (day/dusk/night), weather, speed bands (motion blur), road type; a model "89.3% global, 60% at night" needs the night number known and a deployment guardrail (Q27). Slice-blindness is the #1 way these projects get embarrassed.

### Pipeline & performance — the 800 ms

**Q21.** Decompose the 800 ms by stage. A: [YS mandatory]: capture/format X + preprocess Y + invoke Z + postprocess/NMS W. If you can't decompose it, the number sounds measured once on a stopwatch. Typical real culprits: CPU YUV→RGB, JNI bitmap copies, Java-side NMS.

**Q22.** Camera pipeline: API, format, and the YUV→RGB story? A: CameraX/Camera2 ImageAnalysis, YUV_420_888 in; conversion to model input: where (CPU? GPU shader? libyuv?) dominates preprocess cost; zero-ish-copy path: YUV planes → direct ByteBuffer → (ideally) GPU/NPU-side conversion. [YS your path + its cost]

**Q23.** Why is 1.25 FPS still useful — and what's the path to real time? A: Static anomalies + geo-tagging = mapping use is fine at 1.25 FPS; detection horizon (camera sees 20–50 m) preserves alert margin at city speeds. Real-time path: nano-scale backbone, lower input res, NPU delegate, and detect-then-track (detect 1 Hz, track 30 Hz via optical flow/lightweight tracker) — this reframe is your best moment; deliver it unprompted.

**Q24.** Frame dropping/backpressure — exact mechanism? A: ImageAnalysis KEEP_ONLY_LATEST (or bounded queue, drop-oldest), inference busy → newest frame replaces queued, every acquired Image closed deterministically (leak = camera stall), bounded maxImages; "drop, don't queue" + "close every Image" are the two phrases that prove you ran this continuously.

**Q25.** Memory stability proof — how did you verify OOM-free "continuous"? A: Soak runs (hours) with PSS/native-heap telemetry sampled, allocation-rate watch (per-frame garbage → churn), heapprofd spot checks (S7 Q30), fixed buffer pools verified by allocation counters; [YS soak duration + flatline evidence].

**Q26.** Thermal behavior over a 30-minute ride? A: Sustained CPU/NPU load + sun-soaked device → clock decay → latency creep; measured via thermal APIs + latency trend; mitigations: duty cycle (detect every Nth frame), DSP offload, resolution drop under thermal pressure (S2 Q20 applied). [YS observation]

**Q27.** Runtime guardrails when conditions exceed the model's competence (night/rain)? A: Condition detection (exposure/ISO heuristics, time) → raise threshold / suppress alerts / flag low-confidence mode; never silently emit garbage; pairs with Q20's slice numbers.

**Q28.** Geo-tagging detections — accuracy issues? A: GPS lag vs frame timestamp (interpolate position to frame time), camera-to-anomaly distance offset (detection is ahead of the vehicle — project via bearing + estimated distance from box size/ground plane), urban GPS error; clustering downstream absorbs residual error (Q35).

### Engineering & deployment

**Q29.** Where did this run — app, service, hardware target? A: [YS]: foreground service with camera, Snapdragon 8 Gen 2 device class, storage/upload policy for detections; if it stayed a prototype, say "prototype validated on bench + recorded rides; productionization plan was X" — honest scope framing.

**Q30.** Model update loop: a new failure mode appears in the field. Process? A: Telemetry/samples of the failure slice (consented) → label → augment training set → retrain → slice-eval gate (no regression elsewhere) → versioned rollout (S2 Q26); the data flywheel narrative.

**Q31.** Unit/integration testing for a CV pipeline — what's even testable? A: Deterministic stages fully tested (preprocess transforms golden-vector tested, NMS logic, geo-projection math), model treated as versioned artifact with eval gates (not unit tests), end-to-end smoke on recorded clips with expected-detection assertions (tolerance-based). (S9 discipline applied to ML.)

**Q32.** Could this run on the AAOS cluster hardware instead of a phone SoC? A: Honest capability math: cluster SoCs are weaker [YS class]; options: smaller model, lower cadence, dedicated NPU if present, or dashcam-accessory compute; "I'd benchmark X first" beats hand-waving.

### Design escalations

**Q33.** Fleet-scale road-quality map for 10k vehicles — design it. A: Edge: detect + dedupe locally, upload events not frames (privacy/bandwidth): {geo, class, confidence, ts}. Backend: MQTT ingestion (S10) → geospatial binning (H3/geohash) → multi-vehicle confidence accumulation + freshness decay (repairs) → serving layer feeding nav routing costs (S1 tie). Consent + privacy posture stated. Whole-resume capstone; rehearse 5 minutes.

**Q34.** Same pothole reported by 50 vehicles with GPS scatter — dedupe algorithm? A: Spatial clustering (DBSCAN/H3-cell aggregation) with class matching, confidence-weighted centroid, report-count → confidence score, temporal decay; tune cluster radius to GPS error + anomaly size.

**Q35.** Add segmentation for crack _extent_ — what changes end to end? A: Labels (polygons — 5–10× labeling cost), model head (YOLO-seg variant), postprocess (mask handling), latency hit, metric change (mask IoU); justify by consumer need (repair-area estimation) or don't do it — cost-aware feature thinking.

**Q36.** Multi-camera (front + rear) — pipeline implications? A: Doubled compute → shared backbone batching vs alternating cadence, per-camera calibration/geo-projection, dedupe across cameras, thermal budget; "I'd measure whether rear adds detection value before paying 2×" — value-first instinct.

**Q37.** How would you fuse IMU/vibration data with vision? A: Vibration spike at geo-point = pothole _hit_ signal (high precision, zero anticipation) → use as auto-labeling oracle for vision training and as map confirmation; cheap-sensor fusion creativity scores well in ADAS interviews.

**Q38.** What's the failure case that scared you most? A: [YS pick + mitigation]: e.g., high-confidence FP alert causing rider swerve → alert UX made non-startling + precision threshold raised; safety-aware reflection.

**Q39.** If you rebuilt today, what changes? A: [YS]: e.g., data investment before architecture churn, slice-eval harness from day one, detect-then-track from the start, on-target benchmarking in CI from week one (S2 Q22).

**Q40.** 90-second project pitch, numbers included. A: Rehearse: problem → constraint (edge, no cloud) → approach (YOLOv11 + INT8 + buffer-pooled pipeline) → numbers (89.3% precision @ [conf/IoU], recall R, 800 ms decomposed, soak-proven stability) → impact path (mapping/ADAS) → one hard bug you beat. Out loud, timed.

---

# SECTION 12 — PROJECT: Natural Language Vehicle Interface (BERT/DistilBERT, 76%, 18%)

### Architecture

**Q1.** Voice in → action out: every stage, with what runs where. A: Audio capture (mic source [YS]) → VAD/endpointing → ASR ([YS engine, on-device/cloud]) → text normalization → NLU: intent classification + slot extraction (DistilBERT) → action schema (canonical JSON: intent, slots, confidence) → validation/policy gate → dispatcher to vehicle APIs → TTS/UI feedback. Own the stage boundaries you built vs integrated.

**Q2.** Why an encoder classifier and not an LLM (then and now)? A: Closed intent set: encoder = tens-of-ms, deterministic, offline-capable, validatable — no hallucinated actions in a vehicle. Today: LLM + constrained function-calling for open-ended queries, classifier kept as fast path/fallback; same architecture philosophy as production assistants. This answer must be fluent — it's guaranteed to be asked.

**Q3.** Intent classification + slot filling — joint or separate models? A: [YS]: joint (shared encoder, two heads — CLS for intent, token-level for slots; cheaper, mutually informative) vs pipeline (simpler, error-isolated). Know the trade and your choice's failure mode (joint: intent error poisons slots).

**Q4.** Slot extraction mechanics — how does token classification work here? A: BIO tagging over wordpieces (B-temp, I-temp, O...), wordpiece→word alignment for slot values, then normalization (e.g., "twenty two degrees"→22, unit attach); alignment + normalization bugs are where slot accuracy actually dies — saying so = you built it.

**Q5.** The 15+ intents — name eight and one ambiguous pair. A: [YS]: nav-to-destination, find-charger, call-contact, play-media, volume, HVAC-ish controls, status queries... Ambiguity example: "call X" vs "navigate to X's place" — resolved by [YS: confidence margin → clarification prompt].

**Q6.** Action schema design — show me one. A: [YS]: {intent: "SET_TEMP", slots:{value:22,unit:"C",zone:"rider"}, confidence:0.91, source_text:...}; versioned schema, dispatcher validates against capability registry before execution (unknown slot → reject, not guess); schema-as-contract mirrors your AIDL discipline (S3 Q7) — say so.

### Models

**Q7.** Transformer encoder in 60 seconds — what does self-attention do? A: Each token builds Q/K/V projections; attention weights = softmax(QKᵀ/√d) mix value vectors so every token's representation contextualizes over the whole utterance; multi-head = parallel subspace attentions; positional encoding injects order. Must be fluent — it's the entry bar.

**Q8.** Distillation: how DistilBERT was made and what's lost? A: Student (6 layers) trained on teacher's soft logits (temperature-scaled KL) + LM loss + embedding/hidden alignment; ~40% smaller, ~60% faster, ~97% of GLUE retained; loss concentrates in tasks needing deep reasoning — intent classification barely notices.

**Q9.** Fine-tuning setup — what did you actually train? A: [YS]: classification + token heads on DistilBERT, full fine-tune vs frozen-encoder experiments, LR ~2e-5 class, few epochs, early stop on val; training-data size and source (the honest core: collected/synthesized utterances, paraphrase augmentation).

**Q10.** Training data: how do you get utterances for "set temperature" at scale? A: Seed utterances → paraphrase generation (templates/back-translation/LLM-gen with human review), real-user logs once live (consented), negative/out-of-scope set crucially included; data programming beats heroic labeling here.

**Q11.** Out-of-scope (OOS) detection — mechanism? A: Explicit garbage/OOS class trained with diverse negatives + confidence thresholding (max-softmax or margin); without an OOS class the model force-fits every utterance into an intent — this is the root of false activations (Q17 link).

**Q12.** Tokenizer details that bit you? A: WordPiece OOV splitting of Indian names/places into many pieces (slot alignment pain), casing model choice, max sequence length truncation (rare long commands), punctuation from ASR absent vs training text mismatch — train on ASR-shaped text, not clean text. That last point is the pro move.

**Q13.** On-device deployment of the NLU model — connect to Section 2. A: Same pipeline: export → TFLite → dynamic/INT8 quantization (transformers quantize well with care on attention layers), latency [YS] ms on CPU, sequence-length capping for budget; S2 Q31 ladder applied: distillation already done, then quantization.

### The numbers — 76% / 18%

**Q14.** Define 76% command accuracy exactly. A: [YS — the sentence]: "End-to-end exact match (intent + all slots) including ASR errors, on a held-out spoken test set of N utterances across M speakers." End-to-end-including-ASR is the key clause that makes 76% respectable.

**Q15.** Decompose the 24% error: ASR vs NLU vs execution. A: [YS mandatory split]: e.g., "~60% of errors originated in ASR (accents, wind/helmet noise), NLU-on-clean-text accuracy was ~90%+, slots dominated NLU errors." Without this decomposition the number sinks you; with it, you look rigorous.

**Q16.** Intent-only accuracy vs full-command — both numbers? A: [YS both]: intent accuracy typically much higher (e.g., 90s) with slot errors driving the gap; per-intent confusion matrix fluency (which pair confused most) proves ownership.

**Q17.** 18% false activation — define the denominator precisely. A: [YS — must be pinned]: per command attempt during active listening (non-command speech → executed/suggested action)? per hour? wake-word false accepts? Each is a different defensibility class; state yours, then mitigations: OOS class strengthening, threshold raise (traded recall: numbers ready), push-to-talk gating.

**Q18.** Why is push-to-talk the right activation for a two-wheeler anyway? A: Hotword at 60–80 km/h wind + helmet ≈ adversarial audio; handlebar PTT (S5 Q8 input path!) gives near-zero false activation and clear user intent; hotword kept for parked contexts [YS]; environment-driven design beats fashion.

**Q19.** Confidence threshold tuning — how did you pick the number? A: Threshold sweep on val: accuracy-vs-coverage curve (below threshold → confirmation prompt, not silent failure); chosen point [YS] balancing wrong-action rate (the safety-relevant metric) vs friction; "wrong-action rate" as your true north reframes both numbers favorably.

**Q20.** How did real-world (wind, helmet, accents) differ from your test set? A: [YS honest]: test set recorded in [conditions]; field gap on accents/noise; response: noise-augmented training audio for ASR side or mic/DSP fixes (where the real win usually is), accent-diverse data collection.

### Speech & audio layer

**Q21.** Which ASR, and what were its knobs? A: [YS: Android SpeechRecognizer / Vosk / cloud API / vendor]: language model biasing (contact names, POI vocabulary injection — huge accuracy lever), endpointing sensitivity, on-device vs cloud latency/privacy trade.

**Q22.** Contact/POI names — how did ASR+NLU handle proper nouns? A: ASR biasing with the user's contact/POI list (per-profile — S6 tie), fuzzy matching in slot resolution (phonetic/edit distance against known entities), confirmation for low-confidence matches; entity resolution is where assistants live or die.

**Q23.** VAD/endpointing — why it matters and failure modes? A: Decides utterance boundaries: cut too early = truncated commands (slot loss), too late = latency + trailing noise ingested; wind noise fakes speech → PTT-release as endpoint sidesteps it elegantly [YS approach].

**Q24.** Code-switching ("AC chalu karo") — handling? A: [YS honest]: multilingual encoder (MuRIL/mBERT-class) or transliteration normalization + code-mixed training data; per-language eval slices; if unhandled: say so + the plan — Bengaluru interviewers ask this with personal interest.

**Q25.** Latency budget end-to-end (PTT release → action) — decompose. A: [YS]: endpoint→ASR final (X ms) → NLU (tens of ms) → validation/dispatch (ms) → feedback start; target <1–1.5 s perceived; the dominant stage and what you did about it.

### Safety & execution

**Q26.** Which intents required confirmation regardless of confidence? A: Consequential/irreversible actions (calls to non-recent contacts? destination changes mid-ride? anything actuating) [YS policy]; tiered execution policy: silent-execute / execute-with-feedback / confirm-first — the policy table answer.

**Q27.** NLU says SET_TEMP but vehicle has no HVAC (config variance). What happens? A: Capability registry gates dispatch (S6 Q30 echo): unsupported intent → graceful "not available on this vehicle," never a crash or silent drop; per-vehicle capability injection at startup.

**Q28.** Driving-state policy: which voice features lock above X km/h? A: Arguably voice _unlocks_ more while riding (hands busy) — but long disambiguation dialogs in motion are distraction; policy: shorter confirmation flows in motion, defer complex tasks (S5 Q12 UxRestrictions tie). Nuanced take scores.

**Q29.** Adversarial/abusive input — what does the system do? A: OOS class absorbs most; no generative output = no jailbreak surface (encoder advantage — Q2 callback); logging policy for abusive content respects privacy posture (S6 Q25).

**Q30.** Privacy: where does audio go, what's retained? A: [YS]: on-device ASR = nothing leaves; cloud ASR = consent + retention policy + no continuous capture (PTT helps again); transcripts retained N days for quality improvement with opt-out. Have the posture crisp.

### Improvement & process

**Q31.** Adding a new intent next sprint — full process and regression risk. A: Seed + synthesized data → retrain heads (frozen encoder = cheap) → confusion check against neighbors → full regression eval on existing intents (catastrophic-interference gate) → schema/dispatcher version bump → staged rollout. "Regression on old intents" is the phrase they're listening for.

**Q32.** Error analysis cadence — what did weekly review look like? A: Sample failed commands → bucket (ASR/NLU-intent/NLU-slot/execution) → top bucket gets the sprint's fix; misclassification gallery same habit as S11 Q13; data-driven iteration loop narrative.

**Q33.** A/B testing NLU changes — metric and pitfalls? A: Wrong-action rate + task completion + retry rate; pitfalls: novelty, per-user variance (S6 Q32), and never A/B a safety-tier policy; offline eval gates precede any online test.

**Q34.** Could you personalize the NLU per user (S6 crossover)? A: Entity priors per user (their contacts/destinations — already via ASR biasing), threshold personalization by user's accept/reject history; not per-user fine-tunes (data-starved, fleet maintenance nightmare) — restraint again.

**Q35.** Multilingual rollout to 3 Indian languages — plan and cost. A: Multilingual encoder swap (MuRIL), per-language data collection (the real cost), per-language eval slices + OOS sets, ASR language detection/selection, schema unchanged (language-agnostic actions — schema design payoff); estimate-shaped answer.

### Traps & depth

**Q36.** "76% means 1 in 4 commands fails. Would YOU ship this?" A: Reframe without defensiveness: wrong-ACTION rate was far lower (low-confidence → confirmation), failures mostly ASR-environmental with a hardware/mic roadmap, and utility threshold for hands-busy riders is different — then the honest line: "as a graded assist yes; as the only control path, no." Balanced shipping judgment.

**Q37.** Why not embeddings + nearest-neighbor instead of a trained classifier? A: Viable baseline (sentence embeddings + cosine to intent exemplars — zero training, easy intent addition); trained head wins on slots + calibrated confidence; strong candidates name the baseline they beat [YS if you ran it].

**Q38.** BERT is 2018 tech. Sell me on your stack being a _choice_, not a limitation. A: Constraints chose it: latency floor, offline requirement, deterministic action mapping, validation burden — encoder-classifier remains the production pattern for closed-domain command NLU even in LLM-era assistants (LLMs route open-ended, classifiers route commands); then show LLM literacy (Q2). Confidence + currency.

**Q39.** Hardest bug in this project? A: [YS — STAR. Strong genres: wordpiece-slot misalignment corrupting values, ASR punctuation/casing mismatch tanking accuracy, OOS class collapse after adding an intent, endpointing truncation under wind.]

**Q40.** 90-second pitch with numbers. A: Problem (hands-busy rider control) → constraint (latency/offline/safety) → stack (ASR → DistilBERT joint intent+slot → schema-gated dispatch) → numbers (76% e2e incl. ASR; intent-only [YS]; 18% FA defined as [YS] with PTT mitigation; latency [YS] ms) → policy tiers → one beaten bug. Timed, out loud.

---

# HOW TO USE THIS DOCUMENT (1-week plan)

Day 1–2: fill every [YS] in your two ⚠️⚠️/⚠️ priority sections (8, 2). Day 3: sections 4, 7, 11. Day 4: 1, 3, 12. Day 5: 5, 6, 9, 10. Day 6: speak all twelve Q40s out loud, timed. Day 7: mock interview — have someone (or Claude) fire random questions across sections; any stumble marks tomorrow's review. The original drill document's cross-cutting section (combination questions, numbers audit, trap list, interview-driving tactics) still applies on top of this one.