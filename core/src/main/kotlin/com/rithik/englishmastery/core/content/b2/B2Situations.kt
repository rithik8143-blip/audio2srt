package com.rithik.englishmastery.core.content.b2

import com.rithik.englishmastery.core.content.a1.A1Bank
import com.rithik.englishmastery.core.content.a2.A2Situation
import com.rithik.englishmastery.core.content.lesson
import com.rithik.englishmastery.core.model.CefrLevel.B2
import com.rithik.englishmastery.core.model.Lesson
import com.rithik.englishmastery.core.model.MistakeCategory
import com.rithik.englishmastery.core.model.Module

/**
 * Real-life English at B2 (80 situations): leading, negotiating, persuading, mediating,
 * handling sensitive conversations and speaking with confidence in professional and public settings.
 */
internal object B2Situations {

    private fun build(s: A2Situation, order: Int): Lesson {
        val id = "rl-b2-${s.id}"
        return lesson(id, Module.REAL_LIFE, B2, order, s.title, s.summary, listOf("sentence-basics"), minutes = 20) {
            section("Key phrases", "At B2, adapt these phrases to the person and the situation: balance directness with tact, support your points with reasons and evidence, and manage the conversation (summarise, redirect, check understanding).", *s.phrases.toTypedArray())
            section("Model dialogue", s.dialogue)
            section("Sound natural", s.tip)
            exercises(MistakeCategory.STYLE, listOf("sentence-basics")) { A1Bank.parse(this, s.lines, id) }
        }
    }

    val all: List<A2Situation> = B2Situations1.all + B2Situations2.all + B2Situations3.all + B2Situations4.all + B2Situations5.all + B2Situations6.all + B2Situations7.all + B2Situations8.all

    val lessons: List<Lesson> = all.mapIndexed { i, s -> build(s, 101 + i) }
}
