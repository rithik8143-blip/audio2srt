# IRONPATH

Offline personal gym coach for Android. Open the app, press **START WORKOUT**, and follow what it tells you:
exercise order, sets, reps, rest, starting weight, technique and when to add weight.

- Goals: hypertrophy and strength. Levels: Beginner, Intermediate, Advanced (three separate programs).
- 5 training days a week, ~60-minute sessions. Mon Upper · Tue Lower · Wed Push · Thu Pull · Fri Legs & Core · Sat/Sun recovery.
- Works fully offline. No account, no internet needed for any feature.

## Install

Get the APK from GitHub → **Releases** (tags `ironpath-v1.0.N`) in this repository:

| File | What it is |
|---|---|
| `IRONPATH-release.apk` | Signed release build (install this one) |
| `IRONPATH-debug.apk` | Debug build, installs side by side as "IRONPATH debug" |

Every push to the `ironpath` branch also uploads both APKs as the `ironpath-apks` workflow artifact.

## Build it yourself

Requirements: JDK 17 and the Android SDK (compileSdk 34). Android Studio Koala or newer works.

```bash
./gradlew :core-domain:test               # training-logic unit tests (pure JVM)
./gradlew :app:testDebugUnitTest          # Room, session recovery, backup, Compose UI (Robolectric)
./gradlew :app:assembleDebug :app:assembleRelease
```

APK output paths:

- Debug: `app/build/outputs/apk/debug/app-debug.apk`
- Release (signed): `app/build/outputs/apk/release/app-release.apk`

The CI workflow is `.github/workflows/ironpath.yml`; it runs the same three commands. Add `[release]` to a commit
message (or run the workflow manually) to publish a GitHub release with both APKs.

## Architecture

Two Gradle modules, so all training logic is testable without Android:

| Module | Contents |
|---|---|
| `:core-domain` (pure Kotlin) | Exercise catalog, program templates & generator, session planner, 60-minute duration estimator, hybrid progression engine, substitution engine, level assessment, nutrition targets & food list, readiness/recovery, analytics, PR detection |
| `:app` (Android) | Room database, DataStore settings, repositories, WorkManager rest-timer alert, Jetpack Compose + Material 3 UI, Navigation Compose, 2D illustration engine |

- MVVM: Compose screens → ViewModels → repositories → Room / DataStore, with Coroutines and Flow.
- Dependency injection is a single manual container (`AppContainer`) rather than Hilt; tests build their own with an in-memory database and a fixed clock.
- Room is the source of truth. Every set is written the moment it is completed, so a killed app reopens straight into the unfinished workout.
- The spec's suggested module list (designsystem, training, nutrition, …) is implemented as packages inside these two modules, not as separate Gradle modules.

## What's in it

- **Programs:** Beginner "Foundation", Intermediate and Advanced programs with blocks, planned deloads, RIR targets, top-set/back-off work for advanced lifters. The calendar spreads overlapping muscle groups 48–72 h apart and keeps heavy hinges on Tue/Fri (see `ProgramTemplates.SPLIT_RATIONALE`).
- **Personalisation:** onboarding collects age, sex, height, weight, goal, experience, history, technique confidence, equipment, training days, session length, diet, exercises to avoid, joint limitations, medical flag and an optional strength baseline. It recommends a level; you can choose a different one. Missing equipment and joint limitations are handled by substitution at generation time.
- **Workout engine:** per-set cards (weight, reps, RIR), auto-starting rest timer (±15 s, skip) with a notification when the app is in the background, pause/resume, skip, swap, "view technique", pain flag, warm-up sets, finish. Ending early saves the session as INCOMPLETE; it never counts as completed.
- **Hybrid progression:** double progression within a rep range, RIR-aware load increases, rep progression, holds after failure or uncontrolled reps, reductions after repeated misses, deload weeks, readiness-based holds, and pain overrides. Each recommendation comes with a plain-language explanation. A new week alone never adds weight.
- **Exercise library:** 165 exercises with every field from the spec (muscles, equipment, difficulty, pattern, setup, execution, breathing, range of motion, posture, mistakes, safety, sets/reps/rest, easier/harder variations, alternatives).
- **Illustrations:** original 2D figures drawn in code by a reusable pose engine. 68 movement templates cover all exercises with start position, finish position, movement path arrow, alignment guides and a target-muscle map. 34 templates also have a drawn "wrong vs right" comparison. Where no wrong-form drawing exists, the app shows a clearly labelled placeholder.
- **Nutrition:** calorie/protein/carb/fat targets from your profile, goal and activity; water tracking; meal logging in grams or common servings; 62 foods focused on Indian staples (rice, roti, dal, paneer, curd, soy, chickpeas…) filtered by veg/vegan/egg/non-veg; custom foods; weekly history. Values are labelled as estimates. No supplement advice; medical-condition warning.
- **Recovery:** daily check-in (sleep hours/quality, soreness, energy, stress, pain) → readiness score that adjusts that day's session; pain guidance to stop and get assessed; manual deload.
- **Progress:** workouts completed, weekly consistency, strength trend (estimated 1RM), personal records, volume by muscle group, body weight and measurements, nutrition consistency, recovery trend, with week/month/year ranges. Charts only show data you actually logged.
- **Backup:** export all personal data to a JSON file and restore it.

## Tests

- `:core-domain` — 48 tests: program generation for all three levels, weekly volume balance, overlap rules, progression (including the spec's 3×10 example), deloads, pain, substitution, duration limits, nutrition, level assessment, catalog completeness.
- `:app` — Room persistence, session restore after restart, incomplete-workout rule, full workout → PRs → next-session progression, permanent swaps, top-set/back-off, pause/rest persistence, backup round trip, file database reopen, every illustration rendering in every mode, and an end-to-end Compose flow (onboarding → workout → rest → pause → finish → summary → library).

The CI log and the `test-reports` artifact show which tests ran and passed for each build.

## Known limitations (honest list)

- **No posture detection.** The app cannot see you. "Controlled reps" is your own judgement and the app says so.
- **Illustrations are diagram-style figures**, not artist-drawn anatomy art. 34 of 68 templates have no wrong-form drawing yet; those show a labelled placeholder.
- **UI tests run on Robolectric (JVM)**, not on physical devices or emulators. The app has not been tested across real phone screen sizes, and performance/memory profiling on devices has not been done.
- **Food values are typical estimates** for home-style preparation; there is no barcode scanner or online food database.
- **No cloud backup.** Backup is a local JSON export/import only.
- **Room schema is at version 1**, so there are no migrations yet. The schema is exported to `app/schemas/` so future versions can add tested migrations.
- **Release signing:** the keystore and its password are committed to the repo so CI can sign builds. That's fine for personal sideloading but must be replaced with secret-based signing before publishing on the Play Store.
- Exercise content was written to match mainstream strength-and-conditioning guidance; it has not been reviewed by a certified coach or physiotherapist.
