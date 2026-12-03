package com.rithik.productivity.reminders

import android.Manifest
import android.app.AlarmManager
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.core.content.ContextCompat
import com.rithik.productivity.ProductivityApp
import com.rithik.productivity.R
import com.rithik.productivity.core.domain.ReminderScheduler
import com.rithik.productivity.ui.MainActivity
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch

/**
 * Schedules only reminders the user configured. Uses inexact, Doze-friendly alarms
 * (setAndAllowWhileIdle) – no exact-alarm permission is requested because a reminder a few
 * minutes late is acceptable for personal tasks.
 */
class AlarmReminderScheduler(private val context: Context) : ReminderScheduler {
    private val alarms get() = context.getSystemService(AlarmManager::class.java)

    private fun reminderIntent(reminderId: String) = Intent(context, ReminderReceiver::class.java)
        .setAction(ACTION_FIRE).putExtra(EXTRA_REMINDER_ID, reminderId)

    override fun schedule(reminderId: String, notificationId: Int, triggerAtMillis: Long) {
        val pi = PendingIntent.getBroadcast(context, notificationId, reminderIntent(reminderId),
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE)
        alarms.setAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, triggerAtMillis, pi)
    }

    override fun cancel(reminderId: String, notificationId: Int) {
        val pi = PendingIntent.getBroadcast(context, notificationId, reminderIntent(reminderId),
            PendingIntent.FLAG_NO_CREATE or PendingIntent.FLAG_IMMUTABLE) ?: return
        alarms.cancel(pi)
        pi.cancel()
    }

    override fun scheduleRollover(atMillis: Long?) {
        val intent = Intent(context, SystemEventsReceiver::class.java).setAction(ACTION_ROLLOVER)
        if (atMillis == null) {
            PendingIntent.getBroadcast(context, ROLLOVER_REQUEST, intent, PendingIntent.FLAG_NO_CREATE or PendingIntent.FLAG_IMMUTABLE)
                ?.let { alarms.cancel(it); it.cancel() }
            return
        }
        val pi = PendingIntent.getBroadcast(context, ROLLOVER_REQUEST, intent, PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE)
        alarms.setAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, atMillis, pi)
    }

    companion object {
        const val ACTION_FIRE = "com.rithik.productivity.REMINDER"
        const val ACTION_ROLLOVER = "com.rithik.productivity.ROLLOVER"
        const val EXTRA_REMINDER_ID = "reminderId"
        private const val ROLLOVER_REQUEST = 7
    }
}

object Notifications {
    const val CHANNEL_ID = "task_reminders"

    fun createChannel(context: Context) {
        val ch = NotificationChannel(CHANNEL_ID, "Task reminders", NotificationManager.IMPORTANCE_DEFAULT).apply {
            description = "Reminders you set on individual tasks"
        }
        context.getSystemService(NotificationManager::class.java).createNotificationChannel(ch)
    }

    fun canPost(context: Context): Boolean {
        if (Build.VERSION.SDK_INT >= 33 &&
            ContextCompat.checkSelfPermission(context, Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED
        ) return false
        return NotificationManagerCompat.from(context).areNotificationsEnabled()
    }

    fun show(context: Context, id: Int, title: String, text: String) {
        if (!canPost(context)) return // respect the user's denial silently
        val open = PendingIntent.getActivity(
            context, id, Intent(context, MainActivity::class.java).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP),
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE,
        )
        val n = NotificationCompat.Builder(context, CHANNEL_ID)
            .setSmallIcon(R.drawable.ic_notification)
            .setContentTitle(title)
            .setContentText(text)
            .setContentIntent(open)
            .setAutoCancel(true)
            .setCategory(NotificationCompat.CATEGORY_REMINDER)
            .build()
        try { NotificationManagerCompat.from(context).notify(id, n) } catch (_: SecurityException) { }
    }
}

private val receiverScope = CoroutineScope(SupervisorJob() + Dispatchers.IO)

private fun BroadcastReceiver.runAsync(block: suspend () -> Unit) {
    val pending = goAsync()
    receiverScope.launch {
        try { block() } catch (_: Throwable) { } finally { pending.finish() }
    }
}

class ReminderReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action != AlarmReminderScheduler.ACTION_FIRE) return
        val id = intent.getStringExtra(AlarmReminderScheduler.EXTRA_REMINDER_ID) ?: return
        val app = context.applicationContext as ProductivityApp
        runAsync {
            val notice = app.container.repository.onReminderFired(id) ?: return@runAsync
            val label = when (notice.periodType) {
                com.rithik.productivity.core.model.PeriodType.DAILY -> "Today's task"
                com.rithik.productivity.core.model.PeriodType.WEEKLY -> "This week's task"
                com.rithik.productivity.core.model.PeriodType.MONTHLY -> "This month's objective"
            }
            Notifications.show(context, notice.notificationId, notice.title, "Reminder · $label")
        }
    }
}

/** Device restart, clock / time zone changes, app update, and the optional period rollover wake-up. */
class SystemEventsReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        val app = context.applicationContext as ProductivityApp
        runAsync {
            val repo = app.container.repository
            repo.reconcile()
            repo.rescheduleReminders()
        }
    }
}
