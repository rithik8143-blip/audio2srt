package com.rithik.cutwise.engine

import kotlin.math.abs
import kotlin.math.max
import kotlin.math.min

/**
 * Finds retakes: repeated attempts at the same sentence, abandoned attempts, restarts inside a
 * sentence, self-corrections, stutters and fillers.
 *
 * Evidence used together: transcript similarity (fuzzy word LCS, shared opening words, trigram
 * overlap), timing (gap before the restart, distance between attempts), sentence completeness and,
 * for fillers/stutters, the pause around the word. Ambiguous cases are flagged for review instead of
 * being removed.
 */
object RetakeDetectionEngine {

    data class Detection(
        val flags: List<WordFlag>,
        /** Each inner list = utterance ids of one group, chronological. */
        val groups: List<List<Int>>,
        val groupNeedsReview: Set<Int>,
        val notes: List<ReviewNote>,
    )

    private class Phrase(val tokens: List<String>, val strong: Boolean)

    private val PHRASES = listOf(
        "let me start again", "let me start over", "let me start that again", "let me say that again",
        "let me try that again", "let me try again", "let me do that again", "let me redo that",
        "let me rephrase", "let me rephrase that", "lets start again", "lets start over", "lets try that again",
        "lets do that again", "ill start again", "ill start over", "i will start again", "ill say that again",
        "start again", "start over", "scratch that", "take two", "from the top", "one more time",
        "let me go again", "lets go again", "no wait", "wait let me", "redo",
    ).map { p -> Phrase(p.split(" "), strong = p !in setOf("one more time", "no wait", "redo", "wait let me")) }

    private val META_ONLY = setOf(listOf("sorry"), listOf("sorry", "sorry"), listOf("oops"), listOf("okay", "sorry"), listOf("sorry", "about", "that"))

