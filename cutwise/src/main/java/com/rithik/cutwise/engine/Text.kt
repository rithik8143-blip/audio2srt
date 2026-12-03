package com.rithik.cutwise.engine

import kotlin.math.max
import kotlin.math.min
import kotlin.math.sqrt

object TextNorm {
    private val ABBREVIATIONS = setOf("mr.", "mrs.", "ms.", "dr.", "prof.", "st.", "vs.", "etc.", "e.g.", "i.e.", "no.", "jr.", "sr.")

    val FILLERS = setOf("um", "umm", "ummm", "uh", "uhh", "uhm", "erm", "er", "err", "ah", "ahh", "hmm", "hm", "mm", "mmm", "eh")

    /** Short function words that are commonly stuttered ("the the", "I I"). */
    val STUTTER_WORDS = setOf(
        "the", "a", "an", "i", "to", "and", "of", "in", "it", "is", "we", "so", "that", "this",
        "you", "my", "but", "for", "on", "with", "what", "if", "be", "are", "was",
    )

    /** Lower-cases, folds apostrophes, keeps letters (any script, incl. combining marks) and digits. */
    fun norm(word: String): String {
        val sb = StringBuilder(word.length)
        for (ch in word.lowercase()) {
            when {
                ch.isLetterOrDigit() -> sb.append(ch)
                Character.getType(ch) == Character.NON_SPACING_MARK.toInt() ||
                    Character.getType(ch) == Character.COMBINING_SPACING_MARK.toInt() -> sb.append(ch)
            }
        }
        return sb.toString()
    }

    fun isFiller(word: String) = norm(word) in FILLERS

    fun endsSentence(word: String): Boolean {
        val t = word.trim()
        if (t.isEmpty()) return false
        if (t.lowercase() in ABBREVIATIONS) return false
        val last = t.trimEnd('"', '\'', ')', ']', '”', '’').lastOrNull() ?: return false
        return last == '.' || last == '?' || last == '!' || last == '…' || last == '。' || last == '।' || last == '？' || last == '！'
    }

    /** "information..." / "so—": the speaker trailed off instead of finishing. */
    fun trailsOff(word: String): Boolean {
        val t = word.trim().trimEnd('"', '\'')
        return t.endsWith("...") || t.endsWith("…") || t.endsWith("-") || t.endsWith("—") || t.endsWith("–")
    }

    /** Fillers removed automatically when safe. "ah", "hmm" etc. can carry meaning, so they are left alone. */
    val REMOVABLE_FILLERS = setOf("um", "umm", "ummm", "uh", "uhh", "uhm", "erm", "er", "err")

    fun endsClause(word: String): Boolean {
        val last = word.trim().lastOrNull() ?: return false
        return last == ',' || last == ';' || last == ':' || last == '-' || last == '—'
    }

    fun isQuestion(word: String) = word.trim().trimEnd('"', '\'').endsWith("?")

    /** Content tokens of a word range: normalised, empty and filler tokens dropped. */
    fun tokens(words: List<Word>, from: Int = 0, to: Int = words.size): List<String> {
        val out = ArrayList<String>(to - from)
        for (i in from until to) {
            val n = norm(words[i].text)
            if (n.isNotEmpty() && n !in FILLERS) out.add(n)
        }
        return out
    }
}

object Similarity {
    /** Two words count as the same if equal, or close in spelling (ASR often varies inflection). */
    fun wordEq(a: String, b: String): Boolean {
        if (a == b) return true
        if (a.length < 5 || b.length < 5) return false
        val d = levenshtein(a, b)
        return d <= max(1, min(a.length, b.length) / 4)
    }

    fun levenshtein(a: String, b: String): Int {
        if (a == b) return 0
        if (a.isEmpty()) return b.length
        if (b.isEmpty()) return a.length
        var prev = IntArray(b.length + 1) { it }
        var cur = IntArray(b.length + 1)
        for (i in 1..a.length) {
            cur[0] = i
            for (j in 1..b.length) {
                val cost = if (a[i - 1] == b[j - 1]) 0 else 1
                cur[j] = min(min(cur[j - 1] + 1, prev[j] + 1), prev[j - 1] + cost)
            }
            val t = prev; prev = cur; cur = t
        }
        return prev[b.length]
    }

    /** Longest common subsequence length over tokens, using fuzzy word equality. */
    fun lcs(a: List<String>, b: List<String>): Int {
        if (a.isEmpty() || b.isEmpty()) return 0
        val dp = Array(a.size + 1) { IntArray(b.size + 1) }
        for (i in 1..a.size) for (j in 1..b.size) {
            dp[i][j] = if (wordEq(a[i - 1], b[j - 1])) dp[i - 1][j - 1] + 1 else max(dp[i - 1][j], dp[i][j - 1])
        }
        return dp[a.size][b.size]
    }

    /** Number of leading tokens the two sequences share. */
    fun commonPrefix(a: List<String>, b: List<String>): Int {
        var i = 0
        while (i < a.size && i < b.size && wordEq(a[i], b[i])) i++
        return i
    }

    /** LCS / max length: 1.0 = same words in the same order. */
    fun full(a: List<String>, b: List<String>): Float {
        val m = max(a.size, b.size)
        return if (m == 0) 0f else lcs(a, b).toFloat() / m
    }

    /**
     * How well [a] matches the beginning of [b] (a = shorter, abandoned attempt).
     * 1.0 = every word of a appears, in order, in the first |a|+2 words of b.
     */
    fun prefix(a: List<String>, b: List<String>): Float {
        if (a.isEmpty()) return 0f
        val window = b.subList(0, min(b.size, a.size + 2))
        return lcs(a, window).toFloat() / a.size
    }

    /** Character-trigram cosine similarity: a light, model-free stand-in for meaning overlap. */
    fun trigramCosine(a: String, b: String): Float {
        val ga = grams(a); val gb = grams(b)
        if (ga.isEmpty() || gb.isEmpty()) return 0f
        var dot = 0.0
        for ((k, v) in ga) dot += v * (gb[k] ?: 0)
        val na = sqrt(ga.values.sumOf { it.toDouble() * it })
        val nb = sqrt(gb.values.sumOf { it.toDouble() * it })
        return (dot / (na * nb)).toFloat()
    }

    private fun grams(s: String): Map<String, Int> {
        val t = " " + s.lowercase().filter { it.isLetterOrDigit() || it == ' ' }.replace(Regex("\\s+"), " ").trim() + " "
        val m = HashMap<String, Int>()
        for (i in 0..t.length - 3) {
            val g = t.substring(i, i + 3)
            m[g] = (m[g] ?: 0) + 1
        }
        return m
    }
}
