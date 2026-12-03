package com.rithik.openseed.core.torrent

import com.rithik.openseed.core.model.Category
import com.rithik.openseed.core.model.TorrentFile

/**
 * Picks a sensible default set of files. archive.org torrents contain every derivative format
 * (MP3 128k + 64k + OGG + M4B, PDF + EPUB + OCR text...) plus housekeeping files; nobody wants all of them.
 */
object SmartSelect {
    private val housekeeping = Regex(
        "(_meta\\.xml|_meta\\.sqlite|_files\\.xml|_reviews\\.xml|_archive\\.torrent|_abbyy\\.gz|_djvu\\.xml|_djvu\\.txt|_scandata\\.xml|_chocr\\.html\\.gz|_hocr\\.html|_hocr_pageindex\\.json\\.gz|_hocr_searchtext\\.txt\\.gz|_page_numbers\\.json|_jp2\\.zip|__ia_thumb\\.jpg|\\.torrent)$",
        RegexOption.IGNORE_CASE,
    )

    private val preferences: Map<Category, List<String>> = mapOf(
        Category.AUDIOBOOKS to listOf("m4b", "mp3", "ogg", "opus", "flac"),
        Category.BOOKS to listOf("epub", "pdf", "mobi", "azw3", "txt"),
        Category.MOVIES to listOf("mp4", "mkv", "m4v", "webm", "ogv", "avi", "mpeg", "mpg"),
        Category.TV to listOf("mp4", "mkv", "m4v", "webm", "ogv", "avi", "mpeg", "mpg"),
        Category.DOCUMENTARIES to listOf("mp4", "mkv", "m4v", "webm", "ogv", "avi", "mpeg", "mpg"),
        Category.MUSIC to listOf("flac", "mp3", "ogg", "opus", "m4a"),
    )

    fun isHousekeeping(path: String): Boolean = housekeeping.containsMatchIn(path)

    /** Returns null when everything should be selected (the normal case for non-archive torrents). */
    fun defaultSelection(files: List<TorrentFile>, category: Category?): Set<Int>? {
        if (files.size <= 1) return null
        val useful = files.indices.filter { !isHousekeeping(files[it].path) }
        val prefs = category?.let { preferences[it] }
        if (prefs == null) return if (useful.size == files.size) null else useful.toSet()

        val byExt = useful.groupBy { FileSafety.ext(files[it].path) }
        val ext = prefs.firstOrNull { (byExt[it]?.size ?: 0) > 0 } ?: return useful.toSet().takeIf { it.size < files.size }
        var chosen = byExt.getValue(ext)
        // LibriVox-style duplicates: "*_64kb.mp3" next to full-quality "*.mp3" -> keep the full-quality set.
        val low = chosen.filter { Regex("_(32|48|64)kb\\.", RegexOption.IGNORE_CASE).containsMatchIn(files[it].path) }
        if (low.isNotEmpty() && low.size < chosen.size) chosen = chosen - low.toSet()
        // Keep small companions (cover art, subtitles) that belong with the media.
        val companions = useful.filter { FileSafety.ext(files[it].path) in setOf("srt", "vtt", "cue", "nfo") }
        return (chosen + companions).toSet()
    }
}
