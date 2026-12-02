package com.rithik.openseed.core.search

import com.rithik.openseed.core.model.Category

/**
 * Understands natural queries like "atomic habits audiobook", "pride and prejudice by austen",
 * "metropolis 1927 movie", "sherlock holmes hindi" and splits them into search terms and hints.
 */
data class ParsedQuery(
    val raw: String,
    /** Words to match against titles (category/language/year words removed). */
    val text: String,
    val creator: String? = null,
    val category: Category? = null,
    val language: String? = null,
    val year: Int? = null,
    val resolution: String? = null,
) {
    val tokens: List<String> get() = TextMatch.tokens(text)
    val isEmpty: Boolean get() = text.isBlank() && creator.isNullOrBlank()
}

object QueryParser {
    private val categoryWords: Map<String, Category> = buildMap {
        listOf("audiobook", "audiobooks", "audio book", "librivox", "narrated", "audiolibro", "horbuch").forEach { put(it, Category.AUDIOBOOKS) }
        listOf("ebook", "ebooks", "e-book", "book", "books", "epub", "pdf", "novel", "kindle", "mobi").forEach { put(it, Category.BOOKS) }
        listOf("movie", "movies", "film", "films", "feature film", "cinema").forEach { put(it, Category.MOVIES) }
        listOf("tv", "tv show", "tv series", "series", "episode", "episodes", "season", "sitcom").forEach { put(it, Category.TV) }
        listOf("album", "albums", "music", "song", "songs", "concert", "live", "mp3", "flac").forEach { put(it, Category.MUSIC) }
        listOf("documentary", "documentaries", "docu").forEach { put(it, Category.DOCUMENTARIES) }
        listOf("course", "courses", "lecture", "lectures", "dataset", "datasets", "tutorial", "paper", "papers").forEach { put(it, Category.EDUCATION) }
        listOf("linux", "iso", "distro", "software", "app", "installer", "os").forEach { put(it, Category.SOFTWARE) }
    }

    private val languages = mapOf(
        "english" to "English", "hindi" to "Hindi", "telugu" to "Telugu", "tamil" to "Tamil", "french" to "French",
        "german" to "German", "spanish" to "Spanish", "italian" to "Italian", "portuguese" to "Portuguese",
        "russian" to "Russian", "chinese" to "Chinese", "japanese" to "Japanese", "dutch" to "Dutch",
        "polish" to "Polish", "latin" to "Latin", "greek" to "Greek", "arabic" to "Arabic", "bengali" to "Bengali",
        "urdu" to "Urdu", "kannada" to "Kannada", "malayalam" to "Malayalam", "marathi" to "Marathi",
    )

    private val notNames = setOf("me", "you", "him", "her", "us", "them", "night", "day", "the sea", "the way", "myself")

    private val resolutionRe = Regex("\\b(2160p|4k|1080p|720p|480p|360p)\\b", RegexOption.IGNORE_CASE)
    private val yearRe = Regex("\\b(1[5-9]\\d\\d|20\\d\\d)\\b")
    private val byRe = Regex("\\b(?:by|author|director|artist|narrated by|read by)\\s*:?\\s+(.+)$", RegexOption.IGNORE_CASE)
    private val fieldRe = Regex("\\b(author|creator|director|artist|narrator):\\s*(\"[^\"]+\"|\\S+)", RegexOption.IGNORE_CASE)

    fun parse(raw: String): ParsedQuery {
        var text = " " + raw.trim() + " "
        var creator: String? = null
        var category: Category? = null
        var language: String? = null
        var year: Int? = null
        var resolution: String? = null

        fieldRe.find(text)?.let { m ->
            creator = m.groupValues[2].trim('"')
            text = text.replace(m.value, " ")
        }
        if (creator == null) {
            byRe.find(text.trim())?.let { m ->
                val candidate = m.groupValues[1].trim()
                // Only treat "by X" as a creator when something remains to search for, or X is a name.
                val before = text.trim().substring(0, m.range.first).trim()
                val looksLikeName = candidate.length >= 3 && candidate.lowercase() !in notNames && candidate.split(' ').size <= 4
                if (looksLikeName) {
                    creator = candidate
                    text = " $before "
                }
            }
        }
        resolutionRe.find(text)?.let { m ->
            resolution = m.value.lowercase().let { if (it == "4k") "2160p" else it }
            text = text.replace(m.value, " ")
        }
        // Multi-word category phrases first, then single words.
        val lower = text.lowercase()
        val phrase = categoryWords.keys.filter { it.contains(' ') }.firstOrNull { lower.contains(" $it ") }
        if (phrase != null) {
            category = categoryWords[phrase]
            text = text.replace(Regex("(?i)\\b" + Regex.escape(phrase) + "\\b"), " ")
        }
        val words = text.trim().split(Regex("\\s+")).filter { it.isNotEmpty() }
        val kept = mutableListOf<String>()
        for (w in words) {
            val lw = w.lowercase().trim(',', '.', ';')
            val cat = categoryWords[lw]
            when {
                cat != null && category == null && words.size > 1 -> category = cat
                cat != null && category == cat && words.size > 1 -> Unit
                languages.containsKey(lw) && language == null && words.size > 1 -> language = languages[lw]
                else -> kept += w
            }
        }
        var remaining = kept.joinToString(" ")
        val y = yearRe.findAll(remaining).lastOrNull()
        if (y != null && remaining.split(' ').size > 1) {
            year = y.value.toInt()
            remaining = remaining.removeRange(y.range).trim()
        }
        return ParsedQuery(
            raw = raw.trim(),
            text = remaining.replace(Regex("\\s+"), " ").trim(),
            creator = creator?.trim()?.takeIf { it.isNotEmpty() },
            category = category,
            language = language,
            year = year,
            resolution = resolution,
        )
    }
}
