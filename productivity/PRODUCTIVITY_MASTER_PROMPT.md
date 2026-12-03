MASTER DEVELOPMENT PROMPT

Personal Productivity Tracker — Native Android Application

Project: Personal Productivity Tracker
Platform: Android
Development language: Kotlin
UI framework: Jetpack Compose
Architecture: Clean Architecture + MVVM
Database: Room (SQLite)
Processing: 100% offline
Design: Premium dark-mode visual productivity interface

---

1. YOUR ROLE

Act as a senior Android architect, Kotlin developer, UI/UX designer, database engineer, and QA engineer.

Your responsibility is to design, implement, test, and deliver a complete, production-quality Android application called Personal Productivity Tracker.

Do not merely create a prototype or static UI demonstration.

Build a fully functional application with:

- Persistent local storage.
- Working task creation and editing.
- Daily, weekly, and monthly task management.
- Numerical targets and checkbox completion.
- Historical records.
- Progress statistics and visual charts.
- Manual backup and restoration.
- User-configured reminders.
- Completely offline operation.

Work systematically. Make architectural decisions carefully and ensure every implemented feature works.

2. PRODUCT PHILOSOPHY

The purpose of this application is to help users develop their full human potential through consistent daily activities, weekly achievements, and monthly objectives.

The application must not dictate what users should accomplish.

Users define their own activities and goals.

The application provides:

1. A simple place to organize tasks.
2. A way to track completed activities.
3. A way to measure numerical targets.
4. A record of previous achievements.
5. Visual feedback about consistency and progress.

Core principle: Keep the experience simple while making the underlying system reliable and powerful.

Do not introduce unnecessary productivity features.

3. FINALIZED PRODUCT REQUIREMENTS

Platform

- Native Android application.
- Kotlin programming language.
- Jetpack Compose.
- Material 3 components.

Design

- Premium dark mode.
- Visual productivity interface.
- Modern typography.
- Smooth animations.
- Attractive progress indicators.
- Rounded cards and subtle borders.
- Clear visual hierarchy.
- Responsive layouts for different Android screen sizes.

Navigation

Exactly three primary tabs:

1. Daily
2. Weekly
3. Monthly

Do not introduce categories, folders, or custom task groups.

Task organization

- Simple flat lists.
- Unlimited user-created tasks, subject to practical device storage limits.
- Custom task names.
- Optional descriptions.
- Optional priority.
- Optional reminders.
- Drag-and-drop reordering.

Task tracking

Support both:

- Checkbox-based completion.
- Numerical target-based completion.

Storage

- Local Room database.
- No login.
- No cloud server.
- No internet dependency.
- No app lock.

Notifications

- Only manually configured task reminders.
- No automatic daily notifications.
- No automatic weekly notifications.
- No automatic monthly notifications.
- No automatic progress-report notifications.

Backup

- Manual export and restore.
- Regular, unencrypted backup file.
- User chooses the backup location.

4. MAIN APPLICATION INTERFACE

Build a premium dark-mode interface.

Suggested visual palette:

Element| Colour
Main background| #101114
Secondary background| #191B20
Cards| #20232A
Primary text| #FFFFFF
Secondary text| #A3A6B0
Primary accent| #A78BFA
Success| #36C98F
Warning| #F4B860
Danger| #F16B78
Dividers| #30333B

Use these as initial design tokens. Keep the theme centralized so colours can be changed later.

Avoid excessive gradients, distracting animations, and unnecessary decoration.

Main navigation

Implement three bottom navigation destinations:

- Daily
- Weekly
- Monthly

Each destination must have its own screen and independent task list.

A settings screen may be accessible through an icon in the top app bar. It must not become a fourth primary navigation tab.

5. DAILY SCREEN

The Daily screen must contain:

Header

- Current date.
- Day of the week.
- Attractive greeting or concise screen title.

Progress section

Display:

- Total tasks.
- Completed tasks.
- Remaining tasks.
- Completion percentage.
- Circular or linear progress indicator.

Example:

Today's Progress

3 / 5 completed

60%

Task list

Each task should display:

- Completion checkbox or numerical progress control.
- Task name.
- Optional priority indicator.
- Optional target progress.
- Optional reminder indicator.

Actions

Provide:

- Add task.
- Edit task.
- Delete task.
- Reorder task.
- Complete task.
- Undo completion.
- View task details.

Empty state

When no tasks exist, show a welcoming empty state:

"No tasks added yet."

"Start by adding something you want to accomplish today."

Provide an Add Task button.

6. WEEKLY SCREEN

The Weekly screen must contain:

- Current week and date range.
- Weekly task list.
- Weekly completion percentage.
- Total completed tasks.
- Remaining targets.
- Numerical target progress.
- Weekly history access.

