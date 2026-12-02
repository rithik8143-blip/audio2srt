package com.rithik.ironpath.domain.model

/**
 * A fully documented exercise. Field numbers refer to the IRONPATH exercise specification.
 */
data class Exercise(
    /* 1 */ val id: String,
    /* 2 */ val name: String,
    /* 3 */ val primaryMuscle: Muscle,
    /* 4 */ val secondaryMuscles: List<Muscle>,
    /* 5 */ val equipment: Set<Equipment>,
    /* 6 */ val difficulty: Difficulty,
    /* 7 */ val pattern: MovementPattern,
    val kind: ExerciseKind,
    val loadType: LoadType,
    /* 8 */ val startingPosition: String,
    /* 9 */ val execution: List<String>,
    /* 10 */ val breathing: String,
    /* 11 */ val rangeOfMotion: String,
    /* 12 */ val correctPosture: List<String>,
    /* 13 */ val commonMistakes: List<String>,
    /* 14 */ val safety: List<String>,
    /* 15 */ val recommendedSets: IntRange,
    /* 16 */ val recommendedReps: IntRange,
    /* 17 */ val restSeconds: Int,
    /* 18 */ val easierVariations: List<String>,
    /* 19 */ val harderVariations: List<String>,
    /* 20 */ val alternatives: List<String>,
    /* 21-24 */ val illustration: IllustrationSpec,
    /** Joints this exercise loads substantially (used for limitation-aware selection). */
    val stresses: Set<Joint>,
    /** True when the set is measured in seconds instead of repetitions (planks, carries). */
    val timed: Boolean = false,
    /** True if performed one side at a time (reps are per side). */
    val unilateral: Boolean = false,
    /** Rough beginner working-weight as a fraction of bodyweight for ~10 reps. 0 = bodyweight/band. */
    val startRatio: Double = 0.0,
    val isCustom: Boolean = false
) {
    val allMuscles: List<Muscle> get() = listOf(primaryMuscle) + secondaryMuscles
}

/**
 * Describes which illustrations exist for an exercise. The illustration engine draws
 * start position, finish position, an animated movement diagram with direction arrows and a muscle map
 * from [template]. A correct-vs-incorrect comparison is only available when [faultAvailable] is true;
 * otherwise the UI shows a clearly labelled placeholder instead of pretending a drawing exists.
 */
data class IllustrationSpec(
    val template: PoseTemplate,
    val faultAvailable: Boolean,
    val faultCaption: String
)
