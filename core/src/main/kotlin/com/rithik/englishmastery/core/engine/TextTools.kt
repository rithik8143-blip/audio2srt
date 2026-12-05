package com.rithik.englishmastery.core.engine

/** Small, dependency-free text helpers shared by the engines. */
object TextTools {

    private val contractions = mapOf(
        "don't" to "do not", "doesn't" to "does not", "didn't" to "did not",
        "isn't" to "is not", "aren't" to "are not", "wasn't" to "was not", "weren't" to "were not",
        "haven't" to "have not", "hasn't" to "has not", "hadn't" to "had not",
        "won't" to "will not", "wouldn't" to "would not", "can't" to "cannot", "cannot" to "cannot",
        "couldn't" to "could not", "shouldn't" to "should not", "mustn't" to "must not",
        "i'm" to "i am", "you're" to "you are", "we're" to "we are", "they're" to "they are",
        "he's" to "he is", "she's" to "she is", "it's" to "it is", "that's" to "that is",
        "there's" to "there is", "what's" to "what is", "let's" to "let us",
        "i've" to "i have", "you've" to "you have", "we've" to "we have", "they've" to "they have",
        "i'll" to "i will", "you'll" to "you will", "he'll" to "he will", "she'll" to "she will",
        "we'll" to "we will", "they'll" to "they will", "it'll" to "it will",
        "i'd" to "i would", "you'd" to "you would", "he'd" to "he would", "she'd" to "she would",
        "we'd" to "we would", "they'd" to "they would",
    )

    /** Replace curly quotes and dashes with plain ones. */
    fun clean(s: String): String = s
        .replace('’', '\'').replace('‘', '\'')
        .replace('“', '"').replace('”', '"')
        .replace('–', '-').replace('—', '-')
        .replace(Regex("\\s+"), " ")
        .trim()

    /** Lower-case words without punctuation, with contractions expanded. Used for answer matching. */
    fun normalize(s: String): String {
        val w = words(s)
        return w.mapIndexed { i, it -> auxiliary(it, w, i) ?: contractions[it] ?: numberWord(it) ?: it }.joinToString(" ")
            .replace("can not", "cannot")
    }

    private val sPronouns = setOf("he's", "she's", "it's", "that's", "there's", "what's", "who's")
    private val dPronouns = setOf("i'd", "you'd", "he'd", "she'd", "it'd", "we'd", "they'd")
    private val adverbs = setOf("just", "already", "never", "ever", "always", "recently", "also", "not", "finally", "only", "still", "probably", "definitely", "nearly", "almost", "really")
    private val irregularParticiples = setOf("been", "gone", "done", "got", "had", "made", "seen", "heard", "said", "told", "bought", "brought",
        "thought", "taught", "caught", "found", "left", "lost", "met", "paid", "put", "read", "sent", "slept", "spent", "stood", "understood",
        "won", "sold", "kept", "felt", "built", "become", "come", "run", "swum", "sung", "drunk", "begun", "flown", "grown", "known", "thrown",
        "shown", "drawn", "worn", "torn", "hurt", "cut", "set", "let", "shut", "hit", "cost", "lent", "meant", "sat", "fed", "led", "held",
        "hung", "stuck", "rung", "eaten", "taken", "given", "broken", "forgotten", "written", "chosen", "driven", "spoken", "stolen",
        "fallen", "woken", "ridden", "hidden", "bitten", "risen", "beaten", "gotten", "lain", "shaken", "frozen", "swept", "wept", "dealt", "fought", "sought", "learnt", "burnt", "spelt")
    /** -ed words that are usually adjectives after "he's" (He's tired = he is tired). */
    private val edAdjectives = setOf("tired", "married", "interested", "excited", "bored", "worried", "scared", "closed", "surprised", "pleased",
        "annoyed", "retired", "located", "based", "called", "supposed", "used", "allowed", "expected", "required", "involved", "confused",
        "disappointed", "embarrassed", "frightened", "shocked", "satisfied", "amazed", "relaxed", "stressed", "injured", "engaged", "divorced",
        "crowded", "qualified", "experienced", "organised", "organized", "dressed")

    /**
     * "he's" can be "he is" or "he has"; "I'd" can be "I would" or "I had". Before a past participle
     * (He's left. I'd already eaten.) they mean has / had, so "She's worked here" matches "She has worked here".
     */
    private fun auxiliary(word: String, w: List<String>, i: Int): String? {
        val isS = word in sPronouns; val isD = word in dPronouns
        if (!isS && !isD) return null
        var j = i + 1
        while (j < w.size && w[j] in adverbs) j++
        val next = w.getOrNull(j) ?: return null
        val subject = word.substringBefore('\'')
        val participle = next in irregularParticiples || (next.endsWith("ed") && next.length > 3)
        if (isD) return if (participle || next == "better") "$subject had" else null
        val adjectiveLike = next in edAdjectives && next != "been" && next != "got"
        return if (next == "been" || next == "got" || (participle && !adjectiveLike)) "$subject has" else null
    }

