package com.rithik.ironpath.domain.catalog

import com.rithik.ironpath.domain.model.*

/** Templates with a drawn "incorrect technique" pose in the app illustration engine (kept in sync by an app test). */
val TEMPLATES_WITH_FAULT_POSE: Set<PoseTemplate> = setOf(
    PoseTemplate.AB_WHEEL,
    PoseTemplate.BACK_EXTENSION,
    PoseTemplate.BENCH_PRESS,
    PoseTemplate.CARRY,
    PoseTemplate.CRUNCH,
    PoseTemplate.CURL_STANDING,
    PoseTemplate.DEADLIFT,
    PoseTemplate.DIP,
    PoseTemplate.GLUTE_BRIDGE,
    PoseTemplate.GOOD_MORNING,
    PoseTemplate.HIP_THRUST,
    PoseTemplate.INCLINE_PRESS,
    PoseTemplate.INVERTED_ROW,
    PoseTemplate.KB_SWING,
    PoseTemplate.LATERAL_RAISE,
    PoseTemplate.LAT_PULLDOWN,
    PoseTemplate.LEG_PRESS,
    PoseTemplate.OVERHEAD_PRESS_SEATED,
    PoseTemplate.OVERHEAD_PRESS_STANDING,
    PoseTemplate.PLANK,
    PoseTemplate.PULL_UP,
    PoseTemplate.PUSH_UP,
    PoseTemplate.REVERSE_LUNGE,
    PoseTemplate.ROMANIAN_DEADLIFT,
    PoseTemplate.ROW_BENT_OVER,
    PoseTemplate.ROW_ONE_ARM,
    PoseTemplate.ROW_SEATED_CABLE,
    PoseTemplate.SKULL_CRUSHER,
    PoseTemplate.SPLIT_SQUAT,
    PoseTemplate.SQUAT_BACK,
    PoseTemplate.SQUAT_BODYWEIGHT,
    PoseTemplate.SQUAT_FRONT,
    PoseTemplate.SQUAT_GOBLET,
    PoseTemplate.TRICEP_PUSHDOWN
)

internal class ExerciseBuilder(
    val id: String,
    val name: String,
    val primary: Muscle,
    val pattern: MovementPattern,
    val template: PoseTemplate
) {
    var secondary: List<Muscle> = emptyList()
    var equipment: Set<Equipment> = emptySet()
    var difficulty: Difficulty = Difficulty.BEGINNER
    var kind: ExerciseKind = ExerciseKind.COMPOUND
    var load: LoadType = LoadType.BODYWEIGHT
    var start: String = ""
    var steps: List<String> = emptyList()
    var breathing: String? = null
    var rom: String = ""
    var posture: List<String> = emptyList()
    var mistakes: List<String> = emptyList()
    var safety: List<String> = emptyList()
    var sets: IntRange = 3..3
    var reps: IntRange = 8..12
    var rest: Int = 90
    var easier: List<String> = emptyList()
    var harder: List<String> = emptyList()
    var alts: List<String> = emptyList()
    var stresses: Set<Joint> = emptySet()
    var timed: Boolean = false
    var unilateral: Boolean = false
    var ratio: Double = 0.0
    /** Caption of the drawn fault pose; defaults to the first common mistake. */
    var fault: String? = null

    fun build(): Exercise {
        require(steps.isNotEmpty()) { "$id has no execution steps" }
        val faultDrawn = template in TEMPLATES_WITH_FAULT_POSE
        return Exercise(
            id = id, name = name, primaryMuscle = primary, secondaryMuscles = secondary,
            equipment = equipment, difficulty = difficulty, pattern = pattern, kind = kind, loadType = load,
            startingPosition = start, execution = steps,
            breathing = breathing ?: defaultBreathing(pattern, timed),
            rangeOfMotion = rom, correctPosture = posture, commonMistakes = mistakes,
            safety = safety + defaultSafety(stresses),
            recommendedSets = sets, recommendedReps = reps, restSeconds = rest,
            easierVariations = easier, harderVariations = harder, alternatives = alts,
            illustration = IllustrationSpec(template, faultDrawn, fault ?: mistakes.firstOrNull().orEmpty()),
            stresses = stresses, timed = timed, unilateral = unilateral, startRatio = ratio
        )
    }
}

internal fun exercise(
    id: String,
    name: String,
    primary: Muscle,
    pattern: MovementPattern,
    template: PoseTemplate,
    block: ExerciseBuilder.() -> Unit
): Exercise = ExerciseBuilder(id, name, primary, pattern, template).apply(block).build()

private fun defaultBreathing(pattern: MovementPattern, timed: Boolean): String = when {
    timed -> "Breathe slowly and continuously through the hold – short breaths behind a braced midsection. Never hold your breath for the whole set."
    pattern in setOf(MovementPattern.SQUAT, MovementPattern.HINGE, MovementPattern.LUNGE) ->
        "Take a big breath into your belly and brace before each rep (or each few reps), keep the brace through the hardest part, and exhale as you finish at the top."
    pattern in setOf(MovementPattern.CORE_ANTI_EXTENSION, MovementPattern.CORE_ANTI_ROTATION, MovementPattern.CORE_ANTI_LATERAL, MovementPattern.CORE_FLEXION) ->
        "Exhale fully as you brace or curl, inhale on the return without losing tension in your midsection."
    else -> "Inhale during the lowering (eccentric) phase, exhale steadily as you push or pull through the hardest part."
}

private fun defaultSafety(stresses: Set<Joint>): List<String> = buildList {
    add("Stop the set if you feel sharp or joint pain (not normal muscle effort) and get it assessed by a qualified professional before continuing.")
    if (Joint.LOWER_BACK in stresses) add("If you have a history of back problems, keep loads conservative and get technique checked in person.")
}

/* Common muscle shortcuts used by the catalog files. */
internal val CH = Muscle.CHEST
internal val FD = Muscle.FRONT_DELTS
internal val SD = Muscle.SIDE_DELTS
internal val RD = Muscle.REAR_DELTS
internal val TRI = Muscle.TRICEPS
internal val BI = Muscle.BICEPS
internal val FA = Muscle.FOREARMS
internal val LAT = Muscle.LATS
internal val UB = Muscle.UPPER_BACK
internal val TRP = Muscle.TRAPS
internal val LB = Muscle.LOWER_BACK
internal val AB = Muscle.ABS
internal val OBL = Muscle.OBLIQUES
internal val GL = Muscle.GLUTES
internal val QD = Muscle.QUADS
internal val HS = Muscle.HAMSTRINGS
internal val ADD = Muscle.ADDUCTORS
internal val ABD = Muscle.ABDUCTORS
internal val CLF = Muscle.CALVES
