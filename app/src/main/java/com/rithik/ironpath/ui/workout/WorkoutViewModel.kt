package com.rithik.ironpath.ui.workout

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.rithik.ironpath.AppContainer
import com.rithik.ironpath.data.db.*
import com.rithik.ironpath.data.repo.FinishResult
import com.rithik.ironpath.domain.catalog.ExerciseCatalog
import com.rithik.ironpath.domain.model.Exercise
import com.rithik.ironpath.domain.model.UserProfile
import com.rithik.ironpath.domain.progression.ExercisePerformance
import com.rithik.ironpath.domain.progression.Loads
import com.rithik.ironpath.domain.substitution.SubstitutionEngine
import com.rithik.ironpath.domain.substitution.SubstitutionOption
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch

data class ExerciseBlock(
    val entity: SessionExerciseEntity,
    val exercise: Exercise,
    val warmups: List<WorkoutSetEntity>,
    val working: List<WorkoutSetEntity>,
    val previous: ExercisePerformance?,
    val incrementKg: Double
) {
    val status: ExerciseStatus get() = enumOr(entity.status, ExerciseStatus.PENDING)
    val doneSets: Int get() = working.count { it.completed }
}

data class WorkoutUiState(
    val loading: Boolean = true,
    val session: WorkoutSessionEntity? = null,
    val blocks: List<ExerciseBlock> = emptyList(),
    val currentIndex: Int = 0,
    val nowMs: Long = System.currentTimeMillis(),
    val profile: UserProfile? = null
) {
    val current: ExerciseBlock? get() = blocks.firstOrNull { it.entity.position == currentIndex } ?: blocks.firstOrNull()
    val paused: Boolean get() = session?.status == SessionStatus.PAUSED.name
    val restRemainingSec: Long get() = session?.restEndsAtMs?.let { ((it - nowMs) / 1000L).coerceAtLeast(0) } ?: 0
    val resting: Boolean get() = session?.restEndsAtMs?.let { it > nowMs } == true
    val totalWorking: Int get() = blocks.sumOf { it.working.size }
    val completedWorking: Int get() = blocks.sumOf { it.doneSets }
    val isClosed: Boolean get() = session != null && session.status != SessionStatus.ACTIVE.name && session.status != SessionStatus.PAUSED.name
}

class WorkoutViewModel(private val c: AppContainer, private val sessionId: Long) : ViewModel() {
    private val previousCache = mutableMapOf<String, ExercisePerformance?>()
    private val ticker = flow { while (currentCoroutineContext().isActive) { emit(c.time.now()); delay(500) } }

    private val ruleCache = mutableMapOf<String, Double?>()

    private val data: Flow<WorkoutUiState> = combine(
        c.workouts.observeSession(sessionId), c.workouts.observeExercises(sessionId), c.workouts.observeSets(sessionId),
        c.profiles.profile
    ) { session, exercises, sets, profile ->
        val bySe = sets.groupBy { it.sessionExerciseId }
        val blocks = exercises.mapNotNull { se ->
            val ex = ExerciseCatalog.find(se.exerciseId) ?: return@mapNotNull null
            val list = bySe[se.id].orEmpty()
            val prev = previousCache.getOrPut(se.exerciseId) { c.workouts.performanceHistory(se.exerciseId, 1).firstOrNull() }
            val inc = ruleCache.getOrPut(se.exerciseId) { c.db.exerciseDao().rule(se.exerciseId)?.incrementKg }
            ExerciseBlock(se, ex, list.filter { it.isWarmup }.sortedBy { it.setIndex }, list.filter { !it.isWarmup }.sortedBy { it.setIndex },
                prev, inc ?: Loads.increment(ex).takeIf { it > 0 } ?: 1.0)
        }
        WorkoutUiState(false, session, blocks, session?.currentExerciseIndex ?: 0, c.time.now(), profile)
    }

