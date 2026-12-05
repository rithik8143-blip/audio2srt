package com.rithik.englishmastery.core.content.a2

import com.rithik.englishmastery.core.content.a1.A1Bank
import com.rithik.englishmastery.core.content.lesson
import com.rithik.englishmastery.core.model.CefrLevel.A2
import com.rithik.englishmastery.core.model.Lesson
import com.rithik.englishmastery.core.model.MistakeCategory
import com.rithik.englishmastery.core.model.Module

/** One A2 real-life situation. [phrases]: "phrase | when to use it". [lines]: A1Bank format. */
internal class A2Situation(
    val id: String, val title: String, val summary: String, val phrases: List<String>,
    val dialogue: String, val tip: String, val lines: String,
)

/**
 * Real-life English at A2 (60 situations): longer conversations with problems to solve,
 * polite requests, explaining, complaining and making arrangements.
 */
internal object A2Situations {

    private fun build(s: A2Situation, order: Int): Lesson {
        val id = "rl-a2-${s.id}"
        return lesson(id, Module.REAL_LIFE, A2, order, s.title, s.summary, listOf("sentence-basics"), minutes = 15) {
            section("Key phrases", "Learn these as complete chunks. At A2 you can also change them: add a reason, a time or a polite word.", *s.phrases.toTypedArray())
            section("Model dialogue", s.dialogue)
            section("Sound natural", s.tip)
            exercises(MistakeCategory.STYLE, listOf("sentence-basics")) { A1Bank.parse(this, s.lines, id) }
        }
    }

    val all: List<A2Situation> =
        A2Situations1.all + A2Situations2.all + A2Situations3.all + A2Situations4.all + A2Situations5.all + A2Situations6.all

    val lessons: List<Lesson> = all.mapIndexed { i, s -> build(s, 101 + i) }
}
