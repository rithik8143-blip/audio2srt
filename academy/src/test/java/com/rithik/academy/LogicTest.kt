package com.rithik.academy

import com.rithik.academy.backup.BackupFormat
import com.rithik.academy.content.ContentAudit
import com.rithik.academy.content.ContentRepository
import com.rithik.academy.content.QType
import com.rithik.academy.curriculum.Curriculum
import com.rithik.academy.data.Migrations
import com.rithik.academy.docs.DocText
import com.rithik.academy.engine.AuditAnswer
import com.rithik.academy.engine.AuditEngine
import com.rithik.academy.engine.Calculators
import com.rithik.academy.engine.Competency
import com.rithik.academy.engine.Exams
import com.rithik.academy.engine.Fmt
import com.rithik.academy.engine.Grader
import com.rithik.academy.engine.Response
import com.rithik.academy.engine.SearchDoc
import com.rithik.academy.engine.SearchIndex
import com.rithik.academy.engine.SimulationEngine
import com.rithik.academy.mentor.Csv
import com.rithik.academy.text.Markdown
import com.rithik.academy.text.MdBlock
import org.json.JSONObject
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.File

/** Reads bundled assets straight from the source tree. */
object Assets {
    private val root = listOf(File("src/main/assets"), File("academy/src/main/assets")).first { it.exists() }
    val repo = ContentRepository { p -> File(root, p).takeIf { it.exists() }?.readText() }
    val curriculum = Curriculum.parse(File(root, "curriculum.json").readText())
}

class ContentIntegrityTest {
    private val repo = Assets.repo
    private val required = listOf("Introduction", "Learning objectives", "The fundamental idea", "First-principles breakdown", "Definitions",
        "Detailed explanation", "Real-world examples", "Business applications", "Diagram", "Common misconceptions", "Practical examples",
        "Case-study connection", "Critical-thinking questions", "Key takeaways", "Further reading", "Practical assignment")

    @Test fun curriculumHas12LevelsAnd120Chapters() {
        val c = Assets.curriculum
        assertEquals(12, c.levels.size)
        assertEquals(120, c.levels.sumOf { it.chapters.size })
        c.levels.forEach { l -> assertTrue(l.objectives.isNotEmpty() && l.assessment.isNotEmpty() && l.prerequisites.isNotBlank()) }
    }

    /** Levels whose content has been written. Every one of them must pass the full audit. */
    private val released = (1..12).filter { lv -> (1..10).any { repo.hasContent(lv, it) } }

    @Test fun releasedLevelsAreComplete() {
        assertTrue("level 1 must be released", 1 in released)
        for (lv in released) for (ch in 1..10) {
            val cc = repo.chapter(lv, ch)
            assertNotNull("level $lv chapter $ch missing (no partial levels)", cc)
            cc!!
            assertEquals("audit $lv.$ch", emptyList<String>(), ContentAudit.missing(cc))
            cc.lessons.forEach { l ->
                assertEquals("lesson ${l.key} sections", required, l.sections.map { it.title })
                l.sections.forEach { s -> assertTrue("${l.key} ${s.title} empty", s.body.isNotBlank()) }
            }
            assertTrue("$lv.$ch needs ≥4 question types", cc.questions.map { it.type }.toSet().size >= 4)
            assertTrue("$lv.$ch needs ≥3 objective questions for the level exam", cc.questions.count { it.isObjective } >= 3)
            cc.questions.forEach { q ->
                assertTrue("${q.id} lesson", q.lesson in cc.lessons.map { it.no })
                assertTrue("${q.id} competency", q.competency in Competency.dimensions.map { it.first })
                assertTrue("${q.id} id prefix", q.id.startsWith("$lv."))
                when (q.type) {
                    QType.MCQ, QType.SCENARIO -> assertTrue(q.id, q.answerIndex in q.options.indices && q.options.size >= 3)
                    QType.MATCH -> assertTrue(q.id, q.pairs.size >= 3)
                    QType.ORDER -> assertTrue(q.id, q.items.size >= 3)
                    QType.FILL -> assertTrue(q.id, q.accept.isNotEmpty())
                    QType.WRITTEN -> assertTrue(q.id, q.rubric.isNotEmpty() && q.model.isNotBlank())
                    else -> Unit
                }
            }
            val tree = cc.socratic
            assertTrue(tree.start in tree.nodes)
            tree.nodes.values.forEach { n -> n.next.forEach { (_, to) -> assertTrue("socratic $lv.$ch → $to", to in tree.nodes) } }
            assertTrue(tree.nodes.values.any { it.next.isEmpty() })
            cc.cases.forEach { k -> assertTrue("case ${k.title}", k.body.length > 500 && k.questions.size >= 2 && k.sources.isNotBlank()) }
            cc.practice.forEach { p -> p.skills.forEach { assertTrue("skill $it", it in ContentAudit.THINKING_SKILLS) } }
            assertNotNull("sim ${cc.simulationId}", repo.simulation(cc.simulationId))
            cc.conceptIds.forEach { assertNotNull("concept $it", repo.glossaryById[it]) }
        }
    }

