package com.rithik.englishmastery.core.content.b2

import com.rithik.englishmastery.core.content.a1.A1Bank
import com.rithik.englishmastery.core.content.a2.A2Write
import com.rithik.englishmastery.core.content.lesson
import com.rithik.englishmastery.core.model.CefrLevel.B2
import com.rithik.englishmastery.core.model.Lesson
import com.rithik.englishmastery.core.model.MistakeCategory
import com.rithik.englishmastery.core.model.Module

/**
 * 60 B2 writing assignments: professional letters, discursive and argumentative essays, reports, proposals,
 * reviews, feature articles, narratives, summaries and academic writing — each with a model, a plan and practice.
 */
internal object B2Writing {

    private fun build(w: A2Write, order: Int): Lesson {
        val id = "wr-b2-${w.id}"
        return lesson(id, Module.ORGANIZING_THOUGHTS, B2, order, "Writing: ${w.title}", w.summary, listOf("logical-order"), minutes = 25) {
            section("Model text", w.model.trimIndent())
            section("Plan before you write", "At B2, each step is a developed paragraph with a clear topic sentence and support. Vary your linking (whereas, consequently, nevertheless, in contrast) and adapt the register to the reader.", *w.plan.toTypedArray())
            section("Useful phrases", "Use some of these in your own text, and change them to fit your ideas.", *w.phrases.toTypedArray())
            exercises(MistakeCategory.THOUGHT_ORGANIZATION, listOf("logical-order")) { A1Bank.parse(this, w.lines, id) }
        }
    }

    val all: List<A2Write> = B2Writing1.all + B2Writing2.all + B2Writing3.all + B2Writing4.all + B2Writing5.all + B2Writing6.all

    val lessons: List<Lesson> = all.mapIndexed { i, w -> build(w, 301 + i) }
}
