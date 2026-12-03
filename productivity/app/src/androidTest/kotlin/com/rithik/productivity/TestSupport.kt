package com.rithik.productivity

import com.rithik.productivity.core.domain.ReminderScheduler
import com.rithik.productivity.core.domain.TimeSource
import java.time.Instant
import java.time.LocalDateTime
import java.time.ZoneId

/** Controllable clock for crossing midnights, week/month boundaries and time zones in tests. */
class FakeTime(var instant: Instant, var zoneId: ZoneId = ZoneId.of("Asia/Kolkata")) : TimeSource {
    override fun now(): Instant = instant
    override fun zone(): ZoneId = zoneId
    fun setLocal(dt: String) { instant = LocalDateTime.parse(dt).atZone(zoneId).toInstant() }

    companion object {
        fun at(dt: String, zone: String = "Asia/Kolkata") = FakeTime(LocalDateTime.parse(dt).atZone(ZoneId.of(zone)).toInstant(), ZoneId.of(zone))
    }
}

class FakeScheduler : ReminderScheduler {
    val scheduled = linkedMapOf<String, Long>()
    val cancelled = mutableListOf<String>()
    var rollover: Long? = null
    override fun schedule(reminderId: String, notificationId: Int, triggerAtMillis: Long) { scheduled[reminderId] = triggerAtMillis }
    override fun cancel(reminderId: String, notificationId: Int) { cancelled += reminderId; scheduled.remove(reminderId) }
    override fun scheduleRollover(atMillis: Long?) { rollover = atMillis }
}
