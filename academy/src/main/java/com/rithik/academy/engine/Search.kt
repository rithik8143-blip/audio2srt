package com.rithik.academy.engine

/** A small offline full-text index. Pure Kotlin, unit-tested. */
data class SearchDoc(val kind: String, val title: String, val route: String, val text: String, val boost: Int = 0)
data class SearchHit(val doc: SearchDoc, val score: Int, val snippet: String)

class SearchIndex(private val docs: List<SearchDoc>) {
    private val tokenRe = Regex("[\\p{L}\\p{N}]+")
    private fun tokens(s: String) = tokenRe.findAll(s.lowercase()).map { it.value }.filter { it.length > 1 }.toList()

    private val index: Map<String, Set<Int>> = HashMap<String, MutableSet<Int>>().also { map ->
        docs.forEachIndexed { i, d -> (tokens(d.title) + tokens(d.text)).forEach { map.getOrPut(it) { HashSet() }.add(i) } }
    }

    /** All query words must appear (prefix match allowed for the last word). Title matches rank higher. */
    fun search(query: String, limit: Int = 50): List<SearchHit> {
        val q = tokens(query)
        if (q.isEmpty()) return emptyList()
        val sets = q.mapIndexed { i, t ->
            if (i == q.lastIndex) index.filterKeys { it.startsWith(t) }.values.flatten().toSet() else index[t] ?: emptySet()
        }
        val ids = sets.reduce { a, b -> a intersect b }
        return ids.map { i ->
            val d = docs[i]
            val title = d.title.lowercase()
            val score = q.sumOf { t -> (if (title.contains(t)) 10 else 0) + countOf(d.text.lowercase(), t).coerceAtMost(5) } + d.boost
            SearchHit(d, score, snippet(d.text, q.first()))
        }.sortedWith(compareByDescending<SearchHit> { it.score }.thenBy { it.doc.title }).take(limit)
    }

    private fun countOf(text: String, t: String): Int {
        var c = 0; var i = text.indexOf(t)
        while (i >= 0) { c++; i = text.indexOf(t, i + t.length) }
        return c
    }

    private fun snippet(text: String, t: String): String {
        val flat = text.replace(Regex("[#*_`>|]"), " ").replace(Regex("\\s+"), " ")
        val i = flat.lowercase().indexOf(t)
        if (i < 0) return flat.take(140)
        val s = (i - 60).coerceAtLeast(0)
        return (if (s > 0) "…" else "") + flat.substring(s, (i + 100).coerceAtMost(flat.length)) + if (i + 100 < flat.length) "…" else ""
    }

    val size get() = docs.size
}
