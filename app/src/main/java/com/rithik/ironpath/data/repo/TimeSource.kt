package com.rithik.ironpath.data.repo

import java.time.LocalDate
import java.time.ZoneId

/** Injectable clock so tests can control "today". */
interface TimeSource {
    fun now(): Long
    fun today(): LocalDate

    companion object {
        val SYSTEM: TimeSource = object : TimeSource {
            override fun now(): Long = System.currentTimeMillis()
            override fun today(): LocalDate = LocalDate.now(ZoneId.systemDefault())
        }
    }
}

class FixedTimeSource(var nowMs: Long, var date: LocalDate) : TimeSource {
    override fun now(): Long = nowMs
    override fun today(): LocalDate = date
}
