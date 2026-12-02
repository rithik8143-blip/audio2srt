package com.rithik.ironpath.domain.progression

import com.rithik.ironpath.domain.model.*
import kotlin.math.floor

data class LoggedSet(
    val weightKg: Double,
    val reps: Int,
    val rir: Int? = null,
    val completed: Boolean = true,
    val isWarmup: Boolean = false
)

object OneRepMax {
    /** Epley estimate; only meaningful for sets of 1–12 reps. Returns null outside that range. */
    fun epley(weightKg: Double, reps: Int): Double? = when {
        weightKg <= 0.0 || reps <= 0 -> null
        reps == 1 -> weightKg
        reps > 12 -> null
        else -> weightKg * (1 + reps / 30.0)
    }

    /** Load for [reps] repetitions with [rir] reps in reserve given an estimated 1RM. */
    fun loadFor(e1rm: Double, reps: Int, rir: Int): Double = e1rm / (1 + (reps + rir) / 30.0)
}

object Loads {
    fun increment(exercise: Exercise): Double = exercise.loadType.defaultIncrementKg

    fun minimum(exercise: Exercise): Double = when (exercise.loadType) {
        LoadType.BARBELL -> when {
            Equipment.EZ_BAR in exercise.equipment -> 10.0
            exercise.id == "landmine_press" || exercise.id == "t_bar_row" -> 0.0
            else -> 20.0
        }
        LoadType.DUMBBELL -> 2.0
        LoadType.KETTLEBELL -> 8.0
        LoadType.MACHINE, LoadType.CABLE -> 5.0
        else -> 0.0
    }

    /** Rounds down to the nearest loadable increment (never below the implement minimum). */
    fun roundDown(exercise: Exercise, kg: Double): Double {
        val inc = increment(exercise)
        if (inc <= 0.0) return 0.0
        val min = minimum(exercise)
        val rounded = floor(kg / inc + 1e-9) * inc
        return maxOf(min, rounded)
    }
}

data class StartEstimate(val weightKg: Double?, val basis: String)

/**
 * Personalised first-session loads. With a strength baseline the estimate scales from the user's own lift;
 * otherwise from bodyweight, sex and level. Either way the first session is treated as calibration.
 */
object StartingWeightEstimator {

    private val anchorFor: Map<MovementPattern, BaselineLift> = mapOf(
        MovementPattern.SQUAT to BaselineLift.SQUAT, MovementPattern.LUNGE to BaselineLift.SQUAT,
        MovementPattern.KNEE_EXTENSION to BaselineLift.SQUAT,
        MovementPattern.HINGE to BaselineLift.DEADLIFT, MovementPattern.HIP_EXTENSION to BaselineLift.DEADLIFT,
        MovementPattern.KNEE_FLEXION to BaselineLift.DEADLIFT,
        MovementPattern.HORIZONTAL_PUSH to BaselineLift.BENCH, MovementPattern.CHEST_FLY to BaselineLift.BENCH,
        MovementPattern.ELBOW_EXTENSION to BaselineLift.BENCH,
        MovementPattern.VERTICAL_PUSH to BaselineLift.OVERHEAD_PRESS, MovementPattern.SHOULDER_ABDUCTION to BaselineLift.OVERHEAD_PRESS,
        MovementPattern.SHOULDER_FLEXION to BaselineLift.OVERHEAD_PRESS,
        MovementPattern.HORIZONTAL_PULL to BaselineLift.ROW, MovementPattern.VERTICAL_PULL to BaselineLift.ROW,
        MovementPattern.ELBOW_FLEXION to BaselineLift.ROW, MovementPattern.REAR_DELT to BaselineLift.ROW,
        MovementPattern.LAT_ISOLATION to BaselineLift.ROW
    )

    private val anchorRatio: Map<BaselineLift, Double> = mapOf(
        BaselineLift.SQUAT to 0.5, BaselineLift.BENCH to 0.4, BaselineLift.DEADLIFT to 0.7,
        BaselineLift.OVERHEAD_PRESS to 0.25, BaselineLift.ROW to 0.4
    )

    private fun levelFactor(level: TrainingLevel) = when (level) {
        TrainingLevel.BEGINNER -> 1.0
        TrainingLevel.INTERMEDIATE -> 1.35
        TrainingLevel.ADVANCED -> 1.7
    }

    private fun sexFactor(sex: Sex, exercise: Exercise) = when (sex) {
        Sex.MALE -> 1.0
        Sex.FEMALE -> if (exercise.primaryMuscle.region == BodyRegion.LOWER) 0.75 else 0.6
    }

    fun estimate(exercise: Exercise, profile: UserProfile, reps: IntRange, rir: Int): StartEstimate {
        when (exercise.loadType) {
            LoadType.BODYWEIGHT -> return StartEstimate(null, "Bodyweight exercise – progress by adding reps, then a harder variation.")
            LoadType.BAND -> return StartEstimate(null, "Choose a band that lets you finish the reps with about $rir in reserve.")
            LoadType.WEIGHTED_BODYWEIGHT -> return StartEstimate(0.0, "Start with bodyweight only. Add weight once you reach the top of the rep range on every set.")
            else -> Unit
        }
        if (exercise.startRatio <= 0.0) {
            return StartEstimate(null, "Pick a load (or assistance level) that leaves about $rir reps in reserve on the first set, then log it – IRONPATH will progress from there.")
        }
        val anchor = anchorFor[exercise.pattern]
        val base = anchor?.let { profile.baseline[it] }
        // Conservative: aim for the low end of the rep range plus one extra rep of reserve.
        val effReps = reps.first
        val effRir = rir + 1
        if (anchor != null && base != null) {
            val anchorE1rm = OneRepMax.epley(base.weightKg, base.reps.coerceAtMost(12)) ?: base.weightKg
            val exE1rm = anchorE1rm * (exercise.startRatio / anchorRatio.getValue(anchor))
            val w = Loads.roundDown(exercise, OneRepMax.loadFor(exE1rm, effReps, effRir))
            return StartEstimate(w, "Estimated from your ${anchor.label.lowercase()} baseline (${fmt(base.weightKg)} kg × ${base.reps}). Adjust after the first set if it feels too easy or too hard.")
        }
        // Bodyweight-derived ratio describes a ~10-rep working weight for a beginner.
        val tenRm = profile.weightKg * exercise.startRatio * levelFactor(profile.level) * sexFactor(profile.sex, exercise)
        val e1rm = tenRm * (1 + 10 / 30.0)
        val w = Loads.roundDown(exercise, OneRepMax.loadFor(e1rm, effReps, effRir))
        return StartEstimate(w, "Conservative estimate from bodyweight, sex and level. Treat this first session as calibration: if a set feels easier than $rir reps in reserve, add weight on the next set.")
    }

    private fun fmt(v: Double) = if (v % 1.0 == 0.0) v.toInt().toString() else "%.1f".format(v)
}