    @Test fun questionIdsUnique() {
        val ids = (1..12).flatMap { repo.questionsOfLevel(it) }.map { it.id }
        assertEquals(ids.size, ids.toSet().size)
    }

    @Test fun unwrittenChaptersAreHonestlyNull() {
        assertFalse(repo.hasContent(12, 10))
        assertEquals(listOf("Nothing written yet"), ContentAudit.missing(null))
        assertEquals(0, ContentAudit.levelComplete(repo, 12))
    }

    @Test fun glossaryCoversRequiredSearchTerms() {
        val terms = repo.glossary.joinToString(" ") { it.term.lowercase() }
        listOf("revenue", "profit", "cash flow", "cac", "ltv", "market demand", "product–market fit", "branding", "positioning",
            "marketing", "consumer psychology", "business strategy").forEach { assertTrue("glossary missing $it", terms.contains(it)) }
        repo.glossary.forEach { c -> c.related.forEach { assertNotNull("related $it", repo.glossaryById[it]) } }
    }

    @Test fun simulationsAreWellFormed() {
        assertTrue(repo.simulations.size >= 7)
        repo.simulations.forEach { s ->
            assertTrue(s.start in s.nodes)
            s.nodes.values.forEach { n ->
                if (!n.end) { assertTrue(n.choices.isNotEmpty()); n.choices.forEach { assertTrue("${s.id} → ${it.to}", it.to in s.nodes); assertTrue(it.quality in 0..2) } }
            }
            assertTrue(s.intro.contains("fictional", ignoreCase = true))
        }
    }

    @Test fun otherAssetsParse() {
        assertTrue(repo.templates.size >= 6)
        assertTrue(repo.audit.questions.size >= 15)
        assertTrue(repo.resources.all { it.url.startsWith("https://") && it.license.isNotBlank() })
    }
}

class GraderTest {
    private val ch1 = Assets.repo.chapter(1, 1)!!.questions
    private fun q(type: QType) = Assets.repo.questionsOfLevel(1).first { it.type == type }

    @Test fun mcqAndTf() {
        val m = q(QType.MCQ)
        assertEquals(true, Grader.grade(m, Response.Choice(m.answerIndex)).correct)
        assertEquals(false, Grader.grade(m, Response.Choice((m.answerIndex + 1) % m.options.size)).correct)
        val t = q(QType.TF)
        assertEquals(true, Grader.grade(t, Response.Bool(t.answerBool)).correct)
    }

    @Test fun matchingPartialCredit() {
        val m = q(QType.MATCH)
        val perfect = Grader.grade(m, Response.Matching(m.pairs.indices.toList()))
        assertEquals(true, perfect.correct)
        val swapped = m.pairs.indices.toMutableList().also { val t = it[0]; it[0] = it[1]; it[1] = t }
        val g = Grader.grade(m, Response.Matching(swapped))
        assertEquals(false, g.correct)
        assertEquals((m.pairs.size - 2).toDouble(), g.score, 0.0)
    }

    @Test fun orderingAndFill() {
        val o = q(QType.ORDER)
        assertEquals(true, Grader.grade(o, Response.Ordering(o.items)).correct)
        assertEquals(false, Grader.grade(o, Response.Ordering(o.items.reversed())).correct)
        val f = ch1.first { it.type == QType.FILL }
        assertEquals(true, Grader.grade(f, Response.Text("  Repeatable. ")).correct)
        assertEquals(false, Grader.grade(f, Response.Text("random")).correct)
    }

    @Test fun numericParsesRupeesAndCommas() {
        val n = Assets.repo.questionsOfLevel(1).first { it.type == QType.NUMERIC && it.answerNumber == 32000.0 }
        assertEquals(true, Grader.grade(n, Response.Text("₹32,000")).correct)
        assertEquals(false, Grader.grade(n, Response.Text("32001")).correct)
        assertEquals(false, Grader.grade(n, Response.Text("abc")).correct)
        val tol = Assets.repo.questionsOfLevel(1).first { it.type == QType.NUMERIC && it.tolerance > 0 }
        assertEquals(true, Grader.grade(tol, Response.Text((tol.answerNumber + tol.tolerance / 2).toString())).correct)
    }

