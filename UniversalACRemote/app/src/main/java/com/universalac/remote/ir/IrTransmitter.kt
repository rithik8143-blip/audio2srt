package com.universalac.remote.ir

import android.content.Context
import android.content.pm.PackageManager
import android.hardware.ConsumerIrManager
import com.universalac.remote.core.IrSignal

/**
 * Thin wrapper around Android's ConsumerIrManager (the phone's IR blaster).
 * Phones WITHOUT an IR LED cannot send infrared at all – there is no software workaround.
 */
class IrTransmitter(ctx: Context) {
    private val pm = ctx.packageManager
    private val ir: ConsumerIrManager? =
        ctx.applicationContext.getSystemService(Context.CONSUMER_IR_SERVICE) as? ConsumerIrManager

    /** Hardware + driver both report an emitter. */
    val hasEmitter: Boolean = runCatching {
        ir != null && ir.hasIrEmitter()
    }.getOrDefault(false)

    val featureDeclared: Boolean = pm.hasSystemFeature(PackageManager.FEATURE_CONSUMER_IR)

    /** Carrier ranges the emitter supports, e.g. [30000-57000]. Null if unknown. */
    val carrierRanges: List<IntRange>? = runCatching {
        ir?.carrierFrequencies?.map { it.minFrequency..it.maxFrequency }
    }.getOrNull()

    fun describe(): String = when {
        !hasEmitter -> "No IR emitter detected" + if (featureDeclared) " (feature declared but driver reports none)" else ""
        carrierRanges.isNullOrEmpty() -> "IR emitter ready (carrier ranges not reported)"
        else -> "IR emitter ready · " + carrierRanges.joinToString { "${it.first / 1000.0}–${it.last / 1000.0} kHz" }
    }

    /** Picks the closest frequency the hardware supports. */
    fun effectiveFrequency(wanted: Int): Int {
        val ranges = carrierRanges
        if (ranges.isNullOrEmpty() || ranges.any { wanted in it }) return wanted
        return ranges.flatMap { listOf(it.first, it.last) }.minByOrNull { Math.abs(it - wanted) } ?: wanted
    }

    /**
     * Transmits signals in order. Blocks for the duration of the signal, so call
     * it off the main thread. Long sequences are split at gaps because many IR
     * HALs reject patterns longer than ~2 s.
     */
    @Throws(IrException::class)
    fun transmit(signals: List<IrSignal>, repeat: Int = 1) {
        val mgr = ir
        if (mgr == null || !hasEmitter) throw IrException("This phone has no IR emitter.")
        for (r in 0 until repeat) for (s in signals) {
            for (chunk in split(sanitize(s.pattern))) {
                try {
                    mgr.transmit(effectiveFrequency(s.frequency), chunk)
                } catch (e: Exception) {
                    throw IrException("IR transmit failed: ${e.message ?: e.javaClass.simpleName}", e)
                }
            }
        }
    }

    companion object {
        private const val MAX_TAIL_GAP = 20_000
        private const val MAX_CHUNK_US = 1_800_000L

        /** Removes zero/negative entries (merging neighbours) and caps the trailing gap. */
        fun sanitize(p: IntArray): IntArray {
            val out = ArrayList<Int>(p.size)
            for (idx in p.indices) {
                val v = p[idx]
                val isMark = idx % 2 == 0
                if (v <= 0) continue
                if (out.isEmpty() && !isMark) continue // never start with a space
                val lastIsMark = out.size % 2 == 1
                if (out.isNotEmpty() && lastIsMark == isMark) out[out.size - 1] = out.last() + v else out.add(v)
            }
            if (out.size % 2 == 0 && out.isNotEmpty()) out[out.size - 1] = minOf(out.last(), MAX_TAIL_GAP)
            return out.toIntArray()
        }

        /** Splits a pattern at long gaps so each chunk stays under ~1.8 s. */
        fun split(p: IntArray): List<IntArray> {
            if (p.fold(0L) { a, b -> a + b } <= MAX_CHUNK_US) return listOf(p)
            val chunks = ArrayList<IntArray>()
            var start = 0; var acc = 0L; var lastGapEnd = -1
            var i = 0
            while (i < p.size) {
                acc += p[i]
                if (i % 2 == 1 && p[i] >= 10_000) lastGapEnd = i + 1
                if (acc > MAX_CHUNK_US && lastGapEnd > start) {
                    chunks += p.copyOfRange(start, lastGapEnd)
                    start = lastGapEnd; i = start; acc = 0L; lastGapEnd = -1
                    continue
                }
                i++
            }
            if (start < p.size) chunks += p.copyOfRange(start, p.size)
            return chunks
        }
    }
}

class IrException(msg: String, cause: Throwable? = null) : Exception(msg, cause)