    fun detect(words: List<Word>, utts: List<Utterance>): Detection {
        val flags = ArrayList<WordFlag>()
        val notes = ArrayList<ReviewNote>()

        // ---- 1. Self-corrections ("... actually, let me start again.") ----
        val meta = HashSet<Int>()
        for (u in utts) {
            val (toks, idx) = tokensWithIndex(words, u.wordStart, u.wordEnd)
            if (toks in META_ONLY) {
                flags.add(WordFlag(u.wordStart, u.wordEnd, Reason.CORRECTION, true, 0.7f, "Apology between attempts"))
                meta.add(u.id); continue
            }
            for (ph in PHRASES) {
                val p = findSeq(toks, ph.tokens)
                if (p < 0) continue
                val endWord = idx[p + ph.tokens.size - 1] + 1
                flags.add(WordFlag(u.wordStart, endWord, Reason.CORRECTION, ph.strong, if (ph.strong) 0.85f else 0.55f,
                    "Speaker said \"${ph.tokens.joinToString(" ")}\""))
                if (p + ph.tokens.size >= toks.size) meta.add(u.id)
                break
            }
        }

        // ---- 2. Restarts and stutters inside a sentence ----
        for (u in utts) {
            if (u.id in meta) continue
            val (toks, idx) = tokensWithIndex(words, u.wordStart, u.wordEnd)
            val covered = flags.filter { it.reason == Reason.CORRECTION && it.wordStart >= u.wordStart && it.wordEnd <= u.wordEnd }
                .maxOfOrNull { it.wordEnd } ?: u.wordStart
            var i = 0
            while (i < toks.size) {
                if (idx[i] < covered) { i++; continue }
                var found = false
                for (j in i + 1..min(toks.size - 1, i + 15)) {
                    if (!Similarity.wordEq(toks[i], toks[j])) continue
                    var k = 0
                    while (i + k < j && j + k < toks.size && Similarity.wordEq(toks[i + k], toks[j + k])) k++
                    val span = j - i
                    if (span == 1) {
                        // Same word twice in a row.
                        if (toks[i] in TextNorm.STUTTER_WORDS || toks[i].length <= 2) {
                            val gap = words[idx[j]].startMs - words[idx[i]].endMs
                            val auto = gap >= 150
                            flags.add(WordFlag(idx[i], idx[j], Reason.STUTTER, auto, if (auto) 0.7f else 0.4f,
                                if (auto) "\"${words[idx[i]].text.trim()}\" repeated after a hitch" else "Repeated \"${toks[i]}\" — may be grammatical"))
                            found = true
                        }
                        // Content words repeated back-to-back ("very very", "no no") are emphasis: keep.
                        if (found) { i = j; }
                        break
                    }
                    if (k < 2) continue
                    val firstWordOfRepeat = words[idx[j]]
                    val beforeRepeat = words[idx[j] - 1]
                    val gap = firstWordOfRepeat.startMs - beforeRepeat.endMs
                    val fullRepeat = k >= span
                    // "The brain changes when the brain sleeps" repeats two words but is fluent speech.
                    // A divergent restart needs a longer repeat or an audible hitch, near the start.
                    if (!fullRepeat && !((k >= 3 || gap >= 250) && span <= 8 && (i == 0 || gap >= 250))) continue
                    val endsWithUtterance = j + k >= toks.size
                    val emphasis = fullRepeat && endsWithUtterance
                    val commaJoined = TextNorm.endsClause(beforeRepeat.text) && gap < 200 && fullRepeat && span <= 4
                    if (emphasis) {
                        notes.add(ReviewNote(words[idx[i]].startMs, u.endMs, "Repeated phrase kept (looks like emphasis)"))
                    } else {
                        val auto = !commaJoined
                        flags.add(WordFlag(idx[i], idx[j], Reason.RESTART, auto, if (auto) 0.8f else 0.45f,
                            if (auto) "Restarted: \"${words.subList(idx[i], idx[j]).joinToString(" ") { it.text.trim() }}\"" else "Possible restart or deliberate repetition"))
                    }
                    i = j; found = true
                    break
                }
                if (!found) i++
            }
        }

        // ---- 3. Filler words ----
        for (wi in words.indices) {
            val w = words[wi]
            if (TextNorm.norm(w.text) !in TextNorm.REMOVABLE_FILLERS) continue
            if (flags.any { wi >= it.wordStart && wi < it.wordEnd && it.autoRemove }) continue
            val prev = words.getOrNull(wi - 1); val next = words.getOrNull(wi + 1)
            val gb = if (prev == null) 1000 else w.startMs - prev.endMs
            val ga = if (next == null) 1000 else next.startMs - w.endMs
            val tight = gb < 30 && ga < 30
            flags.add(WordFlag(wi, wi + 1, Reason.FILLER, !tight, if (tight) 0.4f else 0.7f,
                if (tight) "Filler joined to neighbouring words — left in" else "Filler \"${w.text.trim()}\""))
        }

        // Effective content tokens per utterance (after auto-removed parts).
        val removed = BooleanArray(words.size)
        for (f in flags) if (f.autoRemove) for (k in f.wordStart until f.wordEnd) removed[k] = true
        val eff = utts.map { u ->
            val l = ArrayList<String>()
            for (k in u.wordStart until u.wordEnd) if (!removed[k]) {
                val n = TextNorm.norm(words[k].text)
                if (n.isNotEmpty() && n !in TextNorm.FILLERS) l.add(n)
            }
            l
        }
        val active = utts.filter { it.id !in meta && eff[it.id].isNotEmpty() }.map { it.id }

        // ---- 4. Repeated sentences / failed takes across utterances ----
        val uf = UnionFind(utts.size)
        val inGroup = HashSet<Int>()
        val reviewRoots = HashSet<Int>()
        for ((pos, j) in active.withIndex()) {
            val b = eff[j]
            var matched = false
            for (back in 1..min(8, pos)) {
                val i = active[pos - back]
                val A = utts[i]; val B = utts[j]
                if (B.startMs - A.endMs > 90_000) break
                val m = match(eff[i], b, A, B, words, chainRunning = i in inGroup) ?: continue
                if (m == Match.EMPHASIS) {
                    notes.add(ReviewNote(A.startMs, B.endMs, "Sentence repeated back-to-back — kept as emphasis"))
                    matched = true; break
                }
                val between = active.subList(pos - back + 1, pos)
                if (between.isEmpty()) {
                    uf.union(i, j); inGroup.add(i); inGroup.add(j)
                    if (m == Match.WEAK) reviewRoots.add(i)
                    matched = true; break
                }
                // Non-adjacent: only a retake if the earlier block looks like an abandoned run-through.
                val later = active.subList(pos + 1, min(active.size, pos + 1 + between.size))
                var pairs = 0
                val pairOf = HashMap<Int, Int>()
                for ((k, m2) in between.withIndex()) {
                    val n = later.getOrNull(k) ?: break
                    val mm = match(eff[m2], eff[n], utts[m2], utts[n], words)
                    if (mm != null && mm != Match.EMPHASIS) { pairs++; pairOf[m2] = n }
                }
                val lastBetween = utts[between.last()]
                val failureSignal = B.startMs - lastBetween.endMs >= 1500 ||
                    TextNorm.trailsOff(words[lastBetween.wordEnd - 1].text) || !lastBetween.terminal ||
                    flags.any { it.reason == Reason.CORRECTION && it.wordStart >= utts[between.first()].wordStart && it.wordEnd <= lastBetween.wordEnd }
                if (pairs * 2 >= between.size || failureSignal) {
                    uf.union(i, j); inGroup.add(i); inGroup.add(j); reviewRoots.add(i)
                    for (m2 in between) {
                        val n = pairOf[m2]
                        if (n != null) { uf.union(m2, n); inGroup.add(m2); inGroup.add(n); reviewRoots.add(m2) }
                        else {
                            val mu = utts[m2]
                            flags.add(WordFlag(mu.wordStart, mu.wordEnd, Reason.FAILED_TAKE, failureSignal || pairs > 0, 0.55f,
                                "Part of an abandoned run-through that was restarted"))
                        }
                    }
                    matched = true; break
                } else {
                    notes.add(ReviewNote(A.startMs, B.endMs, "Sentence repeated later — kept both (could be intentional)"))
                    matched = true; break
                }
            }
            if (!matched) continue
        }

        val byRoot = LinkedHashMap<Int, MutableList<Int>>()
        for (id in inGroup.sorted()) byRoot.getOrPut(uf.find(id)) { ArrayList() }.add(id)
        val groups = byRoot.values.filter { it.size >= 2 }.map { it.sorted() }
        val groupReview = HashSet<Int>()
        groups.forEachIndexed { gi, g -> if (g.any { uf.find(it) in reviewRoots.map { r -> uf.find(r) } }) groupReview.add(gi) }

        // ---- 5. Review notes: incomplete sentences and low recognition confidence ----
        val grouped = groups.flatten().toSet()
        for ((pos, id) in active.withIndex()) {
            val u = utts[id]
            if (id in grouped) continue
            val next = active.getOrNull(pos + 1)?.let { utts[it] }
            val gapAfter = if (next == null) 0 else next.startMs - u.endMs
            val lastWord = words[u.wordEnd - 1].text
            if ((!u.terminal || TextNorm.trailsOff(lastWord)) && eff[id].size <= 6 && gapAfter >= 1000) {
                notes.add(ReviewNote(u.startMs, u.endMs, "Possibly incomplete sentence"))
            }
        }
        for (u in utts) {
            val probs = (u.wordStart until u.wordEnd).map { words[it].prob }
            if (probs.isNotEmpty() && probs.average() < 0.5) notes.add(ReviewNote(u.startMs, u.endMs, "Low recognition confidence — check transcript"))
        }

        return Detection(flags.sortedBy { it.wordStart }, groups, groupReview, notes.sortedBy { it.startMs })
    }

