package com.rithik.ironpath.domain.program

import com.rithik.ironpath.domain.model.Objective
import com.rithik.ironpath.domain.model.TrainingLevel

enum class SlotRole(val label: String) { MAIN("Main lift"), SECONDARY("Secondary"), ACCESSORY("Accessory") }

enum class Technique(val label: String, val description: String) {
    STRAIGHT("Straight sets", "All working sets use the same load and target repetitions."),
    TOP_SET_BACKOFF(
        "Top set + back-off sets",
        "One heavier top set at the target RIR, then the remaining sets about 10% lighter for the same repetition range."
    ),
    FINAL_SET_CLOSE("Last set close to failure", "Earlier sets at the target RIR; the final set may be taken to 0–1 RIR with good form.")
}

/** Tempo in seconds: lowering, pause at the bottom, lifting, pause at the top. */
data class Tempo(val eccentric: Int, val bottomPause: Int, val concentric: Int, val topPause: Int) {
    val secondsPerRep: Int get() = eccentric + bottomPause + concentric + topPause
    val label: String get() = "$eccentric-$bottomPause-$concentric-$topPause"

    companion object {
        val STANDARD = Tempo(2, 0, 1, 0)
        val CONTROLLED = Tempo(3, 0, 1, 0)
        val PAUSED = Tempo(2, 2, 1, 0)
        val ISOLATION = Tempo(2, 0, 1, 1)
    }
}

data class Prescription(
    val exerciseId: String,
    val sets: Int,
    val reps: IntRange,
    val restSeconds: Int,
    val role: SlotRole,
    val technique: Technique = Technique.STRAIGHT,
    val tempo: Tempo = Tempo.STANDARD,
    /** Added to the week's RIR target (e.g. -1 lets isolation work run a little closer to failure). */
    val rirOffset: Int = 0,
    /** Repetition range used instead of [reps] when the user's primary objective is strength. */
    val strengthReps: IntRange? = null,
    val note: String? = null
) {
    fun repsFor(objective: Objective): IntRange =
        if (objective == Objective.STRENGTH && strengthReps != null) strengthReps else reps
}

data class DayTemplate(
    val slot: Int,
    val name: String,
    val focus: String,
    val prescriptions: List<Prescription>
)

enum class Phase(val label: String) {
    TECHNIQUE("Technique"),
    BUILD("Build"),
    ACCUMULATION("Accumulation"),
    INTENSIFICATION("Intensification"),
    PEAK("Peak"),
    DELOAD("Deload")
}

data class WeekPlan(
    val phase: Phase,
    val targetRir: Int,
    val isDeload: Boolean = false,
    /** Multiplier applied to working sets (deloads ~0.5). */
    val setFactor: Double = 1.0,
    /** Multiplier applied to recommended loads (deloads ~0.9). */
    val loadFactor: Double = 1.0
)

data class TrainingBlock(
    val name: String,
    val emphasis: Objective,
    val days: List<DayTemplate>,
    val weeks: List<WeekPlan>
)

data class ProgramTemplate(
    val level: TrainingLevel,
    val name: String,
    val summary: String,
    val suggestedDuration: String,
    val splitRationale: String,
    val blocks: List<TrainingBlock>,
    /** Lowest RIR the program allows for compound and isolation work at this level. */
    val minRirCompound: Int,
    val minRirIsolation: Int
) {
    val cycleLengthWeeks: Int get() = blocks.sumOf { it.weeks.size }
}
