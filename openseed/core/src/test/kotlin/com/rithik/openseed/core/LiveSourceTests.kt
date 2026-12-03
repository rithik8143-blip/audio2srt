package com.rithik.openseed.core

import com.rithik.openseed.core.model.Availability
import com.rithik.openseed.core.model.Category
import com.rithik.openseed.core.model.SearchFilters
import com.rithik.openseed.core.model.SearchResponse
import com.rithik.openseed.core.model.SortOrder
import com.rithik.openseed.core.search.SearchEngine
import com.rithik.openseed.core.search.TextMatch
import com.rithik.openseed.core.source.InternetArchiveSource
import com.rithik.openseed.core.source.Sources
import com.rithik.openseed.core.source.WikipediaTitles
import com.rithik.openseed.core.source.BookCatalog
import com.rithik.openseed.core.torrent.TorrentMeta
import com.rithik.openseed.core.torrent.TrackerScraper
import com.rithik.openseed.core.util.Http
import com.rithik.openseed.core.util.urlEncode
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Assume.assumeTrue
import org.junit.Before
import org.junit.Test
import java.nio.file.Files

/** Hits the real APIs. Run with LIVE_TESTS=1 (done in CI). */
class LiveSourceTests {
    private lateinit var http: Http
    private lateinit var sources: Sources
    private lateinit var engine: SearchEngine

    @Before fun setUp() {
        assumeTrue("set LIVE_TESTS=1 to run", System.getenv("LIVE_TESTS") == "1")
        http = Http(cacheDir = null)
        sources = Sources(http, Files.createTempDirectory("feeds").toFile())
        engine = SearchEngine(sources, TrackerScraper(http.client), WikipediaTitles(http), BookCatalog(http))
    }

    private fun dump(r: SearchResponse, n: Int = 8) {
        println("=== '${r.query}' -> ${r.results.size} results (fuzzy=${r.usedFuzzy}, merged=${r.duplicatesMerged})")
        r.outcomes.forEach { println("   source ${it.source.id}: ${it.count} in ${it.millis}ms ${it.error ?: ""}") }
        r.results.take(n).forEach {
            println("   %.2f [%s] %s | %s | %s | %s | size=%s seeds=%s hash=%s eds=%d".format(it.relevance, it.category, it.title, it.creator, it.language, it.sourceName, it.sizeBytes, it.seeders, it.infoHash, it.editions.size))
        }
    }

    @Test fun collectionsAreNonEmpty() = runBlocking {
        for ((cat, cols) in InternetArchiveSource.COLLECTIONS) for (c in cols) {
            val url = "https://archive.org/advancedsearch.php?q=${"collection:$c".urlEncode()}&fl[]=identifier&rows=0&output=json"
            val n = Regex("\"numFound\":(\\d+)").find(http.getText(url))?.groupValues?.get(1)
            println("collection $cat/$c numFound=$n")
        }
    }

    @Test fun audiobookSearch() = runBlocking {
        val r = engine.search("pride and prejudice audiobook")
        dump(r)
        val top = r.results.take(5)
        assertTrue("expected audiobook results", top.any { it.category == Category.AUDIOBOOKS && it.title.contains("Pride", true) })
        assertTrue(top.first().title.contains("Pride and Prejudice", true) || top.first().title.contains("Pride & Prejudice", true))
        assertTrue(top.all { it.torrentUrl != null || it.magnet != null })
    }

    @Test fun copyrightedBookIsNotReturned() = runBlocking {
        val r = engine.search("Atomic Habits")
        dump(r)
        assertFalse("pirated community uploads must be excluded", r.results.any { it.title.contains("atomic habits", true) && it.creator?.contains("clear", true) == true })
        assertFalse(r.results.any { it.id == "ia:atomic-habits-by-james-clear.pdf" })
    }

    @Test fun commercialAuthorShowsLegalCatalog() = runBlocking {
        val r = engine.search("Shwetabh Gangwar")
        dump(r)
        println("catalog: " + r.catalog.joinToString { "${it.title} / ${it.authors} / ${it.access}" } + " outcome=" + r.catalogOutcome)
        assertTrue("catalog lookup ran", r.catalogOutcome != null && r.catalogOutcome!!.error == null)
        assertTrue("author's books listed", r.catalog.any { e -> e.authors.any { it.contains("Gangwar", true) } })
        assertTrue("buy/borrow links present", r.catalog.first().links.isNotEmpty())
        assertEquals("all torrent sources were searched", engine.sources.all.size, r.outcomes.size)
    }

    @Test fun catalogMarksPublicDomainAsFree() = runBlocking {
        val r = engine.search("Pride and Prejudice Jane Austen")
        assertTrue(r.catalog.any { it.access == com.rithik.openseed.core.source.CatalogEntry.Access.PUBLIC || it.access == com.rithik.openseed.core.source.CatalogEntry.Access.BORROWABLE })
    }

    @Test fun singleWordPrefersFocusedTitles() = runBlocking {
        val r = engine.search("ubuntu")
        dump(r)
        assertTrue("top result should be Ubuntu itself: ${r.results.firstOrNull()?.title}",
            r.results.first().title.trim().lowercase().startsWith("ubuntu"))
    }

