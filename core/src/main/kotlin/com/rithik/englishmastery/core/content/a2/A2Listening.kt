package com.rithik.englishmastery.core.content.a2

import com.rithik.englishmastery.core.content.a1.A1Bank
import com.rithik.englishmastery.core.content.lesson
import com.rithik.englishmastery.core.model.CefrLevel.A2
import com.rithik.englishmastery.core.model.Lesson
import com.rithik.englishmastery.core.model.MistakeCategory
import com.rithik.englishmastery.core.model.Module

/** One A2 listening lesson: [lines] use the A1Bank format (D dictation, L listen-and-fill, Q listen-and-choose). */
internal class A2Listen(
    val id: String, val title: String, val summary: String, val tip: String,
    val examples: List<String>, val lines: String,
)

/**
 * Built-in A2 listening (60 lessons) and listening-only pronunciation (25 lessons),
 * spoken by the phone's offline text-to-speech voice. Nothing is recorded.
 */
internal object A2Listening {

    private const val HOW = """
        Tap Play to hear the audio. Play it as many times as you need; Slow plays it more slowly.
        A2 audio is longer: first listen for the general idea, then listen again for the details (names, numbers, times, reasons).
        The text appears after you check your answer.
    """

    private const val HOW_PRON = """
        These lessons train your ear. You only listen: nobody records your voice.
        Listen to each word or sentence and choose what you heard, or type it. Then say it quietly to yourself, copying the voice.
        Hearing a difference clearly is the first step to saying it clearly.
    """

    private fun build(t: A2Listen, order: Int, pronunciation: Boolean): Lesson =
        lesson("${if (pronunciation) "pr" else "li"}-a2-${t.id}", Module.LISTENING, A2, order,
            if (pronunciation) "Pronunciation: ${t.title}" else t.title, t.summary, minutes = 15) {
            section("How to practise", if (pronunciation) HOW_PRON else HOW)
            section(if (pronunciation) "The sound" else "Listen for", t.tip, *t.examples.toTypedArray())
            exercises(MistakeCategory.VOCABULARY, emptyList()) {
                A1Bank.parse(this, t.lines, "${if (pronunciation) "pr" else "li"}-a2-${t.id}")
            }
        }

    val listening: List<A2Listen> =
        A2Listening1.all + A2Listening2.all + A2Listening3.all + A2Listening4.all + A2Listening5.all + A2Listening6.all

    val pronunciation: List<A2Listen> = A2Pronunciation1.all + A2Pronunciation2.all

    val lessons: List<Lesson> =
        listening.mapIndexed { i, t -> build(t, 101 + i, false) } +
            pronunciation.mapIndexed { i, t -> build(t, 201 + i, true) }
}