    enum class Match { STRONG, WEAK, EMPHASIS }

    /** Is B another attempt at A? null = unrelated. */
    private val NUMBER_WORDS = setOf(
        "one", "two", "three", "four", "five", "six", "seven", "eight", "nine", "ten", "eleven", "twelve",
        "first", "second", "third", "fourth", "fifth", "sixth", "seventh", "eighth", "ninth", "tenth",
        "next", "last", "final", "another",
    )

    private fun isNumberish(t: String) = t in NUMBER_WORDS || t.any { it.isDigit() }

    fun match(a: List<String>, b: List<String>, A: Utterance, B: Utterance, words: List<Word>, chainRunning: Boolean = false): Match? {
        if (a.isEmpty() || b.isEmpty()) return null
        val gap = B.startMs - A.endMs
        val prefix = Similarity.commonPrefix(a, b)
        val bothComplete = A.terminal && B.terminal && !TextNorm.trailsOff(words[A.wordEnd - 1].text) && !TextNorm.trailsOff(words[B.wordEnd - 1].text)

        // Short sentence said twice in quick succession = emphasis ("Think about that. Think about that.").
        // Once a retake chain is already running, an identical repeat is just another attempt.
        if (!chainRunning && a.size == b.size && Similarity.full(a, b) >= 0.999f && bothComplete &&
            ((a.size <= 4 && gap < 1200) || (a.size <= 6 && gap < 700))) return Match.EMPHASIS

        // One- or two-word false start: "So..." then "So today we look at...".
        if (min(a.size, b.size) <= 2) {
            val (s, l) = if (a.size <= b.size) a to b else return null
            if (l.size >= 3 && Similarity.commonPrefix(s, l) == s.size && (!A.terminal || TextNorm.trailsOff(words[A.wordEnd - 1].text)) && gap >= 250) return Match.WEAK
            return null
        }
        val full = Similarity.full(a, b)
        val tri = Similarity.trigramCosine(a.joinToString(" "), b.joinToString(" "))

        if (a.size < b.size && prefix >= 2 && Similarity.prefix(a, b) >= 0.75f) return Match.STRONG
        if (b.size < a.size && prefix >= 2 && Similarity.prefix(b, a) >= 0.75f) return Match.STRONG

        val similar = full >= 0.6f && (prefix >= 2 || (prefix >= 1 && full >= 0.75f) || tri >= 0.8f)
        if (!similar) return null
        // "Step two is..." vs "Step three is...": different numbers / ordinals = different statements.
        val onlyA = a.filter { x -> b.none { Similarity.wordEq(it, x) } }
        val onlyB = b.filter { x -> a.none { Similarity.wordEq(it, x) } }
        if (onlyA.any(::isNumberish) && onlyB.any(::isNumberish)) return null
        if (bothComplete && full < 0.9f) {
            // Two finished sentences that differ: a rephrased retake if the speaker paused to reset,
            // otherwise likely parallel structure ("First we collect... First we analyse...").
            if (gap < 600) return null
            return if (full >= 0.8f) Match.STRONG else Match.WEAK
        }
        return Match.STRONG
    }

