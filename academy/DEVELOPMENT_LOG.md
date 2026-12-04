# Development log

## 2026-12-04: v2 — offline conversion (phases 1–8, 10, 11 partial)

Spec: `OFFLINE_MASTER_PROMPT.md`. Checkpoint before changes: branch `checkpoint/academy-v1-cloud`, release v1.0.9.

**Phase 1 — audit:** inventory + migration plan in `docs/OFFLINE_MIGRATION.md`.

**Phase 2 — cloud AI removed:** deleted the `ai/` package (Gemini/Anthropic/OpenAI clients, router, budget,
usage), the mentor chat service and prompts. `INTERNET` and `ACCESS_NETWORK_STATE` are removed and stripped
with `tools:node="remove"`; CI fails if the APK ever gains INTERNET. Stored API keys and their Keystore key are
wiped once on upgrade. Old chats and AI lessons are kept read-only in Library → Archive.

**Phase 3 — content architecture:** `assets/content/` (lessons as Markdown, banks as JSON) + `ContentRepository`
+ Room v2 with migration 1→2 (9 new tables, 2 new nullable columns, nothing dropped). A unit test compares the
hand-written migration SQL with Room's exported schema on every build.

**Phase 4 — content:** Level 1 complete: 20 lessons with all 16 required parts (~17,700 words), 90 questions
(8 types), 10 real case studies with hedged facts and source notes, 10 Socratic trees, 10 assignments with
rubrics and model answers, 95-concept glossary, 8 templates, 18-question audit, 14-item resource catalog.
Levels 2–12 remain outlines — **acceptance criterion 6 is not met yet**.

**Phase 5–6 — teaching, assessment, simulation engines:** `Grader`, `Exams`, `Competency`, revision planning,
`SimulationEngine` (deterministic), Socratic trees with hints and branching.

**Phase 7 — workspace + calculators:** workspace kept; 15 calculators with formulas, validation and INR grouping.

**Phase 8 — library + documents:** offline inverted index; PDF (PdfRenderer + PdfBox-Android text),
EPUB (zip/XHTML), Markdown, text; duplicate detection by SHA-256; scanned-PDF detection.

**Phase 10 — backup:** format v2 (new tables), accepts v1 backups.

**Phase 11 — resources:** catalog with license notes; the app does not download (no network permission) —
you open the publisher page and import the file.

**Tested on CI:** content integrity (all lessons/questions/trees/sims/concepts), grader per question type,
exam composition, competency rules, simulation determinism/termination, calculators (values, validation,
zero/negative), audit flow + report, search incl. required terms, migration-vs-schema, document helpers,
Markdown, backup. APK permission check.

**Not tested:** on a device / airplane mode (no Android device here). **Not done:** Levels 2–12 lessons,
optional local LLM (Phase 9), OCR, graduation certificates and Advanced Entrepreneur Mode.

## Next

1. You: install, run the audit and Level 1 chapter 1 in airplane mode; report anything broken.
2. Level 2 content pack (Psychology of Human Behavior), then Levels 3–12 one by one.
3. Graduation package per level; optional local model (Phase 9).

---

## 2026-12-04: v1 — architecture + phases 1–4, parts of 5 and 7

**Architecture first (spec §31).** Wrote `docs/SRS_AND_ARCHITECTURE.md`: condensed SRS with requirement
IDs, layered architecture, package structure, Room schema, navigation, AI request flow, offline flow,
backup design, security, risks and phases. Saved the master prompt as `ACADEMY_MASTER_PROMPT.md` (+ PDF).

**Implemented**

- `:academy` Gradle module beside the other apps (same AGP/Kotlin/Compose/Room versions as `cutwise`,
  same signing key and CI). Kotlin, Jetpack Compose, Material 3, Room, WorkManager, Android Keystore.
- Curriculum asset: 12 levels, 120 chapters with summaries, level objectives, prerequisites and
  assessment criteria (`src/main/assets/curriculum.json`).
- AI layer: `AiProvider` for Gemini (REST, Google Search grounding), Anthropic (Messages API, web
  search tool), OpenAI (Chat Completions). `ModelRouter` (task → tier → provider/model, preferred
  provider first, web-capable first for research, fallback on availability errors only),
  `Pricing` estimates, `BudgetGuard` hard stop with per-request approval, usage ledger.
- Mentor: one prompt builder with the professor / strict mentor / Socratic blend and honesty rules,
  12 modes (6 capabilities + session steps + audit + level exam), memory and business context
  injected into every request. Structured blocks (`roadmap`, `score`, `result`) parsed by the app.
- Learning: lesson planning and 15-part lessons, reader, daily session, evaluations, level exam with
  unlock at ≥70% computed from the numbers (not the model's own pass flag).
- Workspace: seeded vision + 6 section docs + 8 projects, tasks (progress = task completion),
  docs editor, roadmap proposals → approval → milestones.
- Library search across notes, discussions, lessons, bookmarks, documents and memory; memory manager.
- Backup/restore (SAF, checksum, schema version, transactional restore, read-back verification).
- Daily reminder (WorkManager), light/dark/system theme, 60-day cleanup of unkept chats.

**Tested:** pure-logic JVM unit tests on CI — router, budget guard, pricing, message normalisation,
Gemini/Anthropic response parsing, block parsing, exam pass rule, Markdown parser, backup
validation/tamper detection, curriculum integrity.

**Not yet tested:** on a real device (no Android SDK in the dev container; built on GitHub Actions).

**Known limitations**

- Model ids/prices change over time: defaults use `gemini-flash-latest` style aliases; use
  Settings → Check to load what your key can use.
- OpenAI web research isn't wired (needs the Responses API); research routes to Gemini/Claude.
- Competency profile, chapter exams, practical reviews, graduation package: Phase 5.
- No local/offline AI model yet (Phase 7, optional).

## Next

1. Install on the phone; fix anything found in the first audit + Level 1 sessions.
2. Phase 5: chapter exams, practical-assignment scoring into a 10-skill competency profile with
   evidence, graduation package, Advanced Entrepreneur Mode.
3. Phase 6: verified reading list per chapter with citations from research mode.
