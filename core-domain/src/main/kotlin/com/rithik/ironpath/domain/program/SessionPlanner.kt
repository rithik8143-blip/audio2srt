package com.rithik.ironpath.domain.program

import com.rithik.ironpath.domain.catalog.ExerciseCatalog
import com.rithik.ironpath.domain.model.ExerciseKind
import com.rithik.ironpath.domain.recovery.ReadinessLevel
import kotlin.math.max
import kotlin.math.roundToInt

data class WeekPosition(val absoluteWeek: Int, val block: PlannedBlock, val blockIndex: Int, val weekInBlock: Int, val plan: WeekPlan)

data class SessionExercisePlan(
    val exerciseId: String,
    val originalExerciseId: String?,
    val sets: Int,
    val reps: IntRange,
    val targetRir: Int,
    val restSeconds: Int,
    val role: SlotRole,
    val technique: Technique,
    val tempo: Tempo,
    val loadFactor: Double,
    val note: String?
)

data class SessionPlan(
    val dayName: String,
    val focus: String,
    val slot: Int,
    val week: WeekPosition,
    val exercises: List<SessionExercisePlan>,
    val adjustments: List<String>
)

object SessionPlanner {

    /** Resolves which block and week plan apply to a 0-based program week (cycles repeat). */
    fun weekPosition(program: GeneratedProgram, absoluteWeek: Int, deloadOverride: Boolean = false): WeekPosition {
        val cycle = program.cycleLengthWeeks
        var w = ((absoluteWeek % cycle) + cycle) % cycle
        for ((i, block) in program.blocks.withIndex()) {
            if (w < block.weeks.size) {
                val plan = if (deloadOverride && !block.weeks[w].isDeload) block.weeks.last { it.isDeload } else block.weeks[w]
                return WeekPosition(absoluteWeek, block, i, w, plan)
            }
            w -= block.weeks.size
        }
        error("unreachable")
    }

    fun plan(
        program: GeneratedProgram,
        absoluteWeek: Int,
        slot: Int,
        readiness: ReadinessLevel? = null,
        deloadOverride: Boolean = false
    ): SessionPlan {
        val pos = weekPosition(program, absoluteWeek, deloadOverride)
        val day = pos.block.days.first { it.slot == slot }
        val template = program.template
        val notes = mutableListOf<String>()
        if (pos.plan.isDeload) notes += "Deload week: about half the sets, ~10% lighter, ${pos.plan.targetRir} reps in reserve. Recovery is the goal."
        when (readiness) {
            ReadinessLevel.LOW -> notes += "Low readiness today: one set removed from bigger exercises and every set kept 1 rep further from failure."
            ReadinessLevel.MODERATE -> notes += "Moderate readiness: main lifts kept 1 rep further from failure and top sets replaced with straight sets."
            else -> Unit
        }
        val exercises = day.exercises.map { pe ->
            val p = pe.prescription
            val ex = ExerciseCatalog[pe.exerciseId]
            val minRir = if (ex.kind == ExerciseKind.COMPOUND) template.minRirCompound else template.minRirIsolation
            var rir = max(pos.plan.targetRir + p.rirOffset, minRir)
            var sets = max(1, (p.sets * pos.plan.setFactor).roundToInt())
            var technique = if (pos.plan.isDeload) Technique.STRAIGHT else p.technique
            when (readiness) {
                ReadinessLevel.LOW -> { if (sets >= 3) sets -= 1; rir += 1; technique = Technique.STRAIGHT }
                ReadinessLevel.MODERATE -> if (p.role == SlotRole.MAIN) { rir += 1; technique = Technique.STRAIGHT }
                else -> Unit
            }
            SessionExercisePlan(
                exerciseId = pe.exerciseId, originalExerciseId = pe.originalExerciseId, sets = sets, reps = p.reps,
                targetRir = rir.coerceAtMost(5), restSeconds = p.restSeconds, role = p.role, technique = technique,
                tempo = p.tempo, loadFactor = pos.plan.loadFactor, note = listOfNotNull(pe.note, p.note).joinToString(" ").ifBlank { null }
            )
        }
        return SessionPlan(day.name, day.focus, slot, pos, exercises, notes)
    }
}
