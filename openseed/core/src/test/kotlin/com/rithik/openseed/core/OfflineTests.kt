package com.rithik.openseed.core

import com.rithik.openseed.core.model.Availability
import com.rithik.openseed.core.model.Category
import com.rithik.openseed.core.model.SearchFilters
import com.rithik.openseed.core.model.SortOrder
import com.rithik.openseed.core.model.TorrentFile
import com.rithik.openseed.core.model.TorrentResult
import com.rithik.openseed.core.search.QueryParser
import com.rithik.openseed.core.search.Ranker
import com.rithik.openseed.core.search.TextMatch
import com.rithik.openseed.core.source.InternetArchiveSource
import com.rithik.openseed.core.source.Rss
import com.rithik.openseed.core.torrent.FileSafety
import com.rithik.openseed.core.torrent.MagnetCheck
import com.rithik.openseed.core.torrent.MagnetLink
import com.rithik.openseed.core.torrent.SafetyIssue
import com.rithik.openseed.core.torrent.TorrentMeta
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import java.security.MessageDigest

class TextMatchTest {
    @Test fun normalizesDiacriticsAndPunctuation() {
        assertEquals("les miserables", TextMatch.normalize("Les Misérables!"))
        assertEquals("pride and prejudice", TextMatch.normalize("Pride & Prejudice"))
    }

    @Test fun levenshteinWithTranspositions() {
        assertEquals(1, TextMatch.levenshtein("prejudise", "prejudice"))
        assertEquals(1, TextMatch.levenshtein("teh", "the"))
        assertEquals(0, TextMatch.levenshtein("abc", "abc"))
    }

    @Test fun typoTolerantTitleMatch() {
        assertTrue(TextMatch.titleSimilarity("pride and prejudise", "Pride and Prejudice") > 0.75)
        assertTrue(TextMatch.titleSimilarity("sherlok holmes", "The Adventures of Sherlock Holmes") > 0.5)
        assertTrue(TextMatch.titleSimilarity("metropolis", "Pride and Prejudice") < 0.2)
    }

    @Test fun incompleteTitleMatch() {
        assertTrue(TextMatch.titleSimilarity("night of the liv", "Night of the Living Dead") > 0.7)
    }

    @Test fun exactBeatsPartial() {
        val exact = TextMatch.titleSimilarity("dracula", "Dracula")
        val partial = TextMatch.titleSimilarity("dracula", "Dracula's Guest and Other Weird Stories")
        assertTrue(exact > partial)
    }

    @Test fun titleCoreDropsEditionNoise() {
        assertEquals(TextMatch.titleCore("Pride and Prejudice (version 3)"), TextMatch.titleCore("Pride and Prejudice"))
        assertEquals(TextMatch.titleCore("Pride and Prejudice (Dramatic Reading)"), TextMatch.titleCore("PRIDE & PREJUDICE"))
    }
}

class QueryParserTest {
    @Test fun detectsCategoryWord() {
        val q = QueryParser.parse("Atomic Habits audiobook")
        assertEquals(Category.AUDIOBOOKS, q.category)
        assertEquals("Atomic Habits", q.text)
    }

    @Test fun detectsCreator() {
        val q = QueryParser.parse("pride and prejudice by jane austen")
        assertEquals("jane austen", q.creator)
        assertEquals("pride and prejudice", q.text)
    }

    @Test fun ignoresByInsideTitle() {
        val q = QueryParser.parse("stand by me")
        assertNull(q.creator)
    }

    @Test fun detectsYearLanguageResolution() {
        val q = QueryParser.parse("metropolis 1927 german 1080p movie")
        assertEquals(1927, q.year)
        assertEquals("German", q.language)
        assertEquals("1080p", q.resolution)
        assertEquals(Category.MOVIES, q.category)
        assertEquals("metropolis", q.text)
    }

    @Test fun singleWordIsNotStripped() {
        assertEquals("linux", QueryParser.parse("linux").text)
    }

    @Test fun fieldSyntax() {
        val q = QueryParser.parse("author:\"Mark Twain\" tom sawyer")
        assertEquals("Mark Twain", q.creator)
        assertEquals("tom sawyer", q.text)
    }
}

class TorrentParsingTest {
    private fun bstr(s: String) = "${s.toByteArray().size}:$s"

    private fun sampleTorrent(): ByteArray {
        val info = "d5:filesld6:lengthi1000e4:pathl" + bstr("chapter1.mp3") + "eed6:lengthi2500e4:pathl" + bstr("cover.jpg") +
            "eee4:name" + bstr("My Book") + "12:piece lengthi16384e6:pieces20:" + "a".repeat(20) + "e"
        return ("d8:announce" + bstr("http://bt1.archive.org:6969/announce") + "13:announce-listll" + bstr("http://bt1.archive.org:6969/announce") +
            "el" + bstr("udp://tracker.opentrackr.org:1337/announce") + "ee7:comment" + bstr("hello") + "4:info" + info +
            "8:url-listl" + bstr("https://archive.org/download/") + "ee").toByteArray()
    }

