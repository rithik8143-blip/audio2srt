package com.rithik.englishmastery.core.engine

import com.rithik.englishmastery.core.model.MistakeCategory
import com.rithik.englishmastery.core.model.MistakeCategory.*
import com.rithik.englishmastery.core.model.Severity

/** One diagnosed problem in a piece of learner text. */
data class PatternHit(
    val key: String,
    val category: MistakeCategory,
    val severity: Severity,
    val ruleId: String?,
    val wrong: String,
    val right: String,
    val why: String,
)

/**
 * A curated library of high-confidence learner errors.
 *
 * Every pattern is written to avoid false alarms: if a pattern could also match a valid
 * sentence, it either checks the surrounding words or is not included. The library cannot
 * understand every free-form sentence and the correction engine says so when nothing fires.
 */
object ErrorPatterns {

    private class Rule(
        val key: String,
        val category: MistakeCategory,
        val severity: Severity,
        val ruleId: String?,
        pattern: String,
        /** Returns (replacement, why) or null when this match is not an error. */
        val fix: (m: MatchResult, text: String) -> Pair<String, String>?,
    ) {
        val regex = Regex(pattern, RegexOption.IGNORE_CASE)
    }

    // ---- word lists -------------------------------------------------------------------------

    private val AUX_BEFORE_BASE = setOf(
        "do", "does", "did", "can", "could", "will", "would", "shall", "should", "may", "might",
        "must", "to", "let", "lets", "make", "makes", "made", "help", "helps", "helped", "watch",
        "watched", "see", "saw", "hear", "heard", "rather", "why", "not", "don't", "doesn't",
        "didn't", "can't", "won't", "and", "or", "whether", "feel", "felt", "have", "had",
    )

    /** Base verbs whose third-person form is clearly different and whose past is not identical. */
    private val BASE_VERBS = setOf(
        "go", "do", "have", "want", "like", "need", "live", "work", "play", "eat", "drink", "know",
        "think", "say", "make", "take", "come", "see", "get", "give", "find", "tell", "feel",
        "become", "leave", "mean", "keep", "begin", "seem", "help", "talk", "start", "show",
        "hear", "run", "move", "believe", "bring", "happen", "write", "sit", "stand", "lose",
        "pay", "meet", "learn", "change", "understand", "watch", "follow", "stop", "speak", "spend",
        "grow", "open", "walk", "teach", "remember", "love", "buy", "wait", "send", "expect",
        "build", "stay", "fall", "reach", "remain", "decide", "study", "cook", "drive", "try",
        "depend", "enjoy", "hate", "prefer", "use", "look", "listen", "sleep", "wake", "wear",
        "visit", "travel", "finish", "plan", "agree", "explain", "matter", "contain", "belong",
        "own", "earn", "carry", "worry", "fly", "wash", "teach", "catch", "watch", "fix", "miss",
        "rain", "snow", "smell", "taste", "sound", "cost",
    ).minus(setOf("cost"))

    internal val IRREGULAR_PAST_TO_BASE = mapOf(
        "went" to "go", "saw" to "see", "ate" to "eat", "came" to "come", "took" to "take",
        "gave" to "give", "made" to "make", "had" to "have", "did" to "do", "said" to "say",
        "told" to "tell", "got" to "get", "found" to "find", "thought" to "think", "knew" to "know",
        "bought" to "buy", "brought" to "bring", "wrote" to "write", "spoke" to "speak",
        "drank" to "drink", "drove" to "drive", "began" to "begin", "felt" to "feel",
        "left" to "leave", "met" to "meet", "ran" to "run", "sat" to "sit", "slept" to "sleep",
        "taught" to "teach", "understood" to "understand", "won" to "win", "lost" to "lose",
        "paid" to "pay", "sent" to "send", "spent" to "spend", "stood" to "stand",
        "became" to "become", "forgot" to "forget", "heard" to "hear", "kept" to "keep",
        "learnt" to "learn", "meant" to "mean", "sold" to "sell", "swam" to "swim",
        "woke" to "wake", "wore" to "wear", "broke" to "break", "chose" to "choose",
        "flew" to "fly", "grew" to "grow", "caught" to "catch", "fell" to "fall", "built" to "build",
        "studied" to "study", "played" to "play", "worked" to "work", "liked" to "like",
        "wanted" to "want", "watched" to "watch", "visited" to "visit", "called" to "call",
        "finished" to "finish", "started" to "start", "tried" to "try", "lived" to "live",
        "cooked" to "cook", "walked" to "walk", "talked" to "talk", "stayed" to "stay",
    )

    private val THIRD_PERSON = mapOf(
        "go" to "goes", "do" to "does", "have" to "has", "watch" to "watches", "wash" to "washes",
        "fix" to "fixes", "miss" to "misses", "teach" to "teaches", "catch" to "catches",
        "finish" to "finishes", "try" to "tries", "study" to "studies", "carry" to "carries",
        "worry" to "worries", "fly" to "flies",
    )

    fun thirdPerson(base: String): String = THIRD_PERSON[base] ?: when {
        base.endsWith("y") && base.length > 2 && base[base.length - 2] !in "aeiou" -> base.dropLast(1) + "ies"
        base.endsWith("s") || base.endsWith("sh") || base.endsWith("ch") || base.endsWith("x") || base.endsWith("o") -> base + "es"
        else -> base + "s"
    }

    private val ING = mapOf(
        "go" to "going", "do" to "doing", "have" to "having", "eat" to "eating", "come" to "coming",
        "make" to "making", "take" to "taking", "write" to "writing", "live" to "living",
        "run" to "running", "sit" to "sitting", "swim" to "swimming", "get" to "getting",
        "drive" to "driving", "leave" to "leaving", "plan" to "planning", "stop" to "stopping",
        "begin" to "beginning", "use" to "using", "move" to "moving", "give" to "giving",
        "lie" to "lying", "die" to "dying", "meet" to "meeting", "change" to "changing",
    )

    fun ingForm(base: String): String = ING[base] ?: when {
        base.endsWith("ie") -> base.dropLast(2) + "ying"
        base.endsWith("e") && !base.endsWith("ee") -> base.dropLast(1) + "ing"
        else -> base + "ing"
    }

    /** Words starting with a vowel letter but a consonant sound, and vice versa. */
    private val VOWEL_LETTER_CONSONANT_SOUND = listOf("uni", "use", "usu", "uti", "eu", "one", "once", "ur", "uk", "ufo", "uga")
    private val SILENT_H = listOf("hour", "honest", "honour", "honor", "heir")

