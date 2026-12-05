package com.rithik.englishmastery.core.content.b1

import com.rithik.englishmastery.core.content.a1.A1Bank
import com.rithik.englishmastery.core.content.a2.A2Write
import com.rithik.englishmastery.core.content.lesson
import com.rithik.englishmastery.core.model.CefrLevel.B1
import com.rithik.englishmastery.core.model.Lesson
import com.rithik.englishmastery.core.model.MistakeCategory
import com.rithik.englishmastery.core.model.Module

/**
 * 60 B1 writing assignments: formal and informal emails, applications, complaints, reports, reviews,
 * articles, opinion and for-and-against essays, stories and summaries — each with a model, a plan and practice.
 */
internal object B1Writing {

    private fun build(w: A2Write, order: Int): Lesson {
        val id = "wr-b1-${w.id}"
        return lesson(id, Module.ORGANIZING_THOUGHTS, B1, order, "Writing: ${w.title}", w.summary, listOf("logical-order"), minutes = 25) {
            section("Model text", w.model.trimIndent())
            section("Plan before you write", "At B1, each step is usually one short paragraph. Link your ideas with words like however, as a result and for example.", *w.plan.toTypedArray())
            section("Useful phrases", "Use some of these in your own text, and change them to fit your ideas.", *w.phrases.toTypedArray())
            exercises(MistakeCategory.THOUGHT_ORGANIZATION, listOf("logical-order")) { A1Bank.parse(this, w.lines, id) }
        }
    }

    val all: List<A2Write> = B1Writing1.all + B1Writing2.all + B1Writing3.all + B1Writing4.all + B1Writing5.all + B1Writing6.all

    val lessons: List<Lesson> = all.mapIndexed { i, w -> build(w, 301 + i) }
}
