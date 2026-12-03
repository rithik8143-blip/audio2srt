package com.rithik.ironpath

import android.content.Context
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.rithik.ironpath.data.db.*
import com.rithik.ironpath.data.repo.FixedTimeSource
import com.rithik.ironpath.domain.catalog.ExerciseCatalog
import com.rithik.ironpath.domain.model.*
import com.rithik.ironpath.domain.program.Technique
import com.rithik.ironpath.domain.progression.ProgressionAction
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.After
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.annotation.Config
import java.io.File
import java.time.LocalDate

/** Database, repository and offline behaviour tests. Everything here runs without any network access. */
@RunWith(AndroidJUnit4::class)
@Config(sdk = [34])
class RepositoryTest {
    private lateinit var context: Context
    private lateinit var db: IronPathDatabase
    private lateinit var c: AppContainer
    // Thursday 3 Dec 2026 – a training day with the default Mon–Fri schedule.
    private val time = FixedTimeSource(1_796_256_000_000L, LocalDate.of(2026, 12, 3))

    private fun profile(level: TrainingLevel = TrainingLevel.BEGINNER) = UserProfile(
        name = "Test", age = 28, sex = Sex.MALE, heightCm = 175.0, weightKg = 72.0, objective = Objective.HYPERTROPHY,
        level = level, experienceMonths = 12
    )

    @Before
    fun setUp() = runBlocking {
        context = ApplicationProvider.getApplicationContext()
        db = Room.inMemoryDatabaseBuilder(context, IronPathDatabase::class.java).allowMainThreadQueries().build()
        c = AppContainer(context, db, time)
        c.settings.setSeededExerciseVersion(0)
        c.settings.setSeededFoods(false)
        c.seed()
    }

    @After
    fun tearDown() { db.close() }

    @Test
    fun seedingStoresTheFullExerciseLibraryAndFoods() = runBlocking {
        assertEquals(ExerciseCatalog.all.size, db.exerciseDao().count())
        val detail = c.exercises.detail("barbell_bench_press")!!
        assertTrue(detail.instructions[InstructionType.STEP]!!.size >= 3)
        assertTrue(detail.instructions[InstructionType.MISTAKE]!!.isNotEmpty())
        assertEquals(5, detail.illustrations.size)
        assertTrue(detail.illustrations[IllustrationKind.CORRECT_VS_INCORRECT]!!.available)
        // An exercise without a drawn fault pose must be stored as unavailable (placeholder), never faked.
        val noFault = ExerciseCatalog.all.first { !it.illustration.faultAvailable }
        assertFalse(c.exercises.detail(noFault.id)!!.illustrations[IllustrationKind.CORRECT_VS_INCORRECT]!!.available)
        assertTrue(c.nutrition.foods.first().any { it.id == "dal_cooked" })
    }

    @Test
    fun onboardingCreatesAPersistedFiveDayProgramForEachLevel() = runBlocking {
        for (level in TrainingLevel.entries) {
            c.profiles.completeOnboarding(profile(level), 4, "test")
            val active = c.programs.active()!!
            assertEquals(level, active.program.level)
            active.program.blocks.forEach { assertEquals(5, it.days.size) }
            assertTrue(c.settings.current().onboardingComplete)
        }
        // Only one program is active; older ones are kept as history.
        assertEquals(3, db.backupDao().programs().size)
        assertEquals(1, db.backupDao().programs().count { it.active })
    }

    @Test
    fun workoutIsSavedImmediatelyAndSurvivesARestart() = runBlocking {
        c.profiles.completeOnboarding(profile(), 3, "test")
        val plan = c.coordinator.dayPlan()!!
        assertEquals(3, plan.slot) // Thursday = Pull
        val id = c.coordinator.start(plan.slot!!)
        val sets = db.workoutDao().sets(id)
        val first = sets.first { !it.isWarmup }
        c.workouts.completeSet(first.id, first.targetWeightKg, 10, 2)
        assertNotNull(db.workoutDao().session(id)!!.restEndsAtMs)
        // Starting again must resume, not create a second session.
        assertEquals(id, c.coordinator.start(plan.slot!!))
        // Simulated process death: a new container on the same database finds the open session and the logged set.
        val again = AppContainer(context, db, time)
        val open = again.workouts.openSessionNow()!!
        assertEquals(id, open.id)
        assertTrue(db.workoutDao().set(first.id)!!.completed)
    }

