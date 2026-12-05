package com.rithik.englishmastery.core

import com.rithik.englishmastery.core.content.Curriculum
import com.rithik.englishmastery.core.engine.AssessmentBuilder
import com.rithik.englishmastery.core.engine.CorrectionEngine
import com.rithik.englishmastery.core.engine.DailyPlanner
import com.rithik.englishmastery.core.engine.MasteryEngine
import com.rithik.englishmastery.core.engine.MasteryPolicy
import com.rithik.englishmastery.core.engine.PlannerInput
import com.rithik.englishmastery.core.engine.SelfRating
import com.rithik.englishmastery.core.model.CefrLevel
import com.rithik.englishmastery.core.model.ExerciseType
import com.rithik.englishmastery.core.model.Skill
import org.junit.Test

/** Read-only audit of the A2 stage. Prints "AUDIT" lines; never fails. */
class A2AuditTest {
    private val data = Curriculum.data
    private val a2 = CefrLevel.A2
    private fun out(s: String) = println("AUDIT $s")

    @Test
    fun audit() {
        runCatching { counts() }.onFailure { out("counts ERROR $it") }
        runCatching { answerKeys() }.onFailure { out("answerKeys ERROR $it") }
        runCatching { dictationVariants() }.onFailure { out("dictation ERROR $it") }
        runCatching { mocks() }.onFailure { out("mocks ERROR $it") }
        runCatching { stageAfterMocks() }.onFailure { out("stage ERROR $it") }
        runCatching { openTaskGaming() }.onFailure { out("open ERROR $it") }
        runCatching { planner() }.onFailure { out("planner ERROR $it") }
        runCatching { ruleLevels() }.onFailure { out("rules ERROR $it") }
        runCatching { examVsLessonText() }.onFailure { out("examtext ERROR $it") }
        runCatching { choiceOrder() }.onFailure { out("choice ERROR $it") }
        runCatching { openModels() }.onFailure { out("models ERROR $it") }
    }

    private fun counts() {
        val lessons = data.lessons.filter { it.level == a2 }
        out("lessons A2 total=${lessons.size} exercises=${lessons.sumOf { it.exercises.size }}")
        lessons.groupBy { it.module }.forEach { (m, l) -> out("  module $m lessons=${l.size} exercises=${l.sumOf { it.exercises.size }}") }
        val byType = lessons.flatMap { it.exercises }.groupingBy { it.type }.eachCount()
        out("  types $byType")
        out("readings A2=${data.readings.count { it.level == a2 }} questions=${data.readings.filter { it.level == a2 }.sumOf { it.questions.size }}")
        out("examBank A2=${data.examBank.count { it.level == a2 }} examReadings A2=${data.examReadings.count { it.level == a2 }}")
        out("vocab A2=${data.vocabulary.count { it.level == a2 }}")
    }

    private fun answerKeys() {
        val ex = (data.lessons.filter { it.level == a2 }.flatMap { it.exercises } + data.examBank.filter { it.level == a2 } +
            data.examReadings.filter { it.level == a2 }.flatMap { it.questions })
        var bad = 0; var distractorAccepted = 0; var promptAccepted = 0
        for (e in ex) {
            if (e.openEnded) continue
            if (e.type == ExerciseType.ORDER_IDEAS) { if (!CorrectionEngine.check(e, e.answers.joinToString("\n")).verdict.countsAsCorrect) { bad++; if (bad <= 15) out("  ORDER-KEY-REJECTED ${e.id}") }; continue }
            for (a in e.answers) if (!CorrectionEngine.check(e, a).verdict.countsAsCorrect) { bad++; if (bad <= 15) out("  KEY-REJECTED ${e.id} '$a'") }
            if (e.type == ExerciseType.MULTIPLE_CHOICE) for (o in e.options - e.answers.toSet())
                if (CorrectionEngine.check(e, o).verdict.countsAsCorrect) { distractorAccepted++; if (distractorAccepted <= 15) out("  DISTRACTOR-ACCEPTED ${e.id} '$o'") }
            if (e.type == ExerciseType.CORRECT_SENTENCE && CorrectionEngine.check(e, e.prompt).verdict.countsAsCorrect) {
                promptAccepted++; if (promptAccepted <= 15) out("  WRONG-PROMPT-ACCEPTED ${e.id}")
            }
        }
        out("answerKeys closed=${ex.count { !it.openEnded }} keyRejected=$bad distractorAccepted=$distractorAccepted wrongPromptAccepted=$promptAccepted")
        // Natural variants: capitalised / no final punctuation / extra spaces
        var variantRejected = 0
        for (e in ex.filter { it.type in setOf(ExerciseType.CORRECT_SENTENCE, ExerciseType.TRANSFORM, ExerciseType.COMBINE_SENTENCES) }) {
            val a = e.answers.first()
            val v = a.trimEnd('.', '?', '!').lowercase() + "  "
            if (!CorrectionEngine.check(e, v).verdict.countsAsCorrect) { variantRejected++; if (variantRejected <= 10) out("  VARIANT-REJECTED ${e.id} '$v'") }
        }
        out("answerKeys lowercase/no-punctuation variants rejected=$variantRejected")
    }

