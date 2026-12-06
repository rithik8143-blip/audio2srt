package com.rithik.englishmastery.core.content.b1

import com.rithik.englishmastery.core.model.CefrLevel
import com.rithik.englishmastery.core.model.Exercise
import com.rithik.englishmastery.core.model.ExerciseType
import com.rithik.englishmastery.core.model.Lesson

/**
 * Progressive difficulty for B1 and B2 (1 = easiest .. 5 = hardest within the level).
 * Lessons are written from easier to harder inside each module, so a lesson's position sets a base band (1–4);
 * production tasks (correcting, transforming, combining, dictation, writing) are one step harder than recognition tasks.
 * Revision uses the value: harder items come back sooner.
 */
internal object B1Difficulty {
    private val production = setOf(ExerciseType.CORRECT_SENTENCE, ExerciseType.TRANSFORM, ExerciseType.COMBINE_SENTENCES, ExerciseType.DICTATION)

    private fun step(e: Exercise) = if (e.type.openEnded || e.type in production) 1 else 0

    fun apply(lessons: List<Lesson>): List<Lesson> {
        val ranked = lessons.filter { it.level == CefrLevel.B1 || it.level == CefrLevel.B2 }.groupBy { it.level to it.module }.flatMap { (_, ls) ->
            val sorted = ls.sortedBy { it.order }
            sorted.mapIndexed { i, l -> l.id to 1 + (4 * i) / sorted.size }
        }.toMap()
        return lessons.map { l ->
            val band = ranked[l.id] ?: return@map l
            l.copy(exercises = l.exercises.map { it.copy(difficulty = (band + step(it)).coerceIn(1, 5)) })
        }
    }

    /** Exam items are harder than lesson practice: bands 2–4 by position in each section (sections run easier → harder), plus the production step. */
    fun applyExam(items: List<Exercise>): List<Exercise> {
        val bySection = items.groupBy { it.id.substringBeforeLast('-') }
        return bySection.flatMap { (_, sec) -> sec.mapIndexed { i, e -> e.copy(difficulty = (2 + (3 * i) / sec.size + step(e)).coerceIn(1, 5)) } }
    }
}
