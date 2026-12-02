package com.rithik.ironpath.domain.workout

import com.rithik.ironpath.domain.model.Exercise
import com.rithik.ironpath.domain.program.SlotRole
import com.rithik.ironpath.domain.progression.Loads

data class WarmupSet(val weightKg: Double, val reps: Int)

/** Ramp-up sets before the first working set of loaded compound exercises. */
object Warmups {
    fun sets(exercise: Exercise, role: SlotRole, workingWeightKg: Double?): List<WarmupSet> {
        val count = DurationEstimator.warmupSets(exercise, role)
        if (count == 0 || workingWeightKg == null || workingWeightKg <= 0.0) return emptyList()
        val scheme = if (count >= 3) listOf(0.4 to 8, 0.6 to 5, 0.8 to 3) else listOf(0.6 to 6)
        val min = Loads.minimum(exercise)
        return scheme.map { (pct, reps) -> WarmupSet(Loads.roundDown(exercise, workingWeightKg * pct).coerceAtLeast(min), reps) }
            .filter { it.weightKg < workingWeightKg }
            .distinctBy { it.weightKg }
    }
}
