package com.rithik.cutwise.work

import android.Manifest
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.content.pm.ServiceInfo
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.core.content.ContextCompat
import androidx.work.ForegroundInfo
import androidx.work.WorkManager
import com.rithik.cutwise.CutwiseApp
import com.rithik.cutwise.MainActivity
import com.rithik.cutwise.R
import java.util.UUID

object Notify {
    fun foreground(ctx: Context, notifId: Int, workId: UUID, title: String, text: String, progress: Float?): ForegroundInfo {
        val open = PendingIntent.getActivity(ctx, 0, Intent(ctx, MainActivity::class.java), PendingIntent.FLAG_IMMUTABLE)
        val b = NotificationCompat.Builder(ctx, CutwiseApp.CHANNEL_WORK)
            .setSmallIcon(R.drawable.ic_stat_cutwise)
            .setContentTitle(title)
            .setContentText(text)
            .setOngoing(true)
            .setOnlyAlertOnce(true)
            .setContentIntent(open)
            .addAction(0, "Cancel", WorkManager.getInstance(ctx).createCancelPendingIntent(workId))
        if (progress == null) b.setProgress(0, 0, true) else b.setProgress(1000, (progress * 1000).toInt(), false)
        val n = b.build()
        return if (Build.VERSION.SDK_INT >= 29) ForegroundInfo(notifId, n, ServiceInfo.FOREGROUND_SERVICE_TYPE_DATA_SYNC) else ForegroundInfo(notifId, n)
    }

    fun done(ctx: Context, id: Int, title: String, text: String) {
        if (Build.VERSION.SDK_INT >= 33 && ContextCompat.checkSelfPermission(ctx, Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED) return
        val open = PendingIntent.getActivity(ctx, 0, Intent(ctx, MainActivity::class.java), PendingIntent.FLAG_IMMUTABLE)
        val n = NotificationCompat.Builder(ctx, CutwiseApp.CHANNEL_DONE)
            .setSmallIcon(R.drawable.ic_stat_cutwise).setContentTitle(title).setContentText(text)
            .setAutoCancel(true).setContentIntent(open).build()
        try { NotificationManagerCompat.from(ctx).notify(id, n) } catch (e: SecurityException) { }
    }
}
