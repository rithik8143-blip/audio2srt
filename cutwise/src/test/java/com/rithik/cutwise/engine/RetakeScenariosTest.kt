package com.rithik.cutwise.engine

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

/** The real-world scenarios from section 19 of the spec, on synthetic transcripts. */
class RetakeScenariosTest {

    @Test
    fun scenarioA_threeAttemptsKeepsBestCompleteTake() {
        // Take 1 trails off, take 2 complete but mumbled (low confidence), take 3 complete and clear.
        val text = "Critical thinking means analysing |1400| " +
            "Critical thinking means analysing information objectively. |1200| " +
            "Critical thinking means analysing information objectively. |800| Next we look at evidence."
        val lowTake2 = (4..9).associateWith { 0.35f }
        val r = run(text, probs = lowTake2)
        assertEquals(1, r.analysis.groups.size)
        val g = r.analysis.groups[0]
        assertEquals(3, g.takes.size)
        assertEquals("third take is clearest", g.takes[2], g.selected)
        assertEquals("Critical thinking means analysing information objectively. Next we look at evidence.", r.editedText())
        assertTrue(Edl.isValidPartition(r.edl, r.duration))
    }

    @Test
    fun neverAssumesLastTakeIsBest() {
        // Second attempt is the clean one; third attempt is abandoned.
        val text = "Welcome back to the channel everyone. |1500| Welcome back to the channel everyone. |1300| Welcome back to the |1500| Today we talk about memory."
        val firstMumbled = (0..5).associateWith { 0.4f }
        val r = run(text, probs = firstMumbled)
        val g = r.analysis.groups.single()
        assertEquals(g.takes[1], g.selected)
        assertEquals("Welcome back to the channel everyone. Today we talk about memory.", r.editedText())
    }

    @Test
    fun neverDiscardsOnlyCompleteTakeForClearerFragment() {
        // The fragment is recognised with higher confidence, but it is incomplete.
        val text = "The mitochondria is the powerhouse |1500| The mitochondria is the powerhouse of the cell."
        val clearFragment = (0..4).associateWith { 0.99f } + (5..11).associateWith { 0.6f }
        val r = run(text, probs = clearFragment)
        val g = r.analysis.groups.single()
        assertEquals(g.takes[1], g.selected)
        assertEquals("The mitochondria is the powerhouse of the cell.", r.editedText())
    }

    @Test
    fun scenarioB_mistakeHalfwayAndRestartRemovesFailedAttempt() {
        val text = "Today I want to show you three ways to |1600| Today I want to show you three simple ways to focus."
        val r = run(text)
        assertEquals("Today I want to show you three simple ways to focus.", r.editedText())
        val removal = r.edl.first { !it.keep && it.reason in setOf(Reason.FAILED_TAKE, Reason.REJECTED_TAKE) }
        assertTrue(removal.groupId != null)
        assertTrue("alternatives kept for restore", removal.alternativeUtteranceIds.size == 2)
    }

    @Test
    fun selfCorrectionPhraseIsRemoved() {
        val text = "I want to explain the idea of |500| actually, let me start again. |1200| I want to explain the idea of bias."
        val r = run(text)
        assertEquals("I want to explain the idea of bias.", r.editedText())
    }

    @Test
    fun restartInsideSentenceIsRemoved() {
        val text = "So the first step is |400| the first step is to write it down."
        val r = run(text)
        assertEquals("So the first step is to write it down.", r.editedText())
    }

    @Test
    fun scenarioC_naturalPauseBetweenSentencesIsPreserved() {
        val text = "This is the first idea. |600| Here is the second idea."
        val r = run(text)
        assertEquals(r.words.joinToString(" ") { it.text }, r.editedText())
        // The 600 ms sentence pause is untouched: no PAUSE removal at all.
        assertTrue(r.edl.none { it.reason == Reason.PAUSE })
    }

    @Test
    fun longPauseIsShortenedNotRemoved() {
        val text = "This is the first idea. |4000| Here is the second idea."
        val r = run(text)
        val cut = r.edl.single { it.reason == Reason.PAUSE }
        val first = r.words[4]; val second = r.words[5]
        val keptGap = (second.startMs - first.endMs) - cut.durationMs
        assertTrue("breathing space kept: $keptGap", keptGap in 400..900)
        assertEquals(r.words.joinToString(" ") { it.text }, r.editedText())
    }

