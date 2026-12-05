package com.rithik.englishmastery.core.engine

import com.rithik.englishmastery.core.model.Exercise
import com.rithik.englishmastery.core.model.ExerciseType
import com.rithik.englishmastery.core.model.MistakeCategory
import com.rithik.englishmastery.core.model.Requirement
import com.rithik.englishmastery.core.model.Severity

enum class Verdict(val title: String, val countsAsCorrect: Boolean) {
    CORRECT("Correct", true),
    CORRECT_WITH_NOTES("Correct — with small notes", true),
    INCORRECT("Not quite", false),
    NEEDS_WORK("Needs work", false),
    NO_ISSUES_FOUND("No common mistakes found", true),
    CANNOT_ASSESS("Compare with the model answer", false),
}

/** One individual mistake, ready to be explained and stored in the Mistake Library. */
data class Finding(
    val category: MistakeCategory,
    val severity: Severity,
    val ruleId: String?,
    val wrong: String,
    val right: String,
    val why: String,
    /** Stable key used to detect repeated mistakes. */
    val signature: String,
)

data class RequirementCheck(val requirement: Requirement, val met: Boolean, val detail: String? = null)

data class Correction(
    val exerciseId: String,
    val original: String,
    val corrected: String?,
    val verdict: Verdict,
    val findings: List<Finding>,
    val requirementChecks: List<RequirementCheck>,
    val reference: String?,
    val explanation: String?,
    /** 0..1. For open tasks this is provisional until the learner self-rates. */
    val score: Double,
    val message: String,
    /** True when the learner should compare with the model answer and rate themselves. */
    val needsSelfRating: Boolean,
) {
    val errors: List<Finding> get() = findings.filter { it.severity == Severity.ERROR }
    val notes: List<Finding> get() = findings.filter { it.severity == Severity.STYLE }
    /** Rule ids worth practising after this answer. */
    val practiceRuleIds: List<String> get() = errors.mapNotNull { it.ruleId }.distinct()
}

/** How the learner rates an open answer against the model answer. */
enum class SelfRating(val label: String, val score: Double) {
    AS_GOOD("As good as the model answer", 1.0),
    MINOR("Mostly right — small issues", 0.75),
    SEVERAL("Several problems", 0.45),
    MISSED("I missed the task", 0.15),
}

/**
 * The correction engine.
 *
 * It combines (1) exercise answer keys, (2) exercise-specific known errors, (3) a curated library
 * of high-confidence error patterns and (4) careful word-level comparison with accepted answers.
 *
 * It never claims to understand arbitrary free text. When an answer differs from every accepted
 * answer and no specific error can be identified, the verdict is [Verdict.CANNOT_ASSESS] and the
 * learner compares their answer with the model answer instead of being marked wrong.
 */
object CorrectionEngine {

    const val BLANK = "___"

    fun check(ex: Exercise, answer: String): Correction {
        val a = TextTools.clean(answer)
        if (a.isBlank()) return empty(ex)
        return when (ex.type) {
            ExerciseType.MULTIPLE_CHOICE -> checkChoice(ex, a)
            ExerciseType.FILL_BLANK -> checkFill(ex, a)
            ExerciseType.ARRANGE_WORDS -> checkArrange(ex, a)
            ExerciseType.ORDER_IDEAS -> checkOrder(ex, answer)
            ExerciseType.DICTATION -> checkDictation(ex, a)
            ExerciseType.CORRECT_SENTENCE, ExerciseType.COMBINE_SENTENCES, ExerciseType.TRANSFORM -> checkClosed(ex, a)
            else -> checkOpen(ex, a)
        }
    }

    /** Combine the engine's provisional result with the learner's own rating. */
    private val stopWords = setOf(
        "the", "and", "for", "with", "that", "this", "your", "you", "are", "was", "were", "have", "has", "had", "will", "would",
        "about", "from", "they", "them", "their", "there", "what", "when", "where", "which", "who", "how", "why", "into", "some",
        "write", "short", "sentence", "sentences", "text", "paragraph", "give", "say", "include", "using", "use", "one", "two",
        "three", "four", "five", "very", "also", "then", "than", "just", "only", "much", "many", "more", "most", "can", "could",
        "should", "been", "being", "does", "did", "not", "but", "because", "its", "it's", "i'm", "i've", "i'll", "we're", "our",
        "his", "her", "him", "she", "he", "we", "my", "me", "is", "a", "an", "to", "of", "in", "on", "at", "it", "be", "do", "or", "if", "so",
    )

