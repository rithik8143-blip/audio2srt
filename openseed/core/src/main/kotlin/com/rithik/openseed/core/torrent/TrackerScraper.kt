package com.rithik.openseed.core.torrent

import com.rithik.openseed.core.util.await
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.withContext
import kotlinx.coroutines.withTimeoutOrNull
import okhttp3.OkHttpClient
import okhttp3.Request
import java.net.DatagramPacket
import java.net.DatagramSocket
import java.net.InetAddress
import java.net.URI
import java.nio.ByteBuffer
import java.security.SecureRandom

data class SwarmInfo(val seeders: Int, val leechers: Int, val completed: Int?, val tracker: String)

/**
 * Live seeder/leecher counts via tracker scrape: HTTP(S) (BEP 48) and UDP (BEP 15).
 * Only reads public swarm statistics; never announces or joins the swarm.
 */
class TrackerScraper(private val client: OkHttpClient) {
    private val random = SecureRandom()

    /** Scrapes up to [maxTrackers] trackers in parallel and returns the best (highest-seeder) answer. */
    suspend fun scrape(infoHashHex: String, trackers: List<String>, maxTrackers: Int = 5, timeoutMs: Long = 6000): SwarmInfo? =
        coroutineScope {
            val candidates = trackers.distinct().filter { it.startsWith("udp://") || it.startsWith("http") }.take(maxTrackers)
            candidates.map { t ->
                async {
                    withTimeoutOrNull(timeoutMs) { runCatching { scrapeOne(infoHashHex, t) }.getOrNull() }
                }
            }.awaitAll().filterNotNull().maxByOrNull { it.seeders * 1000 + it.leechers }
        }

    suspend fun scrapeOne(infoHashHex: String, tracker: String): SwarmInfo? = when {
        tracker.startsWith("udp://") -> withContext(Dispatchers.IO) { udpScrape(infoHashHex, tracker) }
        tracker.startsWith("http://") || tracker.startsWith("https://") -> httpScrape(infoHashHex, tracker)
        else -> null
    }

    private suspend fun httpScrape(infoHashHex: String, announce: String): SwarmInfo? {
        val base = announce.substringBefore('?')
        val lastSlash = base.lastIndexOf('/')
        if (lastSlash < 0) return null
        val last = base.substring(lastSlash + 1)
        if (!last.startsWith("announce")) return null // BEP 48: scrape not supported
        val scrapeUrl = base.substring(0, lastSlash + 1) + "scrape" + last.removePrefix("announce")
        val hashBytes = MagnetLink.hexToBytes(infoHashHex)
        val encoded = hashBytes.joinToString("") { b ->
            val c = b.toInt().toChar()
            if (c.isLetterOrDigit() && b >= 0) c.toString() else "%%%02X".format(b.toInt() and 0xff)
        }
        val sep = if (announce.contains('?')) "&" else "?"
        val query = announce.substringAfter('?', "")
        val url = scrapeUrl + (if (query.isNotEmpty()) "?$query$sep" else "?") + "info_hash=$encoded"
        val req = Request.Builder().url(url).header("User-Agent", "OpenSeed/1.0").build()
        val bytes = client.newCall(req).await().use { r -> if (!r.isSuccessful) return null; r.body?.bytes() } ?: return null
        @Suppress("UNCHECKED_CAST")
        val root = Bencode.decodeValue(bytes) as? Map<String, Any> ?: return null
        val files = root["files"] as? Map<*, *> ?: return null
        val stats = files.values.firstOrNull() as? Map<*, *> ?: return null // keys are raw 20-byte hashes
        val seeders = (stats["complete"] as? Long)?.toInt() ?: return null
        val leechers = (stats["incomplete"] as? Long)?.toInt() ?: 0
        val completed = (stats["downloaded"] as? Long)?.toInt()
        return SwarmInfo(seeders, leechers, completed, announce)
    }

    private fun udpScrape(infoHashHex: String, tracker: String): SwarmInfo? {
        val uri = URI(tracker)
        val host = uri.host ?: return null
        val port = if (uri.port > 0) uri.port else return null
        val address = InetAddress.getByName(host)
        DatagramSocket().use { socket ->
            socket.soTimeout = 2500
            // 1) connect
            val txConnect = random.nextInt()
            val connectReq = ByteBuffer.allocate(16).putLong(0x41727101980L).putInt(0).putInt(txConnect).array()
            val connectResp = exchange(socket, address, port, connectReq, 16) ?: return null
            val cb = ByteBuffer.wrap(connectResp)
            if (cb.int != 0 || cb.int != txConnect) return null
            val connectionId = cb.long
            // 2) scrape
            val txScrape = random.nextInt()
            val scrapeReq = ByteBuffer.allocate(36).putLong(connectionId).putInt(2).putInt(txScrape)
                .put(MagnetLink.hexToBytes(infoHashHex)).array()
            val scrapeResp = exchange(socket, address, port, scrapeReq, 20) ?: return null
            val sb = ByteBuffer.wrap(scrapeResp)
            if (sb.int != 2 || sb.int != txScrape) return null
            val seeders = sb.int
            val completed = sb.int
            val leechers = sb.int
            return SwarmInfo(seeders, leechers, completed, tracker)
        }
    }

    private fun exchange(socket: DatagramSocket, addr: InetAddress, port: Int, req: ByteArray, minLen: Int): ByteArray? {
        repeat(2) {
            socket.send(DatagramPacket(req, req.size, addr, port))
            val buf = ByteArray(2048)
            val packet = DatagramPacket(buf, buf.size)
            try {
                socket.receive(packet)
                if (packet.length >= minLen) return buf.copyOf(packet.length)
            } catch (_: java.net.SocketTimeoutException) {
            }
        }
        return null
    }

    companion object {
        /** Well-known open trackers used by open-source projects; added to magnets that carry none. */
        val PUBLIC_TRACKERS = listOf(
            "udp://tracker.opentrackr.org:1337/announce",
            "udp://open.stealth.si:80/announce",
            "udp://tracker.torrent.eu.org:451/announce",
            "udp://exodus.desync.com:6969/announce",
        )
    }
}
