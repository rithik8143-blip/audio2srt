package com.rithik.englishmastery.core

import com.rithik.englishmastery.core.content.Curriculum
import com.rithik.englishmastery.core.content.PlacementSection
import com.rithik.englishmastery.core.engine.AssessmentBuilder
import com.rithik.englishmastery.core.engine.BlockKind
import com.rithik.englishmastery.core.engine.Confidence
import com.rithik.englishmastery.core.engine.DailyPlanner
import com.rithik.englishmastery.core.engine.Evidence
import com.rithik.englishmastery.core.engine.EvidenceSource
import com.rithik.englishmastery.core.engine.MasteryEngine
import com.rithik.englishmastery.core.engine.MasteryPolicy
import com.rithik.englishmastery.core.engine.PlacementAnswer
import com.rithik.englishmastery.core.engine.PlacementEngine
import com.rithik.englishmastery.core.engine.PlannerInput
import com.rithik.englishmastery.core.engine.RevisionScheduler
import com.rithik.englishmastery.core.engine.RevisionType
import com.rithik.englishmastery.core.engine.SpeechAnalysis
import com.rithik.englishmastery.core.model.CefrLevel
import com.rithik.englishmastery.core.model.Skill
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import kotlin.math.PI
import kotlin.math.sin

class EnginesTest {
    private val day = 86_400_000L
    private val now = 1_800_000_000_000L
    private val data = Curriculum.data

    @Test
    fun revisionIntervalsGrowAndRepeatedMistakesComeBackSooner() {
        var s = RevisionScheduler.newItem("rule:sva", RevisionType.RULE, "sva", Skill.GRAMMAR, 2, now)
        s = RevisionScheduler.review(s, 5, now)
        val first = s.intervalDays
        s = RevisionScheduler.review(s, 5, now + day)
        s = RevisionScheduler.review(s, 5, now + 5 * day)
        assertTrue("interval should grow", s.intervalDays > first)

        val failed = RevisionScheduler.review(s, 1, now + 30 * day)
        assertEquals(0, failed.repetitions)
        assertTrue(failed.intervalDays <= 1.0)

        val twice = RevisionScheduler.recordMistake(RevisionScheduler.recordMistake(s, now), now)
        assertTrue("repeated mistakes return within hours", twice.intervalDays < 1.0)

        val clean = RevisionScheduler.review(s.copy(mistakeCount = 0), 5, now)
        val repeat = RevisionScheduler.review(s.copy(mistakeCount = 4), 5, now)
        assertTrue(repeat.intervalDays < clean.intervalDays)
    }

    @Test
    fun masteryUsesRecencyAndNeedsEvidence() {
        val ev = (1..12).map { Evidence(Skill.GRAMMAR, CefrLevel.A2, 0.9, EvidenceSource.EXERCISE, now - it * day) } +
            (1..12).map { Evidence(Skill.GRAMMAR, CefrLevel.A2, 0.3, EvidenceSource.EXERCISE, now - (200 + it) * day) }
        val m = MasteryEngine.mastery(ev, Skill.GRAMMAR, CefrLevel.A2, now)
        assertTrue("recent evidence should dominate: ${m.mastery}", m.mastery > 0.75)
        assertEquals(Confidence.HIGH, m.confidence)
        val none = MasteryEngine.mastery(emptyList(), Skill.SPEAKING, CefrLevel.A2, now)
        assertEquals(Confidence.NONE, none.confidence)
    }

    @Test
    fun stageExamNeedsEverySection() {
        val policy = MasteryPolicy()
        val (passed, sections) = MasteryEngine.stageExamResult(
            mapOf(Skill.GRAMMAR to 0.98, Skill.SENTENCE to 0.9, Skill.SPEAKING to 0.4, Skill.ORGANIZING to 0.85), policy)
        assertFalse("strong grammar must not hide weak speaking", passed)
        assertTrue(sections.first { it.skill == Skill.SPEAKING }.passed.not())
        val (ok, _) = MasteryEngine.stageExamResult(mapOf(Skill.GRAMMAR to 0.85, Skill.SPEAKING to 0.75), policy)
        assertTrue(ok)
    }

