package com.rithik.englishmastery.core.content

/** Entry point to all built-in content. Built once, lazily. */
object Curriculum {
    val data: CurriculumData by lazy {
        CurriculumData(
            lessons = SentenceLessons.all + OrganizingLessons.all + GrammarLessons.all +
                VocabularyContent.lessons + ReadingContent.lessons,
            rules = Rules.all,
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
