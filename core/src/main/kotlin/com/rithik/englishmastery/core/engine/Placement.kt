package com.rithik.englishmastery.core.engine

import com.rithik.englishmastery.core.content.CurriculumData
import com.rithik.englishmastery.core.content.PlacementSection
import com.rithik.englishmastery.core.model.CefrLevel
import com.rithik.englishmastery.core.model.MistakeCategory
import com.rithik.englishmastery.core.model.Module
import com.rithik.englishmastery.core.model.Skill

data class PlacementAnswer(
    val itemId: String,
    val section: PlacementSection,
    val level: CefrLevel,
    val score: Double,
    val mistakes: List<MistakeCategory>,
)

data class RoadmapStep(val level: CefrLevel, val months: Int, val focus: List<String>)

data class PlacementProfile(
    val skillLevels: Map<Skill, CefrLevel>,
    val writingLevel: CefrLevel,
    val overall: CefrLevel,
    val sectionScores: Map<PlacementSection, Double>,
    val strongest: List<Skill>,
    val weakest: List<Skill>,
    val recurringMistakes: List<Pair<MistakeCategory, Int>>,
    val recommendedLessonIds: List<String>,
    val roadmap: List<RoadmapStep>,
    val speakingAssessed: Boolean,
    val notes: List<String>,
    val createdAt: Long,
)

/** Text features used to estimate writing level. Shown to the learner, so every factor is explainable. */
data class WritingFeatures(
    val words: Int,
    val sentences: Int,
    val avgSentenceLength: Double,
    val subordinators: Int,
    val advancedMarkers: Int,
    val errorsPer100: Double,
    val distinctConnectors: Int,
)

object PlacementEngine {

    private val SUBORDINATORS = listOf("because", "although", "though", "which", "who", "when", "while", "whereas", "if", "unless", "since", "so that", "even though", "despite", "however", "therefore", "as a result", "for example", "for instance", "that")
    private val ADVANCED = listOf("nevertheless", "consequently", "whereas", "albeit", "notwithstanding", "arguably", "to some extent", "it could be argued", "on the contrary", "in contrast", "furthermore", "moreover", "thereby", "insofar", "inevitably", "underlying", "implication", "assumption", "nuance")

    /**
     * Highest CEFR level passed when scanning upward: at least half right at that level and 60 % overall
     * up to it. Scanning stops at the first level that is clearly failed.
     */
    fun estimateLevel(results: List<Pair<CefrLevel, Double>>): CefrLevel {
        if (results.isEmpty()) return CefrLevel.A1
        val byLevel = results.groupBy({ it.first }, { it.second })
        var level = CefrLevel.A1
        val cumulative = ArrayList<Double>()
        for (l in CefrLevel.entries) {
            val scores = byLevel[l] ?: continue
            cumulative += scores
            // Pass a level with at least half right there and 60 % overall up to that level.
            if (scores.average() >= 0.5 && cumulative.average() >= 0.6) level = l else break
        }
        return level
    }

    fun writingFeatures(text: String): WritingFeatures {
        val words = TextTools.wordCount(text)
        val sentences = TextTools.sentences(text).size.coerceAtLeast(1)
        val scan = ErrorPatterns.scan(text)
        val errors = scan.hits.count { it.severity == com.rithik.englishmastery.core.model.Severity.ERROR }
        val subs = SUBORDINATORS.sumOf { s -> countPhrase(text, s) }
        val adv = ADVANCED.count { TextTools.containsPhrase(text, it) }
        val distinct = (SUBORDINATORS + ADVANCED).count { TextTools.containsPhrase(text, it) }
        return WritingFeatures(words, sentences, words.toDouble() / sentences, subs, adv,
            if (words == 0) 100.0 else errors * 100.0 / words, distinct)
    }

    private fun countPhrase(text: String, phrase: String): Int {
        val t = " " + TextTools.normalize(text) + " "
        val p = " " + TextTools.normalize(phrase) + " "
        var count = 0; var i = t.indexOf(p)
        while (i >= 0) { count++; i = t.indexOf(p, i + 1) }
        return count
    }

    /**
     * Rough writing level from transparent features. It is capped at C1, because a rule-based
     * checker cannot reliably recognise C2 writing.
     */
    fun writingLevel(f: WritingFeatures): CefrLevel = when {
        f.words < 12 || f.errorsPer100 > 12 -> CefrLevel.A1
        f.avgSentenceLength < 8 && f.subordinators == 0 -> CefrLevel.A2
        f.errorsPer100 > 8 -> CefrLevel.A2
        f.advancedMarkers >= 2 && f.errorsPer100 <= 2 && f.avgSentenceLength >= 14 && f.distinctConnectors >= 5 -> CefrLevel.C1
        f.avgSentenceLength >= 13 && f.subordinators >= 3 && f.errorsPer100 <= 4 && f.distinctConnectors >= 3 -> CefrLevel.B2
        f.subordinators >= 1 -> CefrLevel.B1
        else -> CefrLevel.A2
    }

