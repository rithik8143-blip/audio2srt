# Content progress — Business Academy (persistent tracker)

This file records what content is finished, what remains, and the exact next task, so any later
session can resume without repeating work. Update it at the end of every content session.

## Completion standard (enforced in code)

A chapter counts as **complete** only when `ContentAudit.missing()` returns nothing
(`academy/src/main/java/com/rithik/academy/content/Audit.kt`). The unit test
`releasedLevelsAreComplete` fails the build if any level that has *some* content is not fully
complete, so a partial level can never ship. The app shows "x of 10 chapters complete" per level,
and the level exam opens only for complete levels.

Per chapter (`assets/content/levelNN/chNN.md` + `chNN.json`):

| Component | Requirement |
|---|---|
| Chapter introduction | `intro`, ≥ 60 words |
| Learning objectives | `objectives`, 5–8 items |
| Lessons | ≥ 2, each with the 16 sections in order, ≥ 700 words, no empty section |
| Socratic discussion | branching tree `socratic` with an end node |
| Socratic questions | `inquiry`, 10 items, progressively harder (`q`, `angle`, `hint`) |
| Case studies | ≥ 2 (`case` + `cases[]`), each ≥ 150 words, ≥ 2 analysis questions with model answers, sources |
| Assignments | ≥ 2 (`assignment` + `assignments[]`), rubric ≥ 3, model answer |
| Critical-thinking practice | `practice` ≥ 3 exercises covering all 8 skills: observation, questioning, evidence, reasoning, assumptions, biases, contradictions, conclusions; each with model reasoning |
| Chapter assessment | ≥ 8 questions incl. MCQ/TF, written, and scenario/numeric; every question has an explanation or model answer; ≥ 3 objective questions (for the level exam) |
| Links | `simulation` exists in `simulations.json`; every `concepts` id exists in `glossary.json` |

Level exam: 3 objective questions per chapter (30 total), pass mark 70%, retakes allowed,
results stored in `attempts` and listed on the level screen.

Check locally before pushing: `python3 academy/tools/check_level.py academy/src/main/assets <level>`

## Status

| Level | Title | Status | Lessons | Questions | Release |
|---|---|---|---|---|---|
| 1 | Economics and Business Fundamentals | Complete (backfilled to new standard) | 20 | 91 | v1.0.10 → updated |
| 2 | Psychology of Human Behavior | Complete | 20 | 100 | this release |
| 3 | Customer Research and Market Demand | Not started | 0 | 0 | — |
| 4 | Branding and Positioning | Not started | 0 | 0 | — |
| 5 | Content Strategy and Storytelling | Not started | 0 | 0 | — |
| 6 | Copywriting and Communication | Not started | 0 | 0 | — |
| 7 | Marketing and Distribution | Not started | 0 | 0 | — |
| 8 | Sales and Consumer Behavior | Not started | 0 | 0 | — |
| 9 | Product Development | Not started | 0 | 0 | — |
| 10 | Finance, Accounting and Profitability | Not started | 0 | 0 | — |
| 11 | Business Management and Leadership | Not started | 0 | 0 | — |
| 12 | Entrepreneurship and Scaling | Not started | 0 | 0 | — |

Totals now: 40 lessons (~46,500 lesson words), 191 assessment questions, 40 case studies,
40 assignments, 200 Socratic questions, 80 thinking exercises, 139 glossary concepts, 10 simulations.

### Level 1 backfill (done)
Added to every chapter without changing existing lessons/questions: intro, objectives, 10 Socratic
questions, a second case, a second assignment, 4 thinking exercises. Also: one scenario question
added to 1.5 (`1.5b.6`); ~160 words added to lesson 1.9.2 ("Writing a good hypothesis", "One
variable at a time", "Small numbers need humility"). Second cases: Aravind Eye Care, Red Hat,
Apple 1997, India onion prices 2019, Nirma vs HUL, Hanoi rat bounty, Gillette razors-and-blades
myth, Kingfisher Airlines, Semmelweis, Craigslist.

### Level 2 (done)
Chapters 2.1–2.10 with two lessons each. Cases: Haifa day-care fine, streak design, jam study and
replications, firefighters (Klein), New Coke, Kodak, organ-donation defaults, Save More Tomorrow,
Dove Real Beauty, India tobacco warnings, invisible gorilla, Coke/Pepsi fMRI, De Beers,
When Prophecy Fails, Tylenol 1982, Satyam 2009, UK CMA hotel booking sites, FTC v. Amazon Prime,
Airbnb 2009, Intuit Follow Me Home. New simulations: `sim_audience_research`,
`sim_launch_page_ethics`, `sim_trust_crisis`. 44 new glossary concepts (ref 2.x).

## Content rules (keep consistent)
- Real cases only; uncertain figures marked approximate; sources line on every case; no invented
  quotes or citations. Contested findings are labelled as contested (replication status noted).
- Fictional numbers only inside simulations, and the simulation intro says so.
- Indian context and ₹ where relevant; revenue is never called profit.
- Audience is young and often anxious: no fear/shame tactics in examples presented as good practice.
- Question ids: new levels use `L.C.n` (e.g. `3.4.7`). Never renumber existing ids (stored history).
- Glossary entries for new concepts go in `glossary.json` with `ref` = "L.C".

## Files touched in the Level 2 release
- `content/Content.kt` (chapter model: intro, objectives, inquiry, practice, cases[], assignments[])
- `content/Audit.kt` (new completeness audit)
- `ui/LearnScreens.kt`, `ui/PracticeScreens.kt` (InquiryScreen, multi case/assignment), `ui/Nav.kt`,
  `ui/TabScreens.kt` (search indexes all cases), `ui/SettingsScreen.kt`
- `engine/Assessment.kt` (level exam 3 per chapter)
- `test/LogicTest.kt` (audit-based release test)
- assets: `level01/*.json`, `level01/ch09.md`, `level02/*`, `glossary.json`, `simulations.json`, `resources.json`
- `tools/check_level.py`

## Outstanding bugs / not yet verified
- Not yet tested on a real device in airplane mode for this release (CI builds and unit tests only).

## Next exact task
Write **Level 3 — Customer Research and Market Demand**, chapter 3.1 "Finding Real Problems",
then 3.2 … 3.10, in the same format. Avoid repeating Level 2.10 (interviews basics): Level 3 goes
deeper (interview scripts at scale, demand validation experiments, market sizing maths, PMF metrics).
Add glossary ids with ref "3.x", at least two new simulations, run `tools/check_level.py … 3`, then
release.