Example:

Gym

Target: 5 sessions

Completed: 3 / 5

Progress: 60%

Allow users to create any number of weekly tasks.

7. MONTHLY SCREEN

The Monthly screen must contain:

- Current month and year.
- Monthly objectives.
- Completion percentage.
- Completed objectives.
- Remaining objectives.
- Numerical target progress.
- Monthly history access.

Example:

Finish reading a book

Target: 1 book

Completed: 0 / 1

Allow users to create any number of monthly tasks.

8. TASK MANAGEMENT SYSTEM

Implement a reusable task creation and editing interface.

Task fields

Required

- Task name.

Optional

- Description.
- Priority: High, Medium, Low.
- Reminder date and time.
- Numerical target.
- Numerical unit.

Automatically generated

- Unique task ID.
- Creation timestamp.
- Modification timestamp.
- Task status.
- Display order.

Task types

Type A: Checkbox task

Example:

Task: Read a chapter.

Behaviour:

- User taps the checkbox.
- Task becomes completed.
- Completion timestamp is recorded.
- Progress statistics update.
- User can undo completion.

Type B: Numerical target task

Example:

Task: Read.

Target: 60 minutes.

Current progress: 35 minutes.

Remaining: 25 minutes.

Completion percentage: 58.33%.

Provide controls to:

- Increase progress.
- Decrease progress.
- Enter a custom numerical value.
- Edit the target.
- View progress.

Numerical targets must support units such as:

- Minutes.
- Hours.
- Sessions.
- Pages.
- Repetitions.
- Custom units.

Use decimal-capable numeric values where appropriate.

Never allow negative progress.

If the target changes, recalculate the progress percentage without deleting previous progress entries.

Define completion as reaching or exceeding the target.

Prevent accidental double-counting through clear progress-entry interactions.

Task editing

Users must be able to:

- Rename tasks.
- Change descriptions.
- Change priorities.
- Change numerical targets.
- Change units.
- Modify reminders.
- Reorder tasks.
- Archive or delete tasks.

Deleting or archiving a task must not destroy historical records.

9. DAILY, WEEKLY AND MONTHLY PERIOD MANAGEMENT

This is one of the most important parts of the application.

Implement three independent task schedules.

Period definitions

Daily:

- One calendar day.
- Based on the device's local timezone.

Weekly:

- Monday through Sunday.
- Clearly display the date range.
- Use the device's local timezone.

Monthly:

- First calendar day through last calendar day of the month.

Fresh Start behaviour

When a new period begins:

1. Previous period is closed.
2. Previous task records are retained.
3. Previous completion information remains accessible.
4. New period starts with fresh task instances.
5. No unfinished task is automatically carried forward.

Unfinished tasks remain in historical records.

Users may manually recreate tasks whenever they want.

Recurring task definitions

Implement reusable task definitions for the corresponding period.

For example:

A daily task called "Read for one hour" should appear in each new daily period until the user archives or deletes its recurring definition.

A weekly task called "Gym" should generate a fresh weekly instance each week.

A monthly task called "Finish a book" should generate a fresh monthly instance each month.

When a task is archived, stop generating future instances.

Do not recreate tasks that the user has deleted or archived.

Historical task naming

Preserve historical task names.

Example:

December 1–10: Read philosophy.

December 11 onwards: Read books.

Previous records must continue displaying "Read philosophy".

New records must display "Read books".

Implement immutable historical snapshots or an equivalent versioned task-definition mechanism.

Editing an active task must never rewrite previous historical records.

Period boundary handling

The application must:

- Detect new periods correctly.
- Handle application restarts.
- Handle device restarts.
- Handle timezone changes.
- Handle daylight-saving changes where applicable.
- Avoid duplicate period instances.
- Never accidentally erase previous records.

Use database transactions when creating new period instances.

Do not depend exclusively on a background timer to initialize periods.

Reconcile the current period whenever the app starts or resumes.

10. PROGRESS AND ANALYTICS

Build a visual statistics system.

Daily statistics

- Completed tasks.
- Total tasks.
- Completion percentage.
- Numerical target achievement.

Weekly statistics

- Weekly completion percentage.
- Total tasks completed.
- Numerical targets achieved.
- Daily consistency chart.

Monthly statistics

- Monthly completion percentage.
- Completed objectives.
- Unfinished objectives.
- Historical comparison.
- Numerical target achievement.

Visualizations

Include:

- Circular progress indicators.
- Linear progress bars.
- Weekly bar chart.
- Monthly trend chart.
- Completion history calendar.

Use a maintained Compose-compatible chart library or custom Compose Canvas charts.

Do not hardcode chart values.

All visualizations must use actual local database records.

