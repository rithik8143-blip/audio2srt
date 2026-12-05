package com.rithik.englishmastery.core.content.a1

import com.rithik.englishmastery.core.content.Ex
import com.rithik.englishmastery.core.model.CefrLevel
import com.rithik.englishmastery.core.model.MistakeCategory
import com.rithik.englishmastery.core.model.ReadingPassage
import com.rithik.englishmastery.core.model.Skill
import com.rithik.englishmastery.core.model.TopicCategory

/** One A1 text. [questions]: one per line, "question|correct answer|wrong|wrong|why". */
internal class A1Text(
    val id: String, val title: String, val kind: String, val topic: TopicCategory,
    val text: String, val questions: String,
)

/** 44 extra A1 reading texts (stories, messages, notices, emails, timetables, adverts) with comprehension questions. */
internal object A1Readings {
    val texts: List<A1Text> = A1Texts1.all + A1Texts2.all

    val passages: List<ReadingPassage> = build(texts, CefrLevel.A1, "rd-a1-")

    /** Builds passages for any level from compact texts (question lines: question|correct|wrong|wrong|why). */
    fun build(list: List<A1Text>, level: CefrLevel, prefix: String): List<ReadingPassage> = list.map { t ->
        val id = prefix + t.id
        val ex = Ex(id, Skill.READING, level, MistakeCategory.READING, emptyList(), t.topic)
        t.questions.trimIndent().lines().map { it.trim() }.filter { it.isNotEmpty() }.forEach { line ->
            val p = line.split("|").map { it.trim() }
            require(p.size == 5) { "$id: bad question line: $line" }
            ex.mcq(p[0], listOf(p[1], p[2], p[3]), 0, p[4])
        }
        ReadingPassage(id, level, t.title, t.kind, t.topic, t.text.trimIndent().trim(), ex.list)
    }
}
