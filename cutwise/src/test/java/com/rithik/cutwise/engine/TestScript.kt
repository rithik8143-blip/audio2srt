package com.rithik.cutwise.engine

/**
 * Builds a fake recogniser output with realistic timing: each word lasts ~ 60 ms per letter
 * (min 180 ms), words are separated by 70 ms, and "|<ms>|" inserts a pause of that length.
 * Example: script("Hello there. |1500| Hello there, friend.")
 */
fun script(text: String, startMs: Long = 500, prob: Float = 0.9f, probs: Map<Int, Float> = emptyMap()): List<Word> {
    val out = ArrayList<Word>()
    var t = startMs
    var pendingGap = 0L
    for (tok in text.trim().split(Regex("\\s+"))) {
        if (tok.startsWith("|") && tok.endsWith("|")) { pendingGap = tok.trim('|').toLong(); continue }
        if (out.isNotEmpty()) t += if (pendingGap > 0) pendingGap else 70
        pendingGap = 0
        val d = maxOf(180L, tok.count { it.isLetter() } * 60L)
        val p = probs[out.size] ?: prob
        out.add(Word(tok, t, t + d, p, p))
        t += d
    }
    return out
}

/** Envelope: speech frames at -20 dB, everything else at -60 dB. */
fun envelopeFor(words: List<Word>, durationMs: Long): Envelope {
    val n = (durationMs / 10 + 1).toInt()
    val db = FloatArray(n) { -60f }
    for (w in words) for (f in (w.startMs / 10).toInt()..(w.endMs / 10).toInt().coerceAtMost(n - 1)) db[f] = -20f
    return Envelope(10, db)
}

fun speechFor(words: List<Word>): List<SpeechSegment> {
    val out = ArrayList<SpeechSegment>()
    for (w in words) {
        if (out.isNotEmpty() && w.startMs - out.last().endMs < 200) out[out.size - 1] = SpeechSegment(out.last().startMs, w.endMs)
        else out.add(SpeechSegment(w.startMs, w.endMs))
    }
    return out
}

class Run(val words: List<Word>, val analysis: AnalysisResult, val edl: List<EditDecision>, val duration: Long) {
    /** Text of the edited video: words whose middle falls in a kept decision. */
    fun editedText(): String = words.filter { w ->
        val mid = (w.startMs + w.endMs) / 2
        edl.any { it.keep && mid >= it.startMs && mid < it.endMs }
    }.joinToString(" ") { it.text }

    fun removedText(): String = words.filter { w ->
        val mid = (w.startMs + w.endMs) / 2
        edl.any { !it.keep && mid >= it.startMs && mid < it.endMs }
    }.joinToString(" ") { it.text }
}

fun run(text: String, settings: EditSettings = EditSettings(), probs: Map<Int, Float> = emptyMap()): Run {
    val words = script(text, probs = probs)
    val duration = words.last().endMs + 1500
    val env = envelopeFor(words, duration)
    val a = Analyzer.analyze(words, env)
    val edl = AutomaticEditingEngine.generate(words, a, env, speechFor(words), duration, settings)
    return Run(words, a, edl, duration)
}
