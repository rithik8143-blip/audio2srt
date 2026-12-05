package com.rithik.englishmastery.core.content.b1

import com.rithik.englishmastery.core.content.Ex
import com.rithik.englishmastery.core.content.a1.A1Bank
import com.rithik.englishmastery.core.content.a1.A1Readings
import com.rithik.englishmastery.core.model.CefrLevel
import com.rithik.englishmastery.core.model.Exercise
import com.rithik.englishmastery.core.model.MistakeCategory
import com.rithik.englishmastery.core.model.ReadingPassage
import com.rithik.englishmastery.core.model.Skill

/**
 * B1 examination bank: items that never appear in lessons. Used by the B1 stage examination
 * and split into 12 fixed mock examinations (the stage exam keeps every 5th item and the last passages for itself).
 */
internal object B1ExamBank {

    private fun section(prefix: String, skill: Skill, cat: MistakeCategory, rules: List<String>, lines: String): List<Exercise> {
        val ex = Ex("exam-b1-$prefix", skill, CefrLevel.B1, cat, rules)
        A1Bank.parse(ex, lines, "exam-b1-$prefix")
        return ex.list
    }

    val items: List<Exercise> =
        section("gr", Skill.GRAMMAR, MistakeCategory.TENSES, emptyList(), B1ExamGrammar.LINES) +
            section("sc", Skill.SENTENCE, MistakeCategory.SENTENCE_STRUCTURE, listOf("sentence-basics", "word-order"), B1ExamSkills.SENTENCE) +
            section("ot", Skill.ORGANIZING, MistakeCategory.THOUGHT_ORGANIZATION, listOf("logical-order"), B1ExamSkills.ORGANIZING) +
            section("vo", Skill.VOCABULARY, MistakeCategory.VOCABULARY, emptyList(), B1ExamSkills.VOCABULARY) +
            section("li", Skill.LISTENING, MistakeCategory.VOCABULARY, emptyList(), B1ExamSkills.LISTENING)

    val readings: List<ReadingPassage> = A1Readings.build(B1ExamReadings.all, CefrLevel.B1, "exam-b1-rd-")
}
