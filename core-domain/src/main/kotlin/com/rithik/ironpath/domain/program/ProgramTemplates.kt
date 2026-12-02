package com.rithik.ironpath.domain.program

import com.rithik.ironpath.domain.model.Objective
import com.rithik.ironpath.domain.model.TrainingLevel

private fun main(
    id: String, sets: Int, reps: IntRange, rest: Int,
    strength: IntRange? = null, technique: Technique = Technique.STRAIGHT, tempo: Tempo = Tempo.CONTROLLED, note: String? = null
) = Prescription(id, sets, reps, rest, SlotRole.MAIN, technique, tempo, 0, strength, note)

private fun sec(id: String, sets: Int, reps: IntRange, rest: Int, strength: IntRange? = null, note: String? = null) =
    Prescription(id, sets, reps, rest, SlotRole.SECONDARY, Technique.STRAIGHT, Tempo.CONTROLLED, 0, strength, note)

private fun acc(
    id: String, sets: Int, reps: IntRange, rest: Int, rirOffset: Int = 0,
    technique: Technique = Technique.STRAIGHT, note: String? = null
) = Prescription(id, sets, reps, rest, SlotRole.ACCESSORY, technique, Tempo.ISOLATION, rirOffset, null, note)

object ProgramTemplates {

    const val SPLIT_RATIONALE =
        "Five training days follow your Upper / Lower / Push / Pull / Legs & Core calendar. Because Monday and Wednesday " +
            "both train pressing, and Monday and Thursday both train pulling, each muscle gets about 48–72 hours between " +
            "sessions. Heavy hip-hinging sits on Tuesday and Friday (72 hours apart), and Thursday's rows are chest-supported " +
            "or seated so your lower back is fresh for Friday. Sets are distributed so every major muscle receives a level-" +
            "appropriate weekly volume instead of being hammered on one day."

    // ------------------------------------------------------------------ BEGINNER
    val beginner = ProgramTemplate(
        level = TrainingLevel.BEGINNER,
        name = "Foundation",
        summary = "Learn the six fundamental movement patterns with controlled reps, stable machines and dumbbells, " +
            "manageable volume and gradual double progression. Every working set stops with 2–3 reps in reserve.",
        suggestedDuration = "10 weeks (repeatable), then reassess your level",
        splitRationale = SPLIT_RATIONALE,
        minRirCompound = 2, minRirIsolation = 1,
        blocks = listOf(
            TrainingBlock(
                name = "Foundation block", emphasis = Objective.HYPERTROPHY,
                days = listOf(
                    DayTemplate(0, "Upper Body", "Horizontal & vertical push and pull", listOf(
                        main("db_bench_press", 3, 8..12, 120, strength = 6..8),
                        main("lat_pulldown", 3, 8..12, 120, strength = 6..8),
                        sec("db_shoulder_press", 2, 8..12, 90),
                        sec("seated_cable_row", 3, 10..12, 90),
                        acc("db_curl", 2, 10..15, 60),
                        acc("cable_pushdown", 2, 10..15, 60)
                    )),
                    DayTemplate(1, "Lower Body", "Squat pattern, hip hinge, hamstrings, calves", listOf(
                        main("goblet_squat", 3, 8..12, 120, strength = 6..8),
                        main("db_romanian_deadlift", 3, 8..12, 120),
                        sec("leg_press", 3, 10..15, 120),
                        acc("seated_leg_curl", 2, 10..15, 60),
                        acc("standing_calf_raise", 3, 10..15, 60),
                        acc("plank", 2, 20..40, 45)
                    )),
                    DayTemplate(2, "Push", "Chest, shoulders, triceps", listOf(
                        main("barbell_bench_press", 3, 6..10, 150, strength = 5..6),
                        sec("incline_db_press", 3, 8..12, 90),
                        acc("db_lateral_raise", 3, 12..15, 60),
                        acc("pec_deck", 2, 12..15, 60),
                        acc("db_overhead_extension", 2, 10..15, 60)
                    )),
                    DayTemplate(3, "Pull", "Back, rear delts, biceps (lower-back friendly)", listOf(
                        main("assisted_pull_up", 3, 6..10, 120),
                        sec("chest_supported_db_row", 3, 8..12, 90),
                        acc("db_lateral_raise", 2, 12..15, 60),
                        acc("face_pull", 2, 12..20, 60),
                        acc("hammer_curl", 2, 10..12, 60)
                    )),
                    DayTemplate(4, "Legs & Core", "Loaded hinge, single-leg work, core stability", listOf(
                        main("trap_bar_deadlift", 3, 5..8, 180),
                        sec("split_squat", 2, 8..12, 75),
                        acc("leg_extension", 2, 12..15, 60),
                        acc("lying_leg_curl", 2, 10..15, 60),
                        acc("dead_bug", 2, 8..12, 45),
                        acc("side_plank", 2, 20..30, 45)
                    ))
                ),
                weeks = listOf(
                    WeekPlan(Phase.TECHNIQUE, 3), WeekPlan(Phase.TECHNIQUE, 3),
                    WeekPlan(Phase.BUILD, 2), WeekPlan(Phase.BUILD, 2), WeekPlan(Phase.BUILD, 2),
                    WeekPlan(Phase.BUILD, 2), WeekPlan(Phase.BUILD, 2), WeekPlan(Phase.BUILD, 2), WeekPlan(Phase.BUILD, 2),
                    WeekPlan(Phase.DELOAD, 4, isDeload = true, setFactor = 0.5, loadFactor = 0.9)
                )
            )
        )
    )

