package com.rithik.englishmastery.core.content.a2

import com.rithik.englishmastery.core.content.a1.A1Bank
import com.rithik.englishmastery.core.content.lesson
import com.rithik.englishmastery.core.model.CefrLevel.A2
import com.rithik.englishmastery.core.model.Lesson
import com.rithik.englishmastery.core.model.MistakeCategory
import com.rithik.englishmastery.core.model.Module

/** A teaching section: heading, explanation and examples ("✗ wrong | why" marks a mistake). */
internal class Sec(val heading: String, val body: String, vararg val examples: String)

/** One A2 step in Sentence Construction or Organizing Thoughts. [lines] use the A1Bank format. */
internal class A2Step(
    val id: String, val title: String, val summary: String, val rules: List<String>,
    val category: MistakeCategory, val sections: List<Sec>, val lines: String,
)

/** A2 steps for Sentence Construction (sc-a2-*) and Organizing Thoughts (ot-a2-*). */
internal object A2Steps {

    private fun build(s: A2Step, module: Module, prefix: String, order: Int): Lesson {
        val id = "$prefix-a2-${s.id}"
        return lesson(id, module, A2, order, s.title, s.summary, s.rules, minutes = 15) {
            s.sections.forEach { section(it.heading, it.body, *it.examples) }
            exercises(s.category, s.rules) { A1Bank.parse(this, s.lines, id) }
        }
    }

    val lessons: List<Lesson> =
        A2SentenceSteps.all.mapIndexed { i, s -> build(s, Module.SENTENCE_CONSTRUCTION, "sc", 3 + i) } +
            A2OrganizingSteps.all.mapIndexed { i, s -> build(s, Module.ORGANIZING_THOUGHTS, "ot", 3 + i) }
}
