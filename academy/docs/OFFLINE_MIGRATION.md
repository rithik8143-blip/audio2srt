# Offline migration — inventory report and plan

Spec: [`../OFFLINE_MASTER_PROMPT.md`](../OFFLINE_MASTER_PROMPT.md) (original PDF in this folder).
Checkpoint before any change: branch **`checkpoint/academy-v1-cloud`** (commit `7ac130b`) and GitHub release
**v1.0.9**, which contains the last cloud-AI APK.

## 1. Inventory of the existing app (v1.0.9)

| Item | Finding |
|---|---|
| Project | Gradle module `:academy` inside the `audio2srt` repo. Kotlin 1.9.24, AGP 8.5.2, Compose BOM 2024.06, Material 3, Room 2.6.1 (KSP), WorkManager 2.9.1. minSdk 26, target 34. Signed with the repo key, built by GitHub Actions. |
| Screens | Learn (dashboard + 12 levels), Level, Chapter, Lesson reader, Daily session, Chat, Business (7 workspace sections + 8 projects), Project, Document, Mentors, Analytics, Library, Note, Memory, Goals, Settings, Usage. |
| Navigation | Bottom bar with 6 tabs (Learn, Business, Mentors, Analytics, Library, Goals) + Settings. |
| Database | Room `academy.db` **version 1**: `lessons`, `chapter_progress`, `bookmarks`, `notes`, `threads`, `messages`, `memory`, `sessions`, `projects`, `tasks`, `docs`, `milestones`, `proposals`, `assessments`, `usage`. |
| Educational content | Only the curriculum skeleton (`curriculum.json`: 12 levels × 10 chapter titles, summaries, objectives, criteria). **All lesson text was generated at runtime by cloud AI.** No bundled lessons, quizzes, cases or simulations. |
| AI integrations | `ai/` package: Gemini, Anthropic and OpenAI HTTP clients, model router, pricing, budget guard, usage ledger. `mentor/MentorService` + `Prompts`: lessons, lesson plans, chats (tutor, Socratic, case, assignment, simulation, evaluation, audit, analyst, research, project mentor, level exam), memory extraction and audit report — **all cloud-dependent**. |
| Secrets | `SecretStore`: API keys encrypted with an Android Keystore AES-GCM key. |
| Network | `INTERNET` + `ACCESS_NETWORK_STATE` permissions; `HttpURLConnection` calls to three AI providers only. No other network use. |
| Broken without internet/key | Audit, lesson planning/writing, every chat, evaluations, level exams (so levels can never unlock), memory extraction, analyst/research. |
| Works offline already | Curriculum browsing, previously generated lessons, notes, bookmarks, workspace docs/projects/tasks, milestones, backup/restore, reminders, theme. |
| Existing user data at risk | Any AI-written lessons, chats, memory items, audit report, notes, projects, tasks, milestones, usage rows. **None of it is deleted by the migration.** |

## 2. Migration architecture

```
assets/content/                      (bundled, read-only, versioned)
  curriculum.json                    12 levels × 10 chapters (existing)
  level01/ch01.md … ch10.md          lessons: "=== LESSON" blocks, "## " sections (16 required parts)
  level01/ch01.json … ch10.json      question bank, Socratic tree, case study, assignment rubric
  glossary.json                      concept knowledge base (definition, explanation, simpler
                                     explanation, example, application, related concepts)
  simulations.json                   deterministic branching simulations with metric effects
  templates.json                     planning templates for the workspace
  audit.json                         scripted audit interview with follow-up rules
  resources.json                     legally reusable resource catalog (license metadata)
            │
            ▼
ContentRepository (parse + cache) ──► SearchIndex (offline inverted index over content + user data)
            │
            ▼
Deterministic engines (pure Kotlin, unit-tested):
  Grader (MCQ, true/false, matching, fill-in, ordering, numeric, keyword-assisted written + rubric)
  SocraticEngine (question trees with hints and branches)
  SimulationEngine (state + metric effects, fictional labels)
  Calculators (INR, validated inputs, formulas explained)
  AuditEngine (one question at a time, follow-ups, rule-based report)
  RevisionPlanner + CompetencyEngine (evidence-based scores from tagged questions)
            │
            ▼
Room v2 (user state only) + migration 1→2 (adds tables/columns, drops nothing)
```