    private fun contentWords(s: String): Set<String> =
        TextTools.words(s).filter { it.length >= 4 && it !in stopWords }.map { it.removeSuffix("s") }.toSet()

    /**
     * True if an open answer shares enough content words with the task and its model answer to be on topic.
     * The task's required keywords are not counted, so writing only the keywords is not enough.
     */
    fun isOnTopic(ex: Exercise, answer: String): Boolean {
        val keywords = ex.requirements.flatMap {
            when (it) { is Requirement.ContainsAny -> it.words; is Requirement.ContainsAll -> it.words; else -> emptyList() }
        }.flatMap { TextTools.words(it) }.map { it.removeSuffix("s") }.toSet()
        val task = contentWords(ex.prompt + " " + (ex.reference ?: "")) - keywords
        val shared = (contentWords(answer) - keywords) intersect task
        return shared.size >= minOf(2, maxOf(1, task.size / 4))
    }

    /**
     * Score for an open task in an examination: no self-rating. The checker's score is used, and a paragraph
     * that is not on topic scores at most 0.3. The checker cannot judge meaning fully, so writing in exams is
     * capped at 0.8.
     */
    fun examScore(ex: Exercise, c: Correction): Double {
        if (!c.needsSelfRating) return c.score
        val base = minOf(c.score, 0.8)
        // Short sentence tasks are defined by their structure (checked by the requirements); paragraphs also need to be on topic.
        return if (ex.type != ExerciseType.PARAGRAPH || isOnTopic(ex, c.original)) base else minOf(base, 0.3)
    }

    fun applySelfRating(c: Correction, rating: SelfRating): Double = when (c.verdict) {
        Verdict.NO_ISSUES_FOUND, Verdict.CANNOT_ASSESS -> rating.score
        Verdict.NEEDS_WORK -> minOf(rating.score, maxOf(c.score, 0.3))
        else -> c.score
    }

    // -----------------------------------------------------------------------------------------

    private fun empty(ex: Exercise) = Correction(
        ex.id, "", ex.answers.firstOrNull() ?: ex.reference, Verdict.INCORRECT, emptyList(), emptyList(),
        ex.reference, ex.explanation, 0.0, "No answer was given.", false,
    )

    private fun signature(ruleId: String?, category: MistakeCategory, wrong: String) =
        "${ruleId ?: category.name}:${TextTools.normalize(wrong)}"

    private fun hitToFinding(h: PatternHit) =
        Finding(h.category, h.severity, h.ruleId, h.wrong, h.right, h.why, signature(h.ruleId, h.category, h.wrong))

    private fun bestAccepted(ex: Exercise, answer: String): String? {
        val w = TextTools.words(answer)
        return ex.answers.minByOrNull { TextTools.distance(w, TextTools.words(it)) }
    }

    private fun matchesAccepted(ex: Exercise, answer: String): Boolean {
        val n = TextTools.normalize(answer)
        return ex.answers.any { TextTools.normalize(it) == n }
    }

    private fun knownError(ex: Exercise, answer: String) =
        ex.knownErrors.firstOrNull { TextTools.normalize(it.answer) == TextTools.normalize(answer) }

    private fun mechanicsNotes(answer: String): List<Finding> =
        ErrorPatterns.mechanics(answer).map {
            // On an otherwise correct answer, mechanics are notes, not errors.
            hitToFinding(it.copy(severity = Severity.STYLE))
        }