    @Test
    fun incompleteWorkoutIsNeverMarkedCompleted() = runBlocking {
        c.profiles.completeOnboarding(profile(), 3, "test")
        val id = c.coordinator.start(c.coordinator.dayPlan()!!.slot!!)
        val working = db.workoutDao().sets(id).filter { !it.isWarmup }
        c.workouts.completeSet(working.first().id, 20.0, 10, 2)
        val r = c.workouts.finish(id)
        assertEquals(SessionStatus.INCOMPLETE, r.status)
        assertEquals(SessionStatus.INCOMPLETE.name, db.workoutDao().session(id)!!.status)
        assertNull(c.workouts.openSessionNow())
    }

    @Test
    fun fullWorkoutCompletionRecordsPrsAndDrivesProgression() = runBlocking {
        c.profiles.completeOnboarding(profile(), 3, "test")
        val slot = c.coordinator.dayPlan()!!.slot!!
        val id = c.coordinator.start(slot)
        val exercises = db.workoutDao().exercises(id)
        for (s in db.workoutDao().sets(id)) {
            val se = exercises.first { it.id == s.sessionExerciseId }
            c.workouts.completeSet(s.id, s.targetWeightKg ?: 0.0, if (s.isWarmup) (s.reps ?: 5) else se.repsMax, if (s.isWarmup) null else se.targetRir)
        }
        val r = c.workouts.finish(id)
        assertEquals(SessionStatus.COMPLETED, r.status)
        assertTrue("first session sets records", r.records.isNotEmpty())
        assertEquals(r.plannedSets, r.completedSets)
        // Next week the same day: loaded exercises that hit the top of the range with 2 RIR get a load increase.
        time.date = time.date.plusWeeks(1); time.nowMs += 7 * 86_400_000L
        val id2 = c.coordinator.start(slot)
        val next = db.workoutDao().exercises(id2)
        val loaded = next.filter { ExerciseCatalog[it.exerciseId].loadType.isExternallyLoaded && ExerciseCatalog[it.exerciseId].loadType != LoadType.WEIGHTED_BODYWEIGHT }
        assertTrue(loaded.isNotEmpty())
        loaded.forEach { assertEquals(it.exerciseId, ProgressionAction.INCREASE_LOAD.name, it.recommendationAction) }
    }

    @Test
    fun substitutionAndPermanentSwapUpdateTheProgram() = runBlocking {
        c.profiles.completeOnboarding(profile(), 3, "test")
        val slot = c.coordinator.dayPlan()!!.slot!!
        val id = c.coordinator.start(slot)
        val se = db.workoutDao().exercises(id).first()
        val p = c.profiles.get()!!
        val option = com.rithik.ironpath.domain.substitution.SubstitutionEngine.best(ExerciseCatalog[se.exerciseId], p.equipment, p.level, excludedIds = setOf(se.exerciseId))!!
        c.workouts.substitute(se.id, option.exercise.id, p, permanent = true)
        val updated = db.workoutDao().exercise(se.id)!!
        assertEquals(option.exercise.id, updated.exerciseId)
        assertEquals(se.exerciseId, updated.originalExerciseId)
        assertTrue(db.workoutDao().sets(id).any { it.sessionExerciseId == se.id })
        val program = c.programs.active()!!
        assertTrue(program.program.blocks[0].days.first { it.slot == slot }.exercises.any { it.exerciseId == option.exercise.id })
    }

