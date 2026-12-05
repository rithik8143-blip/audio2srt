package com.rithik.englishmastery.core.content.b1

import com.rithik.englishmastery.core.content.a1.A1Bank
import com.rithik.englishmastery.core.content.a2.A2Step
import com.rithik.englishmastery.core.content.lesson
import com.rithik.englishmastery.core.model.CefrLevel.B1
import com.rithik.englishmastery.core.model.Lesson
import com.rithik.englishmastery.core.model.Module

/** B1 steps for Sentence Construction (sc-b1-*, orders 3–27) and Organizing Thoughts (ot-b1-*, orders 4–23). */
internal object B1Steps {

    private fun build(s: A2Step, module: Module, prefix: String, order: Int): Lesson {
        val id = "$prefix-b1-${s.id}"
        return lesson(id, module, B1, order, s.title, s.summary, s.rules, minutes = 15) {
            s.sections.forEach { section(it.heading, it.body, *it.examples) }
            exercises(s.category, s.rules) { A1Bank.parse(this, s.lines, id) }
        }
    }

    val sentence: List<A2Step> = B1SentenceSteps1.all + B1SentenceSteps2.all
    val organizing: List<A2Step> = B1OrganizingSteps1.all + B1OrganizingSteps2.all

    val lessons: List<Lesson> =
        sentence.mapIndexed { i, s -> build(s, Module.SENTENCE_CONSTRUCTION, "sc", 3 + i) } +
            organizing.mapIndexed { i, s -> build(s, Module.ORGANIZING_THOUGHTS, "ot", 4 + i) }
}
