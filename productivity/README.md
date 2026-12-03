# Personal Productivity Tracker

Native Android app (Kotlin, Jetpack Compose, Material 3, Room) for daily, weekly and monthly goals you
define yourself. 100% offline: no internet permission, no account, no cloud, no analytics.

Spec: [`PRODUCTIVITY_MASTER_PROMPT.md`](PRODUCTIVITY_MASTER_PROMPT.md). APKs are built by
`.github/workflows/productivity.yml` and published as `productivity-v1.0.N` releases.

## Features

- Three tabs only: **Daily**, **Weekly** (Mon–Sun), **Monthly**, each with its own task list and progress card.
- Checkbox tasks (complete / undo) and numerical-target tasks (+/− steps, custom amount, set total, entry log).
- Optional description, priority, reminder (one-off or "repeat every period"), drag-and-drop reordering.
- Fresh start every period: previous periods are kept as read-only history; unfinished tasks are not carried over.
- Immutable history snapshots: renaming "Read philosophy" to "Read books" never rewrites past records.
- History & insights per tab: period navigator, completion calendar, 7-day bars, monthly trend line,
  daily-consistency chart for a week, 8-week bars, month-over-month comparison, optional streak.
- Manual JSON backup/restore with the Storage Access Framework; **Replace** or **Merge**, validated and transactional.
- Settings: theme (dark default), backup, notification status, database info, privacy, archived tasks, erase data.

## Architecture (Clean Architecture + MVVM)

```
core/   (pure Kotlin, unit-tested on the JVM)
  model/     TaskItem, TaskDraft, PeriodSummary, ProgressMath, Stats
  period/    PeriodCalculator, PeriodKey          – day / Mon-Sun week / month, DST & time zone safe
  domain/    TaskRepository, ReminderScheduler, TimeSource   – interfaces
  backup/    BackupData DTOs, BackupCodec + BackupValidator, MergePlanner
app/
  data/db/   Room entities, DAOs, AppDatabase (schema exported to app/schemas, no destructive migrations)
  data/      RoomTaskRepository, SettingsRepository, mappers
  reminders/ AlarmReminderScheduler, ReminderReceiver, SystemEventsReceiver (boot, time, time zone)
  ui/        Compose screens + ViewModels (tasks, editor, detail, history, settings), theme tokens
```

Dependency injection is a small manual container (`AppContainer`) — every class is constructor-injected,
which kept the build simple; moving to Hilt later is mechanical.

### Period management

- Periods have deterministic ids (`WEEKLY:2026-11-30`) and a unique `(periodType, startDate)` index.
- Task records have deterministic ids (`<definitionId>@<periodId>`) and a unique `(taskDefinitionId, periodId)` index.
- `reconcile()` runs in one transaction on every app start/resume, after boot, time or time-zone change,
  and before creating/editing a task. It creates the current period plus periods missed while the app
  was closed (capped: 92 days / 26 weeks / 12 months) using `INSERT OR IGNORE`, so it is idempotent.
- A missed day gets unfinished records (never "completed"); a task never appears in periods before it was created.
- Archive/delete only flag the definition. An untouched current instance is removed; anything already
  done is kept. Past records are never deleted or rewritten.

### Statistics rules

- Task completion % = completed tasks / tasks in the period (a numerical task counts when progress ≥ target).
- Checkbox rate and numerical target achievement are shown separately when a period mixes both.
- Numerical achievement = Σ min(progress, target) / Σ target, capped at 100%.
- An empty period shows "–" / "no tasks", never 100%.

### Backup merge conflict rules

- Definitions: newer `updatedAt` wins. Periods: matched by (type, start). Records: newer `updatedAt` wins;
  the losing side's snapshot is not applied. Progress entries: unioned by id (no double counting).
  Reminders: unioned; colliding notification ids renumbered. Settings: device values win.
- Everything is validated first; the write happens in one transaction, so a failure leaves data untouched.

## Reminders

Only reminders the user sets. Inexact, Doze-friendly `AlarmManager.setAndAllowWhileIdle` — no exact-alarm
permission. Reminders store the local wall-clock time so they are re-armed correctly after a time-zone
change; re-armed after reboot; a fired reminder is marked so it is never shown twice; completed, archived or
deleted tasks do not notify. A silent wake-up after midnight exists only when a repeating reminder is configured.

## Tests

- `core` unit tests: period math (day/week/month, Dec→Jan, leap years, DST, time zones, backfill),
  progress rules, statistics, streaks, backup validation, merge.
- `app` instrumented tests (emulator): Room/repository — CRUD, completion/undo, numerical rules, snapshots,
  fresh start, archive/delete, idempotent reconcile after restart, backfill, boundaries, time-zone change,
  reminders, FK integrity, backup replace/merge, transaction rollback, reorder.
- UI tests (Compose): navigation, empty states, task creation, completion + undo, numerical entry, detail,
  editing, history navigation, settings/backup screen, offline (no INTERNET permission; run with Wi-Fi and data off).
  Screenshots are pushed to the `productivity-e2e` branch.

## Versions

AGP 8.7.3 · Kotlin 2.1.0 · KSP 2.1.0-1.0.29 · Compose BOM 2024.12.01 · Room 2.6.1 · Navigation 2.8.5 ·
Lifecycle 2.8.7 · kotlinx-serialization 1.7.3 · Coroutines 1.9.0 · compileSdk/targetSdk 35 · minSdk 26.
