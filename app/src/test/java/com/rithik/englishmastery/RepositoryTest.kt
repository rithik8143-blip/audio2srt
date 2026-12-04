package com.rithik.englishmastery

import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.rithik.englishmastery.core.engine.AssessmentType
import com.rithik.englishmastery.core.engine.CorrectionEngine
import com.rithik.englishmastery.core.engine.EvidenceSource
import com.rithik.englishmastery.core.engine.RevisionType
import com.rithik.englishmastery.core.model.CefrLevel
import com.rithik.englishmastery.core.model.Skill
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.annotation.Config
import java.io.ByteArrayInputStream
import java.io.ByteArrayOutputStream
import java.io.File

@RunWith(AndroidJUnit4::class)
@Config(sdk = [34])
class RepositoryTest {

    private val app: EnglishMasteryApp = ApplicationProvider.getApplicationContext()
    private val c get() = app.container
    private val repo get() = c.repository

    @Test
    fun learningJourneyBackupAndRestore() = runBlocking {
        // Start as a beginner
        repo.startAsBeginner()
        assertTrue(repo.settings.current().onboardingDone)
        assertEquals(CefrLevel.A1, repo.skillLevelsNow()[Skill.GRAMMAR])

        // A wrong answer creates a mistake, revision items and evidence
        val ex = repo.data.exercise("gr-a1-be-4")!!
        val wrong = CorrectionEngine.check(ex, ex.prompt)
        assertFalse(wrong.verdict.countsAsCorrect)
        repo.recordResult(ex, ex.prompt, wrong, wrong.score, EvidenceSource.EXERCISE, "gr-a1-be", null)
        val mistakes = repo.mistakes.first()
        assertEquals(1, mistakes.size)
        assertEquals(1, mistakes.first().count)
        val states = repo.revisionStates.first()
        assertTrue(states.any { it.type == RevisionType.MISTAKE })
        assertTrue(states.any { it.key == "ex:${ex.id}" })

        // The same mistake again increases the count instead of duplicating it
        repo.recordResult(ex, ex.prompt, wrong, wrong.score, EvidenceSource.EXERCISE, "gr-a1-be", null)
        assertEquals(2, repo.mistakes.first().first().count)

        // Revision tasks can be built (including "correct your own sentence")
        // New mistakes are scheduled for later (hours to a day), so nothing is due yet...
        assertTrue(repo.revisionTasks(20).isEmpty())
        // ...but every scheduled item can be turned into an exercise.
        val tasks = repo.revisionTasks(20, onlyKeys = repo.revisionStates.first().map { it.key })
        assertTrue("revision tasks expected", tasks.isNotEmpty())
        val mistakeTask = tasks.first { it.key?.startsWith("mistake:") == true }
        val fixed = CorrectionEngine.check(mistakeTask.exercise, mistakeTask.exercise.answers.first())
        assertTrue(fixed.verdict.countsAsCorrect)
        repo.recordResult(mistakeTask.exercise, mistakeTask.exercise.answers.first(), fixed, 1.0, EvidenceSource.REVISION, null, mistakeTask.key)

        // Completing a lesson records progress and schedules delayed revision
        val lesson = repo.data.lesson("gr-a1-be")!!
        repo.completeLesson(lesson, 0.9)
        assertNotNull(repo.lessonProgress.first()["gr-a1-be"]?.completedAt)

        // The daily plan has the five blocks and 60 minutes
        val plan = repo.dailyPlan()
        assertEquals(60, plan.totalMinutes)
        assertEquals(5, plan.blocks.size)

        // A failed stage exam does not promote; a passed one does
        val items = repo.data.lessons.filter { it.level == CefrLevel.A1 }.flatMap { it.exercises }.filter { !it.openEnded }.take(20)
        val failed = repo.saveAssessment(AssessmentType.STAGE, CefrLevel.A1, items.map { it to 1.0 }, speakingScore = 0.2)
        assertEquals(false, failed.passed)
        assertEquals(CefrLevel.A1, repo.skillLevelsNow()[Skill.SENTENCE])
        val passedItems = listOf(Skill.SENTENCE, Skill.GRAMMAR, Skill.ORGANIZING, Skill.VOCABULARY, Skill.READING).map { s ->
            repo.data.allExercises.first { it.skill == s && it.level == CefrLevel.A1 } to 0.95
        }
        val passed = repo.saveAssessment(AssessmentType.STAGE, CefrLevel.A1, passedItems, speakingScore = 0.9)
        assertEquals(true, passed.passed)
        assertEquals(CefrLevel.A2, passed.promotedTo)
        assertEquals(CefrLevel.A2, repo.skillLevelsNow()[Skill.SPEAKING])

        // Study session logging
        repo.logSession("SENTENCE", "sc-a1-basic", System.currentTimeMillis() - 10 * 60_000, completed = true)
        assertTrue(repo.sessionsSince(repo.today()).first().isNotEmpty())

        // Speaking practice (no recording): the self-assessment is stored as speaking evidence,
        // and the completed prompt is not suggested again by the planner this week.
        val before = repo.evidence.first().count { it.skill == Skill.SPEAKING }
        repo.speakingSelfAssessed(CefrLevel.A2, 0.8)
        assertEquals(before + 1, repo.evidence.first().count { it.skill == Skill.SPEAKING })
        val speakingBlock = repo.dailyPlan().blocks.first { it.speakingPromptId != null }
        repo.logSession("SPEAKING", speakingBlock.speakingPromptId, System.currentTimeMillis() - 5 * 60_000, completed = true)
        assertTrue(repo.dailyPlan().blocks.first { it.speakingPromptId != null }.speakingPromptId != speakingBlock.speakingPromptId)

        // Backup → reset → preview → restore
        val out = ByteArrayOutputStream()
        c.backup.writeBackup(out)
        val bytes = out.toByteArray()
        assertTrue(bytes.size > 100)
        repo.resetAll()
        assertTrue(repo.mistakes.first().isEmpty())
        assertFalse(repo.settings.current().onboardingDone)

        val preview = c.backup.preview(ByteArrayInputStream(bytes))
        assertEquals(2, preview.manifest.version)
        val safety = c.backup.restore(preview)
        assertTrue("a safety copy is written before restoring", safety.exists())
        assertEquals(1, repo.mistakes.first().size)
        assertEquals(CefrLevel.A2, repo.skillLevelsNow()[Skill.SPEAKING])
        assertTrue(repo.settings.current().onboardingDone)
        assertTrue("speaking evidence survives backup/restore", repo.evidence.first().count { it.skill == Skill.SPEAKING } >= before + 1)

        // Exports work
        val csv = ByteArrayOutputStream().also { c.backup.exportMistakesCsv(it) }.toString()
        assertTrue(csv.startsWith("category,"))
        val report = ByteArrayOutputStream().also { c.backup.exportProgressReport(it) }.toString()
        assertTrue(report.contains("not official CEFR certification"))
    }

