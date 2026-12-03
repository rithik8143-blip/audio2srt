# CUTWISE AI

**Your intelligent automatic video editor.** An offline Android app that analyses a raw talking-head
recording, finds repeated and failed takes, keeps the best delivery, trims long pauses and exports a
clean MP4. Everything runs on the phone. The app has no internet permission at all.

The full product spec this app is built from is in [`CUTWISE_MASTER_PROMPT.md`](CUTWISE_MASTER_PROMPT.md).

---

## Install

1. Open the repo's **Releases** page and download `CutWise.apk` from the latest release.
2. Open it on your phone and allow "install from this source" if Android asks.
3. Needs Android 8.0+ on a 64-bit (arm64) phone.

The APK is about 80 MB because it contains the Whisper *base* speech model (57 MB) and the Silero
VAD model (under 1 MB). Nothing else is ever downloaded.

## How to use

1. **Home → New Project** and pick a video (MP4, MOV, anything Android can play). The file is not
   copied or changed. CUTWISE only keeps permission to read it.
2. **Analysis** runs in the background. Each stage shows real progress:
   extracting audio → detecting speech (Silero VAD) → preparing speech recognition → transcribing
   (whisper.cpp) → identifying repeated sentences → comparing takes → evaluating audio quality →
   generating editing decisions.
   You can leave the app. **Cancel** keeps everything finished so far, and **Resume** carries on
   from the last finished part. If Android kills the app, the analysis restarts by itself or can be
   resumed.
3. **Review**
   - Switch the player between **Original** and **Edited**.
   - On the **timeline**, green is kept, red is removed, blue is a shortened pause and an amber
     line means "please check". Pinch to zoom, drag to pan and tap to jump.
   - Tap any block to **Remove/Restore** it, play it with 1.5 s of context, or nudge its start and
     end by 40 ms.
   - **Retakes** tab: every group of attempts with per-take scores. ▶ plays a take and
     **Use** swaps it in.
   - **Transcript** tab: tap a line to seek, or long-press / ✎ to correct a word. Then use
     ⋮ → *Re-run analysis* to rebuild decisions from the corrected text.
   - **Review** tab: low-confidence lines, close calls, possible emphasis, clipping and dropouts.
   - **Undo / Redo** for every change, plus ⋮ → *Reset to AI decisions*.
4. **Export**: choose 720p, 1080p or Original (never upscales) and a quality. CUTWISE renders
   H.264 + AAC at the original frame rate, checks the file (tracks and duration), then saves it
   where you choose.

### Better accuracy: import a bigger model

Settings → Speech model → **Import model file**. Copy any whisper.cpp ggml model to the phone
first, for example `ggml-small-q5_1.bin` (≈180 MB) or `ggml-large-v3-turbo-q5_0.bin`
(≈550 MB, slow on phones). These are available on Hugging Face (`ggerganov/whisper.cpp`). The app
checks that the file loads before using it.

## How it decides

| Step | What happens |
|---|---|
| Audio | Streamed to disk as 16 kHz mono PCM with a 10 ms loudness envelope. The whole recording is never held in RAM. |
| Speech detection | Silero VAD (via whisper.cpp) in 60 s pieces gives speech/silence. If the model is missing, an adaptive energy detector is used and the log says so. |
| Chunking | Speech is packed into ≤ 28 s chunks **split at silences**. Long silences are skipped because Whisper invents text there. A long unbroken stretch is split at its quietest point with a 1.2 s overlap, and duplicates are removed by word midpoint. |
| Transcription | whisper.cpp with word-level timestamps and per-word confidence. Each chunk is decoded *without* the previous text as context, because context makes Whisper silently drop repeated sentences. |
| Retakes | Sentences are compared using fuzzy word LCS, shared opening words, trigram overlap, the pause before a restart and the distance between attempts. Covered: repeated sentences, abandoned and restarted sentences, restarts inside a sentence, self-corrections ("let me start again"), repeated intros, stutters after a hitch, and abandoned multi-sentence run-throughs. |
| Protection | Not treated as retakes: short phrases repeated quickly ("Think about that. Think about that."), "very very", "that that" said fluently, parallel sentences ("First we collect… First we analyse…"), sentences that differ by a number or ordinal, and repeats far apart that look like callbacks. These are flagged for review instead. |
| Best take | Completeness 30 %, clarity 20 %, fluency 15 %, pronunciation confidence 15 %, audio quality 10 %, natural delivery 10 %. If any complete take exists, only complete takes can win. It never assumes the last or longest take is best. Scores within 0.05 are marked for review. |
| Cuts | Every cut sits in a gap between words and is snapped to the quietest 10 ms frame nearby. Breathing space depends on context (sentence end, comma or mid-sentence). A pause containing speech the recogniser missed is never trimmed. Short fades are applied at every cut on export. |
| EDL | Covers the whole source timeline. Each entry has its times, keep/remove, reason, confidence, linked sentences, alternative takes and a review flag. Edits only change the EDL. The source is never modified. |

