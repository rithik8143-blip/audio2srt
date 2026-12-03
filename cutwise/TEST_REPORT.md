# CUTWISE AI: test report

Status of each testing requirement in section 19 of the spec. "CI" means GitHub Actions (Ubuntu,
JDK 17), which runs `gradle :cutwise:testReleaseUnitTest` before building the APK.

## Unit tests: automated, passing in CI (29/29)

`cutwise/src/test/java/com/rithik/cutwise/engine/`

| Area | Tests |
|---|---|
| Transcript segmentation | `segmentationUsesPunctuationAndPauses` |
| Sentence similarity | `similarityMeasures`, `normalisationKeepsAnyScript` (Latin + Telugu) |
| Retake grouping | scenarios A, B, repeated intro, multi-sentence run-through, parallel structure, emphasis |
| Take scoring | `scenarioA…`, `neverAssumesLastTakeIsBest`, `neverDiscardsOnlyCompleteTakeForClearerFragment`, `uncertainCasesAreFlaggedForReview` |
| Silence classification | `vadHysteresis`, scenario C, `longPauseIsShortenedNotRemoved`, `pauseModeOffKeepsAllPauses` |
| Edit decision generation | `cutsNeverSplitAWord`, `noSpeechMeansNothingRemoved`, partition validity in every scenario |
| Timeline calculations | `timelineConversion`, `edlOperationsKeepAValidPartition`, `chooseAlternativeTake`, `undoRedo` |
| Timestamp conversion / chunking | `chunkPlanSplitsAtSilenceAndCoversEverything`, `longSpeechRegionIsSplitWithOverlapAndMergedWithoutDuplicates` |

The scenario tests use synthetic word timings. They check the decision logic, not recognition
accuracy.

## Real-world scenarios

| Scenario | Covered by | Status |
|---|---|---|
| A: one sentence recorded three times, best complete take kept | unit test | ✅ logic verified |
| B: mistake halfway, restart, failed attempt removed | unit test | ✅ logic verified |
| C: natural pause between sentences preserved | unit test | ✅ logic verified |
| D: intentional repetition for emphasis preserved | unit test (3 variants + fluent "the brain … the brain") | ✅ logic verified |
| E: filler removed only when safe | unit test | ✅ logic verified |
| F: 45-minute recording with retakes stays coherent | unit test with 420 sentences / 70 retakes (> 30 min), runs in < 1 s | ✅ logic verified; ⏳ device run needed |
| G: interrupted processing resumes safely | per-chunk results on disk + WorkManager + Resume button | ⏳ needs device test |
| H: video without audio reported gracefully | Import screen blocks it with a message; worker raises `NoAudioTrackException` | ⏳ needs device test |
| I: insufficient storage stops without corruption | storage checks before extraction and export; atomic file writes | ⏳ needs device test |

## Integration tests (device)

Audio extraction, offline transcription, model loading, multi-clip composition, rendering and
export validation all need a phone. The APK compiles and links whisper.cpp + Silero VAD in CI, but
**these have not been run on hardware yet**. To check on your phone:

1. Settings → **Run offline self-check**. This confirms there's no INTERNET permission, the native
   engine loads, and both models load from local storage.
2. Turn on airplane mode, then import → analyse → review → export a short recording with a
   deliberate retake.
3. Record a test with the scenarios above and check the Review tab.

## Offline guarantee

- The manifest removes `android.permission.INTERNET` (`tools:node="remove"`), even if a library
  asks for it, so the app physically cannot open a network socket.
- Models are packaged in the APK (`assets/models`) or imported from a local file. There is no
  download code in this module.
