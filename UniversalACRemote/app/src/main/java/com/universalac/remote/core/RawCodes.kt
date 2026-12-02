package com.universalac.remote.core

/**
 * Parsers for user-supplied IR codes: Pronto hex, plain microsecond lists and
 * Flipper Zero ".ir" files (type: raw). Pure Kotlin so it can be unit-tested.
 */
object RawCodes {

    /** Parses "0000 006D 0022 0002 0157 00AC ..." (learned Pronto, type 0000). */
    fun parsePronto(text: String): IrSignal {
        val words = text.trim().split(Regex("\\s+")).map { it.toInt(16) }
        require(words.size >= 4 && words[0] == 0) { "Only learned Pronto codes (0000 …) are supported" }
        val freq = (1_000_000.0 / (words[1] * 0.241246)).toInt()
        val n1 = words[2]; val n2 = words[3]
        val body = words.drop(4)
        require(body.size >= 2 * (n1 + n2)) { "Pronto code is truncated" }
        val period = 1_000_000.0 / freq
        // Send the once-sequence, or the repeat sequence if there is no once-sequence.
        val seq = if (n1 > 0) body.subList(0, 2 * n1) else body.subList(0, 2 * n2)
        return IrSignal(freq, seq.map { Math.round(it * period).toInt().coerceAtLeast(1) }.toIntArray())
    }

    /** Parses "9000 4500 560 560 ..." or "+9000 -4500 ..." (µs). */
    fun parseMicros(text: String, frequency: Int = 38000): IrSignal {
        val nums = text.trim().split(Regex("[\\s,]+")).filter { it.isNotEmpty() }
            .map { kotlin.math.abs(it.replace("+", "").toDouble()).toInt() }
        require(nums.isNotEmpty()) { "Empty code" }
        return IrSignal(frequency, nums.toIntArray())
    }

    /** Auto-detects Pronto vs microsecond lists. */
    fun parseAny(text: String, frequency: Int = 38000): IrSignal {
        val t = text.trim()
        return if (Regex("^0000\\s+[0-9a-fA-F]{4}\\s").containsMatchIn(t)) parsePronto(t) else parseMicros(t, frequency)
    }

    /** Parses a Flipper Zero .ir file. Returns button-name → signal (raw signals only). */
    fun parseFlipperIr(text: String): Map<String, IrSignal> {
        val out = LinkedHashMap<String, IrSignal>()
        var name: String? = null; var type: String? = null; var freq = 38000; var data: String? = null
        fun flush() {
            val n = name; val d = data
            if (n != null && type == "raw" && d != null) out[n] = parseMicros(d, freq)
            name = null; type = null; freq = 38000; data = null
        }
        for (line in text.lines()) {
            val l = line.trim()
            when {
                l.startsWith("#") -> flush()
                l.startsWith("name:") -> { if (name != null) flush(); name = l.substringAfter(':').trim() }
                l.startsWith("type:") -> type = l.substringAfter(':').trim()
                l.startsWith("frequency:") -> freq = l.substringAfter(':').trim().toIntOrNull() ?: 38000
                l.startsWith("data:") -> data = l.substringAfter(':').trim()
            }
        }
        flush()
        return out
    }

    /**
     * Lookup keys tried (in order) for a state, used by custom code sets.
     * e.g. cool_24_auto, cool_24, cool, on   (or "off" when powered off)
     */
    fun lookupKeys(s: AcState): List<String> {
        if (!s.power) return listOf("off", "power_off", "power")
        val m = s.mode.name.lowercase(); val f = s.fan.name.lowercase()
        val keys = mutableListOf("${m}_${s.temp}_$f", "${m}_${s.temp}", "${m}_$f", m)
        // Flipper universal-AC names.
        if (s.mode == AcMode.COOL) keys += if (s.temp <= 20) listOf("cool_lo", "cool_hi") else listOf("cool_hi", "cool_lo")
        if (s.mode == AcMode.HEAT) keys += if (s.temp >= 26) listOf("heat_hi", "heat_lo") else listOf("heat_lo", "heat_hi")
        if (s.mode == AcMode.DRY) keys += "dh"
        keys += listOf("on", "power_on", "power")
        return keys
    }
}
