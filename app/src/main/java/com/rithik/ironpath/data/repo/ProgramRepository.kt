package com.rithik.ironpath.data.repo

import androidx.room.withTransaction
import com.rithik.ironpath.data.db.*
import com.rithik.ironpath.domain.analytics.Analytics
import com.rithik.ironpath.domain.catalog.ExerciseCatalog
import com.rithik.ironpath.domain.model.Objective
import com.rithik.ironpath.domain.model.TrainingLevel
import com.rithik.ironpath.domain.model.UserProfile
import com.rithik.ironpath.domain.program.*
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.time.LocalDate
import java.time.temporal.ChronoUnit

/** The persisted program rebuilt into the domain model, plus the Room ids needed to edit it. */
data class ActiveProgram(
    val entity: TrainingProgramEntity,
    val program: GeneratedProgram,
    /** (blockIndex, slot) → workout day id. */
    val dayIds: Map<Pair<Int, Int>, Long>,
    /** (blockIndex, slot, position) → planned exercise id. */
    val plannedIds: Map<Triple<Int, Int, Int>, Long>
) {
    val startDate: LocalDate get() = LocalDate.ofEpochDay(entity.startEpochDay)

    fun absoluteWeek(date: LocalDate): Int =
        ChronoUnit.WEEKS.between(Analytics.weekStart(startDate), Analytics.weekStart(date)).toInt().coerceAtLeast(0)
}

class ProgramRepository(private val db: IronPathDatabase, private val time: TimeSource) {
    private val dao = db.programDao()

    val activeProgramEntity: Flow<TrainingProgramEntity?> = dao.observeActive()

    /** Emits the rebuilt active program whenever the program row changes. */
    val activeProgram: Flow<ActiveProgram?> = dao.observeActive().map { it?.let { e -> rebuild(e) } }

    suspend fun active(): ActiveProgram? = dao.active()?.let { rebuild(it) }

    /** Generates and stores a new personal program; the previous program stays in history but becomes inactive. */
    suspend fun create(profile: UserProfile): ActiveProgram {
        val generated = ProgramGenerator.generate(profile)
        val start = Analytics.weekStart(time.today()).toEpochDay()
        db.withTransaction {
            dao.deactivateAll()
            val t = generated.template
            val programId = dao.insertProgram(
                TrainingProgramEntity(
                    level = t.level.name, objective = generated.objective.name, name = t.name, summary = t.summary,
                    suggestedDuration = t.suggestedDuration, splitRationale = t.splitRationale, startEpochDay = start,
                    active = true, minRirCompound = t.minRirCompound, minRirIsolation = t.minRirIsolation,
                    adjustments = generated.adjustments.joinToString("\n"), createdAtMs = time.now()
                )
            )
            generated.blocks.forEachIndexed { bi, block ->
                dao.insertWeeks(block.weeks.mapIndexed { wi, w ->
                    TrainingWeekEntity(
                        programId = programId, blockIndex = bi, blockName = block.name, blockEmphasis = block.emphasis.name,
                        weekIndex = wi, phase = w.phase.name, targetRir = w.targetRir, isDeload = w.isDeload,
                        setFactor = w.setFactor, loadFactor = w.loadFactor
                    )
                })
                for (day in block.days) {
                    val dayId = dao.insertDay(WorkoutDayEntity(programId = programId, blockIndex = bi, slot = day.slot, name = day.name, focus = day.focus, estimatedMinutes = day.duration.totalMinutes))
                    dao.insertPlanned(day.exercises.mapIndexed { i, pe -> pe.toEntity(dayId, i) })
                }
            }
        }
        return active()!!
    }

