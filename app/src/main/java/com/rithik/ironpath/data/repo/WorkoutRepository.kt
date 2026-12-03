package com.rithik.ironpath.data.repo

import androidx.room.withTransaction
import com.rithik.ironpath.data.db.*
import com.rithik.ironpath.domain.catalog.ExerciseCatalog
import com.rithik.ironpath.domain.model.UserProfile
import com.rithik.ironpath.domain.program.ProgramGenerator
import com.rithik.ironpath.domain.program.SessionExercisePlan
import com.rithik.ironpath.domain.program.SessionPlanner
import com.rithik.ironpath.domain.program.SlotRole
import com.rithik.ironpath.domain.program.Technique
import com.rithik.ironpath.domain.program.WeekPlan
import com.rithik.ironpath.domain.progression.*
import com.rithik.ironpath.domain.recovery.ReadinessLevel
import com.rithik.ironpath.domain.workout.Warmups
import kotlinx.coroutines.flow.Flow

data class FinishResult(
    val sessionId: Long,
    val status: SessionStatus,
    val records: List<PersonalRecordEntity>,
    val activeMinutes: Int,
    val tonnageKg: Double,
    val completedSets: Int,
    val plannedSets: Int
)

class WorkoutRepository(
    private val db: IronPathDatabase,
    private val programs: ProgramRepository,
    private val time: TimeSource
) {
    private val dao = db.workoutDao()
    private val exDao = db.exerciseDao()

    val openSession: Flow<WorkoutSessionEntity?> = dao.observeOpenSession()
    val history: Flow<List<WorkoutSessionEntity>> = dao.observeHistory()
    val completedSets: Flow<List<CompletedSetRow>> = dao.observeCompletedSets()
    val records: Flow<List<PersonalRecordEntity>> = dao.observeRecords()

    fun observeSession(id: Long) = dao.observeSession(id)
    fun observeExercises(id: Long) = dao.observeExercises(id)
    fun observeSets(id: Long) = dao.observeSets(id)
    suspend fun openSessionNow(): WorkoutSessionEntity? = dao.openSession()
    suspend fun sessionHistory(): List<WorkoutSessionEntity> = dao.history()
    suspend fun sessionDetail(id: Long) = Triple(dao.session(id), dao.exercises(id), dao.sets(id))

    /** Last [sessions] logged performances of an exercise, most recent first. */
    suspend fun performanceHistory(exerciseId: String, sessions: Int = 3): List<ExercisePerformance> =
        dao.history(exerciseId, sessions).groupBy { it.sessionExerciseId }.values.map { rows ->
            val r = rows.first()
            ExercisePerformance(
                epochDay = r.epochDay, targetReps = r.repsMin..r.repsMax, targetSets = r.targetSets, targetRir = r.targetRir,
                sets = rows.filter { it.setId != null }.map {
                    LoggedSet(it.weightKg ?: 0.0, it.reps ?: 0, it.rir, completed = it.completed == true, isWarmup = it.isWarmup == true)
                },
                controlled = r.controlled, painReported = r.painReported
            )
        }

    /** Creates a workout from the program, the progression engine and today's readiness. Saved immediately. */
    suspend fun start(
        profile: UserProfile,
        slot: Int,
        absoluteWeek: Int,
        readiness: ReadinessLevel?,
        readinessScore: Int?,
        deloadOverride: Boolean
    ): Long {
        val active = programs.active() ?: error("No active program")
        dao.openSession()?.let { return it.id } // never run two sessions at once
        val plan = SessionPlanner.plan(active.program, absoluteWeek, slot, readiness, deloadOverride)
        val today = time.today().toEpochDay()
        val prepared = plan.exercises.map { it to recommendationFor(it, profile, plan.week.plan, readiness) }
        val duration = ProgramGenerator.durationOf(active.program.blocks[plan.week.blockIndex].days.first { it.slot == slot }.exercises)
        return db.withTransaction {
            val sessionId = dao.insertSession(
                WorkoutSessionEntity(
                    programId = active.entity.id, slot = slot, absoluteWeek = absoluteWeek, blockIndex = plan.week.blockIndex,
                    weekInBlock = plan.week.weekInBlock, dayName = plan.dayName, focus = plan.focus, epochDay = today,
                    startedAtMs = time.now(), endedAtMs = null, status = SessionStatus.ACTIVE.name, pausedTotalMs = 0,
                    pauseStartedAtMs = null, currentExerciseIndex = 0, restEndsAtMs = null, restTotalSeconds = 0,
                    readinessScore = readinessScore, isDeload = plan.week.plan.isDeload,
                    notes = plan.adjustments.joinToString("\n"), estimatedMinutes = duration.totalMinutes
                )
            )
            prepared.forEachIndexed { i, (p, rec) ->
                val seId = dao.insertExercise(p.toSessionExercise(sessionId, i, rec))
                dao.insertSets(buildSets(sessionId, seId, p.exerciseId, rec.sets, p.role, p.technique, rec.weightKg, today))
            }
            sessionId
        }
    }

    private suspend fun recommendationFor(p: SessionExercisePlan, profile: UserProfile, week: WeekPlan, readiness: ReadinessLevel?): Recommendation {
        val ex = ExerciseCatalog[p.exerciseId]
        val rule = exDao.rule(p.exerciseId)
        val reps = if (rule?.repsMin != null && rule.repsMax != null && rule.repsMax >= rule.repsMin) rule.repsMin..rule.repsMax else p.reps
        val history = performanceHistory(p.exerciseId)
        val est = if (history.isEmpty()) StartingWeightEstimator.estimate(ex, profile, reps, p.targetRir) else null
        val rec = ProgressionEngine.recommend(
            ProgressionEngine.Input(ex, reps, p.sets, p.targetRir, week, history, readiness, est, rule?.incrementKg)
        )
        // Deload weeks without any history still start light.
        return if (history.isEmpty() && week.isDeload && rec.weightKg != null) rec.copy(weightKg = Loads.roundDown(ex, rec.weightKg!! * week.loadFactor)) else rec
    }

    private fun SessionExercisePlan.toSessionExercise(sessionId: Long, position: Int, rec: Recommendation) = SessionExerciseEntity(
        sessionId = sessionId, position = position, exerciseId = exerciseId, originalExerciseId = originalExerciseId,
        targetSets = rec.sets, repsMin = rec.reps.first, repsMax = rec.reps.last, targetRir = rec.targetRir,
        restSeconds = restSeconds, role = role.name, technique = technique.name, tempo = tempo.label,
        recommendedWeightKg = rec.weightKg, recommendationAction = rec.action.name, recommendationText = rec.explanation,
        status = ExerciseStatus.PENDING.name, controlled = true, painReported = false, note = note
    )

    private fun buildSets(
        sessionId: Long, seId: Long, exerciseId: String, sets: Int, role: SlotRole, technique: Technique, weight: Double?, epochDay: Long
    ): List<WorkoutSetEntity> {
        val ex = ExerciseCatalog[exerciseId]
        val warm = Warmups.sets(ex, role, weight).mapIndexed { i, w ->
            WorkoutSetEntity(sessionExerciseId = seId, sessionId = sessionId, exerciseId = exerciseId, setIndex = i, isWarmup = true,
                targetWeightKg = w.weightKg, weightKg = w.weightKg, reps = w.reps, rir = null, completed = false, completedAtMs = null, epochDay = epochDay)
        }
        val working = (0 until sets).map { i ->
            val target = when {
                weight == null -> null
                technique == Technique.TOP_SET_BACKOFF && i > 0 -> Loads.roundDown(ex, weight * 0.9)
                else -> weight
            }
            WorkoutSetEntity(sessionExerciseId = seId, sessionId = sessionId, exerciseId = exerciseId, setIndex = i, isWarmup = false,
                targetWeightKg = target, weightKg = target, reps = null, rir = null, completed = false, completedAtMs = null, epochDay = epochDay)
        }
        return warm + working
    }

    suspend fun completeSet(setId: Long, weightKg: Double?, reps: Int, rir: Int?) {
        val set = dao.set(setId) ?: return
        val se = dao.exercise(set.sessionExerciseId) ?: return
        val session = dao.session(set.sessionId) ?: return
        db.withTransaction {
            dao.updateSet(set.copy(weightKg = weightKg, reps = reps, rir = rir, completed = true, completedAtMs = time.now()))
            val restSec = if (set.isWarmup) 45 else se.restSeconds
            val sets = dao.sets(session.id).filter { it.sessionExerciseId == se.id && !it.isWarmup }
            val allDone = sets.all { it.completed || it.id == setId }
            var current = session.currentExerciseIndex
            if (allDone) {
                dao.updateExercise(se.copy(status = ExerciseStatus.DONE.name))
                current = nextPending(session.id, se.position)
            }
            dao.updateSession(session.copy(restEndsAtMs = time.now() + restSec * 1000L, restTotalSeconds = restSec, currentExerciseIndex = current))
        }
    }

    suspend fun undoSet(setId: Long) {
        val set = dao.set(setId) ?: return
        val se = dao.exercise(set.sessionExerciseId) ?: return
        db.withTransaction {
            dao.updateSet(set.copy(completed = false, completedAtMs = null))
            if (se.status == ExerciseStatus.DONE.name) dao.updateExercise(se.copy(status = ExerciseStatus.PENDING.name))
        }
    }

    suspend fun updateSetValues(setId: Long, weightKg: Double?, reps: Int?, rir: Int?) {
        val set = dao.set(setId) ?: return
        dao.updateSet(set.copy(weightKg = weightKg, reps = reps, rir = rir))
    }

    suspend fun addSet(sessionExerciseId: Long) {
        val se = dao.exercise(sessionExerciseId) ?: return
        val existing = dao.sets(se.sessionId).filter { it.sessionExerciseId == se.id && !it.isWarmup }
        val last = existing.maxByOrNull { it.setIndex }
        db.withTransaction {
            dao.insertSet(
                WorkoutSetEntity(sessionExerciseId = se.id, sessionId = se.sessionId, exerciseId = se.exerciseId,
                    setIndex = (last?.setIndex ?: -1) + 1, isWarmup = false, targetWeightKg = last?.targetWeightKg,
                    weightKg = last?.weightKg ?: last?.targetWeightKg, reps = null, rir = null, completed = false,
                    completedAtMs = null, epochDay = last?.epochDay ?: time.today().toEpochDay())
            )
            if (se.status == ExerciseStatus.DONE.name) dao.updateExercise(se.copy(status = ExerciseStatus.PENDING.name))
        }
    }

    suspend fun removeSet(setId: Long) {
        val set = dao.set(setId) ?: return
        if (set.completed) return
        dao.deleteSet(setId)
    }

    suspend fun setFlags(sessionExerciseId: Long, controlled: Boolean, pain: Boolean) {
        val se = dao.exercise(sessionExerciseId) ?: return
        dao.updateExercise(se.copy(controlled = controlled, painReported = pain))
    }

    suspend fun skipExercise(sessionExerciseId: Long) {
        val se = dao.exercise(sessionExerciseId) ?: return
        val session = dao.session(se.sessionId) ?: return
        db.withTransaction {
            dao.updateExercise(se.copy(status = ExerciseStatus.SKIPPED.name))
            dao.updateSession(session.copy(currentExerciseIndex = nextPending(session.id, se.position)))
        }
    }

    suspend fun unskipExercise(sessionExerciseId: Long) {
        val se = dao.exercise(sessionExerciseId) ?: return
        dao.updateExercise(se.copy(status = ExerciseStatus.PENDING.name))
    }

    suspend fun goToExercise(sessionId: Long, index: Int) {
        val s = dao.session(sessionId) ?: return
        dao.updateSession(s.copy(currentExerciseIndex = index))
    }

    /** Swaps an exercise inside the running session (and optionally in the program for future weeks). */
    suspend fun substitute(sessionExerciseId: Long, newExerciseId: String, profile: UserProfile, permanent: Boolean) {
        val se = dao.exercise(sessionExerciseId) ?: return
        val session = dao.session(se.sessionId) ?: return
        val active = programs.active() ?: return
        val newEx = ExerciseCatalog[newExerciseId]
        val oldEx = ExerciseCatalog[se.exerciseId]
        val reps = if (newEx.timed != oldEx.timed) newEx.recommendedReps else se.repsMin..se.repsMax
        val week = active.program.blocks[session.blockIndex].weeks[session.weekInBlock]
        val plan = SessionExercisePlan(
            exerciseId = newExerciseId, originalExerciseId = se.originalExerciseId ?: se.exerciseId, sets = se.targetSets,
            reps = reps, targetRir = se.targetRir, restSeconds = se.restSeconds, role = enumOr(se.role, SlotRole.ACCESSORY),
            technique = enumOr(se.technique, Technique.STRAIGHT), tempo = com.rithik.ironpath.domain.program.Tempo.STANDARD,
            loadFactor = week.loadFactor, note = "Replaces ${oldEx.name}."
        )
        val rec = recommendationFor(plan, profile, week, null)
        db.withTransaction {
            dao.deleteSetsFor(se.id)
            dao.updateExercise(
                plan.toSessionExercise(se.sessionId, se.position, rec).copy(id = se.id, tempo = se.tempo)
            )
            dao.insertSets(buildSets(se.sessionId, se.id, newExerciseId, rec.sets, plan.role, plan.technique, rec.weightKg, session.epochDay))
        }
        if (permanent) {
            active.plannedIds[Triple(session.blockIndex, session.slot, se.position)]?.let {
                programs.swapPermanently(it, newExerciseId, "Replaces ${oldEx.name} (your choice).")
            }
        }
    }

    suspend fun pause(sessionId: Long) {
        val s = dao.session(sessionId) ?: return
        if (s.status == SessionStatus.PAUSED.name) return
        dao.updateSession(s.copy(status = SessionStatus.PAUSED.name, pauseStartedAtMs = time.now(), restEndsAtMs = null))
    }

    suspend fun resume(sessionId: Long) {
        val s = dao.session(sessionId) ?: return
        if (s.status != SessionStatus.PAUSED.name) return
        val paused = s.pauseStartedAtMs?.let { time.now() - it } ?: 0L
        dao.updateSession(s.copy(status = SessionStatus.ACTIVE.name, pauseStartedAtMs = null, pausedTotalMs = s.pausedTotalMs + paused))
    }

    suspend fun startRest(sessionId: Long, seconds: Int) {
        val s = dao.session(sessionId) ?: return
        dao.updateSession(s.copy(restEndsAtMs = time.now() + seconds * 1000L, restTotalSeconds = seconds))
    }

    suspend fun adjustRest(sessionId: Long, deltaSeconds: Int) {
        val s = dao.session(sessionId) ?: return
        val end = s.restEndsAtMs ?: return
        val newEnd = maxOf(time.now(), end + deltaSeconds * 1000L)
        dao.updateSession(s.copy(restEndsAtMs = newEnd, restTotalSeconds = (s.restTotalSeconds + deltaSeconds).coerceAtLeast(0)))
    }

    suspend fun skipRest(sessionId: Long) {
        val s = dao.session(sessionId) ?: return
        dao.updateSession(s.copy(restEndsAtMs = null))
    }

    fun activeMillis(s: WorkoutSessionEntity, now: Long = time.now()): Long {
        val end = s.endedAtMs ?: now
        val pausedNow = if (s.status == SessionStatus.PAUSED.name) s.pauseStartedAtMs?.let { now - it } ?: 0L else 0L
        return (end - s.startedAtMs - s.pausedTotalMs - pausedNow).coerceAtLeast(0)
    }

    /**
     * Ends the session. It is only COMPLETED when every prescribed working set was completed and nothing was skipped;
     * otherwise it is saved as INCOMPLETE (never shown as completed).
     */
    suspend fun finish(sessionId: Long): FinishResult {
        val s0 = dao.session(sessionId) ?: error("Unknown session")
        if (s0.status == SessionStatus.PAUSED.name) resume(sessionId)
        val s = dao.session(sessionId)!!
        val exercises = dao.exercises(sessionId)
        val sets = dao.sets(sessionId)
        val working = sets.filter { !it.isWarmup }
        val skipped = exercises.any { it.status == ExerciseStatus.SKIPPED.name }
        val allSetsDone = working.isNotEmpty() && working.all { it.completed }
        val status = if (allSetsDone && !skipped) SessionStatus.COMPLETED else SessionStatus.INCOMPLETE
        val now = time.now()
        val records = mutableListOf<PersonalRecordEntity>()
        db.withTransaction {
            for (se in exercises) {
                val done = working.filter { it.sessionExerciseId == se.id && it.completed }
                if (done.isNotEmpty() && se.status != ExerciseStatus.SKIPPED.name) {
                    if (se.status != ExerciseStatus.DONE.name) dao.updateExercise(se.copy(status = ExerciseStatus.DONE.name))
                    val best = dao.bestRecords(se.exerciseId).associate { enumOr(it.type, PrType.HEAVIEST_WEIGHT) to it.value }
                    val hits = PersonalRecords.detect(done.map { LoggedSet(it.weightKg ?: 0.0, it.reps ?: 0, it.rir) }, best)
                    records += hits.map { PersonalRecordEntity(exerciseId = se.exerciseId, type = it.type.name, value = it.value, weightKg = it.weightKg, reps = it.reps, epochDay = s.epochDay, sessionId = sessionId) }
                }
            }
            if (records.isNotEmpty()) dao.insertRecords(records)
            dao.updateSession(s.copy(status = status.name, endedAtMs = now, restEndsAtMs = null))
        }
        val tonnage = working.filter { it.completed }.sumOf { (it.weightKg ?: 0.0) * (it.reps ?: 0) }
        return FinishResult(sessionId, status, records, (activeMillis(s.copy(endedAtMs = now)) / 60000L).toInt(),
            tonnage, working.count { it.completed }, working.size)
    }

    /** Deletes an open session that the user decided not to keep. */
    suspend fun discard(sessionId: Long) {
        db.withTransaction {
            val s = dao.session(sessionId) ?: return@withTransaction
            if (s.status == SessionStatus.ACTIVE.name || s.status == SessionStatus.PAUSED.name) dao.deleteSession(s.id)
        }
    }

    private suspend fun nextPending(sessionId: Long, fromPosition: Int): Int {
        val list = dao.exercises(sessionId)
        val after = list.filter { it.position > fromPosition && it.status == ExerciseStatus.PENDING.name }.minByOrNull { it.position }
        val any = after ?: list.filter { it.status == ExerciseStatus.PENDING.name }.minByOrNull { it.position }
        return any?.position ?: fromPosition
    }
}
