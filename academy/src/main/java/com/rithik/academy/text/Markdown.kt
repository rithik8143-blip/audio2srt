package com.rithik.academy.text

/** Minimal Markdown block model, enough for lessons, reports and chat answers. Pure Kotlin, unit-tested. */
sealed class MdBlock {
    data class Heading(val level: Int, val text: String) : MdBlock()
    data class Paragraph(val text: String) : MdBlock()
    data class Bullet(val text: String, val indent: Int, val number: String? = null) : MdBlock()
    data class Quote(val text: String) : MdBlock()
    data class Code(val text: String) : MdBlock()
    data class Table(val header: List<String>, val rows: List<List<String>>) : MdBlock()
    object Rule : MdBlock()
}

data class MdSection(val title: String, val body: String)

object Markdown {
    private val numbered = Regex("^(\\s*)(\\d+)[.)]\\s+(.*)$")
    private val bullet = Regex("^(\\s*)[-*+•]\\s+(.*)$")
    private val heading = Regex("^(#{1,6})\\s+(.*)$")
    private val tableSep = Regex("^\\s*\\|?\\s*:?-{2,}:?\\s*(\\|\\s*:?-{2,}:?\\s*)*\\|?\\s*$")

    fun parse(md: String): List<MdBlock> {
        val out = ArrayList<MdBlock>()
        val lines = md.replace("\r\n", "\n").split("\n")
        var i = 0
        val para = StringBuilder()
        fun flush() { if (para.isNotBlank()) out += MdBlock.Paragraph(para.toString().trim()); para.clear() }
        while (i < lines.size) {
            val line = lines[i]
            val t = line.trim()
            when {
                t.startsWith("```") -> {
                    flush()
                    val code = StringBuilder()
                    i++
                    while (i < lines.size && !lines[i].trim().startsWith("```")) { code.appendLine(lines[i]); i++ }
                    out += MdBlock.Code(code.toString().trimEnd())
                }
                t.isEmpty() -> flush()
                heading.matches(t) -> { flush(); heading.find(t)!!.let { out += MdBlock.Heading(it.groupValues[1].length, it.groupValues[2].trim().trim('#').trim()) } }
                t == "---" || t == "***" || t == "___" -> { flush(); out += MdBlock.Rule }
                t.startsWith("|") && i + 1 < lines.size && tableSep.matches(lines[i + 1]) -> {
                    flush()
                    val header = cells(t)
                    i += 2
                    val rows = ArrayList<List<String>>()
                    while (i < lines.size && lines[i].trim().startsWith("|")) { rows += cells(lines[i].trim()); i++ }
                    out += MdBlock.Table(header, rows)
                    continue
                }
                bullet.matches(line) -> { flush(); bullet.find(line)!!.let { out += MdBlock.Bullet(it.groupValues[2], it.groupValues[1].length / 2) } }
                numbered.matches(line) -> { flush(); numbered.find(line)!!.let { out += MdBlock.Bullet(it.groupValues[3], it.groupValues[1].length / 2, it.groupValues[2]) } }
                t.startsWith(">") -> { flush(); out += MdBlock.Quote(t.trimStart('>').trim()) }
                else -> { if (para.isNotEmpty()) para.append(' '); para.append(t) }
            }
            i++
        }
        flush()
        return out
    }

    private fun cells(row: String): List<String> = row.trim().removePrefix("|").removeSuffix("|").split("|").map { it.trim() }

    /** Splits a lesson into its "## " sections (text before the first heading becomes "Overview"). */
    fun sections(md: String): List<MdSection> {
        val out = ArrayList<MdSection>()
        var title = "Overview"
        val body = StringBuilder()
        var inCode = false
        for (line in md.replace("\r\n", "\n").split("\n")) {
            if (line.trim().startsWith("```")) inCode = !inCode
            if (!inCode && line.startsWith("## ")) {
                if (body.isNotBlank() || out.isNotEmpty() || title != "Overview") out += MdSection(title, body.toString().trim())
                title = line.removePrefix("## ").trim()
                body.clear()
            } else body.appendLine(line)
        }
        if (body.isNotBlank() || title != "Overview") out += MdSection(title, body.toString().trim())
        return out.filter { it.title != "Overview" || it.body.isNotBlank() }
    }

    /** Inline spans for rendering: bold, italic, code, link. */
    sealed class Span {
        data class Text(val text: String, val bold: Boolean = false, val italic: Boolean = false, val code: Boolean = false) : Span()
        data class Link(val text: String, val url: String) : Span()
    }

    private val inline = Regex("\\*\\*(.+?)\\*\\*|__(.+?)__|`([^`]+)`|\\[([^\\]]+)]\\((https?://[^)\\s]+)\\)|(?<![\\w*])\\*(?!\\s)(.+?)(?<!\\s)\\*(?!\\w)|(?<!\\w)_(?!\\s)(.+?)(?<!\\s)_(?!\\w)")

    fun spans(text: String): List<Span> {
        val out = ArrayList<Span>()
        var last = 0
        for (m in inline.findAll(text)) {
            if (m.range.first > last) out += Span.Text(text.substring(last, m.range.first))
            val g = m.groupValues
            out += when {
                g[1].isNotEmpty() -> Span.Text(g[1], bold = true)
                g[2].isNotEmpty() -> Span.Text(g[2], bold = true)
                g[3].isNotEmpty() -> Span.Text(g[3], code = true)
                g[4].isNotEmpty() -> Span.Link(g[4], g[5])
                g[6].isNotEmpty() -> Span.Text(g[6], italic = true)
                else -> Span.Text(g[7], italic = true)
            }
            last = m.range.last + 1
        }
        if (last < text.length) out += Span.Text(text.substring(last))
        return out
    }
}