    fun buildProfile(
        answers: List<PlacementAnswer>,
        writingTexts: List<String>,
        writingSelfLevel: CefrLevel?,
        speakingSelfLevel: CefrLevel?,
        data: CurriculumData,
        now: Long,
    ): PlacementProfile {
        val notes = ArrayList<String>()
        val sectionScores = answers.groupBy { it.section }.mapValues { (_, v) -> v.map { it.score }.average() }

        fun levelFor(section: PlacementSection): CefrLevel? {
            val r = answers.filter { it.section == section }.map { it.level to it.score }
            return if (r.isEmpty()) null else estimateLevel(r)
        }

        val combinedText = writingTexts.joinToString(" ")
        val autoWriting = if (combinedText.isBlank()) CefrLevel.A1 else writingLevel(writingFeatures(combinedText))
        val writing = if (writingSelfLevel != null) {
            // Average the automatic estimate and the learner's own estimate, rounding down.
            CefrLevel.entries[(autoWriting.ordinal + writingSelfLevel.ordinal) / 2]
        } else autoWriting

        val grammar = levelFor(PlacementSection.GRAMMAR) ?: CefrLevel.A1
        val vocab = levelFor(PlacementSection.VOCABULARY) ?: CefrLevel.A1
        val reading = levelFor(PlacementSection.READING) ?: CefrLevel.A1
        val sentenceObjective = levelFor(PlacementSection.SENTENCE) ?: CefrLevel.A1
        val organizingObjective = levelFor(PlacementSection.ORGANIZING) ?: CefrLevel.A1
        // Production skills are capped by the writing sample: recognising good sentences is easier than producing them.
        val sentence = CefrLevel.min(sentenceObjective, CefrLevel.entries[minOf(writing.ordinal + 1, 5)])
        val organizing = CefrLevel.min(organizingObjective, CefrLevel.entries[minOf(writing.ordinal + 1, 5)])
        val speaking = speakingSelfLevel ?: CefrLevel.min(sentence, organizing).also {
            notes += "The speaking task was skipped, so your speaking level is estimated from your writing and sentence construction. Do speaking tasks to refine it."
        }
        val levels = mapOf(
            Skill.SENTENCE to sentence, Skill.ORGANIZING to organizing, Skill.GRAMMAR to grammar,
            Skill.SPEAKING to speaking, Skill.VOCABULARY to vocab, Skill.READING to reading,
            Skill.LISTENING to CefrLevel.min(reading, speaking),
        )
        notes += "Listening has no built-in test. Its starting level follows your reading and speaking until you practise with imported audio."
        val overall = Skill.primarySkills.map { levels.getValue(it) }.minBy { it.ordinal }

        val ranked = Skill.assessedSkills.sortedWith(compareBy({ levels.getValue(it).ordinal }, { sectionScoreFor(it, sectionScores) }))
        val weakest = ranked.take(2)
        val strongest = ranked.takeLast(2).reversed()

        val mistakes = answers.flatMap { it.mistakes }.groupingBy { it }.eachCount()
            .entries.sortedByDescending { it.value }.map { it.key to it.value }.take(5)

        val recommended = listOf(Module.SENTENCE_CONSTRUCTION, Module.ORGANIZING_THOUGHTS, Module.GRAMMAR_IN_PRACTICE,
            Module.SPEAKING_FLUENCY, Module.VOCABULARY, Module.READING)
            .mapNotNull { m ->
                val lvl = levels.getValue(m.skill)
                data.lessons(m).firstOrNull { it.level == lvl } ?: data.lessons(m).lastOrNull { it.level.ordinal <= lvl.ordinal }
            }.map { it.id }

        val roadmap = CefrLevel.entries.filter { it.ordinal >= overall.ordinal }.map { l ->
            RoadmapStep(l, l.estimatedMonths, RoadmapText.focus(l, weakest.takeIf { l == overall }.orEmpty()))
        }

        return PlacementProfile(levels, writing, overall, sectionScores, strongest, weakest, mistakes, recommended,
            roadmap, speakingSelfLevel != null, notes, now)
    }

    private fun sectionScoreFor(skill: Skill, scores: Map<PlacementSection, Double>): Double =
        scores.entries.firstOrNull { it.key.skill == skill }?.value ?: 0.0

    /** Convert a 1..5 rubric average into a rough CEFR estimate for self-assessed speaking or writing. */
    fun levelFromRubric(average: Double): CefrLevel = when {
        average < 1.75 -> CefrLevel.A1
        average < 2.5 -> CefrLevel.A2
        average < 3.25 -> CefrLevel.B1
        average < 4.0 -> CefrLevel.B2
        else -> CefrLevel.C1
    }
}

object RoadmapText {
    fun focus(level: CefrLevel, weakSkills: List<Skill>): List<String> {
        val base = when (level) {
            CefrLevel.A1 -> listOf("Complete simple sentences (subject + verb + object)", "Present simple, articles, basic prepositions", "Describe people, places and daily routines")
            CefrLevel.A2 -> listOf("Past simple and future forms", "Expand sentences with time, place and reason", "Short explanations with because and so")
            CefrLevel.B1 -> listOf("Compound and complex sentences", "Point → Explanation → Example → Conclusion paragraphs", "Express and support opinions; tell stories")
            CefrLevel.B2 -> listOf("Conditionals, passive and reported speech in use", "Problem → Cause → Solution → Result; argument and counter-argument", "Summarise and compare viewpoints")
            CefrLevel.C1 -> listOf("Advanced structures: participle clauses, inversion, cleft sentences", "Abstract reasoning and critical analysis", "Long-form explanations and professional presentations")
            CefrLevel.C2 -> listOf("Precision, nuance and register control", "Express subtle distinctions and degrees of certainty", "Synthesise complex and conflicting ideas")
        }
        return if (weakSkills.isEmpty()) base else listOf("Priority: strengthen ${weakSkills.joinToString(" and ") { it.title.lowercase() }}") + base
    }
}
