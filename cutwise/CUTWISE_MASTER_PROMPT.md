MASTER DEVELOPMENT PROMPT

CUTWISE AI — OFFLINE AI VIDEO RETAKE DETECTION & AUTOMATIC EDITING APP

1. YOUR ROLE

Act as a senior Android software architect, Kotlin developer, AI/ML engineer, computer vision engineer, audio engineer, and professional video-editing systems developer.

Your task is to design, develop, test, and deliver a complete production-quality Android application named:

CUTWISE AI

Tagline: Your intelligent automatic video editor.

This is not a basic video trimming application. It is an intelligent offline video-editing system that analyses raw recordings, recognises repeated takes, identifies failed attempts, selects the best delivery, automatically edits footage, and produces a polished final video.

The application must be genuinely functional. Do not create a UI-only prototype, mock application, or demonstration that pretends to perform AI processing.

Every advertised feature must have a working implementation.

---

2. PRODUCT OBJECTIVE

The primary user workflow:

1. Import a raw video recording.
2. Analyse the audio and video locally.
3. Generate an accurate timestamped transcript.
4. Identify repeated sentences and multiple attempts.
5. Detect incomplete sentences, mistakes, corrections, and unnecessary pauses.
6. Compare repeated takes.
7. Select the best delivery.
8. Generate an automatic edit decision list.
9. Remove unwanted footage.
10. Connect selected clips naturally.
11. Preview the edited video.
12. Allow manual correction.
13. Export the final polished MP4.

The complete core workflow must operate without an internet connection.

No cloud APIs, cloud transcription, remote AI services, or mandatory online processing.

---

3. PLATFORM AND TECHNOLOGY

Target platform: Android.

Preferred stack:

- Kotlin.
- Jetpack Compose.
- Material 3.
- MVVM architecture.
- Clean Architecture.
- Coroutines and Flow.
- Room database.
- AndroidX Media3 ExoPlayer.
- AndroidX Media3 Transformer.
- WorkManager for long-running processing.
- Android Storage Access Framework.
- whisper.cpp or sherpa-onnx for local speech recognition.
- Silero VAD or equivalent for voice activity detection.
- LiteRT for compatible local machine-learning models.
- Native audio-processing components where necessary.

Use stable, compatible dependency versions available at implementation time. Check official documentation before selecting versions.

Do not introduce unnecessary dependencies.

Video rendering must use a reliable Android-compatible media pipeline. Prefer Media3 Transformer for editing and exporting. Use FFmpeg through a properly licensed, maintained Android integration only when Media3 cannot satisfy a specific requirement.

Do not assume that FFmpegKit is maintained or available. Verify the status and licensing of any native media library before adopting it.

---

4. STRICT OFFLINE REQUIREMENTS

This is a privacy-first application.

All processing must occur on the Android device.

Implement:

- Local speech recognition.
- Local transcription.
- Local sentence comparison.
- Local retake detection.
- Local take scoring.
- Local silence detection.
- Local audio analysis.
- Local edit decision generation.
- Local video rendering.
- Local project storage.

Do not send user videos, audio, transcripts, or metadata to external servers.

Do not include analytics or tracking that uploads user information.

Do not require an account or login.

Do not require an internet connection to import, analyse, edit, preview, or export videos.

Package the necessary model assets with the application where practical. If model assets are too large for the main APK, provide an explicit offline model-import process that accepts locally stored files.

Never silently download a model.

Include an offline verification test.

---

5. USER INTERFACE DESIGN

Create a professional, modern, premium Android interface.

Design principles:

- Dark professional editing environment.
- Clean typography.
- Clear visual hierarchy.
- Smooth animations.
- Professional waveform visualisation.
- Responsive layouts.
- Accessible controls.
- Clear processing indicators.
- Consistent design system.
- No unnecessary decorative elements.

Main navigation:

1. Home
2. Projects
3. Settings

Main screens:

A. Home screen

Include:

- CUTWISE AI branding.
- New Project button.
- Recent projects.
- Last edited videos.
- Project duration.
- Processing status.

B. Import screen

Support:

- MP4.
- MOV.
- Other Android-supported formats.
- Long video recordings.
- Video preview.
- Duration and resolution information.
- Audio-track availability.
- File access validation.

Use the Android system file picker.

Never copy large source videos unnecessarily.

C. Analysis screen

Display actual processing stages:

- Extracting audio.
- Preparing speech recognition.
- Transcribing.
- Detecting speech segments.
- Identifying repeated sentences.
- Comparing takes.
- Evaluating audio quality.
- Generating editing decisions.

Display real progress, not simulated progress.

Allow cancellation and safe resumption.

D. Review screen

Display:

