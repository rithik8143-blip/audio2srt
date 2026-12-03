package com.rithik.productivity.core.model

import kotlin.math.abs
import kotlin.math.roundToLong

/** Pure progress rules shared by the database layer, the UI and the tests. */
object ProgressMath {
    private const val EPS = 1e-9

    /** progress / target in 0..1 (capped for display). A missing or non-positive target gives 0. */
    fun fraction(progress: Double, target: Double?): Double {
        if (target == null || target <= 0.0 || !target.isFinite()) return 0.0
        return (progress / target).coerceIn(0.0, 1.0)
    }

    /** Raw (uncapped) percentage, e.g. 35 of 60 -> 58.333.. */
    fun percent(progress: Double, target: Double?): Double {
        if (target == null || target <= 0.0) return 0.0
        return progress / target * 100.0
    }

    /** Completion means reaching or exceeding the target. */
    fun isComplete(progress: Double, target: Double?): Boolean =
        target != null && target > 0.0 && progress + EPS >= target

    /**
     * Applies a requested change to a running total and returns the delta that may actually be stored,
     * so the total never becomes negative. Returns 0.0 when nothing should be recorded.
     */
    fun allowedDelta(currentTotal: Double, requestedDelta: Double): Double {
        if (!requestedDelta.isFinite()) return 0.0
        val newTotal = (currentTotal + requestedDelta).coerceAtLeast(0.0)
        val delta = roundSafe(newTotal - currentTotal)
        return if (abs(delta) < EPS) 0.0 else delta
    }

    /** Delta needed to move a total to an absolute value (clamped at 0). */
    fun deltaToReach(currentTotal: Double, desiredTotal: Double): Double =
        allowedDelta(currentTotal, desiredTotal.coerceAtLeast(0.0) - currentTotal)

    /** Removes binary floating point noise such as 0.30000000000000004. */
    fun roundSafe(v: Double): Double = (v * 1_000_000.0).roundToLong() / 1_000_000.0

    fun summarize(tasks: List<TaskItem>): PeriodSummary {
        if (tasks.isEmpty()) return PeriodSummary.EMPTY
        var completed = 0
        var cbTotal = 0; var cbDone = 0
        var nTotal = 0; var nDone = 0
        var nProgress = 0.0; var nTarget = 0.0
        for (t in tasks) {
            if (t.isCompleted) completed++
            when (t.trackingType) {
                TrackingType.CHECKBOX -> { cbTotal++; if (t.isCompleted) cbDone++ }
                TrackingType.NUMERICAL -> {
                    nTotal++
                    if (t.isCompleted) nDone++
                    val target = t.target ?: 0.0
                    if (target > 0.0) {
                        nTarget += target
                        // A task that overshoots its own target must not hide another task's shortfall.
                        nProgress += t.progress.coerceIn(0.0, target)
                    }
                }
            }
        }
        return PeriodSummary(tasks.size, completed, cbTotal, cbDone, nTotal, nDone, nProgress, nTarget)
    }

    /** Formats 35.0 as "35" and 2.5 as "2.5". */
    fun format(v: Double): String {
        val r = roundSafe(v)
        return if (r == r.toLong().toDouble()) r.toLong().toString()
        else String.format(java.util.Locale.US, "%.2f", r).trimEnd('0').trimEnd('.')
    }
}