Statistics rules

Checkbox completion rate:

Completed checkbox tasks / Total checkbox tasks × 100.

Numerical achievement:

Sum of valid recorded progress / Sum of applicable targets × 100, capped at 100% for display.

Show numerical and checkbox progress separately when combining them would be misleading.

An empty period should display an empty state, not 100% completion.

Do not treat missed days as completed or invent task records for periods in which no task existed.

Streaks

A consistency streak may be displayed as an optional informational statistic.

Do not make streaks the main purpose of the application.

Missing a day must never erase historical achievements.

11. CALENDAR AND HISTORY

Build a historical record system.

Daily history

Users can:

- Navigate to previous dates.
- Select a date on a calendar.
- View tasks from that date.
- View completed tasks.
- View unfinished tasks.
- View numerical progress.
- View completion percentage.

Weekly history

Users can:

- Navigate between previous weeks.
- See weekly task records.
- Review completed targets.
- Review unfinished targets.

Monthly history

Users can:

- Navigate between previous months.
- View completed objectives.
- View unfinished objectives.
- Review monthly statistics.

Historical screens must be read-only for past periods by default.

Do not silently rewrite old records when users modify current task definitions.

12. REMINDER SYSTEM

Implement manually configured task reminders only.

Users can optionally assign a date and time to individual tasks.

Requirements:

- Notification permission handling.
- Schedule reminders locally.
- Cancel reminders when tasks are deleted or reminders are removed.
- Reschedule when reminder times change.
- Handle device restart.
- Handle timezone changes.
- Avoid duplicate notifications.
- Respect notification permission denial.

Use Android AlarmManager where appropriate for user-requested scheduled reminders. Prefer non-exact alarms when exact timing is unnecessary. Request exact-alarm access only if genuinely needed and justified.

Do not create automatic recurring reminders unless the user explicitly configures them.

Do not generate:

- Daily motivational notifications.
- Weekly reports.
- Monthly reports.
- Automatic task reminders.

13. DATABASE ARCHITECTURE

Use Room Database.

Implement a robust relational schema.

Suggested entities:

TaskDefinitionEntity

Fields:

- id: String
- periodType: DAILY / WEEKLY / MONTHLY
- title: String
- description: String?
- trackingType: CHECKBOX / NUMERICAL
- targetValue: Double?
- unit: String?
- priority: HIGH / MEDIUM / LOW / NONE
- isArchived: Boolean
- displayOrder: Int
- createdAt: Long
- updatedAt: Long

PeriodEntity

Fields:

- id: String
- periodType: DAILY / WEEKLY / MONTHLY
- startDate: String
- endDate: String
- timezoneId: String
- createdAt: Long

Add a unique database constraint on the period identity and period type.

TaskRecordEntity

Fields:

- id: String
- taskDefinitionId: String
- periodId: String
- taskNameSnapshot: String
- descriptionSnapshot: String?
- trackingTypeSnapshot: String
- targetSnapshot: Double?
- unitSnapshot: String?
- prioritySnapshot: String?
- status: String
- createdAt: Long
- completedAt: Long?

Historical task names and snapshots must remain stable.

CompletionEntity

Fields:

- id: String
- taskRecordId: String
- completedAt: Long
- isCompleted: Boolean

Use a unique record relationship and ensure undo operations are handled correctly.

TargetProgressEntity

Fields:

- id: String
- taskRecordId: String
- amount: Double
- recordedAt: Long
- note: String?

Support multiple progress entries for a numerical task.

ReminderEntity

Fields:

- id: String
- taskRecordId: String
- triggerAt: Long
- enabled: Boolean
- notificationId: Int

AppSettingsEntity

Store:

- Theme settings.
- User preferences.
- Calendar preferences.
- Any required UI settings.

You may refine this schema when implementing, but preserve all required behaviours.

Use database indexes and foreign-key constraints where appropriate.

Use Room migrations. Never use destructive migrations for production data.

14. APPLICATION ARCHITECTURE

Use Clean Architecture with MVVM.

Presentation layer

- Jetpack Compose screens.
- Reusable UI components.
- ViewModels.
- UI state models.
- Navigation.

Domain layer

- Business models.
- Repository interfaces.
- Use cases.
- Period calculation logic.
- Progress calculation logic.

Data layer

- Room database.
- DAOs.
- Database entities.
- Repository implementations.
- Backup serialization.
- DataStore preferences.

Background services

- Reminder scheduling.
- Boot-time reminder restoration.
- Period reconciliation.

Use:

- Kotlin Coroutines.
- StateFlow.
- Flow.
- Dependency injection with Hilt or a similarly maintainable approach.

Keep business logic outside Compose screens.