    @Test fun parsesMultiFileTorrentAndInfoHash() {
        val bytes = sampleTorrent()
        val meta = TorrentMeta.parse(bytes)
        assertEquals("My Book", meta.name)
        assertEquals(2, meta.files.size)
        assertEquals(3500L, meta.totalSize)
        assertEquals("My Book/chapter1.mp3", meta.files[0].path)
        assertEquals(2, meta.trackers.size)
        assertEquals(listOf("https://archive.org/download/"), meta.webSeeds)
        // info-hash = sha1 of the exact bencoded info dict
        val s = String(bytes)
        val start = s.indexOf("4:info") + 6
        val end = s.indexOf("8:url-list")
        val expected = MessageDigest.getInstance("SHA-1").digest(bytes.copyOfRange(start, end)).joinToString("") { "%02x".format(it) }
        assertEquals(expected, meta.infoHash)
        assertTrue(meta.magnet().startsWith("magnet:?xt=urn:btih:$expected"))
    }

    @Test fun rejectsGarbage() {
        assertTrue(runCatching { TorrentMeta.parse("not a torrent".toByteArray()) }.isFailure)
        assertTrue(runCatching { TorrentMeta.parse("d4:infoi5ee".toByteArray()) }.isFailure)
    }
}

class MagnetTest {
    @Test fun validHexMagnet() {
        val r = MagnetLink.validate("magnet:?xt=urn:btih:81FD3120DA75F44F6FDDF2EF31E13C686FDC5BE4&dn=Antigone&tr=http%3A%2F%2Fbt1.archive.org%3A6969%2Fannounce")
        assertTrue(r is MagnetCheck.Valid)
        r as MagnetCheck.Valid
        assertEquals("81fd3120da75f44f6fddf2ef31e13c686fdc5be4", r.infoHash)
        assertEquals("Antigone", r.name)
        assertEquals(1, r.trackers.size)
    }

    @Test fun base32Magnet() {
        val hex = "81fd3120da75f44f6fddf2ef31e13c686fdc5be4"
        val b32 = toBase32(MagnetLink.hexToBytes(hex))
        val r = MagnetLink.validate("magnet:?xt=urn:btih:$b32")
        assertEquals(hex, (r as MagnetCheck.Valid).infoHash)
        assertTrue(r.warnings.any { it.contains("No trackers") })
    }

    @Test fun invalidMagnets() {
        assertTrue(MagnetLink.validate("http://example.com") is MagnetCheck.Invalid)
        assertTrue(MagnetLink.validate("magnet:?dn=foo") is MagnetCheck.Invalid)
        assertTrue(MagnetLink.validate("magnet:?xt=urn:btih:1234") is MagnetCheck.Invalid)
        assertTrue(MagnetLink.validate("magnet:?xt=urn:btih:" + "0".repeat(40)) is MagnetCheck.Invalid)
    }

    @Test fun dropsBadTrackerSchemes() {
        val r = MagnetLink.validate("magnet:?xt=urn:btih:" + "a".repeat(40) + "&tr=javascript:alert(1)&tr=udp://t.example:80/announce") as MagnetCheck.Valid
        assertEquals(listOf("udp://t.example:80/announce"), r.trackers)
        assertTrue(r.warnings.isNotEmpty())
    }

    private fun toBase32(bytes: ByteArray): String {
        val alphabet = "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567"
        val sb = StringBuilder()
        var buffer = 0; var bits = 0
        for (b in bytes) {
            buffer = (buffer shl 8) or (b.toInt() and 0xff); bits += 8
            while (bits >= 5) { sb.append(alphabet[(buffer shr (bits - 5)) and 31]); bits -= 5 }
        }
        if (bits > 0) sb.append(alphabet[(buffer shl (5 - bits)) and 31])
        return sb.toString()
    }
}

class SafetyTest {
    @Test fun flagsExecutableInMovie() {
        val r = FileSafety.check(listOf(TorrentFile("Movie/movie.mp4.exe", 2_000_000)), Category.MOVIES)
        assertTrue(r.isDangerous)
    }

    @Test fun flagsUnexpectedProgramInAudiobook() {
        val r = FileSafety.check(listOf(TorrentFile("Book/ch1.mp3", 5_000_000), TorrentFile("Book/codec.exe", 100_000)), Category.AUDIOBOOKS)
        assertEquals(SafetyIssue.Level.DANGER, r.worst)
    }

