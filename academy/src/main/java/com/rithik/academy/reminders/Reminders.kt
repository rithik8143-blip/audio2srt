package com.rithik.academy.reminders

import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.core.content.ContextCompat
import androidx.work.CoroutineWorker
import androidx.work.ExistingWorkPolicy
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.WorkManager
import androidx.work.WorkerParameters
import com.rithik.academy.AcademyApp
import com.rithik.academy.MainActivity
import com.rithik.academy.R
import java.util.Calendar
import java.util.concurrent.TimeUnit

/** One gentle daily reminder at the chosen time. No streaks, no guilt (spec §5, §20). */
object Reminders {
    private const val WORK = "daily_reminder"
    const val CHANNEL = "learning"

    fun schedule(context: Context) {
        val s = (context.applicationContext as AcademyApp).prefs.current
        val wm = WorkManager.getInstance(context)
        if (!s.reminderEnabled) { wm.cancelUniqueWork(WORK); return }
        val now = Calendar.getInstance()
        val next = Calendar.getInstance().apply {
            set(Calendar.HOUR_OF_DAY, s.reminderHour); set(Calendar.MINUTE, s.reminderMinute)
            set(Calendar.SECOND, 0); set(Calendar.MILLISECOND, 0)
            if (!after(now)) add(Calendar.DAY_OF_MONTH, 1)
        }
        val req = OneTimeWorkRequestBuilder<ReminderWorker>()
            .setInitialDelay(next.timeInMillis - now.timeInMillis, TimeUnit.MILLISECONDS)
            .build()
        wm.enqueueUniqueWork(WORK, ExistingWorkPolicy.REPLACE, req)
    }

    fun ensureChannel(context: Context) {
        val nm = context.getSystemService(NotificationManager::class.java)
        nm.createNotificationChannel(NotificationChannel(CHANNEL, "Daily learning reminder", NotificationManager.IMPORTANCE_DEFAULT))
    }
}

class ReminderWorker(context: Context, params: WorkerParameters) : CoroutineWorker(context, params) {
    override suspend fun doWork(): Result {
        val app = applicationContext as AcademyApp
        val s = app.prefs.current
        if (s.reminderEnabled && (Build.VERSION.SDK_INT < 33 ||
                ContextCompat.checkSelfPermission(app, android.Manifest.permission.POST_NOTIFICATIONS) == PackageManager.PERMISSION_GRANTED)) {
            Reminders.ensureChannel(app)
            val chapter = app.curriculum.chapter(s.currentLevel, s.currentChapter)
            val pi = PendingIntent.getActivity(app, 0, Intent(app, MainActivity::class.java), PendingIntent.FLAG_IMMUTABLE)
            val n = NotificationCompat.Builder(app, Reminders.CHANNEL)
                .setSmallIcon(R.drawable.ic_stat_academy)
                .setContentTitle("Your hour of study is ready")
                .setContentText("Level ${s.currentLevel} · ${chapter.title}. Pick up where you left off.")
                .setContentIntent(pi)
                .setAutoCancel(true)
                .build()
            NotificationManagerCompat.from(app).notify(1, n)
        }
        Reminders.schedule(app) // next day
        return Result.success()
    }
}
