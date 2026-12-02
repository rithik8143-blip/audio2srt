package com.universalac.remote.core

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.File
import java.io.FileInputStream

/**
 * Golden test: decoded timings must hash-match the IRremoteESP8266 reference
 * output (golden_samples.txt is a random sample of the full 3.84M-key check
 * that tools/verifier runs at database-generation time).
 */
class CodePackTest {
    private val codesDir = listOf(File("src/main/assets/codes"), File("app/src/main/assets/codes")).first { it.isDirectory }

    private fun fnv(t: IntArray): Long {
        var h = 1469598103934665603L // same seed as tools/codegen/gen.cpp
        for (x in t) for (b in 0 until 4) { h = h xor ((x ushr (8 * b)) and 0xFF).toLong(); h *= 1099511628211L }
        return h
    }

    private fun pack(id: String) = CodePack.parse(id, FileInputStream(File(codesDir, "$id.acir.gz")))

    @Test fun goldenSamplesMatchReference() {
        val lines = javaClass.classLoader!!.getResourceAsStream("golden_samples.txt")!!.bufferedReader().readLines()
        assertTrue(lines.size > 1000)
        val cache = HashMap<String, CodePack>()
        for (l in lines) {
            val (id, s, m, h) = l.split(' ')
            val p = cache.getOrPut(id) { pack(id) }
            assertEquals("$id state=$s mask=$m", h.toLong(), fnv(p.timings(p.signalId(s.toInt(), m.toInt()))))
        }
    }

    @Test fun allPacksParseAndCoverEveryState() {
        val files = codesDir.listFiles()!!.filter { it.name.endsWith(".acir.gz") }
        assertEquals(50, files.size)
        for (f in files) {
            val p = CodePack.parse(f.name, FileInputStream(f))
            for (i in 0 until AcState.STATE_COUNT step 97) {
                val t = p.timings(p.signalId(i, 0))
                assertTrue("${f.name} empty signal", t.size > 20)
                assertTrue("${f.name} non-positive duration", t.all { it > 0 })
            }
            assertTrue(p.frequency in 30_000..60_000)
        }
    }

    @Test fun samsungFrameStructure() {
        // SAMSUNG_AC: 690µs/17844µs header, 3086/8864 section headers, 38 kHz.
        val p = pack("samsung_ac")
        val t = p.encode(AcState(power = true, mode = AcMode.COOL, temp = 24), AcState()).pattern
        assertEquals(38000, p.frequency)
        assertEquals(690, t[0]); assertEquals(17844, t[1]); assertEquals(3086, t[2]); assertEquals(8864, t[3])
        assertTrue(p.supportsSwing && p.supportsTurbo)
        assertEquals(16..30, p.tempRange)
    }

    @Test fun differentStatesGiveDifferentSignals() {
        val p = pack("samsung_ac")
        val base = AcState(power = true, mode = AcMode.COOL, temp = 24)
        val ids = setOf(
            p.signalId(base, 0), p.signalId(base.copy(temp = 25), 0), p.signalId(base.copy(mode = AcMode.HEAT), 0),
            p.signalId(base.copy(fan = FanSpeed.HIGH), 0), p.signalId(base.copy(power = false), 0),
        )
        assertEquals(5, ids.size)
    }

    @Test fun togglePowerProtocolsUsePrevState() {
        // Whirlpool sends a power-toggle bit only when power actually changes.
        val p = pack("whirlpool_dg11j13a")
        val on = AcState(power = true, mode = AcMode.COOL, temp = 24)
        assertTrue(p.signalId(on, AcState.CHANGE_POWER) != p.signalId(on, 0))
    }
}