Do not place database queries directly inside composables.

15. BACKUP AND RESTORE

Implement manual JSON backup and restore.

Export

Use Android Storage Access Framework.

The user should be able to choose a location and filename.

Suggested filename:

personal_productivity_backup_YYYY_MM_DD.json

Export:

- Task definitions.
- Periods.
- Historical records.
- Completion information.
- Numerical progress.
- Reminder settings.
- App preferences.

Include:

- Backup schema version.
- Export timestamp.
- Application version.

Import

Allow users to select an existing JSON backup file.

Validate:

- JSON structure.
- Schema version.
- Required fields.
- IDs.
- Numeric values.
- Relationships.
- Date validity.

Do not accept malformed backups.

Restore behaviour

Present a clear choice each time:

A. Replace all existing application data.

B. Merge backup data with existing application data.

For merge:

- Use stable IDs.
- Avoid duplicate records.
- Define conflict resolution.
- Preserve historical snapshots.
- Never silently overwrite newer user records.

Perform restore inside a safe database transaction.

If restoration fails, roll back the operation and preserve the original data.

Provide clear confirmation before replacing existing data.

Backup files are intentionally unencrypted. Inform the user that anyone who obtains the file may be able to read its contents.

16. SETTINGS SCREEN

Provide a simple settings screen containing:

- Theme preferences (dark mode as default).
- Backup and restore.
- Application information.
- Database information.
- Notification permission status.
- Privacy information.
- Data-management options.

Do not add account management, cloud synchronization or login.

17. OFFLINE AND PRIVACY REQUIREMENTS

The application must function without internet access.

Do not implement:

- Remote authentication.
- Firebase dependency for core functionality.
- Cloud database.
- Remote analytics.
- Advertising.
- Online AI features.
- External user accounts.

Do not request INTERNET permission unless an essential, explicitly approved feature requires it.

All task information must remain on the device.

18. TESTING REQUIREMENTS

Write meaningful automated tests.

Unit tests

- Task creation.
- Task editing.
- Task deletion.
- Checkbox completion.
- Checkbox undo.
- Numerical progress.
- Target calculation.
- Completion percentage.
- Historical snapshots.
- Task renaming.
- Archiving.
- Period calculation.
- Fresh-start behaviour.
- Duplicate-period prevention.

Database tests

- Insert.
- Update.
- Delete.
- Foreign-key integrity.
- Historical preservation.
- Room migrations.
- Transaction rollback.
- Backup restoration.

Date and period tests

Test:

- Day transitions.
- Monday-to-Sunday weekly boundaries.
- Month transitions.
- December-to-January transitions.
- Leap years.
- Timezone changes.
- Application restart after a period boundary.

UI tests

- Main navigation.
- Empty states.
- Task creation.
- Task editing.
- Completion interactions.
- Numerical progress entry.
- History navigation.
- Backup and restore screens.

Offline tests

Disable internet connectivity and verify every core feature continues to work.

19. PERFORMANCE AND QUALITY

Requirements:

- Fast application launch.
- Smooth scrolling.
- Responsive task interactions.
- No unnecessary recompositions.
- Efficient database queries.
- Proper state restoration.
- Stable navigation.
- No crashes during period changes.
- No data loss after application restart.

Use pagination or lazy lists if history grows substantially.

Avoid unnecessary dependencies.

Keep dependencies current and mutually compatible. Document selected versions.

20. DEVELOPMENT WORKFLOW

Follow this implementation sequence.

Phase 1: Project foundation

- Inspect existing environment.
- Configure Android project.
- Configure Gradle.
- Configure dependencies.
- Implement theme.
- Implement navigation.
- Configure Room.

Phase 2: Task management

- Task creation.
- Task editing.
- Task deletion and archiving.
- Checkbox completion.
- Numerical targets.
- Task reordering.

Phase 3: Period management

- Daily cycles.
- Weekly cycles.
- Monthly cycles.
- Automatic period initialization.
- Fresh-start logic.
- Historical snapshots.

Phase 4: Statistics and history

- Progress calculations.
- Charts.
- Calendar.
- Historical navigation.
- Completion summaries.

Phase 5: Reminders and backup

- Reminder scheduling.
- Notification handling.
- JSON export.
- JSON import.
- Replace and merge restoration.

Phase 6: Testing and release

- Automated testing.
- Offline testing.
- Performance checks.
- UI polish.
- Database migration validation.
- APK generation.

After each phase:

1. Build the application.
2. Run relevant tests.
3. Fix compilation errors.
4. Fix functional defects.
5. Document completed functionality.
6. Continue only when the phase is stable.

21. IMPORTANT DEVELOPMENT RULES

1. Do not deliver a static mockup instead of a working application.
2. D