    private fun tokensWithIndex(words: List<Word>, from: Int, to: Int): Pair<List<String>, IntArray> {
        val t = ArrayList<String>(); val idx = ArrayList<Int>()
        for (k in from until to) {
            val n = TextNorm.norm(words[k].text)
            if (n.isNotEmpty() && n !in TextNorm.FILLERS) { t.add(n); idx.add(k) }
        }
        return t to idx.toIntArray()
    }

    private fun findSeq(hay: List<String>, needle: List<String>): Int {
        if (needle.size > hay.size) return -1
        outer@ for (i in 0..hay.size - needle.size) {
            for (k in needle.indices) if (hay[i + k] != needle[k]) continue@outer
            return i
        }
        return -1
    }

    private class UnionFind(n: Int) {
        private val p = IntArray(n) { it }
        fun find(x: Int): Int { var r = x; while (p[r] != r) r = p[r]; var c = x; while (p[c] != r) { val nx = p[c]; p[c] = r; c = nx }; return r }
        fun union(a: Int, b: Int) { val ra = find(a); val rb = find(b); if (ra != rb) p[max(ra, rb)] = min(ra, rb) }
    }
}

/** Picks the best attempt in each retake group using the weighted score from the spec. */
object BestTakeSelectionEngine {

    class Context(
        val words: List<Word>,
        val utterances: List<Utterance>,
        val flags: List<WordFlag>,
        val env: Envelope,
        val weights: ScoreWeights = ScoreWeights(),
    ) {
        val noiseFloorDb: Float
        val speechDb: Float
        val medianRate: Float

        init {
            if (env.db.isEmpty()) { noiseFloorDb = -60f; speechDb = -20f } else {
                val s = env.db.copyOf().also { it.sort() }
                noiseFloorDb = s[(s.size * 0.1).toInt().coerceAtMost(s.size - 1)]
                speechDb = s[(s.size * 0.8).toInt().coerceAtMost(s.size - 1)]
            }
            val rates = utterances.filter { it.wordCount >= 3 && it.endMs > it.startMs }
                .map { it.wordCount * 1000f / (it.endMs - it.startMs) }.sorted()
            medianRate = if (rates.isEmpty()) 2.5f else rates[rates.size / 2]
        }
    }