- Original video preview.
- Edited video preview.
- Transcript with timestamps.
- Selected takes.
- Rejected takes.
- Removed pauses.
- Detected corrections.
- Timeline with cut markers.
- Original and final durations.

Allow the user to:

- Restore a removed clip.
- Reject a selected take.
- Choose an alternative take.
- Adjust clip start and end.
- Undo and redo changes.
- Replay individual takes.
- Compare multiple takes.

E. Export screen

Support:

- 720p.
- 1080p.
- Original resolution where supported.
- Original frame rate.
- H.264 MP4.
- AAC audio.
- Quality selection.
- Estimated output size where feasible.
- Export progress.
- Cancel export.

Do not upscale low-resolution source videos by default.

---

6. AI SPEECH RECOGNITION ENGINE

Implement real offline speech recognition.

Preferred initial implementation:

whisper.cpp or sherpa-onnx with an appropriate quantized model.

Requirements:

- Word-level timestamps where supported.
- Sentence segmentation.
- Punctuation restoration where available.
- Recognition confidence.
- Language identification where supported.
- Chunk-based transcription.
- Audio-to-video timestamp alignment.

Do not load an entire long recording into memory.

Use manageable audio chunks with overlapping boundaries to avoid losing words at chunk transitions.

Maintain accurate global timestamps when combining chunk transcripts.

Allow manual transcript corrections.

Do not invent transcript content.

If recognition confidence is low, mark the segment for review.

---

7. VOICE ACTIVITY DETECTION

Integrate Silero VAD or another reliable local voice activity detector.

Identify:

- Speech start.
- Speech end.
- Silence duration.
- Short pauses.
- Long pauses.
- Background audio.
- Potential interruptions.

Distinguish intentional speaking pauses from unnecessary silence.

Never remove pauses automatically based only on a fixed duration.

Use sentence boundaries, surrounding speech, audio context, and minimum breathing-space rules.

Provide configurable pause reduction settings.

---

8. RETAKE DETECTION ENGINE

This is the application's most important feature.

Implement a dedicated RetakeDetectionEngine.

It must identify:

Repeated sentences

Example:

Take 1:
"Critical thinking means analysing information..."

Take 2:
"Critical thinking means analysing information objectively."

Recognise that both attempts belong to the same sentence group.

Failed takes

Identify attempts where:

- The speaker starts but does not finish.
- The speaker stops unexpectedly.
- The speaker repeats a word several times.
- The speaker abandons the sentence.
- The speaker restarts.

Self-corrections

Identify patterns such as:

"I want to explain... actually, let me start again."

Repeated introductions

Recognise multiple attempts at:

- Video openings.
- Greetings.
- Topic introductions.
- Closing statements.

Incomplete sentences

Identify sentence fragments and abandoned thoughts.

Filler words

Detect common fillers such as:

- Um.
- Uh.
- Err.
- Unnecessary repeated words.

Do not remove fillers when they are meaningful or when removing them would damage sentence structure.

Important

Do not confuse:

- Intentional repetition for emphasis.
- Natural speaking pauses.
- Rhetorical questions.
- Repeated words used grammatically.
- Multiple speakers.
- Background dialogue.

Use transcript similarity, timestamps, voice activity, acoustic evidence, and contextual analysis together.

---

9. BEST-TAKE SELECTION ENGINE

Implement a dedicated BestTakeSelectionEngine.

For each repeated sentence group, compare all candidate attempts.

Evaluate:

1. Sentence completeness.
2. Speech clarity.
3. Fluency.
4. Pronunciation confidence.
5. Audio quality.
6. Natural delivery.
7. Contextual consistency.

Use an initial configurable scoring model:

- Completeness: 30%.
- Clarity: 20%.
- Fluency: 15%.
- Pronunciation confidence: 15%.
- Audio quality: 10%.
- Natural delivery: 10%.

These are initial weights, not universal truths.

Calibrate the scores using real recordings.

Never assume the final attempt is the best attempt.

Never assume the longest attempt is the best attempt.

Never discard the only complete take simply because another attempt sounds slightly clearer.

Prefer a complete and contextually correct delivery.

If two takes have similar scores, mark the decision for manual review.

Maintain alternative take information so users can restore a rejected attempt.

---

10. SEMANTIC AND CONTEXTUAL ANALYSIS

Implement a local semantic-analysis layer.

Its purpose is to understand whether multiple speech segments represent attempts at the same intended sentence.

Use lightweight sentence embeddings or an appropriately sized local model.

An optional on-device language model may improve advanced contextual understanding, but the application must not depend on a large LLM for basic operation.

The system should compare:

- Sentence meaning.
- Word overlap.
- Sentence structure.
- Temporal proximity.
- Similarity to surrounding context.
- Completion of the intended thought.

