# English Mastery

An offline Android app for long-term English development, from A1 to C2. It is built from the
master prompt in [`ENGLISH_MASTERY_MASTER_PROMPT.md`](ENGLISH_MASTERY_MASTER_PROMPT.md).

* **Offline:** the app has **no INTERNET permission** and no microphone permission. It is explicitly removed in the manifest, so
  no library can add it.
* **Private:** no account, no ads, no analytics. Android cloud backup is turned off, so data does
  not leave the phone that way either. The app has its own manual backup instead.
* **No paid AI:** corrections come from curated rules, answer keys and transparent checks.

APKs are built by GitHub Actions on the `english-mastery` branch. Get them from the run's
`english-mastery-apks` artifact, or from a Release (made when the commit message contains
`[release]`, or when the workflow is run by hand).

## Project layout

| Module | What it contains |
|---|---|
| `core/` | Pure Kotlin, with unit tests: curriculum content, the correction engine, mastery, revision, placement, the daily planner, assessments and speech analysis. |
| `app/` | Android app (Kotlin, Jetpack Compose, Material 3): Room, DataStore, WorkManager, audio playback for imported listening files, backup and the UI. |

**Architecture:** MVVM-style. Each screen gets its state from `LearningRepository`, either through
flows or through a small ViewModel. Dependencies are passed by hand through `AppContainer`; Hilt
would add build complexity this app doesn't need. All business logic lives in `core` and is tested
there.

**Toolchain:** AGP 8.5.2, Kotlin 2.0.21, Gradle 8.9, compileSdk/targetSdk 34, minSdk 26, Compose BOM
2024.10.01, Room 2.6.1. These are the same versions as the other apps in this repository, which
already build on CI.

## Curriculum (built-in, original content)

* **3 learning levels × 6 CEFR stages (A1–C2).** Every module has lessons at every stage.
* **Deep A1 stage (1–2 months of study):** about 505 A1 words in 28 everyday topics, 21 A1 grammar
  topics, 11 sentence-construction and 6 thought-organization steps, 46 A1 reading texts (stories,
  messages, notices, emails, timetables, adverts), about 2,500 hand-written A1 exercises (plus about 1,600 template vocabulary exercises),
  unlimited generated grammar drills (Learn → Grammar drills) and a separate A1 examination bank
  (about 230 items and 4 texts that never appear in lessons) used by the A1 stage examination.
* **Deep A2 stage (separate from A1, unlocked by passing the A1 stage examination):**
  * Grammar: 65 topics (59 detailed topics plus 6 overviews), about 2,200 hand-written exercises (35–40 per topic), plus A2 grammar drills. A2 grammar only, no B1/B2 grammar.
  * Vocabulary: about 1,300 words and 700 phrases in topics, with examples, collocations, synonyms, opposites and usage.
  * Reading: 100 new texts (120–200 words) with 5 questions each.
  * Listening: 60 lessons and 25 listening-only pronunciation lessons, read by the phone's offline voice.
  * Real-life English: 60 situations (work, services, travel, health, home, social life).
  * Writing: 50 assignments (messages, formal emails, descriptions, stories, reviews, opinions), each with a model, a plan, phrases and checked writing tasks.
  * Sentence Construction: 16 A2 steps. Organizing Thoughts: 14 A2 steps.
  * Exams: a separate A2 exam bank (about 330 items and 10 texts that never appear in lessons), 10 fixed mock examinations in the stage-exam format, a vocabulary test and a grammar mastery test (Progress → Assessments).
  * In total, more than 5,000 hand-written A2 exercises. Finished A2 lessons feed spaced-repetition revision automatically (your mistakes, the grammar rules you studied and the words you learned).
* **Module A, Sentence Construction:** the 10-step progression. Basic sentence → subject/predicate →
  agreement → objects/complements → expansion → transformation → compound → complex → advanced →
  natural expression.
* **Module B, Organizing Thoughts:** main idea, reasons, sequencing, details, PEEC, cause/effect,
  comparison, problem→solution, argument, summary, the investigation framework, abstract ideas,
  introductions/conclusions, qualification and synthesis.
* **Module C, Grammar in Practice:** 49 concept lessons. Each one has a simple explanation, the rule,
  correct and incorrect examples, an explanation of each mistake, real-life use, practice and
  revision.
* **Module D, Vocabulary:** about 560 words (505 of them A1, grouped by topic), each with meaning, part of speech, example, usage, synonyms,
  antonyms, collocations, related words and how to apply it. Exercises include matching, gap-fill,
  usage, writing your own sentences, rewriting, and spaced repetition.
* **Module E, Reading:** 56 original passages, from short stories to philosophical essays. Questions
  cover the main idea, evidence, inference, assumptions, fact vs opinion, summary and evaluation.
* **Module G, Real-life English (A1):** 12 everyday situations (meeting people, café, shopping,
  directions, tickets, hotel, doctor, phone, not understanding, first day at work, invitations, bank
  and forms). Each has key phrases, a model dialogue, a politeness tip, listening, phrase choice,
  correction, ordering a dialogue and a short writing task (about 200 exercises).
* **Module F, Listening:** 8 built-in A1 listening lessons (plus the A2 lessons above) (about 110 exercises: dictation, listen
  and fill the gap, listen and answer). They are read aloud by the phone's own **offline text-to-speech**
  voice — no recordings ship with the app, nothing is recorded and nothing goes online. If the phone
  has no English voice, the app links to the voice settings. You can also import your own audio: the
  app gives you a player (pause, replay, ±10 s, seek), notes, a transcript, a summary that the
  writing checker reviews, and your own comprehension questions that you mark yourself.