    private fun keepCase(orig: String, repl: String): String =
        if (orig.firstOrNull()?.isUpperCase() == true) TextTools.capitalizeFirst(repl) else repl

    private fun previousWord(text: String, index: Int): String? {
        val before = text.substring(0, index).trimEnd()
        val m = Regex("([A-Za-z']+)$").find(before) ?: return null
        return m.value.lowercase().trim('\'').ifEmpty { null }
    }

    private val SUBJUNCTIVE_TRIGGERS = setOf("insist", "demand", "suggest", "recommend", "essential", "important", "vital", "request", "require", "propose", "ask", "urge", "crucial", "necessary")

    private val COUNTABLE_IRREGULAR_PLURALS = setOf("people", "children", "men", "women", "teeth", "feet", "mice", "police", "data", "media", "criteria", "phenomena")

    private val SUPERLATIVE_LIKE = setOf("best", "most", "worst", "first", "last", "biggest", "greatest", "main", "few", "many", "top", "largest", "oldest", "youngest", "closest")

    // ---- the rules --------------------------------------------------------------------------

    private val rules: List<Rule> = listOf(
        // Missing preposition/article after "go" with common places: "I go gym" -> "I go to the gym"
        Rule("go-place", PREPOSITIONS, Severity.ERROR, "prep-place",
            """\b(go|goes|went|going|come|comes|came|coming)\s+(gym|office|market|park|library|hospital|cinema|bank|supermarket|mall|beach|station|airport|school|college|university|work|church|bed|home)\b""") { m, text ->
            val verb = m.groupValues[1]; val place = m.groupValues[2].lowercase()
            val nextWord = Regex("^\\s*([A-Za-z]+)").find(text.substring(m.range.last + 1))?.groupValues?.get(1)?.lowercase()
            if (nextWord in setOf("the", "a", "an", "my", "your", "his", "her", "our", "their", "it", "this", "that", "out", "on", "for", "with", "together", "hard")) return@Rule null
            when (place) {
                "home" -> null // "go home" is correct
                "school", "college", "university", "work", "church", "bed" ->
                    "$verb to $place" to "After 'go' or 'come', use 'to' before a place: 'go to $place'. Some places like school, work and bed do not need 'the' when you mean the usual activity."
                else -> "$verb to the $place" to "After 'go' or 'come', use 'to' before a place, and 'the' with places like the $place: 'go to the $place'."
            }
        },

        // "a" before a vowel sound / "an" before a consonant sound
        Rule("a-an", ARTICLES, Severity.ERROR, "an-vs-a", """\b(a|an)\s+([a-z][a-z'-]*)""") { m, _ ->
            val art = m.groupValues[1]; val w = m.groupValues[2]; val lw = w.lowercase()
            if (w.length < 2 || w.all { it.isUpperCase() || !it.isLetter() } || lw.startsWith("x-")) return@Rule null
            if (lw in setOf("is", "and", "or", "of", "in", "on", "at", "to", "for", "as", "was", "are", "it", "if", "an", "the")) return@Rule null
            // A single letter + hyphen is said as the letter's name: a U-turn, a T-shirt, an X-ray, an SMS-style...
            val letterName = w.length > 2 && w[1] == '-' && w[0].isLetter()
            val vowelSound = if (letterName) w[0].uppercaseChar() in "AEFHILMNORSX" else
                (lw[0] in "aeiou" && VOWEL_LETTER_CONSONANT_SOUND.none { lw.startsWith(it) }) || SILENT_H.any { lw.startsWith(it) }
            when {
                art.equals("a", true) && vowelSound -> keepCase(art, "an") + " " + w to
                    "Use 'an' before a word that starts with a vowel sound: 'an $lw'."
                art.equals("an", true) && !vowelSound && lw[0] !in "aeiouh" && lw.length > 1 && lw.all { it.isLetter() } ->
                    keepCase(art, "a") + " " + w to "Use 'a' before a word that starts with a consonant sound: 'a $lw'."
                else -> null
            }
        },

        // He/she/it + base verb (missing third-person -s)
        Rule("third-person-s", SUBJECT_VERB_AGREEMENT, Severity.ERROR, "sva", """\b(he|she|it)\s+([a-z]+)\b""") { m, text ->
            val subj = m.groupValues[1]; val verb = m.groupValues[2].lowercase()
            if (verb !in BASE_VERBS) return@Rule null
            // "I didn't mean it like that": 'it' is an object and 'like' a preposition
            if (verb == "like" && subj.equals("it", true) &&
                Regex("^\\s*(that|this|a|an|the|me|you|him|her|us|them)\\b", RegexOption.IGNORE_CASE).containsMatchIn(text.substring(m.range.last + 1))) return@Rule null
            val prev = previousWord(text, m.range.first)
            if (prev != null && prev in AUX_BEFORE_BASE) return@Rule null
            // "What was it like?", "Is it open?" — after a form of 'be' the next word is not a main verb.
            if (prev in setOf("is", "was", "are", "were", "isn't", "wasn't")) return@Rule null
            // Causative/perception verbs take a bare infinitive: "making it feel", "let her go", "saw him leave".
            if (prev in setOf("make", "makes", "making", "made", "let", "lets", "letting", "help", "helps", "helping", "helped",
                    "watch", "watched", "watching", "see", "saw", "seeing", "hear", "heard", "hearing", "have", "had", "having",
                    // "keep it open", "leave it clean" — an adjective after the object
                    "keep", "keeps", "kept", "keeping", "leave", "leaves", "left", "leaving")) return@Rule null
            // "What's it like?", "How's it going?" — a contracted 'is' before the subject.
            if (prev != null && prev.replace('\u2019', '\'') in setOf("what's", "how's", "where's", "when's", "who's", "why's")) return@Rule null
            // Formal subjunctive: "They insisted that he pay."
            if (prev == "that") {
                val before = previousWord(text, text.lastIndexOf("that", m.range.first, ignoreCase = true).coerceAtLeast(0))
                if (before != null && listOf(before, before.removeSuffix("ed"), before.removeSuffix("d"), before.removeSuffix("s")).any { it in SUBJUNCTIVE_TRIGGERS }) return@Rule null
            }
            "$subj ${thirdPerson(verb)}" to "With he, she or it in the present simple, the verb takes -s/-es: '${subj.lowercase()} ${thirdPerson(verb)}'."
        },

        // he/she/it + don't / haven't
        Rule("he-dont", SUBJECT_VERB_AGREEMENT, Severity.ERROR, "sva", """\b(he|she)\s+(don't|do not|haven't|have not)\b""") { m, _ ->
            val subj = m.groupValues[1]; val aux = m.groupValues[2].lowercase()
            val fixed = when (aux) { "don't" -> "doesn't"; "do not" -> "does not"; "haven't" -> "hasn't"; else -> "has not" }
            "$subj $fixed" to "He and she take 'does/has': '${subj.lowercase()} $fixed'."
        },

        // I/you/we/they + doesn't / has / is / was
        Rule("plural-subject-verb", SUBJECT_VERB_AGREEMENT, Severity.ERROR, "sva",
            """\b(i|you|we|they)\s+(doesn't|does not|has|hasn't|is|isn't|was|wasn't)\b""") { m, text ->
            val subj = m.groupValues[1]; val v = m.groupValues[2].lowercase()
            val prev = previousWord(text, m.range.first)
            // "Was I late?" / "Has you..." questions start with the verb; inverted questions are not matched here.
            if (subj.equals("i", true) && (v == "was" || v == "wasn't")) return@Rule null
            if (prev == "if" && (v == "was")) return@Rule null
            // "you" can also be an object: "the best thing for you is..."
            if (subj.equals("you", true) && prev != null && prev !in setOf("and", "but", "so", "because", "when", "if", "that", "think", "know", "said", "hope")) return@Rule null
            val fixed = when (v) {
                "doesn't" -> "don't"; "does not" -> "do not"; "has" -> "have"; "hasn't" -> "haven't"
                "is" -> if (subj.equals("i", true)) "am" else "are"
                "isn't" -> if (subj.equals("i", true)) "am not" else "aren't"
                "was" -> "were"; else -> "weren't"
            }
            val s = if (subj == "i") "I" else subj
            "$s $fixed" to "The verb must agree with '${subj.lowercase()}': '${s.lowercase()} $fixed'."
        },

        // He/she/it + are
        Rule("singular-are", SUBJECT_VERB_AGREEMENT, Severity.ERROR, "sva", """\b(he|she|it)\s+(are|aren't)\b""") { m, _ ->
            val subj = m.groupValues[1]; val v = m.groupValues[2].lowercase()
            val fixed = if (v == "are") "is" else "isn't"
            "$subj $fixed" to "Use 'is' with he, she and it."
        },

        // I + are
        Rule("i-are", SUBJECT_VERB_AGREEMENT, Severity.ERROR, "sva", """(?<!and\s)(?<!or\s)\b(I)\s+(are)\b""") { _, _ ->
            "I am" to "Use 'am' with 'I': 'I am'."
        },

        // people/children + is
        Rule("people-is", SUBJECT_VERB_AGREEMENT, Severity.ERROR, "sva", """\b(people|children|police)\s+(is|was|has)\b""") { m, text ->
            // "Meeting new people is fun": the subject is the -ing activity, not "people".
            val before = text.substring(0, m.range.first).trim().split(Regex("\\s+")).takeLast(3)
            if (before.any { it.lowercase().endsWith("ing") && it.lowercase() !in setOf("during", "among", "nothing", "something", "anything", "everything") }) return@Rule null
            // "Each of the children was...", "None of the people has...": the subject is each / none / one.
            val lower = before.map { it.lowercase() }
            if (lower.size >= 2 && lower[lower.size - 2] == "of" && lower.getOrNull(lower.size - 3) in setOf("each", "one", "none", "neither", "either")) return@Rule null
            if (lower.lastOrNull() == "of" || (lower.size >= 2 && lower[lower.size - 2] == "of" && lower.last() in setOf("the", "these", "those", "my", "our", "their", "his", "her", "your"))) {
                val q = lower.getOrNull(lower.size - (if (lower.last() == "of") 2 else 3))
                if (q in setOf("each", "one", "none", "neither", "either")) return@Rule null
            }
            val n = m.groupValues[1]; val v = m.groupValues[2].lowercase()
            val fixed = when (v) { "is" -> "are"; "was" -> "were"; else -> "have" }
            "$n $fixed" to "'${n.lowercase()}' is plural, so it takes a plural verb: '${n.lowercase()} $fixed'."
        },

        // everyone/everybody/nobody + are
        Rule("everyone-are", SUBJECT_VERB_AGREEMENT, Severity.ERROR, "sva",
            """\b(everyone|everybody|nobody|somebody|someone|anyone|anybody|no one|each)\s+(are|were|have)\b""") { m, text ->
            val n = m.groupValues[1]; val v = m.groupValues[2].lowercase()
            // Questions and negatives: "Does anyone have...?", "Did someone have...?", "Will everyone have...?" are correct.
            val before = text.substring(0, m.range.first).lowercase()
            if (v == "have" && Regex("""\b(does|do|did|doesn't|didn't|will|would|can|could|should|must|might|may|to)\s*$""").containsMatchIn(before)) return@Rule null
            val fixed = when (v) { "are" -> "is"; "were" -> "was"; else -> "has" }
            "$n $fixed" to "Words like '${n.lowercase()}' are grammatically singular: '${n.lowercase()} $fixed'."
        },

        // am/is/are + base verb (missing -ing)
        Rule("be-base", TENSES, Severity.ERROR, "present-continuous", """\b(I am|I'm|you are|you're|we are|we're|they are|they're|he is|he's|she is|she's|I was|he was|she was|we were|they were|you were)\s+(go|eat|come|cook|write|listen|learn|drive|swim|travel|wait)\b""") { m, _ ->
            val be = m.groupValues[1]; val v = m.groupValues[2].lowercase()
            "$be ${ingForm(v)}" to "After am/is/are/was/were, use the -ing form for an action in progress: '$be ${ingForm(v)}'."
        },

        // am/is/are + past form (e.g. "I am went")
        Rule("be-past", TENSES, Severity.ERROR, "past-simple", """\b(i am|i'm|he is|she is|we are|they are|you are)\s+(went|ate|came|saw|did|bought|wrote|spoke|drank|ran)\b""") { m, _ ->
            val v = m.groupValues[2].lowercase()
            val subj = m.groupValues[1].split(" ", "'")[0]
            "$subj $v" to "Do not use am/is/are with a past-simple verb. Use the past simple on its own: '${subj.lowercase().let { if (it == "i") "I" else it }} $v'."
        },

        // didn't / did not + past form
        Rule("did-past", TENSES, Severity.ERROR, "past-simple", """\b(didn't|did not|did)\s+(\w+)""") { m, text ->
            val aux = m.groupValues[1]; val v = m.groupValues[2].lowercase()
            val base = IRREGULAR_PAST_TO_BASE[v] ?: return@Rule null
            if (aux.equals("did", true)) {
                // "did" alone: only flag in questions like "Did you went" -> handled by did-subject-past
                return@Rule null
            }
            "$aux $base" to "After 'didn't' / 'did not', use the base form of the verb: '$aux $base' (not '$v'). 'Did' already shows the past."
        },

        // Did + subject + past form: "Did you went?"
        Rule("did-subject-past", TENSES, Severity.ERROR, "questions-do", """\b(did)\s+(i|you|he|she|it|we|they)\s+(\w+)""") { m, _ ->
            val v = m.groupValues[3].lowercase()
            val base = IRREGULAR_PAST_TO_BASE[v] ?: return@Rule null
            "${m.groupValues[1]} ${m.groupValues[2]} $base" to "In past-simple questions, 'did' carries the past tense, so the main verb stays in the base form: '${m.groupValues[1].lowercase()} ${m.groupValues[2]} $base'."
        },

        // does/doesn't + third-person form: "Does he goes", "he doesn't likes"
        Rule("does-s", SUBJECT_VERB_AGREEMENT, Severity.ERROR, "questions-do", """\b(does|doesn't|does not)\s+(?:(he|she|it)\s+)?(goes|does|has|likes|wants|works|lives|plays|knows|needs|thinks|eats|watches|studies|speaks|comes|makes|takes)\b""") { m, _ ->
            val v = m.groupValues[3].lowercase()
            if (m.groupValues[1].equals("does", true) && m.groupValues[2].isEmpty()) return@Rule null
            val base = when (v) {
                "goes" -> "go"; "does" -> "do"; "has" -> "have"; "watches" -> "watch"; "studies" -> "study"
                else -> v.dropLast(1)
            }
            val subj = m.groupValues[2]
            val mid = if (subj.isNotEmpty()) " $subj " else " "
            "${m.groupValues[1]}$mid$base" to "After does/doesn't the verb goes back to its base form: '$base'. The -s is already in 'does'."
        },

        // do + he/she, does + I/you/we/they
        Rule("do-he", SUBJECT_VERB_AGREEMENT, Severity.ERROR, "questions-do", """\b(do|don't)\s+(he|she)\b""") { m, _ ->
            val aux = if (m.groupValues[1].equals("do", true)) "does" else "doesn't"
            "$aux ${m.groupValues[2]}" to "Questions and negatives with he/she use 'does': '$aux ${m.groupValues[2].lowercase()}'."
        },
        Rule("does-they", SUBJECT_VERB_AGREEMENT, Severity.ERROR, "questions-do", """\b(does|doesn't)\s+(I|you|we|they)\b""") { m, _ ->
            val aux = if (m.groupValues[1].equals("does", true)) "do" else "don't"
            "$aux ${m.groupValues[2]}" to "Use 'do' with I, you, we and they: '$aux ${m.groupValues[2].let { if (it.equals("i", true)) "I" else it.lowercase() }}'."
        },

        // modal + to: "can to", "must to"
        Rule("modal-to", MODALS, Severity.ERROR, "modals", """\b(can|could|must|should|will|would|might|may)\s+to\s+(\w+)""") { m, _ ->
            val modal = m.groupValues[1]; val v = m.groupValues[2]
            if (modal.equals("would", true) && v.equals("be", true)) return@Rule null
            if (modal.first().isUpperCase() && modal.lowercase() in setOf("will", "may")) return@Rule null // names / the month: "1 May to 31 July"
            if (v.first().isDigit()) return@Rule null
            "$modal $v" to "Modal verbs like '${modal.lowercase()}' are followed directly by the base verb, without 'to': '${modal.lowercase()} $v'."
        },

        // modal + third-person verb: "can goes", "should makes"
        Rule("modal-s", MODALS, Severity.ERROR, "modals", """\b(can|could|must|should|will|would|might|may)\s+(goes|does|has|likes|wants|works|lives|plays|knows|needs|makes|takes|comes|gets|speaks|helps|went|came|did|made|took)\b""") { m, _ ->
            val modal = m.groupValues[1]; val v = m.groupValues[2].lowercase()
            if (modal.first().isUpperCase() && modal.lowercase() in setOf("will", "may")) return@Rule null // names / the month
            val base = IRREGULAR_PAST_TO_BASE[v] ?: when (v) { "goes" -> "go"; "does" -> "do"; "has" -> "have"; else -> v.dropLast(1) }
            "$modal $base" to "After '${modal.lowercase()}', use the base form of the verb: '${modal.lowercase()} $base'."
        },

        // more + -er / most + -est
        Rule("double-comparative", WORD_CHOICE, Severity.ERROR, "comparatives", """\b(more|most)\s+(better|worse|bigger|smaller|easier|harder|faster|cheaper|older|younger|happier|best|worst|biggest|easiest|hardest|fastest|cheapest|happiest|taller|longer|shorter)\b""") { m, _ ->
            val adj = m.groupValues[2]
            adj to "'${adj.lowercase()}' is already a comparative or superlative form, so do not add 'more' or 'most'."
        },

        // since + duration -> for
        Rule("since-duration", PREPOSITIONS, Severity.ERROR, "since-for", """\bsince\s+((?:\d+|one|two|three|four|five|six|seven|eight|nine|ten|many|several|a few)\s+(?:years?|months?|weeks?|days?|hours?|minutes?))\b""") { m, _ ->
            "for ${m.groupValues[1]}" to "Use 'for' with a length of time (for three years) and 'since' with a starting point (since 2020)."
        },

        // I have N years (old)
        Rule("age-have", WORD_CHOICE, Severity.ERROR, "word-choice", """\b(i|he|she|you|we|they)\s+(have|has)\s+(\d+)\s+years(\s+old)?\b""") { m, text ->
            val subj = m.groupValues[1]
            if (m.groupValues[4].isBlank()) {
                val after = text.substring(m.range.last + 1).trimStart()
                if (after.isNotEmpty() && after[0].isLetter()) return@Rule null // "I have 5 years of experience"
            }
            val be = when (subj.lowercase()) { "i" -> "am"; "he", "she" -> "is"; else -> "are" }
            val s = if (subj.lowercase() == "i") "I" else subj
            "$s $be ${m.groupValues[3]} years old" to "In English, age uses 'be', not 'have': '${s.let { if (it == "I") it else it.lowercase() }} $be ${m.groupValues[3]} years old'."
        },

        // I am agree
        Rule("be-agree", WORD_CHOICE, Severity.ERROR, "word-choice", """\b(i am|i'm|we are|they are)\s+(agree|disagree)\b""") { m, _ ->
            val subj = m.groupValues[1].split(" ", "'")[0]
            "${if (subj.lowercase() == "i") "I" else subj} ${m.groupValues[2]}" to "'Agree' is a verb, so you do not need 'am/are': 'I agree'."
        },

        // discuss about, explain me, enter into the room
        Rule("discuss-about", PREPOSITIONS, Severity.ERROR, "prep-collocations", """\b(discuss|discussed|discussing|discusses)\s+about\b""") { m, _ ->
            m.groupValues[1] to "'Discuss' takes a direct object, without 'about': 'discuss the plan'."
        },
        Rule("explain-me", WORD_CHOICE, Severity.ERROR, "word-choice", """\b(explain|explained|explains)\s+(me|us)\b""") { m, _ ->
            "${m.groupValues[1]} to ${m.groupValues[2]}" to "Say 'explain something to someone' or 'explain to me', not 'explain me'."
        },
        Rule("listen-music", PREPOSITIONS, Severity.ERROR, "prep-collocations", """\b(listen|listens|listened|listening)\s+(music|the radio|songs|podcasts|me|him|her|them|us)\b""") { m, _ ->
            "${m.groupValues[1]} to ${m.groupValues[2]}" to "'Listen' needs 'to' before its object: 'listen to ${m.groupValues[2].lowercase()}'."
        },
        Rule("wait-me", PREPOSITIONS, Severity.ERROR, "prep-collocations", """\b(wait|waited|waiting|waits)\s+(me|him|her|them|us|you)\b""") { m, _ ->
            "${m.groupValues[1]} for ${m.groupValues[2]}" to "Say 'wait for someone': 'wait for ${m.groupValues[2].lowercase()}'."
        },
        Rule("depend-of", PREPOSITIONS, Severity.ERROR, "prep-collocations", """\b(depend|depends|depended|depending)\s+(of|from)\b""") { m, _ ->
            "${m.groupValues[1]} on" to "The fixed phrase is 'depend on'."
        },
        Rule("interested-about", PREPOSITIONS, Severity.ERROR, "prep-collocations", """\binterested\s+(about|on|for)\b""") { _, _ ->
            "interested in" to "The fixed phrase is 'interested in'."
        },
        Rule("married-with", PREPOSITIONS, Severity.ERROR, "prep-collocations", """\bmarried\s+with\b""") { _, _ ->
            "married to" to "We say 'married to someone'."
        },
        Rule("afraid-from", PREPOSITIONS, Severity.ERROR, "prep-collocations", """\b(afraid|scared)\s+from\b""") { m, _ ->
            "${m.groupValues[1]} of" to "We say '${m.groupValues[1].lowercase()} of something'."
        },
        Rule("good-in", PREPOSITIONS, Severity.ERROR, "prep-collocations", """\b(good|bad|better|great)\s+in\s+(\w+ing|maths|math|english|football|cooking|sports)\b""") { m, _ ->
            if (m.groupValues[2].lowercase() in setOf("clothing", "morning", "evening", "building", "spring", "string", "ceiling", "thing", "everything", "nothing", "something", "anything", "painting", "lighting", "setting", "beijing", "wedding", "king")) return@Rule null
            "${m.groupValues[1]} at ${m.groupValues[2]}" to "For skills, say 'good at': 'good at ${m.groupValues[2].lowercase()}'."
        },
        Rule("reach-to", PREPOSITIONS, Severity.ERROR, "prep-collocations", """\b(reach|reached|reaches)\s+to\s+(the|my|our|his|her|their|home|office|station)\b""") { m, _ ->
            "${m.groupValues[1]} ${m.groupValues[2]}" to "'Reach' (arrive at) takes a direct object: 'reach the station'."
        },
        Rule("in-other-hand", PREPOSITIONS, Severity.ERROR, "prep-collocations", """\bin\s+the\s+other\s+hand\b""") { _, _ ->
            "on the other hand" to "The fixed linking phrase is 'on the other hand'."
        },

        // prepositions of time
        Rule("in-day", PREPOSITIONS, Severity.ERROR, "prep-time", """\b(in|at)\s+(monday|tuesday|wednesday|thursday|friday|saturday|sunday|weekdays)\b""") { m, text ->
            // "at Sunday's meeting": the day is a possessive, the preposition belongs to the noun after it
            if (text.getOrNull(m.range.last + 1) == '\'' || text.getOrNull(m.range.last + 1) == '\u2019') return@Rule null
            "on ${m.groupValues[2]}" to "Use 'on' with days: 'on ${m.groupValues[2].replaceFirstChar { it.uppercase() }}'."
        },
        Rule("on-morning", PREPOSITIONS, Severity.ERROR, "prep-time", """\b(on|at)\s+the\s+(morning|afternoon|evening)\b""") { m, text ->
            val after = text.substring(m.range.last + 1).trimStart().lowercase()
            if (after.startsWith("of")) return@Rule null // "on the morning of 5 May" is correct
            "in the ${m.groupValues[2]}" to "Use 'in the morning/afternoon/evening' (but 'at night')."
        },
        Rule("in-night", PREPOSITIONS, Severity.ERROR, "prep-time", """\b(in|on)\s+(the\s+)?night\b""") { m, text ->
            val after = text.substring(m.range.last + 1).trimStart().lowercase()
            if (m.groupValues[2].isNotBlank() && (after.startsWith("of") || after.startsWith("before") || after.startsWith("sky"))) return@Rule null
            if (m.groupValues[1].equals("in", true) && m.groupValues[2].isNotBlank()) return@Rule null // "in the night" is acceptable
            "at night" to "We say 'at night'."
        },
        Rule("on-year", PREPOSITIONS, Severity.ERROR, "prep-time", """\b(on|at)\s+((?:19|20)\d\d)\b""") { m, _ ->
            "in ${m.groupValues[2]}" to "Use 'in' with years: 'in ${m.groupValues[2]}'."
        },

        // uncountable nouns made plural
        Rule("uncountable-plural", SINGULAR_PLURAL, Severity.ERROR, "uncountable", """\b(informations|advices|furnitures|equipments|knowledges|luggages|homeworks|feedbacks|evidences|researches(?=\s+(?:is|are|shows?|show)))\b""") { m, _ ->
            val w = m.groupValues[1].lowercase().removeSuffix("es").let { if (it.endsWith("s")) it.dropLast(1) else it }
            val base = when (m.groupValues[1].lowercase()) {
                "informations" -> "information"; "advices" -> "advice"; "furnitures" -> "furniture"
                "equipments" -> "equipment"; "knowledges" -> "knowledge"; "luggages" -> "luggage"
                "homeworks" -> "homework"; "feedbacks" -> "feedback"; "evidences" -> "evidence"
                "researches" -> "research"; else -> w
            }
            base to "'$base' is uncountable, so it has no plural form. Use 'some $base' or 'a piece of $base'."
        },
        Rule("a-uncountable", ARTICLES, Severity.ERROR, "uncountable", """\b(a|an)\s+(information|advice|furniture|equipment|homework|news|luggage|feedback|research)\b""") { m, text ->
            val next = Regex("^\\s*([A-Za-z]+)").find(text.substring(m.range.last + 1))?.groupValues?.get(1)?.lowercase()
            if (next != null && next !in setOf("about", "on", "for", "from", "that", "which", "is", "was", "and", "or", "to", "with", "in", "of")) return@Rule null // "a research project"
            "a piece of ${m.groupValues[2]}" to "'${m.groupValues[2].lowercase()}' is uncountable, so it cannot take 'a/an'. Say 'some ${m.groupValues[2].lowercase()}' or 'a piece of ${m.groupValues[2].lowercase()}'."
        },
        Rule("much-countable", WORD_CHOICE, Severity.ERROR, "uncountable", """\b(much)\s+(people|friends|books|cars|things|students|problems|questions|ideas|times)\b""") { m, _ ->
            "many ${m.groupValues[2]}" to "Use 'many' with plural countable nouns: 'many ${m.groupValues[2].lowercase()}'."
        },
        Rule("many-uncountable", WORD_CHOICE, Severity.ERROR, "uncountable", """\b(many)\s+(money|information|time|water|advice|traffic|homework|furniture)\b""") { m, text ->
            // "Many traffic problems", "many water bottles": the uncountable word is part of a compound with a plural noun.
            val next = text.substring(m.range.last + 1).trimStart().split(Regex("[^A-Za-z]+")).firstOrNull { it.isNotEmpty() }?.lowercase()
            if (next != null && next.length > 3 && next.endsWith("s") && !next.endsWith("ss") && next !in setOf("this", "was", "is", "has", "does", "always", "perhaps", "whereas")) return@Rule null
            "much ${m.groupValues[2]}" to "Use 'much' (or 'a lot of') with uncountable nouns: 'much ${m.groupValues[2].lowercase()}'."
        },

        // one of my friend
        Rule("one-of-singular", SINGULAR_PLURAL, Severity.ERROR, "plural-nouns", """\bone\s+of\s+(the|my|his|her|our|their|your)\s+([a-z]+)\b""") { m, text ->
            val noun = m.groupValues[2].lowercase()
            if (noun in SUPERLATIVE_LIKE || noun.endsWith("est")) return@Rule null
            if (noun.endsWith("s") || noun in COUNTABLE_IRREGULAR_PLURALS) return@Rule null
            // look at the next word: "one of my favourite books"
            if (noun in setOf("family", "team", "crowd", "group", "staff", "class", "public", "few")) return@Rule null
            // "one of the city's most popular places": a possessive, the real noun comes later
            if (text.getOrNull(m.range.last + 1) == '\'' || text.getOrNull(m.range.last + 1) == '\u2019') return@Rule null
            val after = text.substring(m.range.last + 1).trimStart()
            val next = Regex("^([A-Za-z]+)").find(after)?.value?.lowercase()
            // "one of my favourite books": the first word was an adjective, not the noun
            if (next != null && next !in setOf("is", "was", "has", "and", "who", "which", "that", "in", "at", "from", "of", "lives", "works", "said", "told", "gave")) return@Rule null
            "one of ${m.groupValues[1]} ${noun}s" to "After 'one of the/my...', use a plural noun: 'one of ${m.groupValues[1].lowercase()} ${noun}s'."
        },

        // there is + plural
        Rule("there-is-plural", SUBJECT_VERB_AGREEMENT, Severity.ERROR, "there-is-are", """\bthere\s+(is|was)\s+(many|two|three|four|five|several|some\s+\w+s|a lot of\s+\w+s|lots of\s+\w+s)\b""") { m, _ ->
            val q = m.groupValues[2].lowercase()
            if (q.endsWith("ss") || listOf("news", "series", "physics", "mathematics", "maths", "means").any { q.endsWith(it) }) return@Rule null
            val be = if (m.groupValues[1].equals("is", true)) "are" else "were"
            "there $be ${m.groupValues[2]}" to "Use 'there are/were' with plural nouns."
        },

        // stative verbs in the continuous
        Rule("stative-ing", TENSES, Severity.ERROR, "stative-verbs", """\b(am|is|are)\s+(knowing|belonging|wanting|needing|owning|preferring)\b""") { m, text ->
            val be = m.groupValues[1].lowercase(); val v = m.groupValues[2].lowercase().removeSuffix("ing")
            val base = when (v) { "know" -> "know"; "understand" -> "understand"; "believ" -> "believe"; "belong" -> "belong"; "want" -> "want"; "need" -> "need"; "lik" -> "like"; "own" -> "own"; "preferr" -> "prefer"; else -> v }
            val subj = previousWord(text, m.range.first)
            val verb = if (be == "is" || subj in setOf("he", "she", "it")) thirdPerson(base) else base
            verb to "'$base' describes a state, not an action, so it is normally used in the simple form: '$verb', not '$be ${m.groupValues[2].lowercase()}'."
        },
        Rule("having-possession", TENSES, Severity.ERROR, "stative-verbs", """\b(am|is|are)\s+having\s+(a|an|two|three)\s+(car|house|brother|sister|dog|cat|phone|laptop|job|flat|bike)\b""") { m, text ->
            val subj = previousWord(text, m.range.first)
            val v = if (m.groupValues[1].equals("is", true) || subj in setOf("he", "she", "it")) "has" else "have"
            "$v ${m.groupValues[2]} ${m.groupValues[3]}" to "'Have' for possession is a state, so use the simple form: '$v ${m.groupValues[2]} ${m.groupValues[3]}'."
        },

        // double negatives
        Rule("double-negative", QUESTIONS_NEGATIVES, Severity.ERROR, "negatives", """\b(don't|doesn't|didn't|can't|won't|never)\s+(\w+)\s+(nothing|nobody|nowhere|no one)\b""") { m, _ ->
            val repl = when (m.groupValues[3].lowercase()) { "nothing" -> "anything"; "nobody" -> "anybody"; "nowhere" -> "anywhere"; else -> "anyone" }
            "${m.groupValues[1]} ${m.groupValues[2]} $repl" to "Standard English uses only one negative: 'don't ... anything' (or '... nothing' without 'don't')."
        },

        // gerund/infinitive
        Rule("enjoy-to", CLAUSES, Severity.ERROR, "gerund-infinitive", """\b(enjoy|enjoys|enjoyed|avoid|avoids|avoided|finish|finished|mind|minds|suggest|suggested)\s+to\s+(go|eat|play|work|study|learn|read|watch|swim|travel|meet|cook|visit|talk|speak|write|run|leave|buy|stay|wait|drive|walk|help|do|make|take|use|try|see|spend|dance|sing|paint)\b""") { m, _ ->
            "${m.groupValues[1]} ${ingForm(m.groupValues[2].lowercase())}" to "'${m.groupValues[1].lowercase()}' is followed by the -ing form: '${m.groupValues[1].lowercase()} ${ingForm(m.groupValues[2].lowercase())}'."
        },
        Rule("want-base", CLAUSES, Severity.ERROR, "gerund-infinitive", """\b(want|wants|wanted|need|needs|needed|decide|decided|hope|hoped|would like)\s+(go|eat|play|study|learn|buy|see|become|meet|start|improve|speak)\b""") { m, _ ->
            "${m.groupValues[1]} to ${m.groupValues[2]}" to "'${m.groupValues[1].lowercase()}' is followed by 'to' + verb: '${m.groupValues[1].lowercase()} to ${m.groupValues[2]}'."
        },
        Rule("look-forward", CLAUSES, Severity.ERROR, "gerund-infinitive", """\blook(?:ing)?\s+forward\s+to\s+(meet|see|hear|work|visit|talk|speak|start)\b""") { m, _ ->
            m.value.substring(0, m.value.length - m.groupValues[1].length) + ingForm(m.groupValues[1].lowercase()) to
                "In 'look forward to', 'to' is a preposition, so it is followed by the -ing form: 'look forward to ${ingForm(m.groupValues[1].lowercase())}'."
        },

        // first conditional: if + will
        Rule("if-will", CONDITIONALS, Severity.ERROR, "first-conditional", """\bif\s+(i|you|he|she|it|we|they)\s+will\s+(\w+)""") { m, text ->
            // Indirect yes / no questions are not conditionals: "I'm not sure if he will come", "Ask her if she will help".
            val before = text.substring(0, m.range.first).lowercase()
            if (Regex("""\b(sure|know|wonder|wondering|ask|asked|asking|see|check|find out|tell me|doubt|idea|unclear|decide)\s*$""").containsMatchIn(before)) return@Rule null
            val subj = m.groupValues[1]; val v = m.groupValues[2].lowercase()
            if (v == "be" || v == "not") return@Rule null
            if (v in setOf("excuse", "allow", "permit", "forgive", "bear", "indulge", "follow")) return@Rule null // polite "if you will excuse me"
            val verb = if (subj.lowercase() in setOf("he", "she", "it")) thirdPerson(v) else v
            "if ${if (subj.lowercase() == "i") "I" else subj} $verb" to "In the 'if' part of a first conditional, use the present simple, not 'will': 'if ${subj.lowercase().let { if (it == "i") "I" else it }} $verb'."
        },

        // relative pronoun for people
        Rule("which-person", PRONOUNS, Severity.ERROR, "relative-clauses", """\b(man|woman|person|people|teacher|friend|friends|boy|girl|doctor|student|students|manager|colleague|colleagues|customer|customers)\s+which\b""") { m, _ ->
            "${m.groupValues[1]} who" to "Use 'who' (or 'that') for people, and 'which' for things."
        },

        // could of
        Rule("could-of", MODALS, Severity.ERROR, "modals", """\b(could|should|would|must|might)\s+of\b""") { m, _ ->
            "${m.groupValues[1]} have" to "The correct form is '${m.groupValues[1].lowercase()} have' (it sounds like 'of' when spoken quickly)."
        },

        // word choice collocations
        Rule("do-mistake", WORD_CHOICE, Severity.ERROR, "word-choice", """\b(do|does|did|doing|done)\s+(a|many|some|lots of|a lot of)\s+(mistakes?)\b""") { m, _ ->
            val v = when (m.groupValues[1].lowercase()) { "do" -> "make"; "does" -> "makes"; "did" -> "made"; "doing" -> "making"; else -> "made" }
            "$v ${m.groupValues[2]} ${m.groupValues[3]}" to "The natural collocation is 'make a mistake'."
        },
        Rule("make-homework", WORD_CHOICE, Severity.ERROR, "word-choice", """\b(make|makes|made|making)\s+(my|your|his|her|our|their|the)\s+(homework|housework|best)\b""") { m, text ->
            if (text.substring(m.range.last + 1).trimStart().lowercase().startsWith("of")) return@Rule null // "make the best of it"
            // "made the best mango pickle": 'best' is an adjective before a noun
            if (m.groupValues[3].equals("best", true) && Regex("^[a-z]").containsMatchIn(text.substring(m.range.last + 1).trimStart()) && !text.substring(m.range.last + 1).trimStart().startsWith("to ")) return@Rule null
            val v = when (m.groupValues[1].lowercase()) { "make" -> "do"; "makes" -> "does"; "made" -> "did"; else -> "doing" }
            "$v ${m.groupValues[2]} ${m.groupValues[3]}" to "We 'do' homework, housework and our best."
        },
        Rule("make-photo", WORD_CHOICE, Severity.ERROR, "word-choice", """\b(make|makes|made|making)\s+(a|some)\s+(photo|photos|picture|pictures)\b""") { m, _ ->
            val v = when (m.groupValues[1].lowercase()) { "make" -> "take"; "makes" -> "takes"; "made" -> "took"; else -> "taking" }
            "$v ${m.groupValues[2]} ${m.groupValues[3]}" to "In English we 'take a photo'."
        },
        Rule("say-me", WORD_CHOICE, Severity.ERROR, "word-choice", """\b(say|says|said)\s+(me|him|us)\b""") { m, _ ->
            val v = when (m.groupValues[1].lowercase()) { "say" -> "tell"; "says" -> "tells"; else -> "told" }
            "$v ${m.groupValues[2]}" to "Use 'tell someone' (tell me), or 'say something to someone'."
        },
        Rule("borrow-me", WORD_CHOICE, Severity.ERROR, "word-choice", """\b(borrow|borrowed)\s+(me|us)\b""") { m, _ ->
            "${if (m.groupValues[1].equals("borrow", true)) "lend" else "lent"} ${m.groupValues[2]}" to "You 'lend' something to someone and 'borrow' something from someone."
        },
        Rule("alot", WORD_CHOICE, Severity.ERROR, "word-choice", """\balot\b""") { _, _ -> "a lot" to "'A lot' is two words." },
        Rule("every-days", SINGULAR_PLURAL, Severity.ERROR, "plural-nouns", """\bevery\s+(days|weeks|months|years|mornings|nights|evenings)\b""") { m, _ ->
            "every ${m.groupValues[1].dropLast(1)}" to "'Every' is followed by a singular noun: 'every ${m.groupValues[1].dropLast(1).lowercase()}'."
        },
        Rule("everyday-adverb", WORD_CHOICE, Severity.ERROR, "word-choice", """\beveryday(?=\s*[.!?,]|\s*$)""") { _, _ ->
            "every day" to "'Everyday' (one word) is an adjective (everyday life). As an adverb meaning 'each day', write 'every day'."
        },
        Rule("your-welcome", WORD_CHOICE, Severity.ERROR, "pronouns", """\byour\s+welcome\b""") { _, _ -> "you're welcome" to "'You're' = 'you are': 'you're welcome'." },
        Rule("their-is", WORD_CHOICE, Severity.ERROR, "there-is-are", """\btheir\s+(is|are|was|were)\b""") { m, _ ->
            "there ${m.groupValues[1]}" to "Use 'there is/are' to say something exists. 'Their' means 'belonging to them'."
        },

        // capital I
        Rule("lowercase-i", PUNCTUATION, Severity.ERROR, "capitalization", """(?<![A-Za-z'])i(?=\s|'m|'ve|'ll|'d)""") { m, text ->
            // ignore when it is part of a quoted letter like "the letter i"
            val prev = previousWord(text, m.range.first)
            if (prev == "letter") return@Rule null
            if (m.value == "I") return@Rule null
            "I" to "The pronoun 'I' is always a capital letter."
        },

        // style notes (do not count as errors)
        Rule("very-extreme", STYLE, Severity.STYLE, "style-concise", """\bvery\s+(delicious|amazing|excellent|terrible|awful|fantastic|perfect|unique|huge|tiny|exhausted|starving|freezing|boiling)\b""") { m, _ ->
            m.groupValues[1] to "'${m.groupValues[1].lowercase()}' already means 'very ...', so 'very' is unnecessary. Use 'really' or 'absolutely' if you want emphasis."
        },
        Rule("opinion-think", STYLE, Severity.STYLE, "style-concise", """\bin\s+my\s+opinion,?\s+i\s+think\b""") { _, _ ->
            "In my opinion," to "'In my opinion' and 'I think' say the same thing; use one of them."
        },
        Rule("according-to-me", STYLE, Severity.STYLE, "style-concise", """\baccording\s+to\s+me\b""") { _, _ ->
            "in my opinion" to "'According to' is used for other people or sources. For yourself, say 'in my opinion' or 'I think'."
        },
        Rule("return-back", STYLE, Severity.STYLE, "style-concise", """\b(return|returned|returns|repeat|repeated)\s+(back|again)\b""") { m, _ ->
            val w = m.groupValues[2].lowercase()
            if (m.groupValues[1].lowercase().startsWith("ret") && w != "back") return@Rule null
            if (m.groupValues[1].lowercase().startsWith("rep") && w != "again") return@Rule null
            m.groupValues[1] to "'${m.groupValues[1].lowercase()}' already contains the idea of '$w'."
        },
    )

