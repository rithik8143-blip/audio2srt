# Development log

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