    fun score(ctx: Context, take: Utterance, group: List<Utterance>): TakeScore {
        val w = ctx.words
        val content = (take.wordStart until take.wordEnd).filter {
            val n = TextNorm.norm(w[it].text); n.isNotEmpty() && n !in TextNorm.FILLERS
        }
        val toks = content.map { TextNorm.norm(w[it].text) }
        val groupToks = group.map { g -> TextNorm.tokens(w, g.wordStart, g.wordEnd) }
        val maxLen = groupToks.maxOf { it.size }.coerceAtLeast(1)
        val coverage = (toks.size.toFloat() / maxLen).coerceIn(0f, 1f)
        val lastText = w[take.wordEnd - 1].text
        val fragment = groupToks.any { o -> o.size > toks.size * 1.25f && toks.isNotEmpty() && Similarity.prefix(toks, o) >= 0.75f }
        val inTake = ctx.flags.filter { it.wordStart >= take.wordStart && it.wordEnd <= take.wordEnd }
        val hasCorrection = inTake.any { it.reason == Reason.CORRECTION || it.reason == Reason.FAILED_TAKE }
        val complete = take.terminal && !TextNorm.trailsOff(lastText) && !fragment && !hasCorrection && coverage >= 0.7f
        val completeness = if (complete) 0.7f + 0.3f * coverage else min(0.6f, 0.3f * coverage + if (take.terminal && !TextNorm.trailsOff(lastText)) 0.2f else 0f)

        val probs = content.map { w[it].prob }.ifEmpty { listOf(0f) }
        val clarity = probs.average().toFloat()
        val sortedP = probs.sorted()
        val pronunciation = sortedP[(sortedP.size * 0.2).toInt().coerceAtMost(sortedP.size - 1)]

        val disfluencies = inTake.count { it.reason == Reason.FILLER } + inTake.count { it.reason == Reason.STUTTER } + 2 * inTake.count { it.reason == Reason.RESTART }
        var fluency = 1f - (disfluencies.toFloat() / max(4, take.wordCount) * 2f).coerceIn(0f, 1f)
        var longPauses = 0
        for (k in take.wordStart + 1 until take.wordEnd) if (w[k].startMs - w[k - 1].endMs > 1200) longPauses++
        fluency = (fluency - 0.15f * longPauses).coerceIn(0f, 1f)

        val audio = audioQuality(ctx, take.startMs, take.endMs)

        val dur = (take.endMs - take.startMs).coerceAtLeast(1)
        val rate = toks.size * 1000f / dur
        val dev = abs(rate - ctx.medianRate) / ctx.medianRate
        val natural = (1f - ((dev - 0.15f) / 0.6f).coerceIn(0f, 1f) - 0.1f * longPauses).coerceIn(0f, 1f)

        val ww = ctx.weights
        val total = ww.completeness * completeness + ww.clarity * clarity + ww.fluency * fluency +
            ww.pronunciation * pronunciation + ww.audioQuality * audio + ww.naturalDelivery * natural
        return TakeScore(completeness, clarity, fluency, pronunciation, audio, natural, total, complete)
    }