    private fun dictationVariants() {
        val words = mapOf("one" to "1", "two" to "2", "three" to "3", "four" to "4", "five" to "5", "six" to "6", "seven" to "7", "eight" to "8",
            "nine" to "9", "ten" to "10", "twelve" to "12", "fifteen" to "15", "twenty" to "20", "thirty" to "30", "forty" to "40", "fifty" to "50", "hundred" to "100")
        val dict = (data.lessons.filter { it.level == a2 }.flatMap { it.exercises } + data.examBank.filter { it.level == a2 })
            .filter { it.type == ExerciseType.DICTATION }
        var withNumbers = 0; var digitRejected = 0
        for (e in dict) {
            val a = e.answers.first()
            val toks = a.split(" ")
            if (toks.none { it.lowercase().trim('.', ',', '?') in words }) continue
            withNumbers++
            val v = toks.joinToString(" ") { t -> words[t.lowercase().trim('.', ',', '?')]?.let { d -> d + t.dropWhile { it.isLetter() } } ?: t }
            val c = CorrectionEngine.check(e, v)
            if (!c.verdict.countsAsCorrect) { digitRejected++; if (digitRejected <= 8) out("  DIGITS-REJECTED ${e.id} '$v' -> ${c.verdict}") }
        }
        out("dictation total=${dict.size} withNumberWords=$withNumbers digitsRejected=$digitRejected")
        // contraction variants
        var contrRejected = 0; var tested = 0
        for (e in dict) {
            val a = e.answers.first()
            val v = a.replace("I'm ", "I am ").replace("don't", "do not").replace("isn't", "is not").replace("I've", "I have").replace("It's", "It is").replace("I'll", "I will").replace("We're", "We are").replace("you're", "you are")
            if (v == a) continue
            tested++
            if (!CorrectionEngine.check(e, v).verdict.countsAsCorrect) { contrRejected++; if (contrRejected <= 5) out("  CONTRACTION-REJECTED ${e.id} '$v'") }
        }
        out("dictation contractions tested=$tested rejected=$contrRejected")
    }

    private fun mocks() {
        val plans = (1..AssessmentBuilder.MOCKS).map { AssessmentBuilder.mock(data, a2, it) }
        plans.forEachIndexed { i, p ->
            out("mock ${i + 1}: items=${p.items.size} " + p.items.groupingBy { it.skill }.eachCount().toSortedMap().toString() +
                " open=${p.items.count { it.openEnded }}")
        }
        val sets = plans.map { p -> p.items.map { it.id }.toSet() }
        var maxShared = 0; var sumShared = 0; var pairs = 0
        for (i in sets.indices) for (j in i + 1 until sets.size) {
            val s = (sets[i] intersect sets[j]).size; maxShared = maxOf(maxShared, s); sumShared += s; pairs++
        }
        val all = sets.flatten(); val distinct = all.toSet()
        out("mocks: totalItemSlots=${all.size} distinctItems=${distinct.size} reusedSlots=${all.size - distinct.size} maxSharedBetweenTwoMocks=$maxShared avgShared=${"%.1f".format(sumShared.toDouble() / pairs)}")
        for (skill in Skill.entries) {
            val slots = plans.flatMap { p -> p.items.filter { it.skill == skill }.map { it.id } }
            if (slots.isNotEmpty()) out("  skill $skill slots=${slots.size} distinct=${slots.toSet().size} bank=${data.examBank.count { it.level == a2 && it.skill == skill } + if (skill == Skill.READING) data.examReadings.filter { it.level == a2 }.sumOf { it.questions.size } else 0}")
        }
        val diff = plans.map { p -> p.items.map { it.difficulty }.average() }
        out("mock average difficulty field: ${diff.map { "%.2f".format(it) }}")
    }

