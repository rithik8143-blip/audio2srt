package com.universalac.remote.core

/** Operating modes. ORDER IS PART OF THE CODE-PACK FORMAT - do not reorder. */
enum class AcMode(val label: String) {
    AUTO("Auto"), COOL("Cool"), HEAT("Heat"), DRY("Dry"), FAN("Fan")
}

/** Fan speeds. ORDER IS PART OF THE CODE-PACK FORMAT - do not reorder. */
enum class FanSpeed(val label: String) {
    AUTO("Auto"), LOW("Low"), MEDIUM("Med"), HIGH("High")
}

/**
 * The complete state the remote sends. AC IR remotes are "stateful": every
 * button press transmits the whole state, so the app keeps the state locally.
 */
data class AcState(
    val power: Boolean = false,
    val mode: AcMode = AcMode.COOL,
    val temp: Int = 24,
    val fan: FanSpeed = FanSpeed.AUTO,
    val swing: Boolean = false,
    val turbo: Boolean = false,
    val sleep: Boolean = false,
) {
    init {
        require(temp in MIN_TEMP..MAX_TEMP) { "temp $temp out of range" }
    }

    /**
     * Index into a code pack's state table. Must match gen.cpp:
     * ((((((power*5+mode)*15+t)*4+fan)*2+swing)*2+turbo)*2+sleep)
     */
    fun index(): Int {
        var i = if (power) 1 else 0
        i = i * 5 + mode.ordinal
        i = i * TEMP_COUNT + (temp - MIN_TEMP)
        i = i * 4 + fan.ordinal
        i = i * 2 + (if (swing) 1 else 0)
        i = i * 2 + (if (turbo) 1 else 0)
        i = i * 2 + (if (sleep) 1 else 0)
        return i
    }

    /** Which toggle-relevant fields changed vs. the previously sent state. */
    fun changeMask(prev: AcState?): Int {
        if (prev == null) return 0
        var m = 0
        if (power != prev.power) m = m or CHANGE_POWER
        if (swing != prev.swing) m = m or CHANGE_SWING
        if (turbo != prev.turbo) m = m or CHANGE_TURBO
        if (sleep != prev.sleep) m = m or CHANGE_SLEEP
        return m
    }

    fun summary(): String = if (!power) "Off" else buildString {
        append(mode.label).append(' ').append(temp).append("°C · Fan ").append(fan.label)
        if (swing) append(" · Swing")
        if (turbo) append(" · Turbo")
        if (sleep) append(" · Sleep")
    }

    companion object {
        const val MIN_TEMP = 16
        const val MAX_TEMP = 30
        const val TEMP_COUNT = MAX_TEMP - MIN_TEMP + 1
        const val STATE_COUNT = 2 * 5 * TEMP_COUNT * 4 * 2 * 2 * 2 // 4800

        const val CHANGE_POWER = 1
        const val CHANGE_SWING = 2
        const val CHANGE_TURBO = 4
        const val CHANGE_SLEEP = 8

        fun fromIndex(index: Int): AcState {
            var i = index
            val sleep = i % 2 == 1; i /= 2
            val turbo = i % 2 == 1; i /= 2
            val swing = i % 2 == 1; i /= 2
            val fan = FanSpeed.values()[i % 4]; i /= 4
            val t = i % TEMP_COUNT; i /= TEMP_COUNT
            val mode = AcMode.values()[i % 5]; i /= 5
            return AcState(i == 1, mode, MIN_TEMP + t, fan, swing, turbo, sleep)
        }
    }
}