    private fun correct(ex: Exercise, a: String, extraNotes: List<Finding> = emptyList()): Correction {
        val notes = extraNotes
        return Correction(
            ex.id, a, ex.answers.firstOrNull { TextTools.normalize(it) == TextTools.normalize(a) } ?: a,
            if (notes.isEmpty()) Verdict.CORRECT else Verdict.CORRECT_WITH_NOTES,
            notes, emptyList(), ex.reference ?: ex.answers.firstOrNull(), ex.explanation, 1.0,
            if (notes.isEmpty()) "Well done." else "Correct. A few small notes below.", false,
        )
    }

    /**
     * Dictation: the learner types what they heard. Case and punctuation don't matter; every word does.
     * Missed words are listening notes (not grammar mistakes), so they don't fill the Mistake Library.
     */
    private fun checkDictation(ex: Exercise, a: String): Correction {
        if (matchesAccepted(ex, a)) return correct(ex, a)
        val best = bestAccepted(ex, a) ?: return empty(ex)
        val ops = TextTools.align(TextTools.words(a), TextTools.words(best))
        val target = ops.count { it !is TextTools.Op.Del }.coerceAtLeast(1)
        val wrong = ops.filter { it !is TextTools.Op.Same }
        val spellingOnly = wrong.all { it is TextTools.Op.Sub && charDistance(it.from, it.to) == 1 && it.to.length >= 4 }
        val findings = wrong.map { op ->
            val (heard, said, why) = when (op) {
                is TextTools.Op.Sub -> Triple(op.from, op.to, if (charDistance(op.from, op.to) <= 1) "Spelling: '${op.to}'." else "You wrote '${op.from}', but the speaker said '${op.to}'.")
                is TextTools.Op.Ins -> Triple("", op.word, "You missed the word '${op.word}'.")
                is TextTools.Op.Del -> Triple(op.word, "", "The speaker didn't say '${op.word}'.")
                is TextTools.Op.Same -> Triple("", "", "")
            }
            Finding(MistakeCategory.VOCABULARY, Severity.STYLE, null, heard, said, why, signature(null, MistakeCategory.VOCABULARY, "dictation:$heard"))
        }
        val score = (ops.count { it is TextTools.Op.Same }.toDouble() / target).coerceIn(0.0, 1.0)
        return if (spellingOnly && wrong.size <= 1) {
            Correction(ex.id, a, best, Verdict.CORRECT_WITH_NOTES, findings, emptyList(), best, ex.explanation, 0.9, "Correct, but check the spelling.", false)
        } else {
            Correction(ex.id, a, best, Verdict.INCORRECT, findings, emptyList(), best, ex.explanation, score * 0.8,
                "${wrong.size} word(s) different from what the speaker said.", false)
        }
    }

    private fun checkChoice(ex: Exercise, a: String): Correction {
        val right = ex.answers.first()
        if (a == TextTools.clean(right)) return correct(ex, right)
        val known = knownError(ex, a)
        val why = known?.why ?: ex.explanation ?: "The correct answer is: $right"
        val f = Finding(known?.category ?: ex.category, Severity.ERROR, known?.ruleId ?: ex.ruleIds.firstOrNull(),
            a, right, why, signature(ex.ruleIds.firstOrNull(), ex.category, "${ex.id}:$a"))
        // Show the choice inside its sentence when the question has a gap, so the Mistake Library entry is meaningful.
        val original = if (ex.prompt.contains(BLANK)) fillSentence(ex.prompt, a) else a
        val corrected = if (ex.prompt.contains(BLANK)) fillSentence(ex.prompt, right) else right
        return Correction(ex.id, original, corrected, Verdict.INCORRECT, listOf(f), emptyList(), ex.reference, ex.explanation, 0.0,
            "The correct answer is \"$right\".", false)
    }

    private val blankWithHint = Regex("___\\s*\\([^)]*\\)")

    fun fillSentence(prompt: String, fill: String): String = when {
        blankWithHint.containsMatchIn(prompt) -> prompt.replaceFirst(blankWithHint, Regex.escapeReplacement(fill))
        prompt.contains(BLANK) -> prompt.replaceFirst(BLANK, fill)
        else -> "$prompt $fill"
    }

