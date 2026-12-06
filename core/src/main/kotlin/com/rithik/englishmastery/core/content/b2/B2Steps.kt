package com.rithik.englishmastery.core.content.b2

import com.rithik.englishmastery.core.content.a1.A1Bank
import com.rithik.englishmastery.core.content.a2.A2Step
import com.rithik.englishmastery.core.content.lesson
import com.rithik.englishmastery.core.model.CefrLevel.B2
import com.rithik.englishmastery.core.model.Lesson
import com.rithik.englishmastery.core.model.Module

/** B2 steps for Sentence Construction (sc-b2-*, orders 3–27) and Organizing Thoughts (ot-b2-*, orders 4–23). */
internal object B2Steps {

    private fun build(s: A2Step, module: Module, prefix: String, order: Int): Lesson {
        val id = "$prefix-b2-${s.id}"
        return lesson(id, module, B2, order, s.title, s.summary, s.rules, minutes = 15) {
            s.sections.forEach { section(it.heading, it.body, *it.examples) }
            exercises(s.category, s.rules) { A1Bank.parse(this, s.lines, id) }
        }
    }

    val sentence: List<A2Step> = B2SentenceSteps1.all + B2SentenceSteps2.all
    val organizing: List<A2Step> = B2OrganizingSteps1.all + B2OrganizingSteps2.all

    val lessons: List<Lesson> =
        sentence.mapIndexed { i, s -> build(s, Module.SENTENCE_CONSTRUCTION, "sc", 3 + i) } +
            organizing.mapIndexed { i, s -> build(s, Module.ORGANIZING_THOUGHTS, "ot", 4 + i) }
}
