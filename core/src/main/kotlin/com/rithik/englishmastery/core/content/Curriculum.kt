package com.rithik.englishmastery.core.content

import com.rithik.englishmastery.core.content.a1.A1Grammar
import com.rithik.englishmastery.core.content.a2.A2Grammar
import com.rithik.englishmastery.core.content.a1.A1Bank
import com.rithik.englishmastery.core.content.a1.A1ExamBank
import com.rithik.englishmastery.core.content.a1.A1Lessons
import com.rithik.englishmastery.core.content.a1.A1Listening
import com.rithik.englishmastery.core.content.a1.A1Situations

/** Entry point to all built-in content. Built once, lazily. */
object Curriculum {
    val data: CurriculumData by lazy {
        CurriculumData(
            lessons = (SentenceLessons.all + A1Lessons.sentence + OrganizingLessons.all + A1Lessons.organizing + GrammarLessons.all.map { A1Grammar.extend(it) } + A1Grammar.lessons + A2Grammar.lessons + com.rithik.englishmastery.core.content.b1.B1Grammar.lessons + com.rithik.englishmastery.core.content.b2.B2Grammar.lessons +
                VocabularyContent.lessons + ReadingContent.lessons + A1Listening.lessons + com.rithik.englishmastery.core.content.a2.A2Listening.lessons + com.rithik.englishmastery.core.content.b1.B1Listening.lessons + com.rithik.englishmastery.core.content.b2.B2Listening.lessons + A1Situations.lessons + com.rithik.englishmastery.core.content.a2.A2Situations.lessons + com.rithik.englishmastery.core.content.b1.B1Situations.lessons + com.rithik.englishmastery.core.content.b2.B2Situations.lessons + com.rithik.englishmastery.core.content.a2.A2Writing.lessons + com.rithik.englishmastery.core.content.b1.B1Writing.lessons + com.rithik.englishmastery.core.content.b2.B2Writing.lessons + com.rithik.englishmastery.core.content.a2.A2Steps.lessons + com.rithik.englishmastery.core.content.b1.B1Steps.lessons + com.rithik.englishmastery.core.content.b2.B2Steps.lessons).map { A1Bank.apply(it) }.let { com.rithik.englishmastery.core.content.b1.B1Difficulty.apply(it) },
            rules = Rules.all + A1Grammar.rules + A2Grammar.rules + com.rithik.englishmastery.core.content.b1.B1Grammar.rules + com.rithik.englishmastery.core.content.b2.B2Grammar.rules,
            vocabulary = VocabularyContent.words,
            readings = ReadingContent.passages,
            topics = Topics.all,
            frameworks = OrganizingLessons.frameworks,
            placement = PlacementContent.all,
            placementPassages = PlacementContent.passages,
            examBank = A1ExamBank.items + com.rithik.englishmastery.core.content.a2.A2ExamBank.items + com.rithik.englishmastery.core.content.b1.B1Difficulty.applyExam(com.rithik.englishmastery.core.content.b1.B1ExamBank.items) + com.rithik.englishmastery.core.content.b1.B1Difficulty.applyExam(com.rithik.englishmastery.core.content.b2.B2ExamBank.items),
            examReadings = A1ExamBank.readings + com.rithik.englishmastery.core.content.a2.A2ExamBank.readings + com.rithik.englishmastery.core.content.b1.B1ExamBank.readings + com.rithik.englishmastery.core.content.b2.B2ExamBank.readings,
        )
    }

    /** Rule ids the correction engine uses directly (beyond the pattern library). */
    val engineRuleIds = setOf("word-order", "logical-order", "articles", "an-vs-a", "plural-nouns", "sva", "pronouns", "prep-collocations", "compound-sentences")
}