    private val units = listOf("zero", "one", "two", "three", "four", "five", "six", "seven", "eight", "nine", "ten",
        "eleven", "twelve", "thirteen", "fourteen", "fifteen", "sixteen", "seventeen", "eighteen", "nineteen")
    private val tens = mapOf("twenty" to 20, "thirty" to 30, "forty" to 40, "fifty" to 50, "sixty" to 60, "seventy" to 70, "eighty" to 80, "ninety" to 90)

    /** "twenty-five" → "25", "seven" → "7", so a learner may type numbers as words or digits. */
    private fun numberWord(w: String): String? {
        units.indexOf(w).takeIf { it >= 0 }?.let { return it.toString() }
        tens[w]?.let { return it.toString() }
        val parts = w.split("-")
        if (parts.size == 2) {
            val t = tens[parts[0]]; val u = units.indexOf(parts[1])
            if (t != null && u in 1..9) return (t + u).toString()
        }
        return null
    }

    /** Words in lower case, keeping internal apostrophes and hyphens. */
    fun words(s: String): List<String> =
        Regex("[A-Za-z0-9]+(?:['-][A-Za-z0-9]+)*").findAll(clean(s).lowercase()).map { it.value }.toList()

    fun wordCount(s: String): Int = words(s).size

    /** Split text into sentences on . ! ? followed by space/end. */
    fun sentences(s: String): List<String> = clean(s)
        .split(Regex("(?<=[.!?])\\s+"))
        .map { it.trim() }
        .filter { it.any(Char::isLetter) }

    fun containsPhrase(text: String, phrase: String): Boolean {
        val t = " " + normalize(text) + " "
        val p = " " + normalize(phrase) + " "
        return t.contains(p)
    }

    /** Token edit operations between [a] and [b] (word level). */
    sealed class Op {
        data class Same(val word: String) : Op()
        data class Sub(val from: String, val to: String) : Op()
        data class Ins(val word: String) : Op()   // present in b, missing in a
        data class Del(val word: String) : Op()   // present in a, not in b
    }

    fun distance(a: List<String>, b: List<String>): Int {
        val dp = Array(a.size + 1) { IntArray(b.size + 1) }
        for (i in 0..a.size) dp[i][0] = i
        for (j in 0..b.size) dp[0][j] = j
        for (i in 1..a.size) for (j in 1..b.size) {
            dp[i][j] = minOf(
                dp[i - 1][j] + 1, dp[i][j - 1] + 1,
                dp[i - 1][j - 1] + if (a[i - 1] == b[j - 1]) 0 else 1,
            )
        }
        return dp[a.size][b.size]
    }

    /** Word alignment from the learner's words [a] to the reference words [b]. */
    fun align(a: List<String>, b: List<String>): List<Op> {
        val dp = Array(a.size + 1) { IntArray(b.size + 1) }
        for (i in 0..a.size) dp[i][0] = i
        for (j in 0..b.size) dp[0][j] = j
        for (i in 1..a.size) for (j in 1..b.size) {
            dp[i][j] = minOf(
                dp[i - 1][j] + 1, dp[i][j - 1] + 1,
                dp[i - 1][j - 1] + if (a[i - 1] == b[j - 1]) 0 else 1,
            )
        }
        val ops = ArrayList<Op>()
        var i = a.size
        var j = b.size
        while (i > 0 || j > 0) {
            when {
                i > 0 && j > 0 && a[i - 1] == b[j - 1] && dp[i][j] == dp[i - 1][j - 1] -> {
                    ops += Op.Same(a[i - 1]); i--; j--
                }
                i > 0 && j > 0 && dp[i][j] == dp[i - 1][j - 1] + 1 -> {
                    ops += Op.Sub(a[i - 1], b[j - 1]); i--; j--
                }
                i > 0 && dp[i][j] == dp[i - 1][j] + 1 -> {
                    ops += Op.Del(a[i - 1]); i--
                }
                else -> {
                    ops += Op.Ins(b[j - 1]); j--
                }
            }
        }
        return ops.reversed()
    }

    /** Make the first letter upper-case. */
    fun capitalizeFirst(s: String): String {
        val idx = s.indexOfFirst { it.isLetter() }
        if (idx < 0) return s
        return s.substring(0, idx) + s[idx].uppercaseChar() + s.substring(idx + 1)
    }

    /** Deterministic shuffle so a given exercise always displays the same way. */
    fun <T> stableShuffle(items: List<T>, seed: String): List<T> {
        if (items.size < 2) return items
        val rnd = java.util.Random(seed.hashCode().toLong())
        var out = items.shuffled(rnd)
        var tries = 0
        while (out == items && tries < 5) { out = items.shuffled(rnd); tries++ }
        return out
    }
}