**Why assets + Room instead of putting curriculum rows in Room:** curriculum, lessons, questions and
simulations are read-only and ship with each app version, so they live in versioned asset files and are
loaded into memory; Room holds only what the user creates (progress, attempts, notes, projects…). This
avoids duplicating content in the database and lets a content update ship with an APK update without a
data migration. The spec's entities map like this: CurriculumLevel/Chapter/Lesson/LessonSection/
GlossaryTerm/CaseStudy/Question/Answer/BusinessSimulation/ReadingResource → asset models;
ExamAttempt/CompetencyScore/SimulationDecision/PersonalNote/Bookmark/ImportedDocument/
DownloadedResource/BusinessProject/Task/Milestone → Room.

## 3. What happens to cloud features

| v1 feature | Offline replacement |
|---|---|
| AI lesson writing | Bundled textbook lessons (Level 1 first; other levels in later content packs) |
| AI tutor chat | Concept knowledge base: definition → explanation → simpler explanation → example → application → related concepts; "Explain differently" uses the simpler version |
| Socratic chat | Socratic question trees with hints, your written reflections and branching follow-ups |
| Case-study chat | Bundled case studies with analysis questions and model answers |
| Assignment chat | Assignments with transparent rubrics and model answers; you self-score against the rubric |
| Simulation chat | Deterministic simulation engine with fictional figures |
| Evaluation / level exam | Local question banks, automatic marking, 70% pass, revision plan from wrong answers |
| Audit interview | Scripted interview, one question at a time, follow-ups for short or unclear answers, rule-based report (rules shown) |
| Memory extraction | Automatic: weak concepts come from wrong answers; manual entries stay editable |
| Analyst / research | Calculators + templates + resource library; no live research |
| Providers, keys, budget, usage | Removed from the UI. Stored keys are wiped. Old usage rows are kept in the database (user data) and in backups. |
| Old AI chats and AI-written lessons | Kept, read-only, under Library → Archive |

## 4. Network

`INTERNET` and `ACCESS_NETWORK_STATE` are removed and explicitly stripped from merged library
manifests (`tools:node="remove"`), so the app **cannot** open a network connection. Optional resources
are opened in your browser from the Resources screen and imported as files, so they still never pass
through an in-app network request.

## 5. Optional local AI (Phase 9) — feasibility

llama.cpp already builds in this repo's CI (whisper.cpp shares the ggml backend), so a 1–3 B
parameter GGUF model (Q4, ~0.7–2 GB) is technically possible on 6–8 GB RAM arm64 phones, at roughly a
few tokens/second on CPU. It is **not required** and is **not implemented yet**; when added it will be
opt-in, user-imported, license-checked, and the app will keep working without it.

## 6. Phase plan and status

| Phase | Scope | Status |
|---|---|---|
| 1 | Audit + checkpoint + plan (this file) | Done |
| 2 | Remove cloud AI, keys and network permission | This build |
| 3 | Content architecture + Room v2 migration | This build |
| 4 | Curriculum content | Level 1 fully written in this build; Levels 2–12 outlines only (next packs) |
| 5 | Offline teaching + Socratic engines | This build |
| 6 | Assessments + simulations | This build |
| 7 | Workspace (kept) + financial calculators | This build |
| 8 | Knowledge library + document import/reader | This build (PDF/EPUB/MD/TXT; no OCR) |
| 9 | Optional local LLM | Not started (feasibility above) |
| 10 | Backup/restore (v2 format, reads v1 backups) | This build |
| 11 | Legally reusable resources | Catalog with license metadata + browser download + import; nothing is bundled that isn't ours |
| 12 | Airplane-mode testing + final APK | Unit tests + APK permission check on CI; device airplane-mode test still to be done by you |