    private fun checkFill(ex: Exercise, a: String): Correction {
        // Learners sometimes type the whole sentence; accept that too.
        val typed = if (TextTools.wordCount(a) > 4 && ex.prompt.contains(BLANK)) extractBlank(ex.prompt, a) ?: a else a
        val n = TextTools.normalize(typed)
        val filledOriginal = fillSentence(ex.prompt, typed)
        val right = ex.answers.first()
        val filledRight = fillSentence(ex.prompt, right)
        if (ex.answers.any { TextTools.normalize(it) == n }) {
            return correct(ex, typed).copy(original = filledOriginal, corrected = filledOriginal)
        }
        // A one-letter slip in a long word is a spelling note, not a grammar error.
        val close = ex.answers.firstOrNull { charDistance(TextTools.normalize(it), n) == 1 && n.length >= 6 }
        if (close != null) {
            val f = Finding(MistakeCategory.VOCABULARY, Severity.STYLE, null, typed, close, "Check the spelling: '$close'.",
                signature(null, MistakeCategory.VOCABULARY, typed))
            return Correction(ex.id, filledOriginal, fillSentence(ex.prompt, close), Verdict.CORRECT_WITH_NOTES, listOf(f),
                emptyList(), ex.reference, ex.explanation, 0.9, "Correct, but check the spelling.", false)
        }
        val known = knownError(ex, typed)
        val findings = ArrayList<Finding>()
        if (known != null) {
            findings += Finding(known.category, Severity.ERROR, known.ruleId ?: ex.ruleIds.firstOrNull(), typed, right, known.why,
                signature(known.ruleId ?: ex.ruleIds.firstOrNull(), known.category, typed))
        } else {
            val classified = classifyDiff(TextTools.words(typed), TextTools.words(right), ex)
            findings += if (classified.isNotEmpty()) classified else listOf(
                Finding(ex.category, Severity.ERROR, ex.ruleIds.firstOrNull(), typed, right,
                    ex.explanation ?: "The expected answer is '$right'.", signature(ex.ruleIds.firstOrNull(), ex.category, typed)),
            )
        }
        return Correction(ex.id, filledOriginal, filledRight, Verdict.INCORRECT, findings, emptyList(), ex.reference,
            ex.explanation, 0.0, "The answer is \"$right\".", false)
    }

    /** If the learner typed the whole sentence, find the words that fill the blank. */
    private fun extractBlank(prompt: String, full: String): String? {
        val parts = prompt.replace(blankWithHint, BLANK).split(BLANK)
        if (parts.size != 2) return null
        val pre = TextTools.words(parts[0]); val post = TextTools.words(parts[1])
        val w = TextTools.words(full)
        if (w.size <= pre.size + post.size) return null
        if (w.take(pre.size) != pre || w.takeLast(post.size) != post) return null
        return w.subList(pre.size, w.size - post.size).joinToString(" ")
    }

    private fun checkArrange(ex: Exercise, a: String): Correction {
        if (matchesAccepted(ex, a)) return correct(ex, a)
        val right = bestAccepted(ex, a) ?: ex.answers.first()
        val rw = TextTools.words(right); val aw = TextTools.words(a)
        val ok = aw.zip(rw).takeWhile { it.first == it.second }.size
        val why = ex.explanation ?: "The words are not in the usual English order. Statements usually follow: Subject → Verb → Object → Place → Time."
        val f = Finding(MistakeCategory.WORD_ORDER, Severity.ERROR, ex.ruleIds.firstOrNull() ?: "word-order", a, right, why,
            signature(ex.ruleIds.firstOrNull() ?: "word-order", MistakeCategory.WORD_ORDER, ex.id))
        val score = if (rw.isEmpty()) 0.0 else (ok.toDouble() / rw.size * 0.5)
        return Correction(ex.id, a, right, Verdict.INCORRECT, listOf(f), emptyList(), ex.reference, ex.explanation,
            score, "The first ${ok} word(s) were in the right place.", false)
    }

