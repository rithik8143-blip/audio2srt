# Development log

## 2026-12-03: v1 (phases 1–6 in one pass)

- Added the `:cutwise` module to the existing Audio2SRT Gradle project so it builds alongside the
  other APKs with the same CI, signing key and whisper.cpp checkout (v1.7.6).
- **Engine** (pure Kotlin, JVM-tested): utterance segmentation, Silero-probability hysteresis,
  silence-aligned chunk planner with overlap de-duplication, `RetakeDetectionEngine`,
  `BestTakeSelectionEngine` (spec weights), `AutomaticEditingEngine` (EDL), EDL ops + undo/redo,
  and audio-quality analysis.
  - Calibration fixes found by tests:
    - Identical short sentences were being treated as emphasis even inside a retake chain. Emphasis
      is now only ≤4 words within 1.2 s, or ≤6 words within 0.7 s, and never once a chain is
      running.
    - Fluent sentences repeating a two-word phrase ("the brain … the brain") were being cut as
      restarts. A divergent restart now needs ≥3 repeated words or an audible hitch (≥250 ms)
      near the start.
    - Sentences differing only by numbers/ordinals are no longer grouped.
- **Native**: JNI over whisper.cpp with `max_len=1` + `split_on_word` for word timestamps and
  per-word token probabilities. `no_context=true` per chunk so repeated sentences aren't
  suppressed. Silero VAD through the whisper.cpp VAD API. Optional English disfluency prompt.
- **Pipeline** (WorkManager foreground worker): each stage persists its output (PCM, envelope,
  speech segments, chunk plan, per-chunk transcripts, analysis, EDL), so Resume continues where it
  stopped. Storage check, thermal pause, memory warning. One whisper session at a time across
  projects.
- **Export**: Media3 Transformer composition of clipped items, per-clip audio processor (fades +
  static loudness gain + soft limiter), no upscaling, H.264/AAC, output validation, save through
  SAF.
- **UI**: Compose Material 3 dark theme. Home / Projects / Settings, plus Import, Analysis (real
  stage progress + log), Review (original/edited preview, zoomable timeline with waveform, cut,
  pause and warning markers, decision panel with nudge, retake comparison, transcript correction,
  review list, cuts list, undo/redo/reset) and Export.
- CI run 1: unit tests 29/29, APK built. Compiler warnings showed that `coroutineContext` inside
  `CoroutineWorker` resolved to its deprecated dispatcher property, so native cancellation was
  never wired up. Fixed with an `isStopped` watcher that raises whisper's abort flag.

## Next

1. Device testing on real recordings, then calibrate thresholds and weights.
2. Sentence-embedding model (LiteRT) for reworded retakes.
3. Speaker-change detection.
