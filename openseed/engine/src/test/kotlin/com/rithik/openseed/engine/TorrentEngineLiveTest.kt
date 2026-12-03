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
class TorrentEngineLiveTest {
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

    @Test fun downloadsSelectedFileAndVerifiesChecksum() {
        val torrentBytes = runBlocking { http.get("https://archive.org/download/$item/${item}_archive.torrent") }
        val meta = TorrentMeta.parse(torrentBytes)
        val ia = iaFiles().associateBy { it.name }
        // Pick the smallest audio file listed in both the torrent and archive.org metadata. (archive.org's own
        // housekeeping files like *_meta.sqlite / *_files.xml are regenerated after the torrent is made.)
        val candidates = meta.files.withIndex().filter { (_, f) -> ia.containsKey(f.path.removePrefix("$item/")) && f.path.endsWith(".mp3") }
        val (index, file) = candidates.minByOrNull { it.value.size }!!
        println("downloading ${file.path} (${file.size} bytes) from ${meta.files.size} files")

        val engine = newEngine(File(work, "state"))
        var finished = false
        engine.addListener(object : EngineListener {
            override fun onFinished(infoHash: String, name: String) { finished = true }
        })
        engine.start(EngineSettings())
        val save = File(work, "downloads")
        val hash = engine.addTorrent(torrentBytes, save, setOf(index), mirrors(torrentBytes))
        dump = { engine.debugInfo(hash) }
        assertEquals(meta.infoHash, hash)
        waitFor(300, "download to finish") {
            val s = engine.snapshot(hash)
            if (s != null) println("  ${s.state} ${"%.1f".format(s.progress * 100)}% ${s.downloadRate / 1024} KiB/s peers=${s.peers}")
            s != null && s.state == DownloadState.FINISHED
        }
        val f = File(save, file.path)
        assertTrue("file exists", f.exists())
        assertEquals(file.size, f.length())
        assertEquals("SHA-1 must match archive.org metadata", ia.getValue(file.path.removePrefix("$item/")).sha1, sha1(f))
        waitFor(10, "finished callback") { finished }
        val files = engine.files(hash)
        assertEquals(1, files.count { it.selected })
        engine.stop()
    }

    @Test fun pauseResumeAndPersistence() {
        val torrentBytes = runBlocking { http.get("https://archive.org/download/$item/${item}_archive.torrent") }
        val meta = TorrentMeta.parse(torrentBytes)
        val big = meta.files.withIndex().filter { it.value.path.endsWith(".mp3") }.maxByOrNull { it.value.size }!!
        val state = File(work, "state")
        val save = File(work, "dl")
        val engine = newEngine(state)
        engine.start(EngineSettings())
        val hash = engine.addTorrent(torrentBytes, save, setOf(big.index), mirrors(torrentBytes))
        dump = { engine.debugInfo(hash) }
        waitFor(120, "some progress") { (engine.snapshot(hash)?.totalWantedDone ?: 0) > 256 * 1024 }
        engine.pause(hash)
        waitFor(15, "paused state") { engine.snapshot(hash)?.state == DownloadState.PAUSED }
        val done1 = engine.snapshot(hash)!!.totalWantedDone
        Thread.sleep(3000)
        assertEquals("no progress while paused", DownloadState.PAUSED, engine.snapshot(hash)!!.state)
        assertEquals(0, engine.snapshot(hash)!!.downloadRate)
        engine.resume(hash)
        waitFor(120, "progress after resume") { (engine.snapshot(hash)?.totalWantedDone ?: 0) > done1 }
        engine.pause(hash)
        engine.stop()
        assertTrue("resume data written", File(state, "$hash.resume").exists())

        // restart: torrent comes back, still paused, with progress kept
        val engine2 = newEngine(state)
        engine2.start(EngineSettings())
        waitFor(30, "restored torrent") { engine2.snapshot(hash) != null && engine2.snapshot(hash)!!.state != DownloadState.CHECKING }
        val restored = engine2.snapshot(hash)!!
        println("restored: $restored")
        assertEquals(DownloadState.PAUSED, restored.state)
        assertTrue("progress kept after restart", restored.totalWantedDone >= done1)
        engine2.remove(hash, deleteFiles = true)
        waitFor(15, "removed") { engine2.snapshot(hash) == null }
        assertFalse(File(state, "$hash.resume").exists())
        engine2.stop()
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
