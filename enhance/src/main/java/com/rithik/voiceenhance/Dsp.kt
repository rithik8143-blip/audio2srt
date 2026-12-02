package com.rithik.voiceenhance

import kotlin.math.PI
import kotlin.math.abs
import kotlin.math.cos
import kotlin.math.exp
import kotlin.math.log10
import kotlin.math.max
import kotlin.math.min
import kotlin.math.pow
import kotlin.math.sin
import kotlin.math.sqrt

/** DeepFilterNet3 bridge (Rust, see /dfjni). 48 kHz mono, frame = hop() samples. */
object Df {
    init { System.loadLibrary("dfjni") }
    @JvmStatic external fun create(attenLimDb: Float): Long
    @JvmStatic external fun hop(h: Long): Int
    @JvmStatic external fun delay(h: Long): Int
    @JvmStatic external fun sampleRate(h: Long): Int
    @JvmStatic external fun process(h: Long, input: FloatArray, output: FloatArray): Int
    @JvmStatic external fun free(h: Long)

    /** Runs the whole signal through the model with delay compensation. Output has the same length. */
    fun enhance(pcm: FloatArray, onProgress: (Int) -> Unit, isCancelled: () -> Boolean): FloatArray {
        val h = create(100f)
        if (h == 0L) throw RuntimeException("Could not load the enhance model")
        try {
            val hop = hop(h)
            val delay = delay(h)
            val n = pcm.size
            val total = ((n + delay + hop - 1) / hop) * hop
            val chunk = hop * 100
            val inBuf = FloatArray(chunk)
            val outBuf = FloatArray(chunk)
            val enh = FloatArray(n)
            var pos = 0
            var lastPct = -1
            while (pos < total) {
                if (isCancelled()) throw InterruptedException("Cancelled")
                val len = min(chunk, total - pos)
                val inp = if (len == chunk) inBuf else FloatArray(len)
                val out = if (len == chunk) outBuf else FloatArray(len)
                for (j in 0 until len) {
                    val i = pos + j
                    inp[j] = if (i < n) pcm[i] else 0f
                }
                val rc = process(h, inp, out)
                if (rc != 0) throw RuntimeException("Enhance engine error ($rc)")
                for (j in 0 until len) {
                    val oi = pos + j - delay
                    if (oi in 0 until n) enh[oi] = out[j]
                }
                pos += len
                val pct = (pos.toLong() * 100 / total).toInt()
                if (pct != lastPct) { lastPct = pct; onProgress(pct) }
            }
            return enh
        } finally {
            free(h)
        }
    }
}

/** "Studio polish": rumble cut, gentle compression, loudness levelling and a peak limiter. */
object Polish {
    private const val SR = 48000.0

    private class Biquad(private val b0: Double, private val b1: Double, private val b2: Double,
                         private val a1: Double, private val a2: Double) {
        private var x1 = 0.0; private var x2 = 0.0; private var y1 = 0.0; private var y2 = 0.0
        fun run(v: Float): Float {
            val x = v.toDouble()
            val y = b0 * x + b1 * x1 + b2 * x2 - a1 * y1 - a2 * y2
            x2 = x1; x1 = x; y2 = y1; y1 = y
            return y.toFloat()
        }
        companion object {
            fun highPass(fc: Double, q: Double = 0.7071): Biquad {
                val w = 2 * PI * fc / SR; val al = sin(w) / (2 * q); val c = cos(w); val a0 = 1 + al
                return Biquad((1 + c) / 2 / a0, -(1 + c) / a0, (1 + c) / 2 / a0, -2 * c / a0, (1 - al) / a0)
            }
            /** Peaking EQ */
            fun peak(fc: Double, gainDb: Double, q: Double): Biquad {
                val a = 10.0.pow(gainDb / 40); val w = 2 * PI * fc / SR; val al = sin(w) / (2 * q); val c = cos(w)
                val a0 = 1 + al / a
                return Biquad((1 + al * a) / a0, -2 * c / a0, (1 - al * a) / a0, -2 * c / a0, (1 - al / a) / a0)
            }
            fun highShelf(fc: Double, gainDb: Double): Biquad {
                val a = 10.0.pow(gainDb / 40); val w = 2 * PI * fc / SR; val c = cos(w); val s = sin(w)
                val al = s / 2 * sqrt(2.0); val sa = 2 * sqrt(a) * al
                val a0 = (a + 1) - (a - 1) * c + sa
                return Biquad(
                    a * ((a + 1) + (a - 1) * c + sa) / a0, -2 * a * ((a - 1) + (a + 1) * c) / a0,
                    a * ((a + 1) + (a - 1) * c - sa) / a0, 2 * ((a - 1) - (a + 1) * c) / a0,
                    ((a + 1) - (a - 1) * c - sa) / a0
                )
            }
        }
    }

    private fun db(x: Double) = 20 * log10(max(x, 1e-9))
    private fun lin(d: Double) = 10.0.pow(d / 20)

    fun apply(x: FloatArray, targetDb: Double = -18.0) {
        // 1. Tone: cut rumble, reduce mud, add a little presence/air (voice "studio" curve)
        val hp1 = Biquad.highPass(75.0); val hp2 = Biquad.highPass(75.0)
        val mud = Biquad.peak(300.0, -2.5, 1.0)
        val pres = Biquad.peak(3500.0, 2.0, 0.9)
        val air = Biquad.highShelf(9000.0, 2.0)
        for (i in x.indices) x[i] = air.run(pres.run(mud.run(hp2.run(hp1.run(x[i])))))

        // 2. Compressor (feed-forward, soft)
        val thr = -24.0; val ratio = 3.0
        val att = exp(-1.0 / (0.005 * SR)); val rel = exp(-1.0 / (0.150 * SR))
        var env = 0.0
        for (i in x.indices) {
            val lvl = abs(x[i].toDouble())
            env = if (lvl > env) att * env + (1 - att) * lvl else rel * env + (1 - rel) * lvl
            val e = db(env)
            val gr = if (e > thr) (e - thr) * (1 - 1 / ratio) else 0.0
            x[i] = (x[i] * lin(-gr)).toFloat()
        }

        // 3. Loudness: average RMS of voiced 50 ms blocks -> target
        val block = (0.05 * SR).toInt()
        var sum = 0.0; var count = 0
        var b = 0
        while (b + block <= x.size) {
            var s = 0.0
            for (i in b until b + block) s += x[i] * x[i].toDouble()
            val r = sqrt(s / block)
            if (db(r) > -50) { sum += s / block; count++ }
            b += block
        }
        if (count > 0) {
            val rms = sqrt(sum / count)
            val g = lin((targetDb - db(rms)).coerceIn(-20.0, 30.0)).toFloat()
            for (i in x.indices) x[i] *= g
        }

        // 4. Peak limiter at -1 dBFS (instant attack, 60 ms release)
        val ceil = lin(-1.0)
        val relL = exp(-1.0 / (0.060 * SR))
        var gain = 1.0
        for (i in x.indices) {
            val a = abs(x[i].toDouble())
            val need = if (a > ceil) ceil / a else 1.0
            gain = if (need < gain) need else relL * gain + (1 - relL) * min(1.0, need)
            if (gain > need) gain = need
            x[i] = (x[i] * gain).toFloat()
        }
    }

    /** Blend enhanced with original. strength 0..1 */
    fun mix(enh: FloatArray, orig: FloatArray, strength: Float) {
        if (strength >= 0.999f) return
        val d = 1f - strength
        for (i in enh.indices) enh[i] = enh[i] * strength + orig[i] * d
    }
}