    /** [answer] is the ideas in the learner's chosen order, separated by new lines. */
    private fun checkOrder(ex: Exercise, answer: String): Correction {
        val chosen = answer.split("\n").map { it.trim() }.filter { it.isNotEmpty() }
        val right = ex.answers
        if (chosen == right) return correct(ex, chosen.joinToString(" "))
        val pairsRight = right.zipWithNext().toSet()
        val goodPairs = chosen.zipWithNext().count { it in pairsRight }
        val score = if (right.size < 2) 0.0 else goodPairs.toDouble() / (right.size - 1) * 0.6
        val firstWrong = chosen.indices.firstOrNull { chosen.getOrNull(it) != right.getOrNull(it) } ?: 0
        val why = ex.explanation ?: "Start with the main idea, then add support in a logical sequence, and finish with the conclusion."
        val f = Finding(MistakeCategory.THOUGHT_ORGANIZATION, Severity.ERROR, ex.ruleIds.firstOrNull() ?: "logical-order",
            "Position ${firstWrong + 1}: ${chosen.getOrNull(firstWrong) ?: ""}",
            "Position ${firstWrong + 1}: ${right.getOrNull(firstWrong) ?: ""}", why,
            signature(ex.ruleIds.firstOrNull() ?: "logical-order", MistakeCategory.THOUGHT_ORGANIZATION, ex.id))
        return Correction(ex.id, chosen.joinToString(" "), right.joinToString(" "), Verdict.INCORRECT, listOf(f), emptyList(),
            ex.reference, ex.explanation, score, "$goodPairs of ${right.size - 1} links between ideas are in a logical order.", false)
    }

    /** A correction exercise whose fix is only punctuation or capital letters. */
    private fun isMechanicsExercise(ex: Exercise) = ex.type == ExerciseType.CORRECT_SENTENCE &&
        ex.answers.any { TextTools.normalize(it) == TextTools.normalize(ex.prompt) }

    private fun strict(s: String) = TextTools.clean(s).replace(Regex("\\s+([,;:.!?])"), "$1")

    private fun checkMechanics(ex: Exercise, a: String): Correction {
        if (ex.answers.any { strict(it) == strict(a) }) return correct(ex, a)
        val best = ex.answers.firstOrNull { TextTools.normalize(it) == TextTools.normalize(a) } ?: bestAccepted(ex, a)
        if (best != null && TextTools.normalize(best) == TextTools.normalize(a)) {
            val f = Finding(ex.category, Severity.ERROR, ex.ruleIds.firstOrNull() ?: "capitalization", a, best,
                ex.explanation ?: "The words are right, but check the punctuation and capital letters.",
                signature(ex.ruleIds.firstOrNull(), ex.category, ex.id))
            return Correction(ex.id, a, best, Verdict.INCORRECT, listOf(f), emptyList(), ex.reference, ex.explanation, 0.3,
                "The words are right — the punctuation or capital letters need fixing.", false)
        }
        return Correction(ex.id, a, null, Verdict.CANNOT_ASSESS, emptyList(), emptyList(), ex.answers.first(), ex.explanation, 0.5,
            "Your answer uses different words from the expected answers. This exercise is about punctuation and capital letters — compare with the model answer.", true)
    }

