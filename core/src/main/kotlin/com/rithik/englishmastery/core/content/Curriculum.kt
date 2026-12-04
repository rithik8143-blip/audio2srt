package com.rithik.englishmastery.core.content

import com.rithik.englishmastery.core.content.a1.A1Grammar

/** Entry point to all built-in content. Built once, lazily. */
object Curriculum {
    val data: CurriculumData by lazy {
        CurriculumData(
            lessons = SentenceLessons.all + OrganizingLessons.all + GrammarLessons.all.map { A1Grammar.extend(it) } + A1Grammar.lessons +
                VocabularyContent.lessons + ReadingContent.lessons,
            rules = Rules.all + A1Grammar.rules,
            vocabulary = VocabularyContent.words,
            readings = ReadingContent.passages,
            topics = Topics.all,
            frameworks = OrganizingLessons.frameworks,
            placement = PlacementContent.all,
            placementPassages = PlacementContent.passages,
        )
    }

    /** Rule ids the correction engine uses directly (beyond the pattern library). */
    val engineRuleIds = setOf("word-order", "logical-order", "articles", "an-vs-a", "plural-nouns", "sva", "pronouns", "prep-collocations", "compound-sentences")
}
