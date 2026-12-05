package com.rithik.englishmastery.core.content.b1

import com.rithik.englishmastery.core.content.a1.A1Bank
import com.rithik.englishmastery.core.content.a2.A2Situation
import com.rithik.englishmastery.core.content.lesson
import com.rithik.englishmastery.core.model.CefrLevel.B1
import com.rithik.englishmastery.core.model.Lesson
import com.rithik.englishmastery.core.model.MistakeCategory
import com.rithik.englishmastery.core.model.Module

/**
 * Real-life English at B1 (80 situations): negotiating, complaining formally, giving opinions,
 * handling misunderstandings, explaining problems and dealing with services and officials.
 */
internal object B1Situations {

    private fun build(s: A2Situation, order: Int): Lesson {
        val id = "rl-b1-${s.id}"
        return lesson(id, Module.REAL_LIFE, B1, order, s.title, s.summary, listOf("sentence-basics"), minutes = 20) {
            section("Key phrases", "At B1, use these phrases flexibly: add reasons, conditions and polite softeners such as 'I'm afraid', 'I was wondering' and 'Would it be possible…?'.", *s.phrases.toTypedArray())
            section("Model dialogue", s.dialogue)
            section("Sound natural", s.tip)
            exercises(MistakeCategory.STYLE, listOf("sentence-basics")) { A1Bank.parse(this, s.lines, id) }
        }
    }

    val all: List<A2Situation> = B1Situations1.all + B1Situations2.all + B1Situations3.all + B1Situations4.all + B1Situations5.all + B1Situations6.all + B1Situations7.all + B1Situations8.all

    val lessons: List<Lesson> = all.mapIndexed { i, s -> build(s, 101 + i) }
}
