package com.rithik.ironpath.domain.substitution

import com.rithik.ironpath.domain.catalog.ExerciseCatalog
import com.rithik.ironpath.domain.model.*

data class SubstitutionOption(val exercise: Exercise, val score: Int, val reason: String)

/**
 * Finds replacements that preserve the movement pattern and training objective of the original exercise.
 * It never substitutes something just because it trains a vaguely similar muscle: candidates must share the
 * movement pattern (or a closely related pattern for the same primary muscle).
 */
object SubstitutionEngine {

    /** Related patterns that may stand in for each other when they train the same primary muscle. */
    private val relatedPatterns: Map<MovementPattern, Set<MovementPattern>> = mapOf(
        MovementPattern.SQUAT to setOf(MovementPattern.LUNGE),
        MovementPattern.LUNGE to setOf(MovementPattern.SQUAT),
        MovementPattern.KNEE_FLEXION to setOf(MovementPattern.HINGE),
        MovementPattern.HIP_EXTENSION to setOf(MovementPattern.HINGE),
        MovementPattern.HINGE to setOf(MovementPattern.HIP_EXTENSION),
        MovementPattern.CHEST_FLY to setOf(MovementPattern.HORIZONTAL_PUSH),
        MovementPattern.LAT_ISOLATION to setOf(MovementPattern.VERTICAL_PULL),
        MovementPattern.CORE_ANTI_EXTENSION to setOf(MovementPattern.CORE_FLEXION),
        MovementPattern.CORE_FLEXION to setOf(MovementPattern.CORE_ANTI_EXTENSION),
        MovementPattern.CORE_ANTI_LATERAL to setOf(MovementPattern.CORE_ANTI_ROTATION, MovementPattern.CARRY),
        MovementPattern.CORE_ANTI_ROTATION to setOf(MovementPattern.CORE_ANTI_LATERAL),
        MovementPattern.CARRY to setOf(MovementPattern.CORE_ANTI_LATERAL, MovementPattern.SHRUG),
        MovementPattern.SHRUG to setOf(MovementPattern.CARRY)
    )

    fun isAvailable(exercise: Exercise, equipment: Set<Equipment>): Boolean =
        exercise.equipment.all { it == Equipment.BODYWEIGHT || it in equipment }

    fun options(
        original: Exercise,
        equipment: Set<Equipment>,
        level: TrainingLevel,
        avoidJoints: Set<Joint> = emptySet(),
        excludedIds: Set<String> = emptySet(),
        catalog: List<Exercise> = ExerciseCatalog.all
    ): List<SubstitutionOption> {
        val related = relatedPatterns[original.pattern].orEmpty()
        return catalog.asSequence()
            .filter { it.id != original.id && it.id !in excludedIds }
            .filter { isAvailable(it, equipment) }
            .filter { it.difficulty.rank <= level.difficultyCap.rank }
            .filter { it.timed == original.timed || original.pattern in CORE_PATTERNS }
            .mapNotNull { candidate ->
                val samePattern = candidate.pattern == original.pattern
                val relatedPattern = candidate.pattern in related
                val samePrimary = candidate.primaryMuscle == original.primaryMuscle
                val primaryCovered = original.primaryMuscle in candidate.allMuscles
                val eligible = (samePattern && primaryCovered) || (relatedPattern && samePrimary)
                if (!eligible) return@mapNotNull null
                var score = 0
                val reasons = mutableListOf<String>()
                if (samePattern) { score += 50; reasons += "same ${original.pattern.label.lowercase()} pattern" }
                else { score += 25; reasons += "related ${candidate.pattern.label.lowercase()} pattern" }
                if (samePrimary) { score += 30; reasons += "same primary muscle (${original.primaryMuscle.label.lowercase()})" }
                if (candidate.id in original.alternatives) { score += 12; reasons += "listed alternative" }
                if (candidate.kind == original.kind) score += 6
                score -= 8 * kotlin.math.abs(candidate.difficulty.rank - original.difficulty.rank)
                // Keep the training stimulus: a loaded slot should stay loaded where possible.
                if (original.loadType.isExternallyLoaded && !candidate.loadType.isExternallyLoaded) score -= 30
                else if (original.loadType.isExternallyLoaded) reasons += "can be loaded progressively"
                val jointConflicts = candidate.stresses.intersect(avoidJoints)
                if (jointConflicts.isNotEmpty()) score -= 25 * jointConflicts.size
                else if (original.stresses.intersect(avoidJoints).isNotEmpty()) {
                    score += 15; reasons += "avoids your listed limitation"
                }
                val sharedSecondary = candidate.secondaryMuscles.intersect(original.secondaryMuscles.toSet()).size
                score += sharedSecondary * 2
                SubstitutionOption(candidate, score, reasons.joinToString(", ").replaceFirstChar { it.uppercase() })
            }
            .sortedByDescending { it.score }
            .toList()
    }

    fun best(
        original: Exercise,
        equipment: Set<Equipment>,
        level: TrainingLevel,
        avoidJoints: Set<Joint> = emptySet(),
        excludedIds: Set<String> = emptySet()
    ): SubstitutionOption? = options(original, equipment, level, avoidJoints, excludedIds).firstOrNull()

    private val CORE_PATTERNS = setOf(
        MovementPattern.CORE_ANTI_EXTENSION, MovementPattern.CORE_ANTI_LATERAL, MovementPattern.CORE_ANTI_ROTATION,
        MovementPattern.CORE_FLEXION, MovementPattern.CARRY
    )
}