    private fun checkClosed(ex: Exercise, a: String): Correction {
        if (isMechanicsExercise(ex)) return checkMechanics(ex, a)
        if (matchesAccepted(ex, a)) return correct(ex, a, mechanicsNotes(a))
        val best = bestAccepted(ex, a)

        knownError(ex, a)?.let { k ->
            val f = Finding(k.category, Severity.ERROR, k.ruleId ?: ex.ruleIds.firstOrNull(), a, best ?: "", k.why,
                signature(k.ruleId ?: ex.ruleIds.firstOrNull(), k.category, a))
            return Correction(ex.id, a, best, Verdict.INCORRECT, listOf(f), emptyList(), ex.reference, ex.explanation, 0.0,
                "There is a mistake to fix.", false)
        }

        if (ex.type == ExerciseType.CORRECT_SENTENCE && TextTools.normalize(a) == TextTools.normalize(ex.prompt)) {
            val original = ErrorPatterns.scan(ex.prompt).hits.filter { it.severity == Severity.ERROR }.map(::hitToFinding)
            val findings = original.ifEmpty {
                listOf(Finding(ex.category, Severity.ERROR, ex.ruleIds.firstOrNull(), a, best ?: "",
                    ex.explanation ?: "This sentence contains a mistake.", signature(ex.ruleIds.firstOrNull(), ex.category, a)))
            }
            return Correction(ex.id, a, best, Verdict.INCORRECT, findings, emptyList(), ex.reference, ex.explanation, 0.0,
                "The sentence still contains the original mistake.", false)
        }

        val scan = ErrorPatterns.scan(a)
        val errors = scan.hits.filter { it.severity == Severity.ERROR }.map(::hitToFinding)
        if (errors.isNotEmpty()) {
            val corrected = if (matchesAccepted(ex, scan.corrected)) scan.corrected else best ?: scan.corrected
            return Correction(ex.id, a, corrected, Verdict.INCORRECT, errors + scan.hits.filter { it.severity == Severity.STYLE }.map(::hitToFinding),
                emptyList(), ex.reference, ex.explanation, 0.0, "${errors.size} mistake(s) found.", false)
        }

        if (best != null) {
            val ops = TextTools.align(TextTools.words(a), TextTools.words(best)).filter { it !is TextTools.Op.Same }
            if (ops.size == 1) {
                val f = classifyOp(ops.first(), ex, highConfidenceOnly = true)
                if (f != null) {
                    return Correction(ex.id, a, best, Verdict.INCORRECT, listOf(f), emptyList(), ex.reference, ex.explanation,
                        0.25, "Almost — one word needs to change.", false)
                }
            }
        }

        // Different from every accepted answer, and no specific mistake was identified.
        // It may well be a valid alternative, so do not mark it wrong.
        val requirements = checkRequirements(ex, a)
        return Correction(ex.id, a, null, Verdict.CANNOT_ASSESS, scan.hits.map(::hitToFinding), requirements,
            best ?: ex.reference, ex.explanation, 0.5,
            "Your answer is different from the expected answers, and the checker found no definite mistake. " +
                "It may be correct. Compare it with the model answer and decide.", true)
    }

    private fun checkOpen(ex: Exercise, a: String): Correction {
        val scan = ErrorPatterns.scan(a)
        val sentenceLevel = ex.type != ExerciseType.PARAGRAPH
        val mech = if (sentenceLevel) ErrorPatterns.mechanics(a) else paragraphMechanics(a)
        val findings = (scan.hits + mech).map(::hitToFinding).distinctBy { it.signature }
        val errors = findings.filter { it.severity == Severity.ERROR }
        val reqs = checkRequirements(ex, a)
        val unmet = reqs.count { !it.met }
        val reqScore = if (reqs.isEmpty()) 1.0 else reqs.count { it.met }.toDouble() / reqs.size

        val verdict = if (errors.isEmpty() && unmet == 0) Verdict.NO_ISSUES_FOUND else Verdict.NEEDS_WORK
        val score = when (verdict) {
            Verdict.NO_ISSUES_FOUND -> 0.8
            else -> (reqScore * 0.7 - 0.12 * errors.size).coerceIn(0.0, 0.7)
        }
        val message = when {
            verdict == Verdict.NO_ISSUES_FOUND ->
                "No common mistakes were found and the task requirements are met. The checker cannot judge meaning or naturalness, so compare with the model answer and rate yourself."
            errors.isNotEmpty() && unmet > 0 -> "${errors.size} mistake(s) found and $unmet task requirement(s) not met."
            errors.isNotEmpty() -> "${errors.size} mistake(s) found."
            else -> "$unmet task requirement(s) not met yet."
        }
        val corrected = if (scan.hits.isNotEmpty()) scan.corrected else null
        return Correction(ex.id, a, corrected, verdict, findings, reqs, ex.reference, ex.explanation, score, message, true)
    }

    private fun paragraphMechanics(a: String): List<PatternHit> {
        val out = ArrayList<PatternHit>()
        for (s in TextTools.sentences(a)) {
            out += ErrorPatterns.mechanics(s).filter { it.key != "end-punctuation" || s == TextTools.sentences(a).last() }
            if (TextTools.wordCount(s) > 45) {
                out += PatternHit("long-sentence", MistakeCategory.SENTENCE_STRUCTURE, Severity.STYLE, "compound-sentences",
                    s.take(40) + "…", "", "This sentence is very long (${TextTools.wordCount(s)} words). Consider splitting it so each sentence carries one main idea.")
            }
        }
        return out
    }

