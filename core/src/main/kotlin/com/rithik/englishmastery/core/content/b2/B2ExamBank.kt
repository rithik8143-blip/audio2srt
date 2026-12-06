package com.rithik.englishmastery.core.content.b2

import com.rithik.englishmastery.core.content.Ex
import com.rithik.englishmastery.core.content.a1.A1Bank
import com.rithik.englishmastery.core.content.a1.A1Readings
import com.rithik.englishmastery.core.model.CefrLevel
import com.rithik.englishmastery.core.model.Exercise
import com.rithik.englishmastery.core.model.MistakeCategory
import com.rithik.englishmastery.core.model.ReadingPassage
import com.rithik.englishmastery.core.model.Skill

/**
 * B2 examination bank: items that never appear in lessons. Used by the B2 stage examination
 * and split into 12 fixed mock examinations (the stage exam keeps every 5th item and the last passages for itself).
 */
internal object B2ExamBank {

    private fun section(prefix: String, skill: Skill, cat: MistakeCategory, rules: List<String>, lines: String): List<Exercise> {
        val ex = Ex("exam-b2-$prefix", skill, CefrLevel.B2, cat, rules)
        A1Bank.parse(ex, lines, "exam-b2-$prefix")
        return ex.list
    }

    val items: List<Exercise> =
        section("gr", Skill.GRAMMAR, MistakeCategory.TENSES, emptyList(), B2ExamGrammar.LINES) +
            section("sc", Skill.SENTENCE, MistakeCategory.SENTENCE_STRUCTURE, listOf("sentence-basics", "word-order"), B2ExamSkills.SENTENCE) +
            section("ot", Skill.ORGANIZING, MistakeCategory.THOUGHT_ORGANIZATION, listOf("logical-order"), B2ExamSkills.ORGANIZING) +
            section("vo", Skill.VOCABULARY, MistakeCategory.VOCABULARY, emptyList(), B2ExamSkills.VOCABULARY) +
            section("li", Skill.LISTENING, MistakeCategory.VOCABULARY, emptyList(), B2ExamSkills.LISTENING)

    val readings: List<ReadingPassage> = A1Readings.build(B2ExamReadings.all, CefrLevel.B2, "exam-b2-rd-")
}