    private fun stageAfterMocks() {
        val now = 100L * 86_400_000L
        val mockIds = (1..AssessmentBuilder.MOCKS).flatMap { AssessmentBuilder.mock(data, a2, it).items.map { e -> e.id } }.toSet()
        for ((label, ago) in listOf("mocks taken 1 day ago" to 1L, "mocks taken 5 days ago" to 5L)) {
            val seen = mockIds.associateWith { now - ago * 86_400_000L }
            var overlap = 0; var total = 0
            for (seed in 1L..20L) {
                val p = AssessmentBuilder.stage(data, a2, seen, now, seed)
                total += p.items.size; overlap += p.items.count { it.id in mockIds }
            }
            out("stage exam ($label): ${overlap}/${total} items (${100 * overlap / maxOf(1, total)}%) were already seen in mock exams")
        }
        val fresh = AssessmentBuilder.stage(data, a2, emptyMap(), now, 7L)
        out("stage exam A2 composition: items=${fresh.items.size} " + fresh.items.groupingBy { it.skill }.eachCount().toSortedMap() + " open=${fresh.items.count { it.openEnded }}")
        // Sensitivity: one wrong answer per small section
        val per = fresh.items.groupingBy { it.skill }.eachCount()
        val policy = MasteryPolicy()
        per.forEach { (s, n) -> out("  section $s n=$n: one mistake -> ${"%.2f".format((n - 1).toDouble() / n)}, two mistakes -> ${"%.2f".format((n - 2).toDouble() / n)} (threshold ${policy.thresholdFor(s)})") }
        val (pass, _) = MasteryEngine.stageExamResult(mapOf(Skill.GRAMMAR to 1.0, Skill.LISTENING to 0.66), policy)
        out("  all-but-listening perfect, listening 4/6 -> pass=$pass")
    }

    private fun openTaskGaming() {
        val open = (data.lessons.filter { it.level == a2 }.flatMap { it.exercises } + data.examBank.filter { it.level == a2 })
            .filter { it.type == ExerciseType.PARAGRAPH || it.type == ExerciseType.FREE_SENTENCE }
        var modelOk = 0; var junkPasses = 0; var tested = 0
        for (e in open) {
            val model = e.reference ?: continue
            tested++
            val m = CorrectionEngine.check(e, model)
            if (m.verdict.countsAsCorrect) modelOk++
            // An off-topic answer: required keywords only, padded with simple correct sentences
            val keywords = e.requirements.filterIsInstance<com.rithik.englishmastery.core.model.Requirement.ContainsAny>().map { it.words.first() }
            val filler = "I like my town. It is very nice. My friends are kind. We play games on Sunday. The weather is good today. "
            val junk = (keywords.joinToString(" ") { "I use $it every day." } + " " + filler.repeat(3)).trim()
            val j = CorrectionEngine.check(e, junk)
            val finalScore = if (j.needsSelfRating) CorrectionEngine.applySelfRating(j, SelfRating.AS_GOOD) else j.score
            if (finalScore >= 0.8) junkPasses++
        }
        out("open tasks tested=$tested modelAnswerAccepted=$modelOk offTopicAnswerScoresAtLeast0.8WithSelfRating=$junkPasses")
    }

    private fun planner() {
        val a1Done = data.lessons.filter { it.level == CefrLevel.A1 }.map { it.id }.toSet()
        val levels = Skill.entries.associateWith { a2 }
        for (day in 0L..2L) {
            val plan = DailyPlanner.plan(PlannerInput(20000L + day, levels, a1Done, emptyMap(), emptyList(), emptyList(), emptySet(), emptySet()), data)
            out("planner day $day: " + plan.blocks.joinToString(" | ") { b ->
                val lvl = b.lessonId?.let { id -> data.lessons.firstOrNull { it.id == id }?.level?.code } ?: (b.readingId?.let { "reading" } ?: "-")
                "${b.kind}:${b.lessonId ?: b.readingId ?: "-"}($lvl)"
            } + " totalMin=${plan.totalMinutes}")
        }
        val vocabInPlan = (0L..29L).count { d ->
            DailyPlanner.plan(PlannerInput(20000L + d, levels, a1Done, emptyMap(), emptyList(), emptyList(), emptySet(), emptySet()), data)
                .blocks.any { b -> b.lessonId?.startsWith("vo-") == true }
        }
        out("planner: days out of 30 with a vocabulary lesson block=$vocabInPlan")
    }