    /** All rule ids that the patterns link to (validated against the content). */
    val referencedRuleIds: Set<String> get() = rules.mapNotNull { it.ruleId }.toSet()

    /** Result of running the library over one text. */
    data class Scan(val hits: List<PatternHit>, val corrected: String)

    fun scan(input: String): Scan {
        var text = TextTools.clean(input)
        val hits = ArrayList<PatternHit>()
        for (rule in rules) {
            val current = text
            text = rule.regex.replace(current) { m ->
                val r = rule.fix(m, current)
                if (r == null) m.value else {
                    val replacement = keepCase(m.value, r.first)
                    if (replacement == m.value) m.value else {
                        hits += PatternHit(rule.key, rule.category, rule.severity, rule.ruleId, m.value, replacement, r.second)
                        replacement
                    }
                }
            }
        }
        return Scan(hits, text)
    }

    /** Mechanics: first capital letter and end punctuation for a single sentence answer. */
    fun mechanics(input: String): List<PatternHit> {
        val t = TextTools.clean(input)
        if (t.isEmpty()) return emptyList()
        val out = ArrayList<PatternHit>()
        val first = t.firstOrNull { it.isLetterOrDigit() } ?: return emptyList()
        if (first.isLetter() && first.isLowerCase()) {
            out += PatternHit("capital-start", PUNCTUATION, Severity.ERROR, "capitalization",
                t.take(12), TextTools.capitalizeFirst(t).take(12), "Start every sentence with a capital letter.")
        }
        if (t.last() !in ".!?\"')") {
            out += PatternHit("end-punctuation", PUNCTUATION, Severity.STYLE, "end-punctuation",
                t.takeLast(12), t.takeLast(12) + ".", "End a sentence with a full stop, question mark or exclamation mark.")
        }
        val doubled = Regex("\\b(\\w+)\\s+\\1\\b", RegexOption.IGNORE_CASE).find(t)
        if (doubled != null && doubled.groupValues[1].lowercase() !in setOf("had", "that", "very", "bye", "so", "really", "no", "go", "ha")) {
            out += PatternHit("repeated-word", STYLE, Severity.ERROR, null, doubled.value, doubled.groupValues[1],
                "The word '${doubled.groupValues[1]}' is repeated by accident.")
        }
        return out
    }
}
