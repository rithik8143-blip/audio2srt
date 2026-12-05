package com.rithik.englishmastery.core.engine

/** Long lessons are split into sets of about 20 exercises; a lesson counts as completed only when every set is done. */
object LessonSets {
    fun ranges(total: Int, size: Int = 20): List<IntRange> {
        if (total <= size + 5) return listOf(0 until total)
        val n = (total + size - 1) / size
        val per = (total + n - 1) / n
        return (0 until n).map { i -> (i * per) until minOf(total, (i + 1) * per) }.filter { !it.isEmpty() }
    }
}