    // ------------------------------------------------------------------ INTERMEDIATE
    private val intermediateWeeks = listOf(
        WeekPlan(Phase.ACCUMULATION, 3), WeekPlan(Phase.ACCUMULATION, 2),
        WeekPlan(Phase.INTENSIFICATION, 2), WeekPlan(Phase.INTENSIFICATION, 1),
        WeekPlan(Phase.DELOAD, 4, isDeload = true, setFactor = 0.5, loadFactor = 0.9)
    )

    val intermediate = ProgramTemplate(
        level = TrainingLevel.INTERMEDIATE,
        name = "Development",
        summary = "Barbell compounds, unilateral work and targeted isolation with RIR-based effort. Five-week mesocycles " +
            "move from 3 RIR to 1 RIR, followed by a planned deload.",
        suggestedDuration = "15 weeks (three 5-week mesocycles); run 12–24-week development blocks",
        splitRationale = SPLIT_RATIONALE,
        minRirCompound = 1, minRirIsolation = 0,
        blocks = listOf(
            TrainingBlock(
                name = "Mesocycle", emphasis = Objective.HYPERTROPHY,
                days = listOf(
                    DayTemplate(0, "Upper Body", "Heavy horizontal press + vertical pull", listOf(
                        main("barbell_bench_press", 3, 6..10, 150, strength = 4..6),
                        main("pull_up", 3, 6..10, 120, strength = 4..6),
                        sec("incline_db_press", 3, 8..12, 90),
                        sec("chest_supported_db_row", 3, 8..12, 90),
                        acc("db_lateral_raise", 3, 12..20, 60, rirOffset = -1),
                        acc("ez_bar_curl", 2, 8..12, 60, rirOffset = -1)
                    )),
                    DayTemplate(1, "Lower Body", "Squat strength + hamstrings", listOf(
                        main("barbell_back_squat", 3, 6..10, 180, strength = 3..6),
                        main("romanian_deadlift", 3, 6..10, 150),
                        sec("bulgarian_split_squat", 2, 8..12, 90),
                        acc("seated_leg_curl", 3, 10..15, 60, rirOffset = -1),
                        acc("standing_calf_raise", 3, 10..15, 60, rirOffset = -1),
                        acc("hanging_knee_raise", 2, 8..15, 60)
                    )),
                    DayTemplate(2, "Push", "Overhead strength, chest and triceps volume", listOf(
                        main("overhead_press", 3, 5..8, 150, strength = 3..5),
                        sec("db_bench_press", 3, 8..12, 90),
                        acc("cable_fly", 3, 10..15, 60, rirOffset = -1),
                        acc("db_lateral_raise", 3, 12..20, 60, rirOffset = -1),
                        acc("overhead_cable_extension", 3, 10..15, 60, rirOffset = -1)
                    )),
                    DayTemplate(3, "Pull", "Back width and thickness, biceps (lower-back friendly)", listOf(
                        main("chin_up", 3, 6..10, 120, strength = 4..6),
                        sec("seated_cable_row", 3, 8..12, 90),
                        sec("db_one_arm_row", 2, 8..12, 60),
                        acc("face_pull", 3, 12..20, 60, rirOffset = -1),
                        acc("incline_db_curl", 2, 8..12, 60, rirOffset = -1)
                    )),
                    DayTemplate(4, "Legs & Core", "Hinge strength, glutes, quads, core", listOf(
                        main("trap_bar_deadlift", 3, 4..8, 180, strength = 3..5),
                        sec("hip_thrust", 3, 8..12, 90),
                        sec("leg_press", 3, 10..15, 90),
                        acc("leg_extension", 2, 12..15, 60, rirOffset = -1),
                        acc("seated_calf_raise", 2, 12..20, 60, rirOffset = -1),
                        acc("ab_wheel_rollout", 2, 6..12, 60)
                    ))
                ),
                weeks = intermediateWeeks
            )
        )
    )