    @Test
    fun pauseModeOffKeepsAllPauses() {
        val r = run("One idea. |4000| Two ideas.", EditSettings(pauseMode = PauseMode.OFF))
        assertTrue(r.edl.none { it.reason == Reason.PAUSE })
    }

    @Test
    fun scenarioD_intentionalEmphasisIsPreserved() {
        val r1 = run("Never give up, never give up! |700| That is the lesson.")
        assertEquals(r1.words.joinToString(" ") { it.text }, r1.editedText())
        val r2 = run("Think about that. |500| Think about that. |700| It matters.")
        assertEquals(r2.words.joinToString(" ") { it.text }, r2.editedText())
        val r3 = run("It was very very cold.")
        assertEquals("It was very very cold.", r3.editedText())
        val r4 = run("The brain changes when the brain sleeps.")
        assertEquals("The brain changes when the brain sleeps.", r4.editedText())
    }

    @Test
    fun parallelStructureIsNotTreatedAsRetake() {
        val r = run("First, we collect the data. |300| First, we analyse the data. |300| First, we share the data.")
        assertTrue(r.analysis.groups.isEmpty())
        assertEquals(r.words.joinToString(" ") { it.text }, r.editedText())
    }

    @Test
    fun scenarioE_fillerRemovedOnlyWhenSafe() {
        val safe = run("So |150| um |150| we start here.")
        assertEquals("So we start here.", safe.editedText())
        val off = run("So |150| um |150| we start here.", EditSettings(removeFillers = false))
        assertEquals("So um we start here.", off.editedText())
        // "ah" can carry meaning ("Ah, I see") and is never auto-removed.
        val ah = run("Ah, I see what you mean.")
        assertEquals("Ah, I see what you mean.", ah.editedText())
    }

    @Test
    fun stutterAfterHitchRemovedButFluentRepeatOnlyFlagged() {
        val hitch = run("And the |300| the answer is simple.")
        assertEquals("And the answer is simple.", hitch.editedText())
        val grammatical = run("I know that that is true.")
        assertEquals("I know that that is true.", grammatical.editedText())
        assertTrue(grammatical.analysis.notes.any { it.message.contains("Repeated") })
    }

    @Test
    fun repeatedIntroductionKeepsOneOpening() {
        val text = "Hi everyone, welcome to Mini Profound. |2000| Hi everyone, welcome to Mini Profound. |900| Today we explore the seven stages of grief."
        val r = run(text, probs = (0..5).associateWith { 0.5f })
        assertEquals("Hi everyone, welcome to Mini Profound. Today we explore the seven stages of grief.", r.editedText())
    }

    @Test
    fun abandonedMultiSentenceRunThroughIsRemoved() {
        val text = "Stress changes the brain. It shrinks the |2000| " +
            "Stress changes the brain. It shrinks the hippocampus over time. |800| That affects memory."
        val r = run(text)
        assertEquals("Stress changes the brain. It shrinks the hippocampus over time. That affects memory.", r.editedText())
    }

    @Test
    fun cutsNeverSplitAWord() {
        val text = "Critical thinking means |900| uh |300| Critical thinking means analysing information objectively. |3000| Good."
        val r = run(text)
        for (w in r.words) {
            val parts = r.edl.filter { it.startMs < w.endMs && it.endMs > w.startMs }
            assertTrue("word '${w.text}' spans keep and remove", parts.map { it.keep }.distinct().size == 1)
        }
    }

    @Test
    fun noSpeechMeansNothingRemoved() {
        val edl = AutomaticEditingEngine.generate(emptyList(), AnalysisResult(emptyList(), emptyList(), emptyList(), emptyList()), Envelope.EMPTY, emptyList(), 10_000, EditSettings())
        assertEquals(1, edl.size)
        assertTrue(edl[0].keep)
    }

    @Test
    fun uncertainCasesAreFlaggedForReview() {
        // Two complete takes that score the same → manual review.
        val r = run("Focus is a skill you can train. |1500| Focus is a skill you can train.")
        val g = r.analysis.groups.single()
        assertTrue(g.needsReview)
        assertFalse(r.edl.none { it.needsReview })
    }
}
