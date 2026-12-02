package com.universalac.remote.core

import org.junit.Assert.assertEquals
import org.junit.Test

class AcStateTest {
    @Test fun indexRoundTrip() {
        for (i in 0 until AcState.STATE_COUNT) assertEquals(i, AcState.fromIndex(i).index())
    }

    @Test fun indexLayoutMatchesGenerator() {
        // gen.cpp: ((((((power*5+mode)*15+t)*4+fan)*2+swing)*2+turbo)*2+sleep)
        val s = AcState(power = true, mode = AcMode.HEAT, temp = 20, fan = FanSpeed.MEDIUM, swing = true, turbo = false, sleep = true)
        assertEquals(((((((1 * 5 + 2) * 15 + 4) * 4 + 2) * 2 + 1) * 2 + 0) * 2 + 1), s.index())
    }

    @Test fun changeMask() {
        val a = AcState(power = true)
        assertEquals(0, a.changeMask(a))
        assertEquals(AcState.CHANGE_POWER, a.changeMask(a.copy(power = false)))
        assertEquals(AcState.CHANGE_SWING or AcState.CHANGE_SLEEP, a.changeMask(a.copy(swing = true, sleep = true)))
        assertEquals(0, a.changeMask(a.copy(temp = 18, mode = AcMode.DRY)))
    }
}
