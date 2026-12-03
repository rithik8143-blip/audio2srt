package com.rithik.englishmastery.core.content

/** Entry point to all built-in content. Built once, lazily. */
object Curriculum {
    val data: CurriculumData by lazy {
        CurriculumData(
            lessons = SentenceLessons.all + OrganizingLessons.all + GrammarLessons.all + SpeakingContent.lessons +
                VocabularyContent.lessons + ReadingContent.lessons,
            rules = Rules.all,
            vocabulary = VocabularyContent.words,
            readings = ReadingContent.passages,
            speaking = SpeakingContent.prompts,
            topics = Topics.all,
            frameworks = OrganizingLessons.frameworks,
            placement = PlacementContent.all,
            placementPassages = PlacementContent.passages,
            extraPrompts = listOf(placementPrompt),
        )
    }

    const val PLACEMENT_PROMPT_ID = "sp-placement"

    /** The optional speaking task of the placement assessment. */
    val placementPrompt: com.rithik.englishmastery.core.model.SpeakingPrompt by lazy {
        com.rithik.englishmastery.core.model.SpeakingPrompt(
            PLACEMENT_PROMPT_ID, com.rithik.englishmastery.core.model.CefrLevel.B1, com.rithik.englishmastery.core.model.TopicCategory.EVERYDAY,
            "Placement speaking task", PlacementContent.speakingPrompt,
            listOf("Who you are", "One goal", "Why it matters", "How you will achieve it"), 60, PlacementContent.speakingModel,
            listOf("one goal I have is", "because", "to achieve it", "I'm planning to"),
        )
    }

    val placementSpeakingPrompt: String get() = PlacementContent.speakingPrompt
    val placementSpeakingModel: String get() = PlacementContent.speakingModel

    /** Rule ids the correction engine uses directly (beyond the pattern library). */
    val engineRuleIds = setOf("word-order", "logical-order", "articles", "an-vs-a", "plural-nouns", "sva", "pronouns", "prep-collocations", "compound-sentences")
}