    fun audioQuality(ctx: Context, startMs: Long, endMs: Long): Float {
        val env = ctx.env
        if (env.db.isEmpty()) return 0.7f
        val a = env.frameAt(startMs); val b = env.frameAt(endMs)
        if (b <= a) return 0.7f
        val frames = env.db.copyOfRange(a, b + 1).also { it.sort() }
        val loud = frames.copyOfRange(frames.size / 2, frames.size).average().toFloat()
        var clipped = 0
        for (f in a..b) if (env.clipped[f] > 0) clipped++
        val snr = (((loud - ctx.noiseFloorDb) - 10f) / 25f).coerceIn(0f, 1f)
        val clip = 1f - (clipped.toFloat() / (b - a + 1) * 20f).coerceIn(0f, 1f)
        val level = 1f - ((abs(loud - ctx.speechDb) - 3f) / 9f).coerceIn(0f, 1f)
        return 0.4f * snr + 0.3f * clip + 0.3f * level
    }

    fun select(ctx: Context, groups: List<List<Int>>, groupReview: Set<Int>): List<RetakeGroup> =
        groups.mapIndexed { gi, ids ->
            val takes = ids.map { ctx.utterances[it] }
            val scores = takes.associate { it.id to score(ctx, it, takes) }
            val completeIds = ids.filter { scores[it]!!.complete }
            // Never throw away the only complete take for a slightly clearer fragment.
            val pool = completeIds.ifEmpty { ids }
            val best = pool.maxWithOrNull(compareBy<Int>({ scores[it]!!.total }, { scores[it]!!.completeness }, { scores[it]!!.clarity }))!!
            val runnerUp = ids.filter { it != best }.maxOfOrNull { scores[it]!!.total } ?: 0f
            val margin = scores[best]!!.total - runnerUp
            val closeCall = ids.any { it != best && scores[it]!!.complete && scores[best]!!.total - scores[it]!!.total < 0.05f }
            val review = closeCall || completeIds.isEmpty() || gi in groupReview
            val note = when {
                completeIds.isEmpty() -> "No complete attempt found — please check"
                closeCall -> "Takes scored almost the same — your call"
                else -> "Take ${ids.indexOf(best) + 1} of ${ids.size} chosen"
            }
            RetakeGroup(gi, ids, best, scores, (0.55f + margin * 3f).coerceIn(0.5f, 0.98f), review, note)
        }
}

object Analyzer {
    fun analyze(words: List<Word>, env: Envelope, weights: ScoreWeights = ScoreWeights()): AnalysisResult {
        val utts = Segmenter.utterances(words)
        val det = RetakeDetectionEngine.detect(words, utts)
        val ctx = BestTakeSelectionEngine.Context(words, utts, det.flags, env, weights)
        val groups = BestTakeSelectionEngine.select(ctx, det.groups, det.groupNeedsReview)
        val flagNotes = det.flags.filter { !it.autoRemove }.map { ReviewNote(words[it.wordStart].startMs, words[it.wordEnd - 1].endMs, it.note) }
        return AnalysisResult(utts, det.flags, groups, (det.notes + flagNotes).sortedBy { it.startMs })
    }
}
