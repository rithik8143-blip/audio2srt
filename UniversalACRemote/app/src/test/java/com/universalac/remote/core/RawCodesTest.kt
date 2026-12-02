package com.universalac.remote.core

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class RawCodesTest {
    @Test fun prontoLearned() {
        val s = RawCodes.parsePronto("0000 006D 0002 0000 0157 00AC 0015 0016")
        assertTrue(s.frequency in 37_900..38_100)
        assertEquals(4, s.pattern.size)
        assertTrue(s.pattern[0] in 8_950..9_100) // 0x157 periods ≈ 9 ms
    }

    @Test fun microsList() {
        val s = RawCodes.parseAny("+9000 -4500 560, 560", 36000)
        assertEquals(36000, s.frequency)
        assertEquals(listOf(9000, 4500, 560, 560), s.pattern.toList())
    }

    @Test fun flipperIrFile() {
        val f = """
            Filetype: IR signals file
            Version: 1
            #
            name: Off
            type: raw
            frequency: 38000
            duty_cycle: 0.330000
            data: 3000 1600 500 1100 500 300
            #
            name: Cool_hi
            type: raw
            frequency: 38000
            duty_cycle: 0.330000
            data: 3000 1600 500 300 500 1100
        """.trimIndent()
        val m = RawCodes.parseFlipperIr(f)
        assertEquals(setOf("Off", "Cool_hi"), m.keys)
        assertEquals(6, m.getValue("Off").pattern.size)
    }

    @Test fun lookupKeysOrder() {
        val k = RawCodes.lookupKeys(AcState(power = true, mode = AcMode.COOL, temp = 24, fan = FanSpeed.AUTO))
        assertEquals("cool_24_auto", k[0])
        assertTrue(k.contains("cool_hi"))
        assertEquals(listOf("off", "power_off", "power"), RawCodes.lookupKeys(AcState()))
    }
}