    val state: StateFlow<WorkoutUiState> = combine(data, ticker) { d, now -> d.copy(nowMs = now) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), WorkoutUiState())

    private fun io(block: suspend () -> Unit) = viewModelScope.launch { block() }

    fun select(index: Int) = io { c.workouts.goToExercise(sessionId, index) }

    fun edit(set: WorkoutSetEntity, weight: Double?, reps: Int?, rir: Int?) = io { c.workouts.updateSetValues(set.id, weight, reps, rir) }

    fun complete(set: WorkoutSetEntity, weight: Double?, reps: Int, rir: Int?) = io {
        c.workouts.completeSet(set.id, weight, reps, rir)
        scheduleRestAlert()
    }

    fun undo(set: WorkoutSetEntity) = io { c.workouts.undoSet(set.id) }
    fun addSet(block: ExerciseBlock) = io { c.workouts.addSet(block.entity.id) }
    fun removeSet(set: WorkoutSetEntity) = io { c.workouts.removeSet(set.id) }
    fun flags(block: ExerciseBlock, controlled: Boolean, pain: Boolean) = io { c.workouts.setFlags(block.entity.id, controlled, pain) }
    fun skip(block: ExerciseBlock) = io { c.workouts.skipExercise(block.entity.id) }
    fun unskip(block: ExerciseBlock) = io { c.workouts.unskipExercise(block.entity.id) }

    fun startRest(seconds: Int) = io { c.workouts.startRest(sessionId, seconds); scheduleRestAlert() }
    fun adjustRest(delta: Int) = io { c.workouts.adjustRest(sessionId, delta); scheduleRestAlert() }
    fun skipRest() = io { c.workouts.skipRest(sessionId); c.restTimer.cancel() }

    fun pause() = io { c.workouts.pause(sessionId); c.restTimer.cancel() }
    fun resume() = io { c.workouts.resume(sessionId) }

    private suspend fun scheduleRestAlert() {
        val s = c.workouts.sessionDetail(sessionId).first ?: return
        val end = s.restEndsAtMs ?: return
        val next = c.workouts.sessionDetail(sessionId).second.firstOrNull { it.position == s.currentExerciseIndex }
        val label = next?.let { "Next: ${ExerciseCatalog.find(it.exerciseId)?.name ?: "next set"}" } ?: "Next set"
        c.restTimer.schedule(end, label)
    }

    fun substitutionOptions(block: ExerciseBlock): List<SubstitutionOption> {
        val p = state.value.profile ?: return emptyList()
        val usedToday = state.value.blocks.map { it.exercise.id }.toSet()
        return SubstitutionEngine.options(block.exercise, p.equipment, p.level, p.limitations, usedToday + p.excludedExerciseIds).take(8)
    }

    fun substitute(block: ExerciseBlock, newId: String, permanent: Boolean, markUnavailable: Boolean) = io {
        val p = c.profiles.get() ?: return@io
        previousCache.remove(newId)
        c.workouts.substitute(block.entity.id, newId, p, permanent)
        if (markUnavailable) {
            // Remember the missing equipment/exercise for future program generation without regenerating now.
            val e = c.profiles.entity() ?: return@io
            val ids = Csv.strings(e.unavailableExercisesCsv).toSet() + block.exercise.id
            c.db.profileDao().upsert(e.copy(unavailableExercisesCsv = Csv.ofStrings(ids), updatedAtMs = c.time.now()))
        }
    }

    fun finish(onDone: (FinishResult) -> Unit) = io {
        c.restTimer.cancel()
        onDone(c.workouts.finish(sessionId))
    }

    fun discard(onDone: () -> Unit) = io {
        c.restTimer.cancel()
        c.workouts.discard(sessionId)
        onDone()
    }

    fun elapsedSeconds(s: WorkoutUiState): Long = s.session?.let { c.workouts.activeMillis(it, s.nowMs) / 1000 } ?: 0
}
