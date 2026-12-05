package com.rithik.englishmastery.core.content.b1

import com.rithik.englishmastery.core.content.a1.A1Bank
import com.rithik.englishmastery.core.content.a2.A2Listen
import com.rithik.englishmastery.core.content.lesson
import com.rithik.englishmastery.core.model.CefrLevel.B1
import com.rithik.englishmastery.core.model.Lesson
import com.rithik.englishmastery.core.model.MistakeCategory
import com.rithik.englishmastery.core.model.Module

/**
 * Built-in B1 listening (80 lessons) and listening-only pronunciation (30 lessons),
 * spoken by the phone's offline text-to-speech voice. Nothing is recorded.
 */
internal object B1Listening {

    private const val HOW = """
        Tap Play to hear the audio. Play it as many times as you need; Slow plays it more slowly.
        B1 audio is longer and more natural: first listen for the main idea and the speaker's purpose, then listen again for details, reasons and opinions.
        The text appears after you check your answer.
    """

    private const val HOW_PRON = """
        These lessons train your ear. You only listen: nobody records your voice.
        Listen to each word or sentence and choose what you heard, or type it. Then say it quietly to yourself, copying the rhythm and the stress.
        At B1, notice how sounds change in connected speech: stressed and weak words, linking, and the tune of the voice.
    """

    private fun build(t: A2Listen, order: Int, pronunciation: Boolean): Lesson =
        lesson("${if (pronunciation) "pr" else "li"}-b1-${t.id}", Module.LISTENING, B1, order,
            if (pronunciation) "Pronunciation: ${t.title}" else t.title, t.summary, minutes = 15) {
            section("How to practise", if (pronunciation) HOW_PRON else HOW)
            section(if (pronunciation) "The sound" else "Listen for", t.tip, *t.examples.toTypedArray())
            exercises(MistakeCategory.VOCABULARY, emptyList()) {
                A1Bank.parse(this, t.lines, "${if (pronunciation) "pr" else "li"}-b1-${t.id}")
            }
        }

    val listening: List<A2Listen> = B1Listening1.all + B1Listening2.all + B1Listening3.all + B1Listening4.all + B1Listening5.all + B1Listening6.all + B1Listening7.all + B1Listening8.all

    val pronunciation: List<A2Listen> = B1Pronunciation1.all + B1Pronunciation2.all

    val lessons: List<Lesson> =
        listening.mapIndexed { i, t -> build(t, 101 + i, false) } +
            pronunciation.mapIndexed { i, t -> build(t, 201 + i, true) }
}
