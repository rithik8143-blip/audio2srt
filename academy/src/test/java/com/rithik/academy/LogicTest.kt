package com.rithik.academy

import com.rithik.academy.ai.AiMessage
import com.rithik.academy.ai.BudgetExceededException
import com.rithik.academy.ai.BudgetGuard
import com.rithik.academy.ai.GeminiProvider
import com.rithik.academy.ai.AnthropicProvider
import com.rithik.academy.ai.Messages
import com.rithik.academy.ai.ModelRouter
import com.rithik.academy.ai.Pricing
import com.rithik.academy.ai.ProviderId
import com.rithik.academy.ai.TaskType
import com.rithik.academy.ai.Tier
import com.rithik.academy.backup.BackupFormat
import com.rithik.academy.curriculum.Curriculum
import com.rithik.academy.mentor.Csv
import com.rithik.academy.mentor.Parsing
import com.rithik.academy.text.Markdown
import com.rithik.academy.text.MdBlock
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Assert.fail
import org.junit.Test
import java.io.File

class RouterTest {
    private val none: (ProviderId, Tier) -> String? = { _, _ -> null }

    @Test fun preferredProviderFirstAndOnlyConfigured() {
        val r = ModelRouter.routes(TaskType.TUTOR, false, setOf(ProviderId.GEMINI, ProviderId.ANTHROPIC), ProviderId.ANTHROPIC, setOf(ProviderId.GEMINI), none)
        assertEquals(listOf(ProviderId.ANTHROPIC, ProviderId.GEMINI), r.map { it.provider })
        assertEquals("claude-sonnet-5-5", r[0].model)
    }

    @Test fun researchPrefersWebCapable() {
        val r = ModelRouter.routes(TaskType.RESEARCH, true, setOf(ProviderId.OPENAI, ProviderId.GEMINI), ProviderId.OPENAI, setOf(ProviderId.GEMINI), none)
        assertEquals(ProviderId.GEMINI, r[0].provider)
        assertTrue(r[0].webSearch)
        assertFalse(r[1].webSearch)
    }

    @Test fun overridesWin() {
        val r = ModelRouter.routes(TaskType.QUICK, false, setOf(ProviderId.GEMINI), ProviderId.GEMINI, emptySet()) { p, t ->
            if (p == ProviderId.GEMINI && t == Tier.FAST) "my-model" else null
        }
        assertEquals("my-model", r.single().model)
    }

    @Test fun noKeysNoRoutes() {
        assertTrue(ModelRouter.routes(TaskType.QUICK, false, emptySet(), ProviderId.GEMINI, emptySet(), none).isEmpty())
    }
}

class BudgetTest {
    @Test fun blocksOverBudget() {
        try {
            BudgetGuard.check(spentInr = 495.0, estimateInr = 10.0, budgetInr = 500, approvedOnce = false)
            fail("should block")
        } catch (e: BudgetExceededException) {
            assertEquals(500, e.budgetInr)
        }
    }

    @Test fun allowsUnderBudgetAndApprovedOnce() {
        BudgetGuard.check(100.0, 10.0, 500, false)
        BudgetGuard.check(600.0, 10.0, 500, true)
    }

    @Test fun pricingIsSane() {
        val c = Pricing.costInr("claude-sonnet-5-5", 1_000_000, 0, false, 90.0)
        assertEquals(270.0, c, 0.001)
        assertTrue(Pricing.of("gemini-flash-lite-latest").inUsd < Pricing.of("gemini-flash-latest").inUsd)
        assertTrue(Pricing.estimateInr("unknown-x", 4000, 2000, false, 90.0) > 0)
    }

    @Test fun warningLevels() {
        assertEquals(0, BudgetGuard.warningLevel(10.0, 500))
        assertEquals(1, BudgetGuard.warningLevel(420.0, 500))
        assertEquals(2, BudgetGuard.warningLevel(500.0, 500))
    }
}

