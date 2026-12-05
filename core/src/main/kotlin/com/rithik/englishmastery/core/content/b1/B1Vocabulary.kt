package com.rithik.englishmastery.core.content.b1

import com.rithik.englishmastery.core.content.a1.A1Topic
import com.rithik.englishmastery.core.content.a1.A1Vocabulary
import com.rithik.englishmastery.core.model.CefrLevel
import com.rithik.englishmastery.core.model.VocabWord

/** The B1 word and phrase list, grouped into topics (same line format as A1 and A2). */
internal object B1Vocabulary {
    val topics: List<A1Topic> = B1Words1.topics + B1Words2.topics + B1Words3.topics + B1Words4.topics + B1Words5.topics + B1Words6.topics + B1Words7.topics + B1Words8.topics + B1Words9.topics + B1Words10.topics + B1Phrases1.topics + B1Phrases2.topics + B1Phrases3.topics + B1Phrases4.topics + B1Phrases5.topics
    val words: List<VocabWord> = A1Vocabulary.parse(topics, CefrLevel.B1)
}
