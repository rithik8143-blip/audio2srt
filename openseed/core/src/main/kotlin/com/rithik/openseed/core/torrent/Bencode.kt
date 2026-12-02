package com.rithik.openseed.core.torrent

import com.rithik.openseed.core.model.TorrentFile
import java.security.MessageDigest

class BencodeException(msg: String) : Exception(msg)

/**
 * Minimal, defensive bencode decoder. Values: Long, ByteArray, List<Any>, Map<String, Any>.
 * Also remembers the raw byte span of the top-level "info" dictionary so the info-hash can be computed.
 */
class Bencode private constructor(private val data: ByteArray) {
    private var pos = 0
    private var depth = 0
    var infoStart = -1; private set
    var infoEnd = -1; private set

    private fun parse(): Any {
        if (pos >= data.size) throw BencodeException("Unexpected end of data")
        if (++depth > 64) throw BencodeException("Nesting too deep")
        val c = data[pos].toInt().toChar()
        val v: Any = when {
            c == 'i' -> {
                pos++
                val end = indexOf('e'.code.toByte())
                val s = String(data, pos, end - pos, Charsets.US_ASCII)
                pos = end + 1
                s.toLongOrNull() ?: throw BencodeException("Bad integer '$s'")
            }
            c == 'l' -> {
                pos++
                val list = ArrayList<Any>()
                while (peek() != 'e') list += parse()
                pos++
                list
            }
            c == 'd' -> {
                pos++
                val map = LinkedHashMap<String, Any>()
                while (peek() != 'e') {
                    val key = String(parseBytes(), Charsets.UTF_8)
                    val isTopInfo = depth == 1 && key == "info"
                    val start = pos
                    map[key] = parse()
                    if (isTopInfo) { infoStart = start; infoEnd = pos }
                }
                pos++
                map
            }
            c in '0'..'9' -> parseBytes()
            else -> throw BencodeException("Unexpected byte '$c' at $pos")
        }
        depth--
        return v
    }

    private fun peek(): Char {
        if (pos >= data.size) throw BencodeException("Unexpected end of data")
        return data[pos].toInt().toChar()
    }

    private fun indexOf(b: Byte): Int {
        var i = pos
        while (i < data.size) { if (data[i] == b) return i; i++ }
        throw BencodeException("Unterminated value")
    }

    private fun parseBytes(): ByteArray {
        val colon = indexOf(':'.code.toByte())
        val len = String(data, pos, colon - pos, Charsets.US_ASCII).toIntOrNull()
            ?: throw BencodeException("Bad string length")
        if (len < 0 || colon + 1 + len > data.size) throw BencodeException("String out of range")
        val out = data.copyOfRange(colon + 1, colon + 1 + len)
        pos = colon + 1 + len
        return out
    }

    companion object {
        fun decode(bytes: ByteArray): Pair<Any, Bencode> {
            val b = Bencode(bytes)
            val v = b.parse()
            return v to b
        }

        fun decodeValue(bytes: ByteArray): Any = decode(bytes).first
    }
}

/** Parsed .torrent metadata (BEP 3, multi-file, announce-list, url-list web seeds). */
data class TorrentMeta(
    val infoHash: String,
    val name: String,
    val files: List<TorrentFile>,
    val totalSize: Long,
    val trackers: List<String>,
    val webSeeds: List<String>,
    val comment: String?,
    val isPrivate: Boolean,
    val pieceLength: Long,
) {
    fun magnet(): String = MagnetLink.build(infoHash, name, trackers, webSeeds)

    companion object {
        @Suppress("UNCHECKED_CAST")
        fun parse(bytes: ByteArray): TorrentMeta {
            val (root, dec) = Bencode.decode(bytes)
            val top = root as? Map<String, Any> ?: throw BencodeException("Torrent is not a dictionary")
            val info = top["info"] as? Map<String, Any> ?: throw BencodeException("Torrent has no info dictionary")
            if (dec.infoStart < 0) throw BencodeException("Info dictionary not found")
            val sha1 = MessageDigest.getInstance("SHA-1").digest(bytes.copyOfRange(dec.infoStart, dec.infoEnd))
            val infoHash = sha1.joinToString("") { "%02x".format(it) }

            fun str(v: Any?): String? = (v as? ByteArray)?.let { String(it, Charsets.UTF_8) }
            val name = str(info["name.utf-8"]) ?: str(info["name"]) ?: infoHash
            val files = mutableListOf<TorrentFile>()
            val fileList = info["files"] as? List<Any>
            if (fileList != null) {
                for (f in fileList) {
                    val fm = f as? Map<String, Any> ?: continue
                    val pathParts = (fm["path.utf-8"] ?: fm["path"]) as? List<Any> ?: continue
                    val path = pathParts.mapNotNull { str(it) }.joinToString("/")
                    val attr = str(fm["attr"]) ?: ""
                    if (attr.contains('p')) continue // BEP 47 padding file
                    files += TorrentFile("$name/$path", (fm["length"] as? Long) ?: 0L)
                }
            } else {
                files += TorrentFile(name, (info["length"] as? Long) ?: 0L)
            }
            val trackers = LinkedHashSet<String>()
            str(top["announce"])?.let { trackers += it }
            (top["announce-list"] as? List<Any>)?.forEach { tier ->
                (tier as? List<Any>)?.forEach { t -> str(t)?.let { trackers += it } }
            }
            val webSeeds = when (val ul = top["url-list"]) {
                is ByteArray -> listOf(String(ul, Charsets.UTF_8))
                is List<*> -> ul.mapNotNull { (it as? ByteArray)?.let { b -> String(b, Charsets.UTF_8) } }
                else -> emptyList()
            }.filter { it.isNotBlank() }
            return TorrentMeta(
                infoHash = infoHash,
                name = name,
                files = files,
                totalSize = files.sumOf { it.size },
                trackers = trackers.filter { it.isNotBlank() },
                webSeeds = webSeeds,
                comment = str(top["comment"]),
                isPrivate = (info["private"] as? Long) == 1L,
                pieceLength = (info["piece length"] as? Long) ?: 0L,
            )
        }
    }
}