class MessagesTest {
    @Test fun normalizeMergesAndStartsWithUser() {
        val out = Messages.normalize(listOf(AiMessage("assistant", "Hi"), AiMessage("user", "a"), AiMessage("user", "b")))
        assertEquals(listOf("user", "assistant", "user"), out.map { it.role })
        assertEquals("a\n\nb", out[2].text)
    }
}

class ProviderParsingTest {
    @Test fun geminiTextUsageAndSources() {
        val raw = """{"candidates":[{"content":{"parts":[{"text":"thinking","thought":true},{"text":"Answer"}]},
            "groundingMetadata":{"webSearchQueries":["q"],"groundingChunks":[{"web":{"uri":"https://a.org","title":"A"}}]}}],
            "usageMetadata":{"promptTokenCount":10,"candidatesTokenCount":5,"thoughtsTokenCount":7}}"""
        val r = GeminiProvider().parse(raw, "m")
        assertEquals("Answer", r.text)
        assertEquals(12, r.outputTokens)
        assertEquals("https://a.org", r.citations.single().url)
        assertTrue(r.searched)
    }

    @Test fun anthropicTextAndCitations() {
        val raw = """{"content":[{"type":"server_tool_use"},{"type":"text","text":"Hello","citations":[{"url":"https://b.com","title":"B"}]}],
            "usage":{"input_tokens":3,"output_tokens":4}}"""
        val r = AnthropicProvider().parse(raw, "m")
        assertEquals("Hello", r.text)
        assertEquals(4, r.outputTokens)
        assertTrue(r.searched)
        assertEquals("B", r.citations.single().title)
    }
}

class ParsingTest {
    @Test fun outlineFromFencedJson() {
        val t = "Here:\n```json\n[{\"title\":\"One\",\"focus\":\"f1\"},{\"title\":\"Two\",\"focus\":\"f2\"}]\n```"
        assertEquals(listOf("One", "Two"), Parsing.outline(t).map { it.title })
    }

    @Test fun roadmapBlockIsParsedAndHidden() {
        val t = "Advice text.\n\n```roadmap\n[{\"title\":\"Publish 8 videos\",\"detail\":\"d\",\"rationale\":\"r\"}]\n```"
        assertEquals("Publish 8 videos", Parsing.proposals(t).single().title)
        assertEquals("Advice text.", Parsing.display(t))
        assertTrue(Parsing.proposals("no block").isEmpty())
    }

    @Test fun examScorePassesOnNumbersNotFlag() {
        val t = "Done.\n```result\n{\"score\": 65, \"max\": 100, \"passed\": true, \"weaknesses\": [\"CAC\"]}\n```"
        val s = Parsing.score(t)
        assertNotNull(s)
        assertFalse(Parsing.examPassed(s!!))
        assertEquals(listOf("CAC"), s.weak)
        assertTrue(Parsing.examPassed(s.copy(score = 70)))
    }

    @Test fun scoreBlockQuiz() {
        val s = Parsing.score("```score\n{\"score\": 7, \"max\": 10, \"weak_topics\": []}\n```")
        assertEquals(7, s!!.score)
        assertNull(Parsing.score("```score\n{\"score\": 7}\n```"))
    }

    @Test fun memoryKindsFiltered() {
        val m = Parsing.memories("""[{"kind":"struggled","text":"CAC vs LTV","topic":"CAC"},{"kind":"BOGUS","text":"x"}]""", listOf("STRUGGLED"))
        assertEquals(1, m.size)
        assertEquals("STRUGGLED", m[0].kind)
    }

    @Test fun csvRoundTrip() {
        assertEquals(setOf("A b", "C"), Csv.read(Csv.write(setOf("C", "A b"))))
        assertTrue(Csv.read("").isEmpty())
    }
}

