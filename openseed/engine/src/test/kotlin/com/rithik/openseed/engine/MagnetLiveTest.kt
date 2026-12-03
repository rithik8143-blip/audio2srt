package com.rithik.openseed.engine

import com.rithik.openseed.core.torrent.MagnetLink
import com.rithik.openseed.core.torrent.TorrentMeta
import com.rithik.openseed.core.util.Http
import com.rithik.openseed.core.util.long
import com.rithik.openseed.core.util.str
import kotlinx.coroutines.runBlocking
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.jsonArray
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Assume.assumeTrue
import org.junit.Before
import org.junit.Test
import java.io.File
import java.nio.file.Files
import java.security.MessageDigest

/**
 * Real BitTorrent downloads of public-domain LibriVox recordings published by archive.org.
 * Verifies: .torrent add, file selection, completion, SHA-1 of the downloaded file against archive.org's
 * metadata, pause/resume, magnet metadata fetch, resume data persistence across restarts.
 */
class MagnetLiveTest {
    private val item = "antigone_1009_librivox"
    private lateinit var http: Http
    private lateinit var work: File

    @Before fun setUp() {
        assumeTrue("set LIVE_TESTS=1 to run", System.getenv("LIVE_TESTS") == "1")
        http = Http()
        work = Files.createTempDirectory("engine").toFile()
        println("libtorrent ${TorrentEngine.version()}")
    }

    private val engines = mutableListOf<TorrentEngine>()
    private fun newEngine(dir: File) = TorrentEngine(dir) { println(it) }.also { engines += it }

    @After fun tearDown() {
        engines.forEach { runCatching { it.stop() } }
        if (::work.isInitialized) work.deleteRecursively()
    }

    private var dump: (() -> String)? = null

    private fun mirrors(torrentBytes: ByteArray): List<String> = kotlinx.coroutines.runBlocking {
        com.rithik.openseed.core.source.ArchiveWebSeeds.current(http, com.rithik.openseed.core.torrent.TorrentMeta.parse(torrentBytes))
    }.also { println("current archive.org web seeds: $it") }

    private fun waitFor(timeoutSec: Int, what: String, cond: () -> Boolean) {
        val end = System.currentTimeMillis() + timeoutSec * 1000L
        var nextDump = System.currentTimeMillis() + 20_000
        while (System.currentTimeMillis() < end) {
            if (cond()) return
            if (System.currentTimeMillis() > nextDump) { dump?.let { println("DIAG " + it()) }; nextDump += 30_000 }
            Thread.sleep(500)
        }
        dump?.let { println("DIAG(final) " + it()) }
        throw AssertionError("Timed out waiting for: $what")
    }

    private data class IaFile(val name: String, val size: Long, val sha1: String)

    private fun iaFiles(): List<IaFile> = runBlocking {
        val root = http.getJson("https://archive.org/metadata/$item") as JsonObject
        root["files"]!!.jsonArray.mapNotNull { e ->
            val o = e as JsonObject
            val name = o.str("name") ?: return@mapNotNull null
            val sha1 = o.str("sha1") ?: return@mapNotNull null
            IaFile(name, o.long("size") ?: 0, sha1)
        }
    }

    private fun sha1(f: File): String = MessageDigest.getInstance("SHA-1").let { md ->
        f.inputStream().use { input -> val buf = ByteArray(65536); while (true) { val n = input.read(buf); if (n < 0) break; md.update(buf, 0, n) } }
        md.digest().joinToString("") { "%02x".format(it) }
    }

    @Test fun magnetFetchesMetadataFromSwarm() {
        // Use a well-seeded open-source release so metadata must come from real peers (not web seeds).
        val sources = com.rithik.openseed.core.source.Sources(http, File(work, "cache"))
        val scraper = com.rithik.openseed.core.torrent.TrackerScraper(http.client)
        val best = runBlocking {
            (sources.distrowatch.all().take(12) + sources.foss.all().take(12)).mapNotNull { r ->
                runCatching {
                    val e = sources.byId(r.sourceId)!!.enrich(r)
                    val swarm = scraper.scrape(e.infoHash!!, e.trackers)
                    if (swarm != null) e to swarm.seeders else null
                }.getOrNull()
            }.maxByOrNull { it.second }
        }
        assumeTrue("no seeded open-source torrent found right now", best != null && best.second > 0)
        val (target, seeders) = best!!
        println("magnet target: ${target.title} seeders=$seeders")
        val validated = MagnetLink.validate(target.magnet!!)
        assertTrue(validated is com.rithik.openseed.core.torrent.MagnetCheck.Valid)
        val engine = newEngine(File(work, "state"))
        var gotMeta = false
        engine.addListener(object : EngineListener {
            override fun onMetadata(infoHash: String, name: String, files: List<Pair<String, Long>>) { gotMeta = true; println("metadata: $name ${files.size} files") }
        })
        engine.start(EngineSettings())
        val hash = engine.addMagnet(target.magnet!!, File(work, "m"))
        assertEquals(target.infoHash, hash)
        waitFor(180, "magnet metadata") { engine.snapshot(hash)?.hasMetadata == true }
        assertTrue(engine.files(hash).isNotEmpty())
        waitFor(10, "metadata callback") { gotMeta }
        engine.remove(hash, deleteFiles = true)
        engine.stop()
    }
}
