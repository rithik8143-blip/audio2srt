package com.rithik.englishmastery.core.content.a2

import com.rithik.englishmastery.core.content.a1.A1Bank
import com.rithik.englishmastery.core.content.grammarLesson
import com.rithik.englishmastery.core.model.CefrLevel
import com.rithik.englishmastery.core.model.GrammarRule
import com.rithik.englishmastery.core.model.Lesson

/** One A2 grammar topic: its rule (explanation) and its hand-written exercises (A1Bank line format). */
internal class A2Topic(val id: String, val order: Int, val rule: GrammarRule, val summary: String, val lines: String)

internal fun a2Lesson(t: A2Topic): Lesson =
    grammarLesson(t.id, CefrLevel.A2, t.order, t.rule, summary = t.summary) { A1Bank.parse(this, t.lines, t.id) }

/** All A2 grammar topics added so far (the six original A2 lessons stay in GrammarLessons as overviews). */
internal object A2Grammar {
    private val topics = A2GrammarPast.topics + A2GrammarNowFuture.topics + A2GrammarPerfectCompare.topics + A2GrammarQuantityModals.topics + A2GrammarPatterns.topics + A2GrammarExtra.topics
    val rules = A2GrammarPast.rules + A2GrammarNowFuture.rules + A2GrammarPerfectCompare.rules + A2GrammarQuantityModals.rules + A2GrammarPatterns.rules + A2GrammarExtra.rules
    val lessons: List<Lesson> = topics.map { a2Lesson(it) }
}