Do not make destructive editing decisions from semantic similarity alone.

Preserve the speaker's original meaning.

Never rewrite spoken content automatically.

Never generate replacement narration.

---

11. AUDIO QUALITY ANALYSIS

Analyse:

- Loudness.
- Clipping.
- Peak levels.
- Background noise.
- Sudden volume changes.
- Audio dropouts.
- Unnatural transitions.

Implement safe audio processing:

- Loudness normalization.
- Peak limiting where appropriate.
- Short audio fades at cuts.
- Optional gentle noise reduction.

Do not aggressively process voices.

Do not alter pitch or speaking speed by default.

Preserve original audio as a recoverable source.

---

12. AUTOMATIC EDITING ENGINE

Implement a dedicated AutomaticEditingEngine.

The engine receives:

- Original media information.
- Transcript.
- Speech segments.
- Retake groups.
- Best-take selections.
- Silence analysis.
- Audio-quality analysis.
- User settings.

Generate a structured Edit Decision List (EDL).

Every edit decision must contain:

- Source media identifier.
- Original start timestamp.
- Original end timestamp.
- Selected or rejected status.
- Reason for the decision.
- Confidence.
- Associated transcript segment.
- Alternative take references.
- Whether manual approval is recommended.

The editing engine must:

1. Preserve the best selected takes.
2. Remove rejected attempts.
3. Remove unnecessary pauses.
4. Maintain chronological order.
5. Preserve sentence continuity.
6. Preserve necessary breathing space.
7. Avoid cutting words.
8. Avoid cutting syllables.
9. Avoid abrupt audio changes.
10. Preserve lip synchronization.

Implement audio crossfades or short fades only when technically and perceptually appropriate.

Avoid video transitions that create visual discontinuity.

Never reorder a speaker's statements unless explicitly requested.

The default mode should preserve the original chronological narrative.

---

13. TIMELINE AND MANUAL REVIEW

The user must be able to inspect and correct the AI's decisions.

Create a functional timeline containing:

- Video clip blocks.
- Audio waveform.
- Transcript segments.
- Selected takes.
- Rejected takes.
- Cut points.
- Pause markers.
- Warning markers.

Provide:

- Play/pause.
- Frame-accurate seeking where supported.
- Timeline zoom.
- Clip selection.
- Clip trimming.
- Undo.
- Redo.
- Restore removed footage.
- Compare alternative takes.

Use a reversible editing model.

Never permanently modify the source recording.

Never permanently delete source footage.

The user must be able to return to the original edit decisions.

---

14. VIDEO RENDERING

Use AndroidX Media3 Transformer as the preferred editing and rendering pipeline.

Implement:

- Multiple selected clip segments.
- Sequential composition.
- Audio continuity.
- Video continuity.
- Original aspect ratio.
- Original orientation.
- Frame-rate preservation where supported.
- H.264 export.
- AAC audio.
- Progress reporting.
- Cancellation.
- Error recovery.

Investigate Media3 Composition and EditedMediaItemSequence APIs for combining clips.

Do not assume every Android device supports identical codecs or export settings.

Inspect actual input capabilities and select compatible output settings.

Do not re-encode unnecessarily when safe stream copying is possible.

Validate the final output before marking the project complete.

---

15. PERFORMANCE AND MEMORY MANAGEMENT

The application must support long recordings.

Target test recordings:

- 5 minutes.
- 15 minutes.
- 30 minutes.
- 45 minutes.
- 60 minutes.

Implement:

- Chunk-based audio processing.
- Bounded memory usage.
- Background processing.
- Progress persistence.
- Intermediate result caching.
- Temporary file cleanup.
- Storage availability checks.
- Cancellation.
- Recovery after application termination.
- Device capability detection.

Provide processing profiles:

1. Battery Saver.
2. Balanced.
3. Maximum Quality.

Automatically adapt processing to available memory and hardware acceleration.

Do not promise real-time processing on all Android devices.

The application must remain responsive while analysing or rendering.

---

16. PROJECT MANAGEMENT

Use Room for project metadata.

Each project should store:

- Project ID.
- Original media URI.
- Media metadata.
- Transcript.
- Analysis status.
- Retake groups.
- Selected takes.
- Rejected takes.
- Edit decision list.
- User corrections.
- Export settings.
- Export location.
- Processing history.

Persist enough information to resume a project without analysing everything again.

Use appropriate permissions and scoped storage.

Avoid storing duplicate source videos.

---

17. PRIVACY AND SECURITY

- No mandatory accounts.
- No cloud uploads.
- No external transcription.
- No advertising SDKs.
- No hidden data collection.
- No unnecessary permissions.
- No background recording.
- No access to unrelated media.
- Keep projects locally stored.
- Provide a clear delete-project function.