    @Test fun writtenIsSelfAssessedNotAutoGraded() {
        val w = q(QType.WRITTEN)
        val g = Grader.grade(w, Response.Written("I would decline because trust matters", w.rubric.map { 2 }))
        assertNull(g.correct)
        assertTrue(g.selfAssessed)
        assertEquals((w.rubric.size * 2).toDouble(), g.score, 0.0)
    }
}

class ExamsAndCompetencyTest {
    @Test fun levelExamCoversEveryChapterThreeTimes() {
        val exam = Exams.levelExam(Assets.repo.questionsOfLevel(1), seed = 42)
        assertEquals(30, exam.size)
        assertEquals((1..10).toList(), exam.map { it.chapter }.distinct().sorted())
        assertTrue(exam.all { it.isObjective })
        assertEquals(exam.map { it.id }, Exams.levelExam(Assets.repo.questionsOfLevel(1), seed = 42).map { it.id })
    }

    @Test fun sessionQuizPrefersLesson() {
        val qs = Assets.repo.chapter(1, 8)!!.questions
        val quiz = Exams.sessionQuiz(qs, lesson = 2, n = 4, seed = 1)
        assertEquals(4, quiz.size)
        assertTrue(quiz.all { it.lesson == 2 && it.isObjective })
    }

    @Test fun passMark() {
        assertTrue(Exams.passed(14.0, 20.0))
        assertFalse(Exams.passed(13.9, 20.0))
        assertFalse(Exams.passed(0.0, 0.0))
    }

    @Test fun competencyNeedsEvidence() {
        val p = Competency.profile(listOf(Competency.Evidence("FINANCE", 1.0, 1.0), Competency.Evidence("FINANCE", 0.0, 1.0),
            Competency.Evidence("FINANCE", 1.0, 1.0), Competency.Evidence("RISK", 1.0, 1.0)))
        assertEquals(67, p.first { it.key == "FINANCE" }.percent)
        assertNull(p.first { it.key == "RISK" }.percent)
        assertEquals(10, p.size)
    }

    @Test fun revisionQuizUsesWrongAnswers() {
        val all = Assets.repo.questionsOfLevel(1)
        val wrong = setOf(all.first { it.isObjective }.id)
        val r = Exams.revisionQuiz(all, wrong, 5, 3)
        assertTrue(r.first().id in wrong)
    }
}

class SimulationTest {
    private val sim = Assets.repo.simulation("sim_sponsorship")!!

    @Test fun deterministicAndBounded() {
        val a = SimulationEngine.replay(sim, "1,0,0")
        val b = SimulationEngine.replay(sim, "1,0,0")
        assertEquals(a, b)
        assertTrue(a.ended(sim))
        assertEquals(a.maxQuality, a.steps.size * 2)
        val bad = SimulationEngine.replay(sim, "0,0")
        assertTrue(bad.metrics.getValue("trust") in 0..100)
        assertTrue(bad.decisionQuality < a.decisionQuality)
        assertEquals("1,0,0", SimulationEngine.path(a))
    }

    @Test fun everySimulationCanFinish() {
        Assets.repo.simulations.forEach { s ->
            var st = SimulationEngine.start(s)
            var guard = 0
            while (!st.ended(s) && guard++ < 20) st = SimulationEngine.choose(s, st, 0)
            assertTrue("${s.id} must end", st.ended(s))
        }
    }
}

class CalculatorTest {
    private fun run(id: String, vararg kv: Pair<String, String>) = Calculators.run(Calculators.byId(id)!!, kv.toMap())

    @Test fun profitAndMargins() {
        val r = run("profit", "revenue" to "200000", "direct" to "16000", "opex" to "100000", "tax" to "0")
        assertNull(r.error)
        assertEquals("₹84,000", r.lines.first { it.label == "Operating profit" }.value)
        assertEquals("42.0%", r.lines.first { it.label == "Operating margin" }.value)
    }

    @Test fun breakEvenAndImpossibleCase() {
        assertEquals("45", run("breakeven", "fixed" to "20000", "price" to "500", "variable" to "50").lines.first { it.emphasis }.value)
        assertNotNull(run("breakeven", "fixed" to "20000", "price" to "50", "variable" to "60").error)
    }