    @Test
    fun topSetTechniqueCreatesLighterBackOffSets() = runBlocking {
        c.profiles.completeOnboarding(profile(TrainingLevel.ADVANCED).copy(objective = Objective.STRENGTH), 5, "test")
        // Strength block: Monday bench top set.
        time.date = LocalDate.of(2026, 11, 30)
        val id = c.coordinator.start(0)
        val se = db.workoutDao().exercises(id).first { it.technique == Technique.TOP_SET_BACKOFF.name }
        val w = db.workoutDao().sets(id).filter { it.sessionExerciseId == se.id && !it.isWarmup }.sortedBy { it.setIndex }
        assertTrue(w[1].targetWeightKg!! < w[0].targetWeightKg!!)
    }

    @Test
    fun pauseResumeAndRestTimerArePersisted() = runBlocking {
        c.profiles.completeOnboarding(profile(), 3, "test")
        val id = c.coordinator.start(c.coordinator.dayPlan()!!.slot!!)
        c.workouts.startRest(id, 90)
        assertEquals(time.nowMs + 90_000, db.workoutDao().session(id)!!.restEndsAtMs)
        c.workouts.adjustRest(id, 15)
        assertEquals(time.nowMs + 105_000, db.workoutDao().session(id)!!.restEndsAtMs)
        c.workouts.pause(id)
        time.nowMs += 60_000
        c.workouts.resume(id)
        val s = db.workoutDao().session(id)!!
        assertEquals(SessionStatus.ACTIVE.name, s.status)
        assertEquals(60_000, s.pausedTotalMs)
        assertEquals(0, c.workouts.activeMillis(s, time.nowMs))
    }

    @Test
    fun backupExportAndRestoreRoundTrip() = runBlocking {
        c.profiles.completeOnboarding(profile(), 3, "test")
        val id = c.coordinator.start(c.coordinator.dayPlan()!!.slot!!)
        val s = db.workoutDao().sets(id).first { !it.isWarmup }
        c.workouts.completeSet(s.id, 25.0, 9, 2)
        c.workouts.finish(id)
        c.nutrition.log(time.date.toEpochDay(), MealType.LUNCH, com.rithik.ironpath.domain.nutrition.FoodDatabase.find("dal_cooked")!!, 150.0, "1 katori")
        c.recovery.save(com.rithik.ironpath.domain.recovery.RecoveryCheckIn(7.5, 4, 2, 4, 4))
        c.body.save(71.5, 80.0, null, null, null, null)
        val json = c.backup.export()

        // Wipe and restore into a fresh database.
        val db2 = Room.inMemoryDatabaseBuilder(context, IronPathDatabase::class.java).allowMainThreadQueries().build()
        val c2 = AppContainer(context, db2, time)
        val summary = c2.backup.restore(json)
        assertEquals(1, summary.sessions)
        assertEquals(db.backupDao().sets().size, db2.backupDao().sets().size)
        assertEquals(db.backupDao().nutrition(), db2.backupDao().nutrition())
        assertEquals(db.backupDao().recovery(), db2.backupDao().recovery())
        assertEquals(71.5, c2.profiles.get()!!.weightKg, 0.0)
        assertNotNull(c2.programs.active())
        // Invalid files are rejected without touching data.
        try { c2.backup.restore("{\"format\":\"something-else\"}"); fail("should reject") } catch (_: Exception) { }
        assertEquals(1, db2.backupDao().sessions().size)
        db2.close()
    }

    @Test
    fun fileDatabaseKeepsDataAcrossReopen() = runBlocking {
        val name = "reopen-test.db"
        context.deleteDatabase(name)
        val fileDb = Room.databaseBuilder(context, IronPathDatabase::class.java, name).allowMainThreadQueries().build()
        val c1 = AppContainer(context, fileDb, time)
        c1.profiles.completeOnboarding(profile(), 3, "test")
        val id = c1.coordinator.start(c1.coordinator.dayPlan()!!.slot!!)
        fileDb.close()
        val reopened = Room.databaseBuilder(context, IronPathDatabase::class.java, name).allowMainThreadQueries().build()
        assertEquals(id, reopened.workoutDao().openSession()!!.id)
        assertTrue(reopened.workoutDao().sets(id).isNotEmpty())
        reopened.close()
        assertTrue(File(context.getDatabasePath(name).path).exists())
    }
}