* **Topic library:** 8 categories, each with beginner, intermediate and advanced versions.
* **Placement assessment:** grammar, vocabulary, sentence construction, thought organization and
  reading at every level, and two writing tasks.

The CI test `ContentValidationTest` prints exact counts and checks that the content is consistent.

## Correction engine: what it can and cannot do

For each answer the learner sees: the original, the corrected version, **each mistake separately**,
**why** it is wrong, the **rule**, **more correct examples**, a **learning tip**, and an
**additional practice** button for that rule.

The engine uses four sources:
1. The answer key for each exercise (it ignores case, punctuation and contractions, except in
   exercises that are about punctuation).
2. Known wrong answers for each exercise, each with a precise diagnosis.
3. A curated library of about 65 high-confidence learner-error patterns: *go gym*, *he go*,
   *didn't went*, *since five years*, *discuss about*, *informations*, *if it will rain*, and so on.
4. Word-level comparison with the accepted answers. A **single-word** difference in articles,
   verb forms, plurals or auxiliaries is diagnosed automatically.

**Honesty rules:**
* An answer that differs from every accepted answer, and in which no specific mistake is found, gets
  **"Compare with the model answer"**. It is never marked wrong. The learner compares it with the
  model answer and rates themselves.
* For open tasks (expanding, describing, paragraphs), the checker reports common mistakes and visible
  task requirements, such as length, connectors and examples. If it finds nothing, it says
  *"no common mistakes found"*, not "correct", and asks for a self-rating.
* A regression test runs the error library over **every sentence the curriculum presents as correct**:
  examples, model answers, reading texts and accepted answers. There must be **zero false alarms**.

## Mastery, progression and the 80% threshold

* Mastery is tracked **separately for each skill and each CEFR stage**. Recent evidence counts more
  (30-day half-life). Assessments count more than practice.
* The overall stage is the learner's **weakest primary skill**, so strong grammar cannot hide weak
  organizing.
* **Stage exam:** every section must reach its own threshold. Lessons do not unlock just because time
  has passed or because the previous lessons were completed.
* **How the threshold was checked:** objective items (multiple choice with 3–4 options, fill-in,
  ordering) are scored exactly. 80% is well above the guessing floor, so the threshold stays at 80%
  (it can be set from 60% to 95%). Open organizing tasks are partly self-rated. That is
  noisier and tends to underrate partly good answers, so they use the threshold minus 10 points and
  need more evidence before they count.

## Revision engine

SM-2–style spaced repetition, adjusted for:
* difficulty, so harder items come back sooner;
* repeated mistakes: an item missed twice returns within hours, and repeat offenders get shorter
  intervals;
* weak skills and item type, which set the queue priority.

Revision items can be a learner's **own wrong sentences** ("you wrote this earlier, correct it"),
rules, words or exercises. Previously mastered items still come back now and then.

## No speaking module

Speaking practice has been removed from the app entirely: no speaking prompts, no speaking lessons,
no speaking timer or self-rating, and no speaking part in placement or exams. The app does not use
the microphone. The primary skills are sentence construction, organizing thoughts and grammar; the
daily plan is Sentence 15 · Organizing 10 · Grammar 15 · Real-life English 10 · Listening 5 · Mistake revision 5 minutes. Speaking data
saved by older versions is ignored; all other progress is kept.

## Data and privacy

Everything is stored locally: Room for data and DataStore for settings.
* **Backup:** a versioned ZIP (`manifest.json` + `data.json`). Format 2 is current. Format-1 backups
  from older versions still restore; any recordings inside them are skipped. **Restore** shows a
  preview and asks for confirmation. A safety copy of the current data is saved first, so the restore
  can be undone from Settings.
* **Export:** the Mistake Library as CSV, and a progress report as text.
* **Delete:** each mistake, all mistakes, or a full reset (you type RESET to confirm).
* **Upgrade from v1 of the database:** only the old `recordings` table is dropped, and leftover audio
  files are deleted once. All other progress is kept.

## CEFR disclaimer

The CEFR levels in this app are **educational estimates** from its own assessments. They are **not
official CEFR certification**. The planned months per stage (A1: months 1–2 … C2: months 21–24) are
planning guides. Progress depends on demonstrated mastery, and completing the app does not
automatically make anyone C2.

## Tests (run on every push)

* `core`: 30 tests. They cover the correction engine (common errors detected, a false-alarm guard
  list, a corpus-wide false-alarm check), content consistency (every accepted answer is accepted,
  every rule exists, every module covers A1–C2), mastery, revision, placement, the planner,
  and assessments.
* `app` (Robolectric): a full repository journey (mistakes → revision → lesson → stage exam
  promotion → backup → reset → restore → export), a UI journey through onboarding, every tab, a
  lesson with a correction, the word bank, listening, assessments and settings, and the
  start of the placement test.
* CI also checks the built APK's permissions and fails if `INTERNET` ever appears.

## Build

```
./gradlew :core:test            # engine + content tests
./gradlew :app:assembleDebug    # debug APK  (installs as "English Mastery debug")
./gradlew :app:assembleRelease  # signed release APK
```