    @Test
    fun placementEstimatesLevelsAndUsesWeakestPrimarySkill() {
        assertEquals(CefrLevel.A1, PlacementEngine.estimateLevel(emptyList()))
        assertEquals(CefrLevel.B1, PlacementEngine.estimateLevel(listOf(
            CefrLevel.A1 to 1.0, CefrLevel.A1 to 1.0, CefrLevel.A2 to 1.0, CefrLevel.A2 to 0.0,
            CefrLevel.B1 to 1.0, CefrLevel.B1 to 1.0, CefrLevel.B2 to 0.0, CefrLevel.B2 to 0.0, CefrLevel.C1 to 1.0)))

        val answers = data.placement.filter { it.section != PlacementSection.WRITING }.map { item ->
            val good = item.section == PlacementSection.GRAMMAR || item.exercise.level.ordinal <= CefrLevel.A2.ordinal
            PlacementAnswer(item.exercise.id, item.section, item.exercise.level, if (good) 1.0 else 0.0, emptyList())
        }
        val profile = PlacementEngine.buildProfile(answers, listOf("I like my job. It is good."), null, null, data, now)
        assertEquals(CefrLevel.C2, profile.skillLevels[Skill.GRAMMAR])
        assertTrue("overall must follow the weakest primary skill", profile.overall.ordinal <= CefrLevel.A2.ordinal)
        assertTrue(profile.weakest.isNotEmpty() && profile.strongest.isNotEmpty())
        assertFalse(profile.speakingAssessed)
        assertTrue(profile.recommendedLessonIds.isNotEmpty())
        assertEquals(profile.overall, profile.roadmap.first().level)
    }

    @Test
    fun writingLevelIsConservative() {
        val a = PlacementEngine.writingLevel(PlacementEngine.writingFeatures("I like dog. He is good."))
        assertEquals(CefrLevel.A1, a)
        val text = "Although remote work offers flexibility, it can weaken the informal learning that happens in offices. " +
            "New employees, for example, often learn by observing colleagues, which is harder through a screen. " +
            "Nevertheless, a hybrid arrangement arguably preserves most of the benefits, whereas a full return to the office would sacrifice them. " +
            "Consequently, organisations should consider which activities genuinely require presence."
        val c = PlacementEngine.writingLevel(PlacementEngine.writingFeatures(text))
        assertTrue("advanced text should be B2 or C1, was $c", c == CefrLevel.B2 || c == CefrLevel.C1)
    }

    @Test
    fun dailyPlanIsSixtyMinutesWithAllBlocks() {
        val levels = Skill.entries.associateWith { CefrLevel.A1 }
        val input = PlannerInput(10, levels, emptySet(), emptyMap(), listOf("rule:sva"), emptyList(), emptySet(), emptySet(), emptySet())
        val plan = DailyPlanner.plan(input, data)
        assertEquals(60, plan.totalMinutes)
        assertEquals(BlockKind.entries.toSet(), plan.blocks.map { it.kind }.toSet())
        assertEquals("sc-a1-basic", plan.blocks.first { it.kind == BlockKind.SENTENCE }.lessonId)
        assertTrue(plan.blocks.first { it.kind == BlockKind.SENTENCE }.vocabWords.isNotEmpty())

        // Reading rotates into the organizing block every third day.
        val readingDay = DailyPlanner.plan(input.copy(epochDay = 11), data)
        assertTrue(readingDay.blocks.first { it.kind == BlockKind.ORGANIZING }.readingId != null)

        // Completed lessons are skipped.
        val next = DailyPlanner.plan(input.copy(completedLessons = setOf("sc-a1-basic")), data)
        assertEquals("sc-a1-subject", next.blocks.first { it.kind == BlockKind.SENTENCE }.lessonId)
    }

    @Test
    fun assessmentsCoverSkills() {
        val levels = Skill.entries.associateWith { CefrLevel.B1 }
        val stage = AssessmentBuilder.stage(data, CefrLevel.B1, emptyMap(), now, 42)
        val skills = stage.items.map { it.skill }.toSet()
        assertTrue(skills.containsAll(listOf(Skill.SENTENCE, Skill.GRAMMAR, Skill.ORGANIZING, Skill.VOCABULARY, Skill.READING)))
        assertTrue(stage.speakingPrompt != null)
        val weekly = AssessmentBuilder.weekly(data, levels, emptyMap(), now, 7)
        assertTrue(weekly.items.size >= 12)
        assertTrue(weekly.items.none { it.openEnded && it.skill != Skill.READING })
    }

    @Test
    fun pauseDetectionFindsLongSilence() {
        val rate = 16000
        fun tone(seconds: Double) = ShortArray((rate * seconds).toInt()) { i -> (8000 * sin(2 * PI * 220 * i / rate)).toInt().toShort() }
        fun silence(seconds: Double) = ShortArray((rate * seconds).toInt())
        val pcm = tone(1.0) + silence(3.0) + tone(1.0) + silence(0.5) + tone(1.0)
        val stats = SpeechAnalysis.detectPauses(pcm, rate)
        assertEquals(1, stats.longPauses)
        assertTrue(stats.longestPauseMs in 2800..3200)
        assertTrue(stats.voicedMs in 2700..3300)
    }

    @Test
    fun speechMetrics() {
        val m = SpeechAnalysis.analyze("Um, first I wake up early, and then, you know, I go to work because I like it.", 30_000, null, listOf("first", "because"))
        assertTrue(m.fillers.containsKey("um"))
        assertTrue(m.fillers.containsKey("you know"))
        assertEquals(listOf("first", "because"), m.usefulLanguageUsed)
        assertTrue(m.wordsPerMinute != null)
    }
}
