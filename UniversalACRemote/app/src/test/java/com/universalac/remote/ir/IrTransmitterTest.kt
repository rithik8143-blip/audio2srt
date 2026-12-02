package com.universalac.remote.ir

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class IrTransmitterTest {
    @Test fun sanitizeMergesZerosAndCapsTail() {
        val out = IrTransmitter.sanitize(intArrayOf(500, 400, 0, 300, 600, 100000))
        // [m500, s400, m0, s300, m600, s100000] -> [500, 700, 600, 20000]
        assertEquals(listOf(500, 700, 600, 20000), out.toList())
    }

    @Test fun sanitizeDropsLeadingSpace() {
        assertEquals(listOf(500, 400), IrTransmitter.sanitize(intArrayOf(0, 300, 500, 400)).toList())
    }

    @Test fun splitKeepsTotalAndChunkLimit() {
        val frame = IntArray(200) { if (it % 2 == 0) 560 else 1690 } + intArrayOf(560, 40000)
        val long = (0 until 12).flatMap { frame.toList() }.toIntArray()
        val chunks = IrTransmitter.split(long)
        assertTrue(chunks.size > 1)
        assertEquals(long.sum().toLong(), chunks.sumOf { c -> c.sum().toLong() })
        chunks.forEach { c -> assertTrue(c.size % 2 == 0) } // each chunk ends on a gap
    }
}