    private fun ruleLevels() {
        val ruleLevel = data.rules.associate { it.id to it.level }
        val above = data.lessons.filter { it.level == a2 }.flatMap { l -> (l.ruleIds + l.exercises.flatMap { it.ruleIds }).map { l.id to it } }
            .filter { (_, r) -> (ruleLevel[r]?.ordinal ?: 0) > a2.ordinal }.distinct()
        out("A2 lessons referencing rules above A2: ${above.size} " + above.groupBy({ it.second }, { it.first }).mapValues { it.value.toSet().size })
    }

    private fun examVsLessonText() {
        fun norm(s: String) = s.lowercase().replace(Regex("[^a-z0-9 ]"), "").replace(Regex("\\s+"), " ").trim()
        val lessonTexts = data.lessons.flatMap { it.exercises }.map { norm(it.prompt + " " + (it.audio ?: "")) }.toSet()
        val lessonAnswers = data.lessons.flatMap { it.exercises }.flatMap { it.answers }.map { norm(it) }.filter { it.split(" ").size >= 4 }.toSet()
        val exam = data.examBank.filter { it.level == a2 }
        val samePrompt = exam.filter { norm(it.prompt + " " + (it.audio ?: "")) in lessonTexts && it.prompt.length > 12 }
        val sameAnswer = exam.filter { e -> e.answers.any { norm(it) in lessonAnswers } }
        out("exam items whose prompt also appears in a lesson=${samePrompt.size}; exam items whose answer sentence appears in a lesson=${sameAnswer.size}")
        samePrompt.take(12).forEach { out("  SAME-PROMPT ${it.id}: ${it.prompt.take(70)}") }
    }

    private fun choiceOrder() {
        val all = data.lessons.flatMap { l -> l.exercises.map { l to it } }.filter { it.second.type == ExerciseType.MULTIPLE_CHOICE }
        all.groupBy { it.first.level to it.first.module }.toSortedMap(compareBy({ it.first }, { it.second })).forEach { (k, v) ->
            if (k.first.ordinal <= 1) out("choices ${k.first} ${k.second}: mcq=${v.size} correctIsFirstOption=${v.count { it.second.options.firstOrNull() == it.second.answers.first() }}")
        }
        val exam = data.examBank.filter { it.type == ExerciseType.MULTIPLE_CHOICE } + data.examReadings.flatMap { it.questions }
        out("choices examBank+examReadings: mcq=${exam.size} correctIsFirstOption=${exam.count { it.options.firstOrNull() == it.answers.first() }}")
        val stage = AssessmentBuilder.stage(data, a2, emptyMap(), 0L, 3L).items.filter { it.type == ExerciseType.MULTIPLE_CHOICE }
        out("choices A2 stage exam: mcq=${stage.size} correctIsFirstOption=${stage.count { it.options.firstOrNull() == it.answers.first() }}")
        val p = data.placement.map { it.exercise }.filter { it.type == ExerciseType.MULTIPLE_CHOICE }
        out("choices placement: mcq=${p.size} correctIsFirstOption=${p.count { it.options.firstOrNull() == it.answers.first() }}")
    }

    private fun openModels() {
        val lessons = data.lessons.filter { it.level == a2 }
        val open = lessons.flatMap { l -> l.exercises.filter { it.openEnded && it.reference != null }.map { l to it } }
        val fails = open.filter { (_, e) -> !CorrectionEngine.check(e, e.reference!!).verdict.countsAsCorrect }
        out("open A2 lesson tasks=${open.size} modelRejected=${fails.size}")
        fails.groupBy { it.first.module to it.second.type }.forEach { (k, v) -> out("  modelRejected ${k.first} ${k.second}: ${v.size}") }
        fails.take(12).forEach { (_, e) ->
            val c = CorrectionEngine.check(e, e.reference!!)
            out("  MODEL ${e.id} ${c.verdict} errors=${c.errors.map { it.why.take(50) }} unmet=${c.requirementChecks.filter { !it.met }.map { it.requirement.label }} ref='${e.reference!!.take(60)}'")
        }
    }
}
