package com.rithik.ironpath

import android.content.Context
import com.rithik.ironpath.data.db.IronPathDatabase
import com.rithik.ironpath.data.prefs.SettingsStore
import com.rithik.ironpath.data.repo.*
import com.rithik.ironpath.ui.illustration.PoseLibrary
import com.rithik.ironpath.work.RestTimerScheduler

/**
 * Manual dependency injection: one place that builds the database, settings store and repositories.
 * Tests construct their own container with an in-memory database and a fixed clock.
 */
class AppContainer(
    context: Context,
    val db: IronPathDatabase = IronPathDatabase.build(context),
    val time: TimeSource = TimeSource.SYSTEM
) {
    val settings = SettingsStore(context)
    val programs = ProgramRepository(db, time)
    val profiles = ProfileRepository(db, programs, settings, time)
    val exercises = ExerciseRepository(db, settings) { PoseLibrary.faultCaption(it) }
    val workouts = WorkoutRepository(db, programs, time)
    val nutrition = NutritionRepository(db, settings, time)
    val recovery = RecoveryRepository(db, time)
    val body = BodyRepository(db, profiles, time)
    val backup = BackupRepository(db, settings, time)
    val restTimer = RestTimerScheduler(context)
    val coordinator = TrainingCoordinator(profiles, programs, workouts, recovery, settings, time)

    suspend fun seed() {
        exercises.seedIfNeeded()
        nutrition.seedIfNeeded()
    }
}