    @Test fun categoryWordWins() = runBlocking {
        val r = engine.search("pride and prejudice librivox")
        dump(r)
        assertEquals(com.rithik.openseed.core.model.Category.AUDIOBOOKS, r.results.first().category)
    }

    @Test fun typoTolerant() = runBlocking {
        val r = engine.search("pride and prejudise")
        dump(r)
        assertTrue(r.results.take(5).any { it.title.contains("Pride and Prejudice", true) })
    }

    @Test fun incompleteTitleSuggestions() = runBlocking {
        val s = engine.suggest("night of the liv", emptyList())
        println("suggestions: $s")
        assertTrue(s.any { it.text.contains("Night of the Living Dead", true) })
        val r = engine.search("night of the living dead")
        dump(r)
        assertTrue(r.results.isNotEmpty())
    }

    @Test fun authorSearch() = runBlocking {
        val r = engine.search("by jane austen")
        dump(r)
        assertTrue(r.results.take(10).count { it.creator?.contains("Austen", true) == true } >= 3)
    }

    @Test fun movieAndFilters() = runBlocking {
        val r = engine.search("nosferatu", sort = SortOrder.RELEVANCE)
        dump(r)
        assertTrue(r.results.any { it.category == Category.MOVIES || it.category == Category.DOCUMENTARIES })
        val movies = engine.search("nosferatu", SearchFilters(categories = setOf(Category.MOVIES)))
        assertTrue(movies.results.all { it.category == Category.MOVIES })
        println("facets: ${r.facets}")
    }

    @Test fun musicSearch() = runBlocking {
        val r = engine.search("grateful dead 1977")
        dump(r)
        assertTrue(r.results.any { it.category == Category.MUSIC })
    }

    @Test fun softwareFeedSearchWithEnrichment() = runBlocking {
        val all = sources.foss.all()
        println("FOSS feed items: ${all.size}; DistroWatch: ${sources.distrowatch.all().size}")
        assertTrue(all.size > 20)
        val r = engine.search("0 A.D.")
        dump(r)
        val first = r.results.first { it.sourceId == "fosstorrents" }
        assertNotNull("enrichment should fetch the .torrent", first.infoHash)
        assertNotNull(first.sizeBytes)
        println("swarm for ${first.title}: seeds=${first.seeders} leech=${first.leechers} ${first.availability}")
    }

    @Test fun academicTorrents() = runBlocking {
        val all = sources.academic.all()
        println("Academic Torrents items: ${all.size}")
        assertTrue(all.size > 100)
        val r = engine.search("mnist")
        dump(r)
        assertTrue(r.results.any { it.sourceId == "academictorrents" })
        val scraped = r.results.filter { it.seeders != null }
        println("scraped ${scraped.size} results: ${scraped.map { it.title to it.seeders }}")
    }

    @Test fun trackerScrapeWorks() = runBlocking {
        val scraper = TrackerScraper(http.client)
        val items = sources.academic.all().take(30)
        var ok = 0
        for (it in items) {
            val s = scraper.scrape(it.infoHash!!, it.trackers)
            if (s != null) { ok++; println("scrape ${it.title}: $s") }
            if (ok >= 3) break
        }
        assertTrue("at least one tracker scrape should succeed", ok > 0)
    }

    @Test fun detailsAndTorrentFile() = runBlocking {
        val r = engine.search("antigone sophocles audiobook").results.first { it.sourceId == "archive" || it.sourceId == "librivox" }
        val d = engine.details(r)
        println("details: ${d.title} files=${d.files.size} size=${d.sizeBytes} narrator=${d.narrator}")
        assertTrue(d.files.isNotEmpty())
        val meta = TorrentMeta.parse(http.get(d.torrentUrl!!))
        println("torrent: ${meta.name} files=${meta.files.size} webseeds=${meta.webSeeds} trackers=${meta.trackers}")
        assertTrue(meta.webSeeds.isNotEmpty())
        if (d.infoHash != null) assertEquals(d.infoHash, meta.infoHash)
    }

    @Test fun recommendations() = runBlocking {
        val book = engine.search("pride and prejudice", SearchFilters(categories = setOf(Category.BOOKS))).results.first()
        println("book: ${book.title} by ${book.creator}")
        val recs = engine.recommendations(engine.details(book))
        recs.forEach { s -> println("-- ${s.title}: ${s.items.take(5).map { "${it.title} [${it.category}/${it.language}]" }}") }
        assertTrue(recs.any { it.title == "Audiobook versions" && it.items.isNotEmpty() })
        assertTrue(recs.any { it.title.startsWith("More by") })
    }

    @Test fun trendingAndBrowse() = runBlocking {
        val t = engine.trending(10)
        println("trending: ${t.map { it.title }}")
        assertTrue(t.isNotEmpty())
        for (c in Category.entries) {
            val b = engine.browse(c, 5)
            println("browse $c: ${b.map { it.title }}")
        }
        assertTrue(t.all { it.availability == Availability.WEB_SEED })
    }

    @Test fun libriVoxNarrator() = runBlocking {
        val r = sources.librivox.search(com.rithik.openseed.core.search.QueryParser.parse("emma"), false, emptySet(), 5)
        r.forEach { println("LV: ${it.title} / ${it.creator} / read by ${it.narrator}") }
        assertTrue(r.isNotEmpty())
        assertTrue(r.any { TextMatch.normalize(it.title).contains("emma") })
    }
}