    fun checkRequirements(ex: Exercise, a: String): List<RequirementCheck> = ex.requirements.map { r ->
        when (r) {
            is Requirement.MinWords -> {
                val n = TextTools.wordCount(a); RequirementCheck(r, n >= r.count, "$n words")
            }
            is Requirement.MaxWords -> {
                val n = TextTools.wordCount(a); RequirementCheck(r, n <= r.count, "$n words")
            }
            is Requirement.MinSentences -> {
                val n = TextTools.sentences(a).size; RequirementCheck(r, n >= r.count, "$n sentence(s)")
            }
            is Requirement.ContainsAny -> {
                val found = r.words.filter { TextTools.containsPhrase(a, it) }
                RequirementCheck(r, found.isNotEmpty(), if (found.isEmpty()) "Try: ${r.words.take(5).joinToString(", ")}" else "Found: ${found.joinToString(", ")}")
            }
            is Requirement.ContainsAll -> {
                val missing = r.words.filterNot { TextTools.containsPhrase(a, it) }
                RequirementCheck(r, missing.isEmpty(), if (missing.isEmpty()) null else "Missing: ${missing.joinToString(", ")}")
            }
            is Requirement.DiffersFrom -> {
                val d = TextTools.distance(TextTools.words(a), TextTools.words(r.source))
                RequirementCheck(r, d >= 3, if (d < 3) "Too close to the original" else null)
            }
            is Requirement.KeepsWords -> {
                val missing = r.words.filterNot { w -> TextTools.words(a).any { it.startsWith(w.lowercase().take(maxOf(4, w.length - 2))) } }
                RequirementCheck(r, missing.isEmpty(), if (missing.isEmpty()) null else "Missing idea: ${missing.joinToString(", ")}")
            }
        }
    }

    // ---- diff classification ----------------------------------------------------------------

    private val ARTICLES = setOf("a", "an", "the")
    private val PREPOSITIONS = setOf("in", "on", "at", "to", "for", "of", "with", "from", "by", "about", "into", "since", "during", "until", "over", "under")
    private val PRONOUNS = setOf("i", "me", "my", "mine", "you", "your", "yours", "he", "him", "his", "she", "her", "hers", "it", "its", "we", "us", "our", "they", "them", "their", "who", "which", "that", "whom", "whose")
    private val AUX = setOf("do", "does", "did", "is", "are", "am", "was", "were", "have", "has", "had", "will", "would", "be", "been", "being")

    fun sameLemma(a: String, b: String): Boolean {
        if (a == b) return false
        fun base(w: String): String {
            ErrorPatterns.IRREGULAR_PAST_TO_BASE[w]?.let { return it }
            return when {
                w.endsWith("ies") && w.length > 4 -> w.dropLast(3) + "y"
                w.endsWith("ied") && w.length > 4 -> w.dropLast(3) + "y"
                w.endsWith("ing") && w.length > 5 -> w.dropLast(3)
                w.endsWith("es") && w.length > 4 && (w.endsWith("shes") || w.endsWith("ches") || w.endsWith("xes") || w.endsWith("sses") || w.endsWith("oes")) -> w.dropLast(2)
                w.endsWith("ed") && w.length > 4 -> w.dropLast(2)
                w.endsWith("s") && w.length > 3 -> w.dropLast(1)
                else -> w
            }
        }
        val ba = base(a); val bb = base(b)
        return ba == bb || ba.removeSuffix("e") == bb.removeSuffix("e") ||
            (ba.length > 3 && bb.length > 3 && (ba.startsWith(bb) || bb.startsWith(ba)) && kotlin.math.abs(ba.length - bb.length) <= 1)
    }

    private fun isPluralPair(a: String, b: String) =
        a + "s" == b || b + "s" == a || a + "es" == b || b + "es" == a ||
            (a.endsWith("y") && a.dropLast(1) + "ies" == b) || (b.endsWith("y") && b.dropLast(1) + "ies" == a)

