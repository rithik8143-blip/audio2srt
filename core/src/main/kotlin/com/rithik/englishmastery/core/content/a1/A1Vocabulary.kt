package com.rithik.englishmastery.core.content.a1

import com.rithik.englishmastery.core.model.CefrLevel
import com.rithik.englishmastery.core.model.VocabDomain
import com.rithik.englishmastery.core.model.VocabWord

/** A named set of A1 words in the compact line format (see A1Words1). */
internal data class A1Topic(val name: String, val data: String)

/** The full A1 word list, grouped into topics. */
internal object A1Vocabulary {
    private fun list(s: String): List<String> =
        if (s.isBlank() || s.trim() == "—") emptyList() else s.split(",").map { it.trim() }.filter { it.isNotEmpty() && it != "—" }

    val topics: List<A1Topic> = A1Words1.topics + A1Words2.topics + A1Words3.topics + A1Words4.topics

    val words: List<VocabWord> = parse(topics, CefrLevel.A1)

    /** Parses topic word lists (9 fields per line) for any level. */
    fun parse(topics: List<A1Topic>, level: CefrLevel): List<VocabWord> = topics.flatMap { t ->
        t.data.lines().map { it.trim() }.filter { it.isNotEmpty() }.map { line ->
            val f = line.split("|")
            require(f.size == 9) { "${level.code} word '${f.firstOrNull()}' has ${f.size} fields" }
            val topic = t.name
            VocabWord(
                word = f[0].trim(), partOfSpeech = f[1].trim(), level = level, meaning = f[2].trim(), example = f[3].trim(),
                usage = f[8].trim().takeUnless { it == "—" || it.isBlank() } ?: "A common everyday word for ${topic.lowercase()}.",
                synonyms = list(f[5]), antonyms = list(f[6]),
                collocations = f[4].split(";").map { it.trim() }.filter { it.isNotEmpty() && it != "—" },
                related = list(f[7]),
                application = "Use it when you talk about ${topic.lowercase()}. Try one of its collocations in your own sentence.",
                domain = if (topic.startsWith("Work")) VocabDomain.PROFESSIONAL else VocabDomain.EVERYDAY,
                topic = topic,
            )
        }
    }
}