    @Test fun installerInSoftwareIsInfoOnly() {
        val r = FileSafety.check(listOf(TorrentFile("0ad-0.28.0-win32.exe", 2_000_000_000)), Category.SOFTWARE)
        assertEquals(SafetyIssue.Level.INFO, r.worst)
    }

    @Test fun cleanAudiobook() {
        val r = FileSafety.check(listOf(TorrentFile("Book/ch1.mp3", 5_000_000), TorrentFile("Book/cover.jpg", 100_000)), Category.AUDIOBOOKS)
        assertNull(r.worst)
    }

    @Test fun rtloTrick() {
        val r = FileSafety.check(listOf(TorrentFile("song‮gpj.exe", 1000)), Category.MUSIC)
        assertTrue(r.isDangerous)
    }
}

class RssTest {
    @Test fun parsesItems() {
        val xml = """<rss><channel><item><title>A &amp; B</title><link>https://x.org/a.torrent</link>
            <description><![CDATA[<b>hi</b>]]></description><pubDate>Wed, 02 Dec 2026 03:58:00 +0000</pubDate></item>
            <item><title>C</title><infohash>abc</infohash></item></channel></rss>"""
        val items = Rss.parse(xml)
        assertEquals(2, items.size)
        assertEquals("A & B", items[0]["title"])
        assertEquals("<b>hi</b>", items[0]["description"])
        assertNotNull(Rss.pubDate(items[0]["pubdate"]))
        assertEquals("abc", items[1]["infohash"])
    }
}

class RankerTest {
    private fun r(id: String, title: String, creator: String? = null, hash: String? = null, key: String? = null, cat: Category = Category.BOOKS, size: Long? = null, seeders: Int? = null, year: Int? = null) =
        TorrentResult(id = id, sourceId = "s", sourceName = "S$id", title = title, creator = creator, infoHash = hash, canonicalKey = key, category = cat, sizeBytes = size, seeders = seeders, year = year)

    @Test fun relevantFirst() {
        val q = QueryParser.parse("pride and prejudice")
        val scored = listOf(r("1", "A Study of Pride in Victorian England"), r("2", "Pride and Prejudice", "Jane Austen")).map { Ranker.score(q, it) }
        assertEquals("2", scored.maxByOrNull { it.result.relevance }!!.result.id)
    }

    @Test fun dedupesByHashAndKey() {
        val (out, merged) = Ranker.dedupe(listOf(
            r("1", "X", hash = "aa"), r("2", "X", hash = "aa", size = 10), r("3", "Y", key = "ia:y"), r("4", "Y", key = "ia:y", creator = "Bob"),
        ))
        assertEquals(2, out.size)
        assertEquals(2, merged)
        assertEquals("Bob", out.first { it.title == "Y" }.creator)
    }

    @Test fun groupsEditions() {
        val out = Ranker.groupEditions(listOf(
            r("1", "Pride and Prejudice", "Jane Austen"), r("2", "Pride and Prejudice (version 2)", "Jane Austen"), r("3", "Emma", "Jane Austen"),
        ))
        assertEquals(2, out.size)
        assertEquals(1, out.first { it.title.startsWith("Pride") }.editions.size)
    }

    @Test fun filtersAndSorts() {
        val list = listOf(r("1", "A", size = 100, seeders = 5, year = 1990), r("2", "B", size = 10, seeders = 50, year = 2001), r("3", "C", year = 1950))
        assertEquals(listOf("2", "1", "3"), Ranker.sort(list, SortOrder.SEEDERS).map { it.id })
        assertEquals(listOf("2", "1", "3"), Ranker.sort(list, SortOrder.SMALLEST).map { it.id })
        assertEquals(listOf("2", "1", "3"), Ranker.sort(list, SortOrder.NEWEST).map { it.id })
        assertEquals(listOf("2"), list.filter { Ranker.matches(it, SearchFilters(minSeeders = 10)) }.map { it.id })
        assertEquals(listOf("1", "2"), list.filter { Ranker.matches(it, SearchFilters(yearFrom = 1980)) }.map { it.id })
        val ws = r("4", "D").copy(availability = Availability.WEB_SEED)
        assertTrue(Ranker.matches(ws, SearchFilters(minSeeders = 10)))
        assertFalse(Ranker.matches(ws, SearchFilters(minSeeders = 10, webSeedCountsAsSeeded = false)))
    }

    @Test fun iaQueryIsSanitized() {
        assertEquals("", InternetArchiveSource.sanitize("OR"))
        assertEquals("abc", InternetArchiveSource.sanitize("a)b(c"))
        assertTrue(InternetArchiveSource.collectionClause(emptySet()).contains("librivoxaudio"))
        assertFalse(InternetArchiveSource.collectionClause(emptySet()).contains("opensource"))
    }
}
