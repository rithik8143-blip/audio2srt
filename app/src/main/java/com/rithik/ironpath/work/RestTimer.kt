package com.rithik.ironpath.work

import android.Manifest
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
import androidx.work.workDataOf
import com.rithik.ironpath.MainActivity
import com.rithik.ironpath.R
import java.util.concurrent.TimeUnit

/**
 * Schedules a "rest finished" notification so the user is alerted even if the phone is locked or the app is in the
 * background. The countdown itself lives in Room (restEndsAtMs) and the UI; this is only the alert.
 */
class RestTimerScheduler(private val context: Context) {

    fun schedule(endsAtMs: Long, nextLabel: String) {
        val delay = (endsAtMs - System.currentTimeMillis()).coerceAtLeast(0)
        val req = OneTimeWorkRequestBuilder<RestDoneWorker>()
            .setInitialDelay(delay, TimeUnit.MILLISECONDS)
            .setInputData(workDataOf(KEY_LABEL to nextLabel))
            .addTag(WORK_NAME)
            .build()
        try {
            WorkManager.getInstance(context).enqueueUniqueWork(WORK_NAME, ExistingWorkPolicy.REPLACE, req)
        } catch (_: IllegalStateException) {
            // WorkManager not initialised (e.g. some test environments) – the in-app timer still works.
        }
    }

    fun cancel() {
        try { WorkManager.getInstance(context).cancelUniqueWork(WORK_NAME) } catch (_: IllegalStateException) { }
        NotificationManagerCompat.from(context).cancel(NOTIFICATION_ID)
    }

    companion object {
        const val WORK_NAME = "ironpath_rest_timer"
        const val CHANNEL_ID = "rest_timer"
        const val KEY_LABEL = "label"
        const val NOTIFICATION_ID = 4101

        fun createChannel(context: Context) {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                val ch = NotificationChannel(CHANNEL_ID, "Rest timer", NotificationManager.IMPORTANCE_HIGH).apply {
                    description = "Alerts you when your rest period between sets is over"
                    enableVibration(true)
                    vibrationPattern = longArrayOf(0, 300, 150, 300)
                }
                context.getSystemService(NotificationManager::class.java).createNotificationChannel(ch)
            }
        }

        fun canNotify(context: Context): Boolean =
            Build.VERSION.SDK_INT < 33 ||
                ContextCompat.checkSelfPermission(context, Manifest.permission.POST_NOTIFICATIONS) == PackageManager.PERMISSION_GRANTED
    }
}

class RestDoneWorker(context: Context, params: WorkerParameters) : CoroutineWorker(context, params) {
    override suspend fun doWork(): Result {
        if (!RestTimerScheduler.canNotify(applicationContext)) return Result.success()
        val label = inputData.getString(RestTimerScheduler.KEY_LABEL) ?: "Next set"
        val open = PendingIntent.getActivity(
            applicationContext, 0,
            Intent(applicationContext, MainActivity::class.java).addFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP or Intent.FLAG_ACTIVITY_CLEAR_TOP),
            PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT
        )
        val n = NotificationCompat.Builder(applicationContext, RestTimerScheduler.CHANNEL_ID)
            .setSmallIcon(R.drawable.ic_stat_ironpath)
            .setContentTitle("Rest complete")
            .setContentText(label)
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setCategory(NotificationCompat.CATEGORY_ALARM)
            .setAutoCancel(true)
            .setContentIntent(open)
            .build()
        try {
            NotificationManagerCompat.from(applicationContext).notify(RestTimerScheduler.NOTIFICATION_ID, n)
        } catch (_: SecurityException) {
            // Permission revoked between the check and the call – nothing else to do.
        }
        return Result.success()
    }
}
