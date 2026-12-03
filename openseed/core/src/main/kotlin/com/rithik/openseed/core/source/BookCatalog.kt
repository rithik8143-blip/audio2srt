package com.rithik.openseed.core.source

import com.rithik.openseed.core.util.Http
import com.rithik.openseed.core.util.arr
import com.rithik.openseed.core.util.long
import com.rithik.openseed.core.util.str
import com.rithik.openseed.core.util.strList
import com.rithik.openseed.core.util.urlEncode
import kotlinx.serialization.json.JsonObject

/** A book/work that exists, with where it can be legally read, borrowed or bought. Not a torrent. */
data class CatalogEntry(
    val title: String,
    val authors: List<String>,
    val year: Int?,
    val coverUrl: String?,
    val editionCount: Int,
    val access: Access,
    val pageUrl: String,
    /** archive.org identifier when the full text is public (free download / torrent available). */
    val freeArchiveId: String?,
    val links: List<StoreLink>,
) {
    enum class Access(val label: String) {
        PUBLIC("Free & legal download"),
        BORROWABLE("Borrow free from Open Library"),
        PREVIEW("Preview / print-disabled access"),
        COMMERCIAL("Available to buy"),
    }
}

data class StoreLink(val label: String, val url: String)

/**
 * Open Library catalog lookup (official JSON search API). Used so commercial authors and titles are
 * shown with legal ways to get them instead of "nothing found".
 */
class BookCatalog(private val http: Http) {
    suspend fun search(query: String, limit: Int = 8): List<CatalogEntry> {
        val q = query.trim()
        if (q.length < 2) return emptyList()
        val fields = "key,title,author_name,first_publish_year,cover_i,ebook_access,ia,edition_count"
        val root = http.getJson("https://openlibrary.org/search.json?q=${q.urlEncode()}&fields=$fields&limit=${limit * 2}") as? JsonObject
            ?: return emptyList()
        return root.arr("docs").orEmpty().mapNotNull { it as? JsonObject }.mapNotNull { d ->
            val title = d.str("title") ?: return@mapNotNull null
            val key = d.str("key") ?: return@mapNotNull null
            val authors = d.strList("author_name")
            val access = when (d.str("ebook_access")) {
                "public" -> CatalogEntry.Access.PUBLIC
                "borrowable" -> CatalogEntry.Access.BORROWABLE
                "printdisabled" -> CatalogEntry.Access.PREVIEW
                else -> CatalogEntry.Access.COMMERCIAL
            }
            val ia = d.strList("ia").firstOrNull()
            val page = "https://openlibrary.org$key"
            CatalogEntry(
                title = title,
                authors = authors.take(3),
                year = d.long("first_publish_year")?.toInt(),
                coverUrl = d.long("cover_i")?.let { "https://covers.openlibrary.org/b/id/$it-M.jpg" },
                editionCount = d.long("edition_count")?.toInt() ?: 1,
                access = access,
                pageUrl = page,
                freeArchiveId = ia.takeIf { access == CatalogEntry.Access.PUBLIC },
                links = linksFor(title, authors.firstOrNull(), access, page, ia),
            )
        }.distinctBy { it.title.lowercase() + "|" + it.authors.firstOrNull()?.lowercase() }.take(limit)
    }

    companion object {
        fun linksFor(title: String, author: String?, access: CatalogEntry.Access, page: String, ia: String?): List<StoreLink> {
            val q = listOfNotNull(title, author).joinToString(" ").urlEncode()
            return buildList {
                if (access == CatalogEntry.Access.PUBLIC && ia != null) add(StoreLink("Free download", "https://archive.org/details/$ia"))
                if (access == CatalogEntry.Access.BORROWABLE) add(StoreLink("Borrow free", page))
                add(StoreLink("Open Library", page))
                add(StoreLink("Google Play Books", "https://play.google.com/store/search?q=$q&c=books"))
                add(StoreLink("Amazon / Kindle", "https://www.amazon.com/s?k=$q"))
                add(StoreLink("Audiobook (Audible)", "https://www.audible.com/search?keywords=$q"))
            }
        }

        /** Generic "find it legally" links for any query (films, series, music, books). */
        fun legalFinders(query: String): List<StoreLink> {
            val q = query.trim().urlEncode()
            return listOf(
                StoreLink("JustWatch (movies & series)", "https://www.justwatch.com/in/search?q=$q"),
                StoreLink("Google Play Books", "https://play.google.com/store/search?q=$q&c=books"),
                StoreLink("Audible (audiobooks)", "https://www.audible.com/search?keywords=$q"),
                StoreLink("Spotify (music & podcasts)", "https://open.spotify.com/search/$q"),
                StoreLink("Open Library (borrow books)", "https://openlibrary.org/search?q=$q"),
            )
        }
    }
}