class MarkdownTest {
    @Test fun blocks() {
        val b = Markdown.parse("# T\n\nPara one\ncontinues.\n\n- a\n  - b\n1. c\n\n| x | y |\n|---|---|\n| 1 | 2 |\n\n```\ncode\n```\n> q\n---")
        assertEquals(MdBlock.Heading(1, "T"), b[0])
        assertEquals(MdBlock.Paragraph("Para one continues."), b[1])
        assertEquals(MdBlock.Bullet("a", 0), b[2])
        assertEquals(MdBlock.Bullet("b", 1), b[3])
        assertEquals(MdBlock.Bullet("c", 0, "1"), b[4])
        assertEquals(MdBlock.Table(listOf("x", "y"), listOf(listOf("1", "2"))), b[5])
        assertEquals(MdBlock.Code("code"), b[6])
        assertEquals(MdBlock.Quote("q"), b[7])
        assertEquals(MdBlock.Rule, b[8])
    }

    @Test fun sections() {
        val s = Markdown.sections("## Introduction\nHello\n## Key concepts\n```\n## not a heading\n```\nText")
        assertEquals(listOf("Introduction", "Key concepts"), s.map { it.title })
        assertTrue(s[1].body.contains("## not a heading"))
    }

    @Test fun inlineSpans() {
        val s = Markdown.spans("A **bold** and *it* with `c` and [link](https://x.y) end")
        assertTrue(s.any { it is Markdown.Span.Text && it.bold && it.text == "bold" })
        assertTrue(s.any { it is Markdown.Span.Text && it.italic && it.text == "it" })
        assertTrue(s.any { it is Markdown.Span.Text && it.code && it.text == "c" })
        assertTrue(s.any { it is Markdown.Span.Link && it.url == "https://x.y" })
        // Snake_case words and multiplications are not italics.
        assertTrue(Markdown.spans("snake_case_word 2*3*4").none { it is Markdown.Span.Text && it.italic })
    }
}

class BackupTest {
    @Test fun roundTripAndTamperDetection() {
        val data = """{"tables":{"notes":[{"id":1,"title":"t"}]},"prefs":{}}"""
        val text = BackupFormat.wrap(data, "1.0.1", 123L)
        val ok = BackupFormat.validate(text)
        assertTrue(ok is BackupFormat.Check.Ok)
        assertEquals(1, (ok as BackupFormat.Check.Ok).counts["notes"])
        val tampered = text.replace("\\\"t\\\"", "\\\"x\\\"")
        assertTrue(tampered != text)
        assertTrue(BackupFormat.validate(tampered) is BackupFormat.Check.Bad)
    }

    @Test fun rejectsForeignAndNewer() {
        assertTrue(BackupFormat.validate("hello") is BackupFormat.Check.Bad)
        assertTrue(BackupFormat.validate("""{"format":"other"}""") is BackupFormat.Check.Bad)
        val newer = """{"format":"academy-backup","schemaVersion":99,"data":"{}","sha256":"${BackupFormat.sha256("{}")}"}"""
        assertTrue((BackupFormat.validate(newer) as BackupFormat.Check.Bad).reason.contains("newer"))
    }
}

class CurriculumTest {
    @Test fun twelveLevelsTenChaptersEach() {
        val f = listOf(File("src/main/assets/curriculum.json"), File("academy/src/main/assets/curriculum.json")).first { it.exists() }
        val c = Curriculum.parse(f.readText())
        assertEquals(12, c.levels.size)
        c.levels.forEachIndexed { i, l ->
            assertEquals(i + 1, l.no)
            assertEquals("level ${l.no}", 10, l.chapters.size)
            assertTrue(l.objectives.isNotEmpty() && l.assessment.isNotEmpty())
            l.chapters.forEach { ch -> assertTrue(ch.summary.length > 20) }
        }
        assertEquals(1 to 2, c.next(1, 1))
        assertEquals(2 to 1, c.next(1, 10))
        assertNull(c.next(12, 10))
    }
}