    // ------------------------------------------------------------------ ADVANCED
    private val hypertrophyWeeks = listOf(
        WeekPlan(Phase.ACCUMULATION, 3), WeekPlan(Phase.ACCUMULATION, 2), WeekPlan(Phase.ACCUMULATION, 2),
        WeekPlan(Phase.INTENSIFICATION, 1), WeekPlan(Phase.PEAK, 1),
        WeekPlan(Phase.DELOAD, 4, isDeload = true, setFactor = 0.5, loadFactor = 0.9)
    )
    private val strengthWeeks = listOf(
        WeekPlan(Phase.INTENSIFICATION, 2), WeekPlan(Phase.INTENSIFICATION, 2), WeekPlan(Phase.PEAK, 1),
        WeekPlan(Phase.DELOAD, 4, isDeload = true, setFactor = 0.5, loadFactor = 0.85)
    )

    private val advancedHypertrophy = TrainingBlock(
        name = "Hypertrophy block", emphasis = Objective.HYPERTROPHY,
        days = listOf(
            DayTemplate(0, "Upper Body", "Incline press, weighted vertical pull, arm volume", listOf(
                main("incline_barbell_press", 3, 6..10, 150),
                main("weighted_pull_up", 3, 6..10, 150),
                sec("machine_chest_press", 2, 10..12, 90),
                sec("chest_supported_db_row", 3, 10..12, 90),
                acc("cable_lateral_raise", 3, 12..20, 45, rirOffset = -1, technique = Technique.FINAL_SET_CLOSE),
                acc("bayesian_cable_curl", 2, 10..15, 45, rirOffset = -1, technique = Technique.FINAL_SET_CLOSE)
            )),
            DayTemplate(1, "Lower Body", "Squat volume, hamstrings, calves", listOf(
                main("barbell_back_squat", 4, 6..10, 180),
                main("romanian_deadlift", 3, 6..10, 150),
                sec("bulgarian_split_squat", 2, 8..12, 90),
                acc("lying_leg_curl", 3, 10..15, 60, rirOffset = -1, technique = Technique.FINAL_SET_CLOSE),
                acc("standing_calf_raise", 3, 10..15, 60, rirOffset = -1),
                acc("hanging_leg_raise", 2, 6..12, 60)
            )),
            DayTemplate(2, "Push", "Overhead press, dips, lateral and triceps specialization", listOf(
                main("overhead_press", 3, 6..10, 150),
                sec("dip", 3, 6..12, 120),
                acc("low_to_high_cable_fly", 3, 12..15, 60, rirOffset = -1),
                acc("db_lateral_raise", 3, 12..20, 45, rirOffset = -1, technique = Technique.FINAL_SET_CLOSE),
                acc("ez_skull_crusher", 3, 8..12, 75, rirOffset = -1)
            )),
            DayTemplate(3, "Pull", "Lat and mid-back volume (lower-back friendly)", listOf(
                main("lat_pulldown", 3, 8..12, 120),
                sec("seated_cable_row", 3, 8..12, 90),
                acc("straight_arm_pulldown", 2, 12..15, 60, rirOffset = -1),
                acc("reverse_pec_deck", 3, 12..20, 45, rirOffset = -1, technique = Technique.FINAL_SET_CLOSE),
                acc("incline_db_curl", 3, 8..12, 60, rirOffset = -1)
            )),
            DayTemplate(4, "Legs & Core", "Deadlift top set, quads and glutes, core", listOf(
                main("conventional_deadlift", 3, 4..6, 180, technique = Technique.TOP_SET_BACKOFF),
                sec("hack_squat", 3, 8..12, 120),
                sec("hip_thrust", 2, 8..12, 90),
                acc("seated_calf_raise", 3, 12..20, 45, rirOffset = -1),
                acc("cable_crunch", 2, 10..15, 45)
            ))
        ),
        weeks = hypertrophyWeeks
    )

