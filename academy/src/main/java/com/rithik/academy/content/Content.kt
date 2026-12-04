package com.rithik.academy.content

import com.rithik.academy.text.Markdown
import com.rithik.academy.text.MdSection
import org.json.JSONArray
import org.json.JSONObject

/** Read-only educational content bundled in assets/content. Pure Kotlin + org.json, unit-tested. */

data class Lesson(
    val key: String,           // "1.3.2" = level 1, chapter 3, lesson 2
    val level: Int,
    val chapter: Int,
    val no: Int,
    val title: String,
    val minutes: Int,
    val sections: List<MdSection>,
) {
    val words: Int get() = sections.sumOf { it.body.split(Regex("\\s+")).size }
}

enum class QType { MCQ, TF, MATCH, ORDER, FILL, NUMERIC, SCENARIO, WRITTEN }

data class Question(
    val id: String,
    val type: QType,
    val level: Int,
    val chapter: Int,
    val lesson: Int,
    val difficulty: Int,
    val competency: String,
    val objective: String,
    val prompt: String,
    val explanation: String,
    val options: List<String> = emptyList(),   // MCQ / SCENARIO
    val answerIndex: Int = -1,                  // MCQ / SCENARIO
    val answerBool: Boolean = false,            // TF
    val pairs: List<Pair<String, String>> = emptyList(), // MATCH
    val items: List<String> = emptyList(),      // ORDER (correct order)
    val accept: List<String> = emptyList(),     // FILL
    val answerNumber: Double = 0.0,             // NUMERIC
    val tolerance: Double = 0.0,
    val keywords: List<String> = emptyList(),   // WRITTEN
    val rubric: List<String> = emptyList(),
    val model: String = "",
) {
    val lessonKey: String get() = "$level.$chapter.$lesson"
    val isObjective: Boolean get() = type != QType.WRITTEN
}

data class SocraticNode(val id: String, val question: String, val hints: List<String>, val perspectives: String, val next: List<Pair<String, String>>)
data class SocraticTree(val title: String, val start: String, val nodes: Map<String, SocraticNode>)

data class CaseQuestion(val q: String, val model: String)
data class CaseStudy(val title: String, val company: String, val body: String, val questions: List<CaseQuestion>, val sources: String)

data class Assignment(val title: String, val task: String, val rubric: List<String>, val model: String)

/** One of the 10 standalone Socratic questions per chapter (progressively harder). */
data class InquiryQuestion(val q: String, val angle: String, val hint: String)

/** Critical-thinking exercise. `skills` are drawn from [ContentAudit.THINKING_SKILLS]. */
data class Practice(val title: String, val skills: List<String>, val task: String, val model: String)

data class ChapterContent(
    val level: Int,
    val chapter: Int,
    val lessons: List<Lesson>,
    val questions: List<Question>,
    val socratic: SocraticTree,
    val cases: List<CaseStudy>,
    val assignments: List<Assignment>,
    val simulationId: String,
    val conceptIds: List<String>,
    val intro: String = "",
    val objectives: List<String> = emptyList(),
    val inquiry: List<InquiryQuestion> = emptyList(),
    val practice: List<Practice> = emptyList(),
) {
    val case: CaseStudy get() = cases.first()
    val assignment: Assignment get() = assignments.first()
}

data class Concept(
    val id: String, val term: String, val ref: String?, val def: String, val explain: String,
    val simple: String, val example: String, val apply: String, val related: List<String>,
)

data class SimChoice(val label: String, val quality: Int, val effects: Map<String, Int>, val to: String, val feedback: String)
data class SimNode(val id: String, val text: String, val choices: List<SimChoice>, val end: Boolean, val lessons: List<String>)
data class Simulation(
    val id: String, val title: String, val chapters: List<String>, val difficulty: Int, val intro: String,
    val metrics: Map<String, Int>, val start: String, val nodes: Map<String, SimNode>,
)

data class Template(val id: String, val title: String, val section: String, val body: String)

data class AuditQuestion(
    val id: String, val type: String, val area: String, val q: String, val options: List<String>,
    val minWords: Int, val followUp: String?, val min: Double?, val max: Double?,
)
data class AuditScript(val intro: String, val questions: List<AuditQuestion>)

data class Resource(
    val id: String, val name: String, val author: String, val publisher: String, val url: String,
    val format: String, val license: String, val chapters: List<String>, val note: String,
)

object ContentParser {
    private fun JSONArray.strings(): List<String> = (0 until length()).map { getString(it) }
    private fun JSONObject.strs(name: String): List<String> = optJSONArray(name)?.strings() ?: emptyList()