The app must not request microphone access unless a future recording feature is explicitly implemented.

---

18. ERROR HANDLING

Handle:

- Unsupported codecs.
- Corrupted files.
- Missing audio tracks.
- Very large files.
- Insufficient storage.
- Low memory.
- Model loading failures.
- Transcription failures.
- Export failures.
- Device overheating.
- Application interruption.

Show useful error messages.

Never silently skip a failed processing stage.

Preserve all available intermediate work.

---

19. TESTING REQUIREMENTS

Create a proper test suite.

Unit tests

Test:

- Transcript segmentation.
- Sentence similarity.
- Retake grouping.
- Take scoring.
- Silence classification.
- Edit decision generation.
- Timeline calculations.
- Timestamp conversion.

Integration tests

Test:

- Audio extraction.
- Offline transcription.
- Model loading.
- Retake detection.
- Multi-clip composition.
- Rendering.
- Export validation.

Real-world test scenarios

Scenario A:
A speaker records one sentence three times. Select the best complete take.

Scenario B:
A speaker makes a mistake halfway through a sentence and restarts. Remove the failed attempt.

Scenario C:
A speaker pauses naturally between sentences. Preserve the pause.

Scenario D:
A speaker intentionally repeats a phrase for emphasis. Preserve it.

Scenario E:
A speaker uses a filler word. Remove it only when safe.

Scenario F:
A speaker records a 45-minute video with multiple retakes. Produce a coherent edited video.

Scenario G:
The application is interrupted during processing. Resume safely.

Scenario H:
The source video has no audio track. Report the limitation gracefully.

Scenario I:
The phone has insufficient storage. Stop safely without corrupting the project.

Offline tests

Disable Wi-Fi and mobile data.

Verify that importing, analysing, editing, previewing, and exporting all work.

---

20. DEVELOPMENT PHASES

Build in the following order.

PHASE 1 — Foundation

- Create Android project.
- Configure Kotlin and Compose.
- Implement navigation.
- Implement theme.
- Implement project database.
- Implement file import.
- Implement video preview.

Deliver a working APK.

PHASE 2 — Local AI foundation

- Integrate speech recognition.
- Package or locally import model files.
- Extract audio.
- Implement transcription.
- Implement timestamps.
- Integrate voice activity detection.

Deliver real offline transcription.

PHASE 3 — Retake intelligence

- Implement repeated sentence detection.
- Implement incomplete-take detection.
- Implement self-correction detection.
- Implement semantic comparison.
- Implement best-take scoring.

Deliver real retake analysis using test recordings.

PHASE 4 — Automatic editing

- Implement EDL generation.
- Implement rejected-take removal.
- Implement pause trimming.
- Implement chronological reconstruction.
- Implement audio fades.
- Implement media composition.

Deliver an automatically edited video.

PHASE 5 — Manual review

- Implement timeline.
- Implement waveform.
- Implement take comparison.
- Implement restore and reject controls.
- Implement undo and redo.

Deliver a fully functional review experience.

PHASE 6 — Rendering

- Implement MP4 export.
- Implement resolution selection.
- Implement rendering progress.
- Implement cancellation.
- Implement final output validation.

Deliver a complete working editing pipeline.

PHASE 7 — Optimization

- Optimize model inference.
- Optimize memory.
- Optimize processing time.
- Test long recordings.
- Test different Android devices.
- Fix crashes and rendering issues.

PHASE 8 — Final delivery

Provide:

- Complete Android Studio project.
- Source code.
- Working APK.
- Model setup instructions.
- Build instructions.
- Test report.
- Known limitations.
- User guide.

---

21. DEVELOPMENT RULES

These instructions are mandatory.

1. Build a real application, not a visual prototype.
2. Never use fake AI analysis.
3. Never use hardcoded transcription results.
4. Never simulate retake detection.
5. Never show fake processing progress.
6. Never silently discard footage.
7. Never permanently alter original recordings.
8. Never require cloud services for core features.
9. Never leave major buttons non-functional.
10. Never claim a feature is complete without testing it.
11. Use modular, maintainable code.
12. Follow Android development best practices.
13. Avoid unnecessary architecture complexity.
14. Keep the UI responsive.
15. Validate every processing stage.
16. Test on actual Android hardware.
17. Maintain a clear development log.
18. Resolve build errors before continuing.
19. Do not substitute a simpler feature without explaining the limitation.
20. Do not stop after generating the UI.

If a feature cannot be reliably implemented on a given Android device, provide a graceful fallback and clearly communicate the limitation.

---

22. FINAL ACCEPTANCE 