    @Test fun validation() {
        assertNotNull(run("cac", "spend" to "-5", "customers" to "10").error)
        assertNotNull(run("cac", "spend" to "5000", "customers" to "0").error)
        assertNotNull(run("cac", "spend" to "abc", "customers" to "10").error)
        assertEquals("₹500", run("cac", "spend" to "₹30,000", "customers" to "60").lines.single().value)
    }

    @Test fun subscriptionLtvAndRunway() {
        assertEquals("₹3,582", run("ltv_sub", "fee" to "199", "margin" to "90", "churn" to "5").lines.first { it.emphasis }.value)
        assertEquals("4.0 months", run("runway", "cash" to "120000", "costs" to "50000", "income" to "20000").lines.first { it.emphasis }.value)
        assertEquals("Not burning cash", run("runway", "cash" to "1", "costs" to "10", "income" to "20").lines.first { it.emphasis }.value)
    }

    @Test fun indianGrouping() {
        assertEquals("₹12,34,567", Fmt.inr(1234567.0))
        assertEquals("−₹500", Fmt.inr(-500.0))
        assertEquals("₹999", Fmt.inr(999.0))
    }

    @Test fun allCalculatorsRunWithSampleInputs() {
        Calculators.all.forEach { c ->
            val r = Calculators.run(c, c.inputs.associate { it.key to it.default.ifBlank { "10" } })
            assertTrue("${c.id}: ${r.error}", r.error == null || c.id == "conversion" || c.id == "breakeven" || c.id == "pricing")
        }
    }
}

class AuditTest {
    private val script = Assets.repo.audit

    @Test fun oneQuestionAtATimeWithFollowUp() {
        val first = AuditEngine.next(script, emptyMap()) as AuditEngine.Step.Ask
        assertEquals("activities", first.q.id)
        assertFalse(first.isFollowUp)
        val short = mapOf("activities" to AuditAnswer("videos"))
        val again = AuditEngine.next(script, short) as AuditEngine.Step.Ask
        assertTrue(again.isFollowUp)
        val full = mapOf("activities" to AuditAnswer("videos", "I made two videos last week, 6 hours each"))
        assertEquals("content_exp", (AuditEngine.next(script, full) as AuditEngine.Step.Ask).q.id)
    }

    @Test fun validationAndReport() {
        val num = script.questions.first { it.type == "number" }
        assertNotNull(AuditEngine.validate(num, "lots"))
        assertNull(AuditEngine.validate(num, "1,200"))
        val answers = script.questions.associate { q ->
            q.id to AuditAnswer(when (q.type) { "number" -> "1500"; "scale" -> "2"; "choice" -> q.options.last(); "multi" -> q.options.first(); else -> "a detailed answer with enough words to pass the minimum length check easily" })
        }
        assertTrue(AuditEngine.next(script, answers) is AuditEngine.Step.Done)
        val report = AuditEngine.report(answers, "2026-12-04")
        (1..10).forEach { assertTrue("section $it", report.contains("## $it.")) }
        assertTrue(report.contains("Rule:"))
    }
}

class SearchTest {
    @Test fun rankingAndPrefix() {
        val idx = SearchIndex(listOf(
            SearchDoc("Concepts", "Cash flow", "a", "money moving in and out", 5),
            SearchDoc("Lessons", "Revenue is not profit", "b", "cash flow timing matters for profit"),
            SearchDoc("Notes", "Shopping", "c", "milk eggs"),
        ))
        val hits = idx.search("cash flo")
        assertEquals(listOf("a", "b"), hits.map { it.doc.route })
        assertTrue(idx.search("profit cash").single().doc.route == "b")
        assertTrue(idx.search("").isEmpty())
    }

    @Test fun contentSearchFindsRequiredTerms() {
        val repo = Assets.repo
        val docs = repo.glossary.map { SearchDoc("Concepts", it.term, it.id, it.def + " " + it.explain) } +
            (1..10).flatMap { ch -> repo.chapter(1, ch)!!.lessons.map { l -> SearchDoc("Lessons", l.title, l.key, l.sections.joinToString(" ") { it.body }) } }
        val idx = SearchIndex(docs)
        listOf("revenue", "profit", "cash flow", "CAC", "LTV", "market demand", "product-market fit", "branding", "positioning",
            "marketing", "consumer psychology", "business strategy").forEach { assertTrue("search $it", idx.search(it).isNotEmpty()) }
    }
}

