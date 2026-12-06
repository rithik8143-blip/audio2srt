package com.rithik.englishmastery.core.content.b2

import com.rithik.englishmastery.core.content.a1.A1Topic
import com.rithik.englishmastery.core.content.a1.A1Vocabulary
import com.rithik.englishmastery.core.model.CefrLevel
import com.rithik.englishmastery.core.model.VocabWord

/** The B2 word and phrase list, grouped into topics (same line format as A1–B1). */
internal object B2Vocabulary {
    val topics: List<A1Topic> = B2Words1.topics + B2Words2.topics + B2Words3.topics + B2Words4.topics + B2Words5.topics + B2Words6.topics + B2Words7.topics + B2Words8.topics + B2Words9.topics + B2Words10.topics + B2Words11.topics + B2Words12.topics + B2Words13.topics + B2Words14.topics + B2Phrases1.topics + B2Phrases2.topics + B2Phrases3.topics + B2Phrases4.topics + B2Phrases5.topics + B2Phrases6.topics
    val words: List<VocabWord> = A1Vocabulary.parse(topics, CefrLevel.B2)
}
