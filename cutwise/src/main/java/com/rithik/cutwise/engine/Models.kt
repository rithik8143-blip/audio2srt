package com.rithik.cutwise.engine

/*
 * Pure-Kotlin domain model of the CutWise engine. Nothing in the engine package touches
 * Android APIs, so every decision rule here is unit-tested on the JVM.
 *
 * All times are milliseconds on the ORIGINAL source timeline.
 */

/** One recognised word with its timing and the recogniser's confidence (0..1). */
data class Word(
    val text: String,
    val startMs: Long,
    val endMs: Long,
    val prob: Float = 1f,
    val minProb: Float = prob,
) {
    val durationMs get() = endMs - startMs
}

/** A region the voice activity detector marked as speech. */
data class SpeechSegment(val startMs: Long, val endMs: Long)

/** A sentence-like unit of speech: words[wordStart, wordEnd). */
data class Utterance(
    val id: Int,
    val wordStart: Int,
    val wordEnd: Int,
    val startMs: Long,
    val endMs: Long,
    val text: String,
    /** Ends with sentence punctuation (. ? !). */
    val terminal: Boolean,
) {
    val wordCount get() = wordEnd - wordStart
}

enum class Reason(val label: String) {
    KEPT("Kept"),
    SELECTED_TAKE("Best take"),
    REJECTED_TAKE("Rejected take"),
    FAILED_TAKE("Failed / abandoned attempt"),
    CORRECTION("Self-correction"),
    RESTART("Restart inside sentence"),
    STUTTER("Repeated word"),
    FILLER("Filler word"),
    PAUSE("Long pause shortened"),
    LEADING_SILENCE("Silence before speech"),
    TRAILING_SILENCE("Silence after speech"),
    USER("Changed by you"),
}

/** Something the analysis found inside the transcript, at word granularity. */
data class WordFlag(
    val wordStart: Int,
    val wordEnd: Int,
    val reason: Reason,
    /** true = remove these words by default; false = only flag for review. */
    val autoRemove: Boolean,
    val confidence: Float,
    val note: String,
)

/** Scores for one take, each 0..1. */
data class TakeScore(
    val completeness: Float,
    val clarity: Float,
    val fluency: Float,
    val pronunciation: Float,
    val audioQuality: Float,
    val naturalDelivery: Float,
    val total: Float,
    val complete: Boolean,
)

/** Several attempts at the same intended sentence. takes = utterance ids, chronological. */
data class RetakeGroup(
    val id: Int,
    val takes: List<Int>,
    val selected: Int,
    val scores: Map<Int, TakeScore>,
    val confidence: Float,
    val needsReview: Boolean,
    val note: String,
)

/** One review warning that does not by itself remove footage. */
data class ReviewNote(val startMs: Long, val endMs: Long, val message: String)

data class AnalysisResult(
    val utterances: List<Utterance>,
    val flags: List<WordFlag>,
    val groups: List<RetakeGroup>,
    val notes: List<ReviewNote>,
)

/**
 * One entry in the Edit Decision List. The EDL is a full partition of [0, duration):
 * consecutive decisions touch, so restoring any removed decision brings back exactly
 * that footage.
 */
data class EditDecision(
    val id: Int,
    val startMs: Long,
    val endMs: Long,
    val keep: Boolean,
    val reason: Reason,
    val detail: String,
    val confidence: Float,
    val utteranceIds: List<Int> = emptyList(),
    val groupId: Int? = null,
    val alternativeUtteranceIds: List<Int> = emptyList(),
    val needsReview: Boolean = false,
    val userModified: Boolean = false,
) {
    val durationMs get() = endMs - startMs
}

data class Clip(val startMs: Long, val endMs: Long) {
    val durationMs get() = endMs - startMs
}

enum class PauseMode { OFF, NATURAL, TIGHT }

data class EditSettings(
    val pauseMode: PauseMode = PauseMode.NATURAL,
    val removeFillers: Boolean = true,
    /** Silence kept before the first word / after the last word. */
    val leadInMs: Long = 300,
    val leadOutMs: Long = 500,
) {
    /** Longest pause left untouched, and what a longer pause is shortened to. */
    fun sentencePause(): Pair<Long, Long> = when (pauseMode) {
        PauseMode.OFF -> Long.MAX_VALUE to Long.MAX_VALUE
        PauseMode.NATURAL -> 900L to 650L
        PauseMode.TIGHT -> 600L to 420L
    }

    fun commaPause(): Pair<Long, Long> = when (pauseMode) {
        PauseMode.OFF -> Long.MAX_VALUE to Long.MAX_VALUE
        PauseMode.NATURAL -> 700L to 450L
        PauseMode.TIGHT -> 450L to 300L
    }

    fun wordPause(): Pair<Long, Long> = when (pauseMode) {
        PauseMode.OFF -> Long.MAX_VALUE to Long.MAX_VALUE
        PauseMode.NATURAL -> 600L to 350L
        PauseMode.TIGHT -> 400L to 250L
    }
}

/** Weights from the spec (section 9). Configurable, not universal truths. */
data class ScoreWeights(
    val completeness: Float = 0.30f,
    val clarity: Float = 0.20f,
    val fluency: Float = 0.15f,
    val pronunciation: Float = 0.15f,
    val audioQuality: Float = 0.10f,
    val naturalDelivery: Float = 0.10f,
)

/**
 * Per-frame loudness of the recording (10 ms frames, dBFS) plus clipping counts.
 * Used for audio-quality scoring and for snapping cut points into the quietest moment.
 */
class Envelope(val frameMs: Int, val db: FloatArray, val clipped: IntArray = IntArray(db.size)) {
    fun frameAt(ms: Long): Int = (ms / frameMs).toInt().coerceIn(0, (db.size - 1).coerceAtLeast(0))
    fun dbAt(ms: Long): Float = if (db.isEmpty()) -90f else db[frameAt(ms)]

    companion object {
        val EMPTY = Envelope(10, FloatArray(0))
    }
}
