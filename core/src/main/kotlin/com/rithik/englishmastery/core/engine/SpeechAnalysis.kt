package com.rithik.englishmastery.core.engine

import com.rithik.englishmastery.core.model.Severity
import kotlin.math.sqrt

/** Energy-based pause statistics computed from the recording itself (no speech recognition needed). */
data class PauseStats(
    val durationMs: Long,
    val voicedMs: Long,
    val longPauses: Int,
    val longestPauseMs: Long,
) {
    val speakingRatio: Double get() = if (durationMs == 0L) 0.0 else voicedMs.toDouble() / durationMs
}

data class SpeechMetrics(
    val words: Int,
    val durationSec: Double,
    val wordsPerMinute: Int?,
    val fillers: Map<String, Int>,
    val uniqueWordRatio: Double,
    val connectorsUsed: List<String>,
    val usefulLanguageUsed: List<String>,
    val grammarHits: List<PatternHit>,
    val pauses: PauseStats?,
    val notes: List<String>,
)

/** One line of the speaking self-assessment rubric. */
data class RubricItem(val id: String, val title: String, val question: String)

object SpeechAnalysis {

    val rubric = listOf(
        RubricItem("task", "Task completion", "Did I answer the whole prompt?"),
        RubricItem("organization", "Organization", "Did I have a clear beginning, middle and end?"),
        RubricItem("grammar", "Grammar accuracy", "Were my sentences complete and correct?"),
        RubricItem("vocabulary", "Vocabulary", "Did I use precise words, not only simple ones?"),
        RubricItem("fluency", "Fluency", "Did I keep going without long stops or restarting?"),
        RubricItem("clarity", "Clarity", "Would a listener understand me easily on the first listen?"),
    )

    private val FILLERS = listOf("um", "uh", "er", "erm", "like", "you know", "i mean", "basically", "actually", "sort of", "kind of")
    private val CONNECTORS = listOf("first", "firstly", "then", "after that", "finally", "because", "so", "however", "although", "for example", "for instance", "therefore", "as a result", "on the other hand", "in conclusion", "overall", "in addition", "moreover", "whereas", "while")

    private fun count(text: String, phrase: String): Int {
        val t = " " + TextTools.normalize(text) + " "
        val p = " " + phrase + " "
        var c = 0; var i = t.indexOf(p)
        while (i >= 0) { c++; i = t.indexOf(p, i + 1) }
        return c
    }

    fun analyze(transcript: String?, durationMs: Long, pauses: PauseStats?, usefulLanguage: List<String>): SpeechMetrics {
        val notes = ArrayList<String>()
        val t = transcript?.trim().orEmpty()
        val words = TextTools.words(t)
        val durationSec = durationMs / 1000.0
        val wpm = if (words.isNotEmpty() && durationSec >= 10) (words.size / (durationSec / 60.0)).toInt() else null
        val fillers = FILLERS.associateWith { count(t, it) }.filterValues { it > 0 }
        val unique = if (words.isEmpty()) 0.0 else words.toSet().size.toDouble() / words.size
        val connectors = CONNECTORS.filter { count(t, it) > 0 }
        val useful = usefulLanguage.filter { TextTools.containsPhrase(t, it) }
        val hits = if (t.isEmpty()) emptyList() else ErrorPatterns.scan(t).hits.filter { it.severity == Severity.ERROR }

        if (t.isEmpty()) notes += "No transcript, so only the recording's timing was analysed. Use the self-assessment below."
        if (wpm != null) notes += when {
            wpm < 80 -> "Pace: about $wpm words per minute — slow. Aim for steady sentences rather than single words."
            wpm > 170 -> "Pace: about $wpm words per minute — fast. Slow down slightly so each idea lands."
            else -> "Pace: about $wpm words per minute — a comfortable conversational range."
        }
        if (pauses != null) {
            if (pauses.longPauses > 0) notes += "${pauses.longPauses} pause(s) longer than 2 seconds (longest ${pauses.longestPauseMs / 1000.0}s). Short planning pauses are normal; long ones often mean searching for words."
            notes += "You were speaking for about ${(pauses.speakingRatio * 100).toInt()}% of the recording."
        }
        if (connectors.isEmpty() && words.size > 30) notes += "No linking words detected. Try 'first', 'because', 'for example', 'however', 'in conclusion'."
        if (t.isNotEmpty()) notes += "Recognisers often remove fillers and fix small slips, so the transcript may look more accurate than the speech was."
        return SpeechMetrics(words.size, durationSec, wpm, fillers, unique, connectors, useful, hits, pauses, notes)
    }

    /**
     * Find pauses in 16-bit PCM audio: frames of 30 ms whose energy is below an adaptive
     * threshold are silence; silences of 2 s or more count as long pauses.
     */
    fun detectPauses(pcm: ShortArray, sampleRate: Int, longPauseMs: Long = 2000): PauseStats {
        if (pcm.isEmpty() || sampleRate <= 0) return PauseStats(0, 0, 0, 0)
        val frame = (sampleRate * 0.03).toInt().coerceAtLeast(1)
        val energies = ArrayList<Double>()
        var i = 0
        while (i < pcm.size) {
            val end = minOf(pcm.size, i + frame)
            var sum = 0.0
            for (k in i until end) { val v = pcm[k].toDouble(); sum += v * v }
            energies += sqrt(sum / (end - i))
            i += frame
        }
        val sorted = energies.sorted()
        val noise = sorted[(sorted.size * 0.1).toInt().coerceAtMost(sorted.size - 1)]
        val loud = sorted[(sorted.size * 0.9).toInt().coerceAtMost(sorted.size - 1)]
        val threshold = maxOf(noise * 2.5, noise + (loud - noise) * 0.15, 150.0)
        val frameMs = frame * 1000.0 / sampleRate
        var voiced = 0; var run = 0; var longPauses = 0; var longest = 0
        var started = false
        for (e in energies) {
            if (e >= threshold) {
                if (started && run * frameMs >= longPauseMs) longPauses++
                if (started) longest = maxOf(longest, run)
                run = 0; voiced++; started = true
            } else if (started) run++
        }
        val durationMs = (pcm.size * 1000L) / sampleRate
        return PauseStats(durationMs, (voiced * frameMs).toLong(), longPauses, (longest * frameMs).toLong())
    }
}
