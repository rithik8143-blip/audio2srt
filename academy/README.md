# Personal AI Business Academy

A private Android app that works as your business university, AI mentor and business workspace.
12 levels × 10 chapters, a 60-minute daily session, an AI mentor that remembers what you learned,
and a workspace for building your real company. Local-first: no account, no sync, no analytics.

- Full product spec: [`ACADEMY_MASTER_PROMPT.md`](ACADEMY_MASTER_PROMPT.md) (original PDF in `docs/`)
- Requirements, architecture, database, AI flow, risks, phases: [`docs/SRS_AND_ARCHITECTURE.md`](docs/SRS_AND_ARCHITECTURE.md)
- What each build contains: [`DEVELOPMENT_LOG.md`](DEVELOPMENT_LOG.md)

## Install

1. Open the repo's **Releases** page and download `BusinessAcademy.apk` from the latest release.
2. Open it on your phone and allow "install from this source" if Android asks. Android 8.0+.

## First run

1. **Settings (gear icon) → AI providers.** Paste an API key and tap **Save**, then **Check**.
   - Gemini: free key at aistudio.google.com/apikey (has a free tier, and web research with sources).
   - Claude or OpenAI keys also work. Set your preferred one under **Routing**.
2. **Settings → Monthly AI budget.** Default ₹500. The app stops and asks before any request
   that would go over it, and never raises it on its own. Also set a cap in your provider's console.
3. **Learn → Initial business audit.** Answer one question at a time, then tap **Generate report**.
   The Business Assessment Report is saved under **Business → Reports**.
4. **Learn → Start today's session.** Open the chapter, tap **Plan lessons**, then work through the
   six steps: concept (lesson reader) → Socratic → case study → assignment → simulation → evaluation.

Lessons are written by the AI the first time you open them and saved, so they work offline afterwards.

## What's in v1

| Area | Status |
|---|---|
| 12 levels / 120 chapters with objectives, prerequisites, summaries, assessment criteria | ✅ built-in |
| AI lesson plans + full 15-part textbook lessons, cached offline, rewrite option | ✅ |
| Lesson reader: section ticks, bookmarks, notes, copy/select, ask the tutor, past discussions | ✅ |
| Daily 60-min session (resume any day, no streaks) | ✅ |
| Initial business audit + Business Assessment Report | ✅ |
| Mentors: Tutor, Analyst, Research (web + sources on Gemini/Claude), Simulator, Project Mentor, General | ✅ |
| Learning memory: AI proposes, you approve; view / edit / export / delete | ✅ |
| Workspace: 7 sections + 8 projects (objectives, strategy, tasks, docs, notes, AI chats) | ✅ |
| Roadmap: AI suggestions wait for your approval | ✅ |
| Session evaluations + level exam (70% pass) that unlocks the next level | ✅ |
| Multi-provider routing, model picker, usage ledger, monthly ₹ budget with hard stop | ✅ |
| Manual backup/restore with checksum and overwrite warning (keys excluded) | ✅ |
| Daily reminder, light/dark theme | ✅ |
| Chapter exams, practical reviews, 10-skill competency profile, graduation certificates | Next (Phase 5) |
| Verified reading library, local offline AI model | Next (Phases 6–7) |

## Privacy

Data lives in the app's private storage on your phone. The only network traffic is the AI requests
you trigger, sent directly to the provider whose key you added; every answer shows which provider
and model wrote it. Your learning memory (short notes) is included in those requests so teaching
can build on it — you can edit or delete it at any time.