    /** Replaces an exercise in the program for all future sessions (e.g. a machine the gym does not have). */
    suspend fun swapPermanently(plannedId: Long, newExerciseId: String, reason: String) {
        val item = dao.plannedById(plannedId) ?: return
        val newEx = ExerciseCatalog[newExerciseId]
        val reps = if (newEx.timed != ExerciseCatalog[item.exerciseId].timed) newEx.recommendedReps else item.repsMin..item.repsMax
        dao.updatePlanned(
            item.copy(
                exerciseId = newExerciseId, originalExerciseId = item.originalExerciseId ?: item.exerciseId,
                repsMin = reps.first, repsMax = reps.last, note = reason
            )
        )
        val active = active() ?: return
        // Keep the stored duration estimate honest after the swap.
        for (block in active.program.blocks.withIndex()) for (day in block.value.days) {
            val id = active.dayIds[block.index to day.slot] ?: continue
            dao.updateDayMinutes(id, ProgramGenerator.durationOf(day.exercises).totalMinutes)
        }
    }

    private suspend fun rebuild(e: TrainingProgramEntity): ActiveProgram {
        val weeks = dao.weeks(e.id)
        val days = dao.days(e.id)
        val planned = dao.planned(e.id).groupBy { it.dayId }
        val level = enumOr(e.level, TrainingLevel.BEGINNER)
        val objective = enumOr(e.objective, Objective.HYPERTROPHY)
        val template = ProgramTemplates.forLevel(level, objective)
        val dayIds = mutableMapOf<Pair<Int, Int>, Long>()
        val plannedIds = mutableMapOf<Triple<Int, Int, Int>, Long>()
        val blockCount = (weeks.maxOfOrNull { it.blockIndex } ?: 0) + 1
        val blocks = (0 until blockCount).map { bi ->
            val bWeeks = weeks.filter { it.blockIndex == bi }.sortedBy { it.weekIndex }
            val bDays = days.filter { it.blockIndex == bi }.sortedBy { it.slot }.map { d ->
                dayIds[bi to d.slot] = d.id
                val items = planned[d.id].orEmpty().sortedBy { it.position }.filter { ExerciseCatalog.find(it.exerciseId) != null }
                items.forEach { plannedIds[Triple(bi, d.slot, it.position)] = it.id }
                val exercises = items.map { it.toDomain() }
                PlannedDay(d.slot, d.name, d.focus, exercises, ProgramGenerator.durationOf(exercises))
            }
            PlannedBlock(
                name = bWeeks.firstOrNull()?.blockName ?: "Block ${bi + 1}",
                emphasis = enumOr(bWeeks.firstOrNull()?.blockEmphasis ?: "", objective),
                days = bDays,
                weeks = bWeeks.map { WeekPlan(enumOr(it.phase, Phase.BUILD), it.targetRir, it.isDeload, it.setFactor, it.loadFactor) }
            )
        }
        val program = GeneratedProgram(
            template = template.copy(minRirCompound = e.minRirCompound, minRirIsolation = e.minRirIsolation),
            objective = objective,
            blocks = blocks,
            adjustments = e.adjustments.split('\n').filter { it.isNotBlank() }
        )
        return ActiveProgram(e, program, dayIds, plannedIds)
    }
}

private fun parseTempo(s: String): Tempo {
    val p = s.split('-').mapNotNull { it.toIntOrNull() }
    return if (p.size == 4) Tempo(p[0], p[1], p[2], p[3]) else Tempo.STANDARD
}

fun PlannedExercise.toEntity(dayId: Long, position: Int) = PlannedExerciseEntity(
    dayId = dayId, position = position, exerciseId = exerciseId, originalExerciseId = originalExerciseId,
    sets = prescription.sets, repsMin = prescription.reps.first, repsMax = prescription.reps.last,
    restSeconds = prescription.restSeconds, role = prescription.role.name, technique = prescription.technique.name,
    tempo = prescription.tempo.label, rirOffset = prescription.rirOffset, note = note ?: prescription.note
)

fun PlannedExerciseEntity.toDomain() = PlannedExercise(
    exerciseId = exerciseId,
    prescription = Prescription(
        exerciseId = exerciseId, sets = sets, reps = repsMin..repsMax, restSeconds = restSeconds,
        role = enumOr(role, SlotRole.ACCESSORY), technique = enumOr(technique, Technique.STRAIGHT),
        tempo = parseTempo(tempo), rirOffset = rirOffset
    ),
    originalExerciseId = originalExerciseId,
    note = note
)