    private val advancedStrength = TrainingBlock(
        name = "Strength block", emphasis = Objective.STRENGTH,
        days = listOf(
            DayTemplate(0, "Upper Body", "Bench top set and back-offs, heavy pulling", listOf(
                main("barbell_bench_press", 4, 3..5, 180, technique = Technique.TOP_SET_BACKOFF),
                main("weighted_pull_up", 3, 4..6, 150),
                sec("chest_supported_db_row", 3, 6..10, 90),
                acc("db_lateral_raise", 3, 12..15, 45, rirOffset = -1),
                acc("hammer_curl", 2, 8..12, 60)
            )),
            DayTemplate(1, "Lower Body", "Squat top set and back-offs", listOf(
                main("barbell_back_squat", 4, 3..5, 210, technique = Technique.TOP_SET_BACKOFF),
                main("romanian_deadlift", 3, 5..8, 150),
                acc("seated_leg_curl", 3, 8..12, 60, rirOffset = -1),
                acc("standing_calf_raise", 3, 8..12, 60),
                acc("ab_wheel_rollout", 2, 6..10, 60)
            )),
            DayTemplate(2, "Push", "Overhead top set, paused bench, triceps", listOf(
                main("overhead_press", 4, 3..5, 180, technique = Technique.TOP_SET_BACKOFF),
                sec("pause_bench_press", 3, 3..6, 150, note = "Second, lighter bench exposure of the week"),
                acc("cable_lateral_raise", 2, 12..15, 45, rirOffset = -1),
                acc("cable_pushdown", 3, 8..12, 60, rirOffset = -1)
            )),
            DayTemplate(3, "Pull", "Rows and vertical pulling (lower-back friendly)", listOf(
                main("seated_cable_row", 4, 6..8, 120),
                sec("lat_pulldown", 3, 6..10, 90),
                acc("face_pull", 3, 12..20, 45),
                acc("ez_bar_curl", 3, 6..10, 60)
            )),
            DayTemplate(4, "Legs & Core", "Deadlift top set, paused squat, carries", listOf(
                main("conventional_deadlift", 4, 2..5, 210, technique = Technique.TOP_SET_BACKOFF),
                sec("pause_back_squat", 3, 3..5, 180, note = "Light second squat exposure – about 75–80% of Tuesday's top set"),
                acc("nordic_curl", 2, 3..6, 90),
                acc("farmer_carry", 2, 30..45, 90)
            ))
        ),
        weeks = strengthWeeks
    )

    val advanced = ProgramTemplate(
        level = TrainingLevel.ADVANCED,
        name = "Performance",
        summary = "Periodized blocks: a 6-week hypertrophy block and a 4-week strength block using top sets with " +
            "back-off sets, each ending in a deload. Isolation work may finish close to failure; compounds stay at 1+ RIR.",
        suggestedDuration = "10-week cycle (6-week hypertrophy + 4-week strength), repeated with adjustments",
        splitRationale = SPLIT_RATIONALE,
        minRirCompound = 1, minRirIsolation = 0,
        blocks = listOf(advancedHypertrophy, advancedStrength)
    )

    fun forLevel(level: TrainingLevel, objective: Objective = Objective.HYPERTROPHY): ProgramTemplate = when (level) {
        TrainingLevel.BEGINNER -> beginner
        TrainingLevel.INTERMEDIATE -> intermediate
        // Strength-focused advanced lifters start with the strength block.
        TrainingLevel.ADVANCED -> if (objective == Objective.STRENGTH) advanced.copy(blocks = advanced.blocks.reversed()) else advanced
    }

    val all: List<ProgramTemplate> get() = listOf(beginner, intermediate, advanced)
}