    /** Lesson file: blocks starting with "=== LESSON n | Title | minutes", sections as "## " headings. */
    fun lessons(level: Int, chapter: Int, md: String): List<Lesson> {
        val blocks = md.replace("\r\n", "\n").split(Regex("^=== LESSON ", RegexOption.MULTILINE)).drop(1)
        return blocks.map { b ->
            val head = b.substringBefore('\n').split('|').map { it.trim() }
            val no = head.getOrNull(0)?.toIntOrNull() ?: 1
            Lesson("$level.$chapter.$no", level, chapter, no, head.getOrElse(1) { "Lesson $no" },
                head.getOrNull(2)?.toIntOrNull() ?: 25, Markdown.sections(b.substringAfter('\n')))
        }
    }

    fun question(o: JSONObject, level: Int, chapter: Int): Question {
        val type = QType.valueOf(o.getString("type").uppercase())
        return Question(
            id = o.getString("id"), type = type, level = level, chapter = chapter,
            lesson = o.optInt("lesson", 1), difficulty = o.optInt("difficulty", 1),
            competency = o.optString("competency", "PROBLEM_SOLVING"), objective = o.optString("objective"),
            prompt = o.getString("prompt"), explanation = o.optString("explanation"),
            options = o.strs("options"),
            answerIndex = if (type == QType.MCQ || type == QType.SCENARIO) o.getInt("answer") else -1,
            answerBool = if (type == QType.TF) o.getBoolean("answer") else false,
            pairs = o.optJSONArray("pairs")?.let { a -> (0 until a.length()).map { a.getJSONArray(it).let { p -> p.getString(0) to p.getString(1) } } } ?: emptyList(),
            items = o.strs("items"),
            accept = o.strs("accept"),
            answerNumber = if (type == QType.NUMERIC) o.getDouble("answer") else 0.0,
            tolerance = o.optDouble("tolerance", 0.0),
            keywords = o.strs("keywords"), rubric = o.strs("rubric"), model = o.optString("model"),
        )
    }

    fun chapter(level: Int, chapter: Int, md: String, json: String): ChapterContent {
        val o = JSONObject(json)
        val qs = o.getJSONArray("questions").let { a -> (0 until a.length()).map { question(a.getJSONObject(it), level, chapter) } }
        val s = o.getJSONObject("socratic")
        val nodesObj = s.getJSONObject("nodes")
        val nodes = nodesObj.keys().asSequence().associateWith { k ->
            val n = nodesObj.getJSONObject(k)
            SocraticNode(k, n.getString("question"), n.strs("hints"), n.optString("perspectives"),
                n.optJSONArray("next")?.let { a -> (0 until a.length()).map { a.getJSONObject(it).let { x -> x.getString("label") to x.getString("to") } } } ?: emptyList())
        }
        fun case(c: JSONObject) = CaseStudy(c.getString("title"), c.optString("company"), c.getString("body"),
            c.getJSONArray("questions").let { q -> (0 until q.length()).map { q.getJSONObject(it).let { x -> CaseQuestion(x.getString("q"), x.getString("model")) } } },
            c.optString("sources"))
        fun assignment(a: JSONObject) = Assignment(a.getString("title"), a.getString("task"), a.strs("rubric"), a.optString("model"))
        fun objs(name: String): List<JSONObject> = o.optJSONArray(name)?.let { a -> (0 until a.length()).map { a.getJSONObject(it) } } ?: emptyList()
        // "case"/"assignment" (single, original format) are read first, then any in "cases"/"assignments".
        val cases = listOfNotNull(o.optJSONObject("case")?.let(::case)) + objs("cases").map(::case)
        val assignments = listOfNotNull(o.optJSONObject("assignment")?.let(::assignment)) + objs("assignments").map(::assignment)
        return ChapterContent(
            level, chapter, lessons(level, chapter, md), qs,
            SocraticTree(s.optString("title"), s.getString("start"), nodes),
            cases, assignments,
            o.optString("simulation"), o.strs("concepts"),
            intro = o.optString("intro"), objectives = o.strs("objectives"),
            inquiry = objs("inquiry").map { InquiryQuestion(it.getString("q"), it.optString("angle"), it.optString("hint")) },
            practice = objs("practice").map { Practice(it.getString("title"), it.strs("skills"), it.getString("task"), it.optString("model")) },
        )
    }

