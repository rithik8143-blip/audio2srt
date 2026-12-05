package com.rithik.englishmastery.core.content.a2

import com.rithik.englishmastery.core.content.a1.A1Bank
import com.rithik.englishmastery.core.content.lesson
import com.rithik.englishmastery.core.model.CefrLevel.A2
import com.rithik.englishmastery.core.model.Lesson
import com.rithik.englishmastery.core.model.MistakeCategory
import com.rithik.englishmastery.core.model.Module

/** One A2 writing assignment: a model text, a plan, useful phrases and practice (A1Bank format; P = paragraph). */
internal class A2Write(
    val id: String, val title: String, val summary: String, val model: String,
    val plan: List<String>, val phrases: List<String>, val lines: String,
)

/** 50 A2 writing assignments: messages, emails, descriptions, stories, reviews and opinions. */
internal object A2Writing {

    private fun build(w: A2Write, order: Int): Lesson {
        val id = "wr-a2-${w.id}"
        return lesson(id, Module.ORGANIZING_THOUGHTS, A2, order, "Writing: ${w.title}", w.summary, listOf("logical-order"), minutes = 20) {
            section("Model text", w.model.trimIndent())
            section("Plan before you write", "Follow these steps in order. Each step is one or two sentences.", *w.plan.toTypedArray())
            section("Useful phrases", "Use some of these in your own text.", *w.phrases.toTypedArray())
            exercises(MistakeCategory.THOUGHT_ORGANIZATION, listOf("logical-order")) { A1Bank.parse(this, w.lines, id) }
        }
    }

    val all: List<A2Write> = A2Writing1.all + A2Writing2.all + A2Writing3.all + A2Writing4.all + A2Writing5.all

    val lessons: List<Lesson> = all.mapIndexed { i, w -> build(w, 301 + i) }
}
