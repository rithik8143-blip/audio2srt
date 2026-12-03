package com.rithik.openseed.core.source

import com.rithik.openseed.core.torrent.TorrentMeta
import com.rithik.openseed.core.util.Http
import com.rithik.openseed.core.util.str
import kotlinx.serialization.json.JsonObject

/**
 * archive.org torrents list the storage servers that held the item when the torrent was made. Those
 * servers move, so the listed web seeds can be dead, and the generic archive.org/download seed answers
 * with per-file redirects that libtorrent can't reuse for pieces spanning two files. The metadata API
 * tells us where the item lives now; a web seed pointing there serves every file directly.
 */
object ArchiveWebSeeds {
    fun isArchiveTorrent(meta: TorrentMeta): Boolean =
        meta.webSeeds.any { "archive.org" in it } || meta.trackers.any { "archive.org" in it }

    suspend fun current(http: Http, meta: TorrentMeta): List<String> {
        if (!isArchiveTorrent(meta)) return emptyList()
        val root = runCatching { http.getJson("https://archive.org/metadata/${meta.name}") as? JsonObject }.getOrNull() ?: return emptyList()
        val dir = root.str("dir") ?: return emptyList()          // e.g. /20/items/<identifier>
        val parent = dir.substringBeforeLast('/', "")
        if (parent.isEmpty() || !dir.endsWith("/${meta.name}")) return emptyList()
        return listOfNotNull(root.str("d1"), root.str("d2"), root.str("server"))
            .distinct()
            // Plain HTTP on purpose: libtorrent's bundled TLS can't initialise on Android, and every piece is
            // SHA-1 verified against the .torrent anyway, so integrity doesn't depend on the transport.
            .map { host -> "http://$host$parent/" }
    }
}
