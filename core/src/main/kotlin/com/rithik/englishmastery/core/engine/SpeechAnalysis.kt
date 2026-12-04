package com.rithik.englishmastery.core.engine

/** One line of the speaking self-assessment rubric. */
data class RubricItem(val id: String, val title: String, val question: String)

/**
 * Speaking practice is done aloud without recording. The learner rates the attempt with this
 * rubric, and the average becomes the speaking evidence used for mastery.
 */
object SpeechAnalysis {

    val rubric = listOf(
        RubricItem("task", "Task completion", "Did I answer the whole prompt?"),
        RubricItem("organization", "Organization", "Did I have a clear beginning, middle and end?"),
        RubricItem("grammar", "Grammar accuracy", "Were my sentences complete and correct?"),
        RubricItem("vocabulary", "Vocabulary", "Did I use precise words, not only simple ones?"),
        RubricItem("fluency", "Fluency", "Did I keep going without long stops or restarting?"),
        RubricItem("clarity", "Clarity", "Would a listener understand me easily on the first listen?"),
    )

    /** Rubric scores (1..5 each) → 0..1. */
    fun score(scores: Map<String, Int>): Double = if (scores.isEmpty()) 0.0 else scores.values.average() / 5.0
}
