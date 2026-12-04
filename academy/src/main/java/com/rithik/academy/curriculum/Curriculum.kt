package com.rithik.academy.curriculum

import org.json.JSONObject

data class Chapter(val levelNo: Int, val no: Int, val title: String, val summary: String)

data class Level(
    val no: Int,
    val title: String,
    val summary: String,
    val prerequisites: String,
    val objectives: List<String>,
    val assessment: List<String>,
    val chapters: List<Chapter>,
)

/** The read-only curriculum skeleton shipped in assets/curriculum.json (12 levels × 10 chapters). */
class Curriculum(val levels: List<Level>) {
    fun level(no: Int): Level = levels.first { it.no == no }
    fun chapter(level: Int, chapter: Int): Chapter = level(level).chapters.first { it.no == chapter }

    /** Next chapter after (level, chapter), or null at the very end. */
    fun next(level: Int, chapter: Int): Pair<Int, Int>? = when {
        chapter < level(level).chapters.size -> level to chapter + 1
        level < levels.size -> level + 1 to 1
        else -> null
    }

    companion object {
        fun parse(json: String): Curriculum {
            val root = JSONObject(json)
            val arr = root.getJSONArray("levels")
            val levels = (0 until arr.length()).map { i ->
                val l = arr.getJSONObject(i)
                val no = l.getInt("no")
                val ch = l.getJSONArray("chapters")
                Level(
                    no = no,
                    title = l.getString("title"),
                    summary = l.getString("summary"),
                    prerequisites = l.getString("prerequisites"),
                    objectives = l.getJSONArray("objectives").let { a -> (0 until a.length()).map { a.getString(it) } },
                    assessment = l.getJSONArray("assessment").let { a -> (0 until a.length()).map { a.getString(it) } },
                    chapters = (0 until ch.length()).map { j ->
                        val c = ch.getJSONObject(j)
                        Chapter(no, j + 1, c.getString("title"), c.getString("summary"))
                    },
                )
            }
            return Curriculum(levels)
        }
    }
}