    /** A format-1 backup from the old version (with recordings) still restores; recordings are skipped. */
    @Test
    fun restoresOldBackupWithRecordings() = runBlocking {
        val data = """{"attempts":[],"evidence":[{"id":1,"skill":"SPEAKING","level":"B1","score":0.7,"source":"SELF_RATED","createdAt":1}],
            "mistakes":[],"revisions":[],"lessons":[],"assessments":[],"skillLevels":[{"skill":"GRAMMAR","level":"B1","updatedAt":1}],
            "placements":[],"sessions":[],"recordings":[{"id":3,"promptId":"sp-ev-a1","fileName":"rec.wav","durationMs":1000,"transcript":"hi",
            "transcriptSource":"MANUAL","rubric":null,"selfScore":0.8,"longPauses":0,"speakingRatio":0.5,"createdAt":1}],
            "audios":[],"questions":[],"settings":{"onboardingDone":true}}"""
        val manifest = """{"format":"english-mastery-backup","version":1,"appVersion":"1.0.9","createdAt":1,"counts":{"recordings":1}}"""
        val zip = ByteArrayOutputStream()
        java.util.zip.ZipOutputStream(zip).use { z ->
            z.putNextEntry(java.util.zip.ZipEntry("manifest.json")); z.write(manifest.toByteArray()); z.closeEntry()
            z.putNextEntry(java.util.zip.ZipEntry("data.json")); z.write(data.toByteArray()); z.closeEntry()
            z.putNextEntry(java.util.zip.ZipEntry("recordings/rec.wav")); z.write(ByteArray(64)); z.closeEntry()
        }
        val preview = c.backup.preview(ByteArrayInputStream(zip.toByteArray()))
        assertEquals(1, preview.manifest.version)
        c.backup.restore(preview)
        assertEquals(CefrLevel.B1, repo.skillLevelsNow()[Skill.GRAMMAR])
        assertEquals(1, repo.evidence.first().count { it.skill == Skill.SPEAKING })
        assertFalse(File(app.filesDir, "recordings").exists())
    }

    @Test
    fun deletesLeftoverRecordingFiles() {
        val dir = File(app.filesDir, "recordings").apply { mkdirs() }
        File(dir, "old.wav").writeBytes(ByteArray(10))
        repo.deleteLegacyRecordings()
        assertFalse(dir.exists())
    }

    @Test
    fun rejectsFilesThatAreNotBackups() = runBlocking {
        val notZip = ByteArrayInputStream("hello".toByteArray())
        val result = runCatching { c.backup.preview(notZip) }
        assertTrue(result.isFailure)
    }
}
