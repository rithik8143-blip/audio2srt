package com.rithik.openseed.core.source

import com.rithik.openseed.core.util.Http
import com.rithik.openseed.core.util.urlEncode
import kotlinx.serialization.json.JsonArray
import kotlinx.serialization.json.JsonPrimitive
import java.io.File

/** Registry of all legitimate sources. Add new sources here. */
class Sources(http: Http, cacheDir: File?) {
    val archive = InternetArchiveSource(http)
    val librivox = LibriVoxSource(http, archive)
    val academic = AcademicTorrentsSource(http, cacheDir)
    val foss = FossTorrentsSource(http, cacheDir)
    val distrowatch = DistroWatchSource(http, cacheDir)

    val all: List<TorrentSource> = listOf(archive, librivox, academic, foss, distrowatch)

    fun byId(id: String): TorrentSource? = all.firstOrNull { it.info.id == id }
}

/**
 * Title identification via Wikipedia's public OpenSearch API: turns incomplete or misspelled titles
 * into canonical titles ("night of the liv" -> "Night of the Living Dead (film)"). Not a download source.
 */
class WikipediaTitles(private val http: Http) {
    data class Hit(val title: String, val kind: String?)

    suspend fun lookup(query: String, limit: Int = 5): List<Hit> {
        if (query.trim().length < 3) return emptyList()
        val url = "https://en.wikipedia.org/w/api.php?action=opensearch&namespace=0&format=json&limit=$limit&search=${query.trim().urlEncode()}"
        val arr = http.getJson(url) as? JsonArray ?: return emptyList()
        val titles = (arr.getOrNull(1) as? JsonArray)?.mapNotNull { (it as? JsonPrimitive)?.content }.orEmpty()
        return titles.filterNot { it.contains("(disambiguation)") }.map { t ->
            val m = Regex("^(.*?)\\s*\\(([^)]*)\\)$").find(t)
            if (m != null) Hit(m.groupValues[1], m.groupValues[2]) else Hit(t, null)
        }
    }
}