    fun glossary(json: String): List<Concept> = JSONArray(json).let { arr ->
        (0 until arr.length()).map { arr.getJSONObject(it) }.map {
            Concept(it.getString("id"), it.getString("term"), it.optString("ref").ifBlank { null }, it.getString("def"),
                it.getString("explain"), it.getString("simple"), it.getString("example"), it.getString("apply"), it.strs("related"))
        }
    }

    fun simulations(json: String): List<Simulation> = JSONArray(json).let { arr ->
        (0 until arr.length()).map { arr.getJSONObject(it) }.map { s ->
            val m = s.getJSONObject("metrics")
            val nodesObj = s.getJSONObject("nodes")
            Simulation(
                s.getString("id"), s.getString("title"), s.strs("chapters"), s.optInt("difficulty", 1), s.getString("intro"),
                m.keys().asSequence().associateWith { m.getInt(it) }, s.getString("start"),
                nodesObj.keys().asSequence().associateWith { k ->
                    val n = nodesObj.getJSONObject(k)
                    SimNode(k, n.getString("text"),
                        n.optJSONArray("choices")?.let { a -> (0 until a.length()).map { a.getJSONObject(it) }.map { c ->
                            val e = c.optJSONObject("effects") ?: JSONObject()
                            SimChoice(c.getString("label"), c.optInt("quality", 1), e.keys().asSequence().associateWith { e.getInt(it) },
                                c.getString("to"), c.optString("feedback"))
                        } } ?: emptyList(),
                        n.optBoolean("end", false), n.strs("lessons"))
                },
            )
        }
    }

    fun templates(json: String): List<Template> = JSONArray(json).let { a ->
        (0 until a.length()).map { a.getJSONObject(it) }.map { Template(it.getString("id"), it.getString("title"), it.getString("section"), it.getString("body")) }
    }

    fun audit(json: String): AuditScript {
        val o = JSONObject(json)
        val qs = o.getJSONArray("questions")
        return AuditScript(o.getString("intro"), (0 until qs.length()).map { qs.getJSONObject(it) }.map {
            AuditQuestion(it.getString("id"), it.getString("type"), it.getString("area"), it.getString("q"), it.strs("options"),
                it.optInt("minWords", 0), it.optString("followUp").ifBlank { null },
                if (it.has("min")) it.getDouble("min") else null, if (it.has("max")) it.getDouble("max") else null)
        })
    }

    fun resources(json: String): List<Resource> = JSONArray(json).let { a ->
        (0 until a.length()).map { a.getJSONObject(it) }.map {
            Resource(it.getString("id"), it.getString("name"), it.getString("author"), it.getString("publisher"), it.getString("url"),
                it.getString("format"), it.getString("license"), it.strs("chapters"), it.optString("note"))
        }
    }
}

/** Loads and caches content. `read` abstracts the asset source so the same code runs in JVM tests. */
class ContentRepository(private val read: (String) -> String?) {
    private val chapters = HashMap<Pair<Int, Int>, ChapterContent?>()

    val glossary: List<Concept> by lazy { read("content/glossary.json")?.let { ContentParser.glossary(it) } ?: emptyList() }
    val glossaryById: Map<String, Concept> by lazy { glossary.associateBy { it.id } }
    val simulations: List<Simulation> by lazy { read("content/simulations.json")?.let { ContentParser.simulations(it) } ?: emptyList() }
    val templates: List<Template> by lazy { read("content/templates.json")?.let { ContentParser.templates(it) } ?: emptyList() }
    val audit: AuditScript by lazy { ContentParser.audit(read("content/audit.json") ?: error("audit.json missing")) }
    val resources: List<Resource> by lazy { read("content/resources.json")?.let { ContentParser.resources(it) } ?: emptyList() }

    /** Null when a chapter's content pack is not written yet (honest "outline only" state). */
    @Synchronized
    fun chapter(level: Int, chapter: Int): ChapterContent? = chapters.getOrPut(level to chapter) {
        val base = "content/level%02d/ch%02d".format(level, chapter)
        val md = read("$base.md") ?: return@getOrPut null
        val json = read("$base.json") ?: return@getOrPut null
        ContentParser.chapter(level, chapter, md, json)
    }

    fun hasContent(level: Int, chapter: Int) = chapter(level, chapter) != null
    fun lesson(key: String): Lesson? {
        val p = key.split('.').mapNotNull { it.toIntOrNull() }
        if (p.size != 3) return null
        return chapter(p[0], p[1])?.lessons?.firstOrNull { it.no == p[2] }
    }
    fun questionsOfLevel(level: Int): List<Question> = (1..10).flatMap { chapter(level, it)?.questions ?: emptyList() }
    fun simulation(id: String) = simulations.firstOrNull { it.id == id }
}
