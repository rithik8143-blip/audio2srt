package com.rithik.ironpath.data.repo

import com.rithik.ironpath.data.db.enumOr
import com.rithik.ironpath.data.prefs.SettingsStore
import com.rithik.ironpath.domain.model.UserProfile
import com.rithik.ironpath.domain.program.PlannedDay
import com.rithik.ironpath.domain.program.SessionPlan
import com.rithik.ironpath.domain.program.SessionPlanner
import com.rithik.ironpath.domain.recovery.ReadinessLevel
import java.time.DayOfWeek
import java.time.LocalDate

data class DayPlan(
    val date: LocalDate,
    val slot: Int?,
    val absoluteWeek: Int,
    val plan: SessionPlan?,
    val programDay: PlannedDay?,
    val deload: Boolean
) {
    val isTrainingDay: Boolean get() = slot != null
}

/** Answers "what should I train on a given date?" and starts sessions with all inputs wired in. */
class TrainingCoordinator(
    private val profiles: ProfileRepository,
    private val programs: ProgramRepository,
    private val workouts: WorkoutRepository,
    private val recovery: RecoveryRepository,
    private val settings: SettingsStore,
    private val time: TimeSource
) {
    fun slotFor(profile: UserProfile, day: DayOfWeek): Int? = profile.trainingDays.indexOf(day).takeIf { it >= 0 }

    suspend fun dayPlan(date: LocalDate = time.today()): DayPlan? {
        val profile = profiles.get() ?: return null
        val program = programs.active() ?: return null
        val week = program.absoluteWeek(date)
        val deload = settings.current().deloadOverrideWeek == week
        val slot = slotFor(profile, date.dayOfWeek)
        val plan = slot?.let { SessionPlanner.plan(program.program, week, it, deloadOverride = deload) }
        val pos = SessionPlanner.weekPosition(program.program, week, deload)
        val day = slot?.let { s -> pos.block.days.firstOrNull { it.slot == s } }
        return DayPlan(date, slot, week, plan, day, deload || pos.plan.isDeload)
    }

    /** Next date (from tomorrow) that is a training day. */
    suspend fun nextTrainingDay(from: LocalDate = time.today()): DayPlan? {
        for (i in 1..7) {
            val d = dayPlan(from.plusDays(i.toLong())) ?: return null
            if (d.isTrainingDay) return d
        }
        return null
    }

    /** Starts (or resumes) a session for [slot] in the current program week. */
    suspend fun start(slot: Int): Long {
        workouts.openSessionNow()?.let { return it.id }
        val profile = profiles.get() ?: error("Profile missing")
        val program = programs.active() ?: error("Program missing")
        val week = program.absoluteWeek(time.today())
        val today = recovery.todayNow()
        val level = today?.let { enumOr(it.level, ReadinessLevel.GOOD) }
        val deload = settings.current().deloadOverrideWeek == week
        return workouts.start(profile, slot, week, level, today?.score, deload)
    }
}
