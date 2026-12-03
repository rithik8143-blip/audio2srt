package com.rithik.openseed.core.search

import java.text.Normalizer
import java.util.Locale
import kotlin.math.max
import kotlin.math.min

/** Text normalisation and typo-tolerant matching used by the ranker and the local indexes. */
object TextMatch {
    private val diacritics = Regex("\\p{Mn}+")
    private val nonWord = Regex("[^\\p{L}\\p{N}]+")
    val stopWords = setOf("the", "a", "an", "of", "and", "by", "in", "on", "to", "for", "with", "le", "la", "les", "de", "el", "der", "die", "das")

    fun normalize(s: String): String {
        val lower = s.lowercase(Locale.ROOT).replace("&", " and ")
        val stripped = diacritics.replace(Normalizer.normalize(lower, Normalizer.Form.NFD), "")
        return nonWord.replace(stripped, " ").trim()
    }

    fun tokens(s: String): List<String> = normalize(s).split(' ').filter { it.isNotEmpty() }

    fun contentTokens(s: String): List<String> {
        val all = tokens(s)
        val content = all.filter { it !in stopWords }
        return content.ifEmpty { all }
    }

    fun levenshtein(a: String, b: String, limit: Int = Int.MAX_VALUE): Int {
        if (a == b) return 0
        if (a.isEmpty()) return b.length
        if (b.isEmpty()) return a.length
        if (kotlin.math.abs(a.length - b.length) > limit) return limit + 1
        // Optimal-string-alignment distance (Levenshtein + adjacent transpositions, e.g. "teh" -> "the").
        var prevPrev = IntArray(b.length + 1)
        var prev = IntArray(b.length + 1) { it }
        var cur = IntArray(b.length + 1)
        for (i in 1..a.length) {
            cur[0] = i
            var rowMin = cur[0]
            for (j in 1..b.length) {
                val cost = if (a[i - 1] == b[j - 1]) 0 else 1
                var v = min(min(cur[j - 1] + 1, prev[j] + 1), prev[j - 1] + cost)
                if (i > 1 && j > 1 && a[i - 1] == b[j - 2] && a[i - 2] == b[j - 1]) v = min(v, prevPrev[j - 2] + 1)
                cur[j] = v
                rowMin = min(rowMin, v)
            }
            if (rowMin > limit) return limit + 1
            val t = prevPrev; prevPrev = prev; prev = cur; cur = t
        }
        return prev[b.length]
    }

    /** Edit distance allowed for a word of this length. */
    fun allowedTypos(len: Int): Int = when {
        len <= 3 -> 0
        len <= 6 -> 1
        else -> 2
    }

    /**
     * How well a single query token matches a single candidate token (0..1).
     * Exact = 1, prefix (incomplete word) = 0.9, typo within tolerance = 0.6..0.85.
     */
    fun tokenScore(q: String, c: String, allowPrefix: Boolean = true): Double {
        if (q == c) return 1.0
        if (allowPrefix && q.length >= 2 && c.startsWith(q)) return 0.9 - 0.02 * min(5, c.length - q.length)
        val allowed = allowedTypos(max(q.length, c.length))
        if (allowed == 0) return 0.0
        val d = levenshtein(q, c, allowed)
        if (d > allowed) return 0.0
        return 0.85 - 0.12 * (d - 1)
    }

    /**
     * Fraction of the query that is covered by the candidate text, tolerant of typos,
     * incomplete words (prefix of the last word) and word order.
     */
    fun coverage(queryTokens: List<String>, candidateTokens: List<String>): Double {
        if (queryTokens.isEmpty() || candidateTokens.isEmpty()) return 0.0
        var total = 0.0
        var weight = 0.0
        queryTokens.forEachIndexed { idx, q ->
            val w = if (q in stopWords) 0.3 else 1.0
            val isLast = idx == queryTokens.lastIndex
            val best = candidateTokens.maxOf { tokenScore(q, it, allowPrefix = isLast || q.length >= 4) }
            total += best * w
            weight += w
        }
        return if (weight == 0.0) 0.0 else total / weight
    }

    /** Title similarity in 0..1 that rewards exact/phrase matches and penalises long unrelated titles. */
    fun titleSimilarity(query: String, title: String): Double {
        val nq = normalize(query)
        val nt = normalize(title)
        if (nq.isEmpty() || nt.isEmpty()) return 0.0
        val qt = tokens(query)
        val tt = tokens(title)
        val cov = coverage(qt, tt)
        if (cov == 0.0) return 0.0
        var score = cov * 0.8
        when {
            nt == nq -> score += 0.2
            nt.startsWith(nq) -> score += 0.14
            nt.contains(nq) -> score += 0.1
            // Same words with small typos ("pride and prejudise") is almost an exact match.
            cov >= 0.85 && qt.size == tt.size -> score += 0.12
        }
        // Penalise titles that contain lots of words not in the query ("A Study of Pride in ...").
        val extra = tt.count { t -> t !in stopWords && qt.none { tokenScore(it, t) > 0.5 } }
        score -= min(0.15, extra * 0.02)
        return score.coerceIn(0.0, 1.0)
    }

    /** Normalised "core" of a title for grouping editions: drops bracketed parts, version and edition noise. */
    fun titleCore(title: String): String {
        val noBrackets = title.replace(Regex("\\(.*?\\)|\\[.*?\\]|\\{.*?\\}"), " ")
        val noSuffix = noBrackets.replace(
            Regex("(?i)\\b(version|vol(ume)?\\.?\\s*\\d+|dramatic reading|abridged|unabridged|audiobook|ebook|librivox|edition|ed\\.)\\b.*$"),
            " ",
        )
        return contentTokens(noSuffix).joinToString(" ")
    }
}
