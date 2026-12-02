package com.rithik.openseed.core.torrent

import java.net.URLDecoder
import java.net.URLEncoder

/** Magnet link validation (BEP 9 / BEP 52) and construction. */
sealed class MagnetCheck {
    data class Valid(
        val infoHash: String,
        val name: String?,
        val trackers: List<String>,
        val webSeeds: List<String>,
        val exactLength: Long?,
        val warnings: List<String>,
    ) : MagnetCheck()

    data class Invalid(val reason: String) : MagnetCheck()
}

object MagnetLink {
    private val hex40 = Regex("^[0-9a-fA-F]{40}$")
    private val base32 = Regex("^[A-Za-z2-7]{32}$")
    private val btmh = Regex("^1220[0-9a-fA-F]{64}$")
    private val allowedTrackerSchemes = setOf("http", "https", "udp", "wss")

    fun validate(input: String): MagnetCheck {
        val uri = input.trim()
        if (uri.length > 8192) return MagnetCheck.Invalid("Magnet link is too long")
        if (!uri.startsWith("magnet:?", ignoreCase = true)) return MagnetCheck.Invalid("Not a magnet link (must start with magnet:?)")
        val params = uri.substring(8).split('&').filter { it.isNotEmpty() }.mapNotNull { p ->
            val i = p.indexOf('=')
            if (i <= 0) null else p.substring(0, i).lowercase() to runCatching { URLDecoder.decode(p.substring(i + 1), "UTF-8") }.getOrElse { p.substring(i + 1) }
        }
        val xts = params.filter { it.first == "xt" || it.first.matches(Regex("xt\\.\\d+")) }.map { it.second }
        var hash: String? = null
        for (xt in xts) {
            when {
                xt.startsWith("urn:btih:", true) -> {
                    val h = xt.substring(9)
                    hash = when {
                        hex40.matches(h) -> h.lowercase()
                        base32.matches(h) -> base32ToHex(h.uppercase())
                        else -> return MagnetCheck.Invalid("Info-hash has the wrong length or characters")
                    }
                }
                xt.startsWith("urn:btmh:", true) -> {
                    if (!btmh.matches(xt.substring(9))) return MagnetCheck.Invalid("Invalid BitTorrent v2 multihash")
                    if (hash == null) hash = xt.substring(13, 53).lowercase() // truncated v2 hash, as libtorrent does
                }
            }
        }
        if (hash == null) return MagnetCheck.Invalid("Magnet link has no BitTorrent info-hash (xt=urn:btih:...)")
        if (hash.all { it == '0' }) return MagnetCheck.Invalid("Info-hash is all zeros")
        val warnings = mutableListOf<String>()
        val trackers = params.filter { it.first == "tr" || it.first.startsWith("tr.") }.map { it.second }.filter { t ->
            val scheme = t.substringBefore("://", "").lowercase()
            val ok = scheme in allowedTrackerSchemes
            if (!ok) warnings += "Ignored tracker with unsupported scheme: $t"
            ok
        }
        val ws = params.filter { it.first == "ws" }.map { it.second }.filter { it.startsWith("https://") || it.startsWith("http://") }
        if (trackers.isEmpty()) warnings += "No trackers: the download will rely on DHT and may be slow to start"
        val xl = params.firstOrNull { it.first == "xl" }?.second?.toLongOrNull()
        return MagnetCheck.Valid(hash, params.firstOrNull { it.first == "dn" }?.second, trackers.distinct(), ws.distinct(), xl, warnings)
    }

    fun build(infoHash: String, name: String?, trackers: List<String>, webSeeds: List<String> = emptyList()): String {
        val sb = StringBuilder("magnet:?xt=urn:btih:").append(infoHash.lowercase())
        if (!name.isNullOrBlank()) sb.append("&dn=").append(enc(name))
        trackers.distinct().forEach { sb.append("&tr=").append(enc(it)) }
        webSeeds.distinct().forEach { sb.append("&ws=").append(enc(it)) }
        return sb.toString()
    }

    private fun enc(s: String) = URLEncoder.encode(s, "UTF-8").replace("+", "%20")

    fun base32ToHex(b32: String): String {
        val alphabet = "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567"
        var buffer = 0L
        var bits = 0
        val out = StringBuilder()
        for (c in b32) {
            buffer = (buffer shl 5) or alphabet.indexOf(c).toLong()
            bits += 5
            if (bits >= 8) {
                bits -= 8
                out.append("%02x".format(((buffer shr bits) and 0xff).toInt()))
            }
        }
        return out.toString()
    }

    fun hexToBytes(hex: String): ByteArray = ByteArray(hex.length / 2) { i -> hex.substring(i * 2, i * 2 + 2).toInt(16).toByte() }
}
