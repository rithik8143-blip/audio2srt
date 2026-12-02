package com.rithik.ironpath.domain.workout

import com.rithik.ironpath.domain.model.Exercise
import com.rithik.ironpath.domain.model.Muscle

/** Weekly hard-set counting: a set counts 1.0 for its primary muscle and 0.5 for each secondary muscle. */
object VolumeCalculator {
    const val SECONDARY_WEIGHT = 0.5

    fun weeklySets(entries: List<Pair<Exercise, Int>>): Map<Muscle, Double> {
        val totals = Muscle.entries.associateWith { 0.0 }.toMutableMap()
        for ((exercise, sets) in entries) {
            totals[exercise.primaryMuscle] = totals.getValue(exercise.primaryMuscle) + sets
            for (m in exercise.secondaryMuscles) totals[m] = totals.getValue(m) + sets * SECONDARY_WEIGHT
        }
        return totals
    }

    /** Tonnage (kg × reps) of completed working sets. */
    fun tonnage(sets: List<Pair<Double, Int>>): Double = sets.sumOf { (w, r) -> w * r }
}
