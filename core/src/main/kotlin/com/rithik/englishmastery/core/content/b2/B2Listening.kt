package com.rithik.englishmastery.core.content.b2

import com.rithik.englishmastery.core.content.a1.A1Bank
import com.rithik.englishmastery.core.content.a2.A2Listen
import com.rithik.englishmastery.core.content.lesson
import com.rithik.englishmastery.core.model.CefrLevel.B2
import com.rithik.englishmastery.core.model.Lesson
import com.rithik.englishmastery.core.model.MistakeCategory
import com.rithik.englishmastery.core.model.Module

/**
 * Built-in B2 listening (80 lessons) and listening-only pronunciation (30 lessons),
 * spoken by the phone's offline text-to-speech voice. Nothing is recorded.
 */
internal object B2Listening {

    private const val HOW = """
        Tap Play to hear the audio. Play it as many times as you need; Slow plays it more slowly.
        B2 audio is natural and fast, with several speakers, opinions and implied meaning: first listen for the main idea, attitude and purpose, then listen again for details, evidence and what is suggested but not said.
        The text appears after you check your answer.
    """

    private const val HOW_PRON = """
        These lessons train your ear. You only listen: nobody records your voice.
        Listen to each word or sentence and choose what you heard, or type it. Then say it quietly to yourself, copying the rhythm and the stress.
        At B2, notice how fast speech hides sounds and how stress and tone carry meaning: reduced forms, lost syllables, focus, contrast and attitude.
    """

    private fun build(t: A2Listen, order: Int, pronunciation: Boolean): Lesson =
        lesson("${if (pronunciation) "pr" else "li"}-b2-${t.id}", Module.LISTENING, B2, order,
            if (pronunciation) "Pronunciation: ${t.title}" else t.title, t.summary, minutes = 15) {
            section("How to practise", if (pronunciation) HOW_PRON else HOW)
            section(if (pronunciation) "The sound" else "Listen for", t.tip, *t.examples.toTypedArray())
            exercises(MistakeCategory.VOCABULARY, emptyList()) {
                A1Bank.parse(this, t.lines, "${if (pronunciation) "pr" else "li"}-b2-${t.id}")
            }
        }

    val listening: List<A2Listen> = B2Listening1.all + B2Listening2.all + B2Listening3.all + B2Listening4.all + B2Listening5.all + B2Listening6.all + B2Listening7.all + B2Listening8.all

    val pronunciation: List<A2Listen> = B2Pronunciation1.all + B2Pronunciation2.all

    val lessons: List<Lesson> =
        listening.mapIndexed { i, t -> build(t, 101 + i, false) } +
            pronunciation.mapIndexed { i, t -> build(t, 201 + i, true) }
}