## Build it yourself

The GitHub Actions workflow builds everything on every push to `main`. To build locally:

```bash
git clone https://github.com/rithik8143-blip/audio2srt && cd audio2srt
git clone --depth 1 --branch v1.7.6 https://github.com/ggml-org/whisper.cpp whisper.cpp
mkdir -p cutwise/src/main/assets/models && cd cutwise/src/main/assets/models
curl -fLO https://huggingface.co/ggerganov/whisper.cpp/resolve/main/ggml-base-q5_1.bin
curl -fLO https://huggingface.co/ggml-org/whisper-vad/resolve/main/ggml-silero-v5.1.2.bin
cd -
gradle :cutwise:testReleaseUnitTest :cutwise:assembleRelease   # Gradle 8.7, JDK 17, Android SDK 34 + NDK
```

Output: `cutwise/build/outputs/apk/release/cutwise-release.apk`.

## Code map

```
cutwise/src/main/java/com/rithik/cutwise/
  engine/        Pure Kotlin, unit-tested: segmentation, VAD hysteresis, chunk planning,
                 RetakeDetectionEngine, BestTakeSelectionEngine, AutomaticEditingEngine,
                 EDL operations + undo/redo, audio-quality analysis
  nativebridge/  JNI to whisper.cpp (ASR + Silero VAD), src/main/cpp/cutwise_jni.c
  media/         Audio extraction, model management, chunked speech pipeline,
                 Media3 Transformer export with fade/gain/limiter audio processor
  data/          Room (projects, processing history), per-project files, settings
  work/          WorkManager workers for analysis and export (foreground, resumable)
  ui/            Jetpack Compose screens: Home, Projects, Settings, Import, Analysis, Review, Export
```

## Known limitations

- **Not yet tested on real phones by me.** The engine passes its unit tests and the APK builds in
  CI, but real recordings will need calibration (score weights, pause lengths, similarity
  thresholds). See [`TEST_REPORT.md`](TEST_REPORT.md).
- **Semantic similarity is lexical, not a neural embedding.** It uses word alignment, shared
  openings and character trigrams. A retake reworded with completely different words won't be
  grouped. No embedding model (e.g. MiniLM on LiteRT) is bundled yet. That is the main next step.
- **Single speaker assumed.** There is no speaker diarisation. A second voice in the room could be
  mistaken for a retake. Such cases usually score low and get flagged, but check them.
- **Whisper timestamps are approximate** (±50–100 ms). Cuts snap to quiet frames to compensate,
  and very tight cuts are flagged. Use the nudge buttons if a syllable sounds clipped.
- **Whisper often leaves out fillers.** An English prompt helps it write "um/uh". Fillers it never
  writes can't be removed.
- **Speed hasn't been measured on a device yet.** Whisper runs on the CPU, so a long recording
  will take a while, and real-time processing is not promised. Battery Saver is the slowest but
  coolest profile, and Maximum Quality (beam search) is the slowest overall.
- **Export re-encodes** (H.264 + AAC). Stream copy isn't used because every cut gets an audio
  fade. Output is limited by the phone's hardware encoder. HDR sources are tone-mapped to SDR.
- **Noise reduction is not included** (use the Voice Enhance app in this repo first if needed).
  Loudness normalisation is a static gain with a soft limiter, not full LUFS processing.
- arm64 phones only.