    private fun classifyOp(op: TextTools.Op, ex: Exercise, highConfidenceOnly: Boolean): Finding? {
        fun f(cat: MistakeCategory, rule: String?, wrong: String, right: String, why: String) =
            Finding(cat, Severity.ERROR, rule ?: ex.ruleIds.firstOrNull(), wrong, right, why, signature(rule, cat, wrong + "→" + right))
        return when (op) {
            is TextTools.Op.Ins -> when {
                op.word in ARTICLES -> f(MistakeCategory.ARTICLES, "articles", "(missing)", op.word, "An article ('${op.word}') is needed here.")
                op.word in AUX -> f(MistakeCategory.TENSES, ex.ruleIds.firstOrNull(), "(missing)", op.word, "The helping verb '${op.word}' is missing. It is needed to form this tense or question.")
                !highConfidenceOnly && op.word in PREPOSITIONS -> f(MistakeCategory.PREPOSITIONS, "prep-collocations", "(missing)", op.word, "The preposition '${op.word}' is needed here.")
                else -> null
            }
            is TextTools.Op.Del -> when {
                op.word in ARTICLES -> f(MistakeCategory.ARTICLES, "articles", op.word, "(remove)", "No article is needed here, so remove '${op.word}'.")
                !highConfidenceOnly && op.word in PREPOSITIONS -> f(MistakeCategory.PREPOSITIONS, "prep-collocations", op.word, "(remove)", "Remove '${op.word}' — this verb or phrase does not take it.")
                else -> null
            }
            is TextTools.Op.Sub -> {
                val (from, to) = op.from to op.to
                when {
                    from in ARTICLES && to in ARTICLES -> f(MistakeCategory.ARTICLES, if (setOf(from, to) == setOf("a", "an")) "an-vs-a" else "articles", from, to, "Use '$to' here, not '$from'.")
                    from in PREPOSITIONS && to in PREPOSITIONS -> f(MistakeCategory.PREPOSITIONS, ex.ruleIds.firstOrNull() ?: "prep-collocations", from, to, "The correct preposition here is '$to'.")
                    isPluralPair(from, to) -> f(MistakeCategory.SINGULAR_PLURAL, "plural-nouns", from, to,
                        if (to.length > from.length) "A plural form is needed here: '$to'." else "A singular form is needed here: '$to'.")
                    from in AUX && to in AUX -> f(MistakeCategory.TENSES, ex.ruleIds.firstOrNull(), from, to, "Use '$to' here. The helping verb must match the subject and the time.")
                    sameLemma(from, to) -> {
                        val sva = (from + "s" == to || from + "es" == to || to + "s" == from || to + "es" == from)
                        if (sva) f(MistakeCategory.SUBJECT_VERB_AGREEMENT, "sva", from, to, "The verb form must agree with the subject: '$to'.")
                        else f(MistakeCategory.TENSES, ex.ruleIds.firstOrNull(), from, to, "This needs a different form of the verb: '$to' instead of '$from'.")
                    }
                    from in PRONOUNS && to in PRONOUNS -> f(MistakeCategory.PRONOUNS, "pronouns", from, to, "Use the pronoun '$to' here.")
                    else -> null
                }
            }
            is TextTools.Op.Same -> null
        }
    }

    private fun classifyDiff(a: List<String>, b: List<String>, ex: Exercise): List<Finding> =
        TextTools.align(a, b).filter { it !is TextTools.Op.Same }.mapNotNull { classifyOp(it, ex, highConfidenceOnly = false) }

    fun charDistance(a: String, b: String): Int {
        val dp = IntArray(b.length + 1) { it }
        for (i in 1..a.length) {
            var prev = dp[0]; dp[0] = i
            for (j in 1..b.length) {
                val tmp = dp[j]
                dp[j] = minOf(dp[j] + 1, dp[j - 1] + 1, prev + if (a[i - 1] == b[j - 1]) 0 else 1)
                prev = tmp
            }
        }
        return dp[b.length]
    }
}
