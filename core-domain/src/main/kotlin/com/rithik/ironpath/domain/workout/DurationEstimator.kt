package com.rithik.ironpath.domain.workout

import com.rithik.ironpath.domain.model.Exercise
import com.rithik.ironpath.domain.model.ExerciseKind
import com.rithik.ironpath.domain.program.SlotRole
import com.rithik.ironpath.domain.program.Tempo
import kotlin.math.roundToInt

data class ExerciseTimeInput(
    val exercise: Exercise,
    val sets: Int,
    val reps: IntRange,
    val restSeconds: Int,
    val tempo: Tempo,
    val role: SlotRole
)

data class SessionDuration(
    val warmupMinutes: Int,
    val mainWorkMinutes: Int,
    val accessoryMinutes: Int,
    val cooldownMinutes: Int,
    val loggingMinutes: Int,
    val totalMinutes: Int
)

/**
 * Estimates realistic session length from sets, reps, tempo, rest, warm-up sets, exercise transitions and logging time.
 */
object DurationEstimator {
    const val GENERAL_WARMUP_MIN = 8
    const val COOLDOWN_MIN = 5
    const val TRANSITION_SEC = 60
    const val SETUP_PER_SET_SEC = 15
    const val SIDE_SWITCH_SEC = 10
    const val LOGGING_PER_SET_SEC = 10
    const val WARMUP_SET_SEC = 90

    /** Ramp-up sets before working sets: loaded main compounds get 3, loaded secondary compounds 1. */
    fun warmupSets(exercise: Exercise, role: SlotRole): Int {
        if (!exercise.loadType.isExternallyLoaded || exercise.kind != ExerciseKind.COMPOUND) return 0
        return when (role) {
            SlotRole.MAIN -> 3
            SlotRole.SECONDARY -> 1
            SlotRole.ACCESSORY -> 0
        }
    }

    fun secondsPerWorkingSet(exercise: Exercise, reps: IntRange, tempo: Tempo): Int {
        val mid = (reps.first + reps.last) / 2.0
        val work = if (exercise.timed) mid else mid * tempo.secondsPerRep
        val sides = if (exercise.unilateral) 2 else 1
        return (work * sides + SETUP_PER_SET_SEC + if (exercise.unilateral) SIDE_SWITCH_SEC else 0).roundToInt()
    }

    /** Lifting time for one exercise excluding the transition to the next one. */
    fun exerciseSeconds(input: ExerciseTimeInput): Int {
        if (input.sets <= 0) return 0
        val perSet = secondsPerWorkingSet(input.exercise, input.reps, input.tempo)
        return input.sets * perSet +
            (input.sets - 1) * input.restSeconds +
            warmupSets(input.exercise, input.role) * WARMUP_SET_SEC
    }

    fun estimate(exercises: List<ExerciseTimeInput>): SessionDuration {
        val active = exercises.filter { it.sets > 0 }
        val transitions = (active.size - 1).coerceAtLeast(0) * TRANSITION_SEC
        val mainSec = active.filter { it.role != SlotRole.ACCESSORY }.sumOf { exerciseSeconds(it) }
        val accSec = active.filter { it.role == SlotRole.ACCESSORY }.sumOf { exerciseSeconds(it) }
        val loggingSec = active.sumOf { it.sets } * LOGGING_PER_SET_SEC
        // Transitions are attributed proportionally to main and accessory work.
        val mainShare = if (active.isEmpty()) 0.0 else active.count { it.role != SlotRole.ACCESSORY }.toDouble() / active.size
        val mainMin = ((mainSec + transitions * mainShare) / 60.0).roundToInt()
        val accMin = ((accSec + transitions * (1 - mainShare)) / 60.0).roundToInt()
        val logMin = (loggingSec / 60.0).roundToInt()
        val total = GENERAL_WARMUP_MIN + COOLDOWN_MIN +
            ((mainSec + accSec + transitions + loggingSec) / 60.0).roundToInt()
        return SessionDuration(GENERAL_WARMUP_MIN, mainMin, accMin, COOLDOWN_MIN, logMin, total)
    }
}