class MigrationSchemaTest {
    /** Compares hand-written migration SQL with the schema Room generated for version 2. */
    @Test fun migrationMatchesRoomSchema() {
        val dir = File(System.getProperty("schemaDir") ?: "schemas", "com.rithik.academy.data.AcademyDb")
        val f = File(dir, "2.json")
        assertTrue("Room schema not exported at ${f.absolutePath}", f.exists())
        val entities = JSONObject(f.readText()).getJSONObject("database").getJSONArray("entities")
        val byName = (0 until entities.length()).map { entities.getJSONObject(it) }.associateBy { it.getString("tableName") }
        Migrations.CREATE_V2.forEach { (table, sql) ->
            val e = byName[table] ?: error("table $table not in schema")
            assertEquals("createSql for $table", e.getString("createSql").replace("\${TABLE_NAME}", table), sql)
            assertEquals("no indices expected on $table", 0, e.optJSONArray("indices")?.length() ?: 0)
        }
        fun col(table: String, name: String) = byName.getValue(table).getJSONArray("fields").let { a ->
            (0 until a.length()).map { a.getJSONObject(it) }.first { it.getString("columnName") == name }
        }
        listOf("notes" to "ref", "sessions" to "lessonKey").forEach { (t, c) ->
            val field = col(t, c)
            assertEquals("TEXT", field.getString("affinity"))
            assertFalse("$t.$c must be nullable", field.optBoolean("notNull", false))
            assertTrue(Migrations.ALTER_V2.any { it.contains("`$t`") && it.contains("`$c` TEXT") })
        }
    }
}

class DocTextTest {
    @Test fun helpers() {
        assertEquals("pdf", DocText.kindOf("a.PDF", null))
        assertEquals("epub", DocText.kindOf("b.epub", null))
        assertEquals("md", DocText.kindOf("c.md", "application/octet-stream"))
        assertEquals("other", DocText.kindOf("d.docx", null))
        assertEquals(listOf("Title", "Hello & bye"),
            DocText.stripHtml("<html><style>x{}</style><h1>Title</h1><p>Hello &amp; bye</p></html>").lines().map { it.trim() }.filter { it.isNotEmpty() })
        assertTrue(DocText.looksScanned("\u000C\u000C ", 3))
        assertFalse(DocText.looksScanned("a".repeat(500), 3))
        val pages = DocText.paginate("para one\n\n".repeat(1000), 3000)
        assertTrue(pages.size > 1 && pages.all { it.length <= 3000 })
        assertEquals(listOf("a", "b"), DocText.paginate("a\u000Cb"))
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

    @Test fun inlineSpans() {
        val s = Markdown.spans("A **bold** and *it* with `c` and [link](https://x.y) end")
        assertTrue(s.any { it is Markdown.Span.Text && it.bold && it.text == "bold" })
        assertTrue(s.any { it is Markdown.Span.Link && it.url == "https://x.y" })
        assertTrue(Markdown.spans("snake_case_word 2*3*4").none { it is Markdown.Span.Text && it.italic })
    }

    @Test fun csv() {
        assertEquals(setOf("A b", "C"), Csv.read(Csv.write(setOf("C", "A b"))))
    }
}

class BackupTest {
    @Test fun roundTripAndTamperDetection() {
        val data = """{"tables":{"notes":[{"id":1,"title":"t"}],"attempts":[]},"prefs":{}}"""
        val text = BackupFormat.wrap(data, "1.0.1", 123L)
        val ok = BackupFormat.validate(text) as BackupFormat.Check.Ok
        assertEquals(1, ok.counts["notes"])
        assertTrue(BackupFormat.validate(text.replace("\\\"t\\\"", "\\\"x\\\"")) is BackupFormat.Check.Bad)
    }

    @Test fun acceptsV1RejectsNewer() {
        val v1 = """{"format":"academy-backup","schemaVersion":1,"data":"{\"tables\":{}}","sha256":"${BackupFormat.sha256("{\"tables\":{}}")}"}"""
        assertTrue(BackupFormat.validate(v1) is BackupFormat.Check.Ok)
        val newer = """{"format":"academy-backup","schemaVersion":99,"data":"{}","sha256":"${BackupFormat.sha256("{}")}"}"""
        assertTrue((BackupFormat.validate(newer) as BackupFormat.Check.Bad).reason.contains("newer"))
        assertTrue("lesson_state" in BackupFormat.TABLES && "documents" in BackupFormat.TABLES)
    }
}
