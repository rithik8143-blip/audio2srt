package com.rithik.productivity.core.domain

/** Platform alarm scheduling, kept behind an interface so the repository stays testable. */
interface ReminderScheduler {
    fun schedule(reminderId: String, notificationId: Int, triggerAtMillis: Long)
    fun cancel(reminderId: String, notificationId: Int)
    /**
     * Arms (or clears, when null) a silent wake-up shortly after the next period boundary, used only
     * so that reminders the user configured to repeat are created even if the app is not opened.
     */
    fun scheduleRollover(atMillis: Long?)

    object None : ReminderScheduler {
        override fun schedule(reminderId: String, notificationId: Int, triggerAtMillis: Long) {}
        override fun cancel(reminderId: String, notificationId: Int) {}
        override fun scheduleRollover(atMillis: Long?) {}
    }
}
