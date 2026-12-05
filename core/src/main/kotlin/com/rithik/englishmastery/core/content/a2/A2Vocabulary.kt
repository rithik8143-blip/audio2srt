package com.rithik.englishmastery.core.content.a2

import com.rithik.englishmastery.core.content.a1.A1Vocabulary
import com.rithik.englishmastery.core.model.CefrLevel
import com.rithik.englishmastery.core.model.VocabWord

/** The A2 word and phrase list, grouped into topics (same line format as A1). */
internal object A2Vocabulary {
    val topics = A2Words1.topics + A2Words2.topics + A2Words3.topics + A2Words4.topics + A2Words5.topics + A2Words6.topics + A2Words7.topics + A2Words8.topics + A2Words9.topics + A2Words10.topics +
        A2Phrases1.topics + A2Phrases2.topics + A2Phrases3.topics + A2Phrases4.topics + A2Phrases5.topics
    val words: List<VocabWord> = A1Vocabulary.parse(topics, CefrLevel.A2)
}
