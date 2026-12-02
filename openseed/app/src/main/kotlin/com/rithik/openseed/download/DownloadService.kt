package com.rithik.openseed.download

import android.Manifest
import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.app.Service
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.content.pm.ServiceInfo
import android.net.ConnectivityManager
import android.net.Network
import android.net.NetworkCapabilities
import android.os.Build
import android.os.IBinder
import android.os.PowerManager
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.core.content.ContextCompat
import com.rithik.openseed.OpenSeedApp
import com.rithik.openseed.R
import com.rithik.openseed.engine.DownloadState
import com.rithik.openseed.ui.MainActivity
import com.rithik.openseed.ui.components.formatSpeed
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch

/**
 * Foreground service that keeps BitTorrent transfers running while the app is in the background.
 * It stops itself as soon as nothing is downloading, and enforces the "Wi-Fi only" setting.
 */
class DownloadService : Service() {
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Main.immediate)
    private var wakeLock: PowerManager.WakeLock? = null
    private var netCallback: ConnectivityManager.NetworkCallback? = null
    private val controller get() = (application as OpenSeedApp).container.downloads

    override fun onBind(intent: Intent?): IBinder? = null

    override fun onCreate() {
        super.onCreate()
        Notifications.ensureChannels(this)
        startInForeground(Notifications.progress(this, "Starting downloads…", null))
        wakeLock = (getSystemService(Context.POWER_SERVICE) as PowerManager)
            .newWakeLock(PowerManager.PARTIAL_WAKE_LOCK, "OpenSeed:downloads").apply { setReferenceCounted(false); acquire(6 * 3600_000L) }
        watchNetwork()
        controller.ensureStarted()
        scope.launch { loop() }
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        if (intent?.action == ACTION_PAUSE_ALL) {
            controller.items.value.filter { it.isActive }.forEach { controller.pause(it.hash) }
        }
        return START_STICKY
    }

    private fun startInForeground(n: Notification) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            startForeground(Notifications.ID_PROGRESS, n, ServiceInfo.FOREGROUND_SERVICE_TYPE_DATA_SYNC)
        } else {
            startForeground(Notifications.ID_PROGRESS, n)
        }
    }

    private suspend fun loop() {
        delay(4000) // give the engine time to restore and start torrents
        var idleTicks = 0
        while (scope.isActive) {
            val items = controller.items.value.filter { it.isActive }
            val running = items.filter { it.state in setOf(DownloadState.DOWNLOADING, DownloadState.METADATA, DownloadState.CHECKING, DownloadState.QUEUED) }
            val (down, up) = controller.totalRates.value
            if (running.isEmpty()) {
                if (++idleTicks >= 3) { stopSelfSafely(); return }
            } else {
                idleTicks = 0
                val avg = running.map { it.live?.progress ?: 0f }.average().toFloat()
                val title = if (running.size == 1) running[0].name else "${running.size} downloads"
                val text = if (controller.networkBlocked.value) "Waiting for Wi-Fi" else "↓ ${formatSpeed(down)}  ↑ ${formatSpeed(up)}"
                NotificationManagerCompat.from(this).let { nm ->
                    if (canNotify()) nm.notify(Notifications.ID_PROGRESS, Notifications.progress(this, title, avg, text))
                }
            }
            delay(1500)
        }
    }

    private fun canNotify() = Build.VERSION.SDK_INT < 33 ||
        ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS) == PackageManager.PERMISSION_GRANTED

    private fun watchNetwork() {
        val cm = getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager
        val settings = (application as OpenSeedApp).container.settings
        fun evaluate() {
            scope.launch {
                val wifiOnly = settings.current().wifiOnly
                val caps = cm.getNetworkCapabilities(cm.activeNetwork)
                val unmetered = caps?.hasCapability(NetworkCapabilities.NET_CAPABILITY_NOT_METERED) == true
                controller.setNetworkAllowed(!wifiOnly || unmetered)
            }
        }
        val cb = object : ConnectivityManager.NetworkCallback() {
            override fun onAvailable(network: Network) = evaluate()
            override fun onLost(network: Network) = evaluate()
            override fun onCapabilitiesChanged(network: Network, caps: NetworkCapabilities) = evaluate()
        }
        cm.registerDefaultNetworkCallback(cb)
        netCallback = cb
        scope.launch { settings.settings.first(); evaluate() }
    }

    private fun stopSelfSafely() {
        controller.engine.saveAll()
        stopForeground(STOP_FOREGROUND_REMOVE)
        stopSelf()
    }

    override fun onTimeout(startId: Int, fgsType: Int) {
        // Android 15 limits dataSync services to 6h/day: save state and stop gracefully.
        controller.engine.saveAll()
        stopSelfSafely()
    }

    override fun onDestroy() {
        netCallback?.let { runCatching { (getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager).unregisterNetworkCallback(it) } }
        controller.setNetworkAllowed(true)
        wakeLock?.let { if (it.isHeld) it.release() }
        scope.cancel()
        super.onDestroy()
    }

    companion object {
        const val ACTION_PAUSE_ALL = "com.rithik.openseed.PAUSE_ALL"

        fun start(context: Context) {
            runCatching { ContextCompat.startForegroundService(context, Intent(context, DownloadService::class.java)) }
        }
    }
}

object Notifications {
    const val CH_PROGRESS = "progress"
    const val CH_EVENTS = "events"
    const val ID_PROGRESS = 1

    fun ensureChannels(ctx: Context) {
        val nm = ctx.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        nm.createNotificationChannel(NotificationChannel(CH_PROGRESS, "Download progress", NotificationManager.IMPORTANCE_LOW))
        nm.createNotificationChannel(NotificationChannel(CH_EVENTS, "Finished downloads & alerts", NotificationManager.IMPORTANCE_DEFAULT))
    }

    private fun openApp(ctx: Context, tab: String): PendingIntent = PendingIntent.getActivity(
        ctx, tab.hashCode(),
        Intent(ctx, MainActivity::class.java).putExtra(MainActivity.EXTRA_TAB, tab).addFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP),
        PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT,
    )

    fun progress(ctx: Context, title: String, progress: Float?, text: String? = null): Notification {
        val pauseAll = PendingIntent.getService(
            ctx, 7, Intent(ctx, DownloadService::class.java).setAction(DownloadService.ACTION_PAUSE_ALL),
            PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT,
        )
        return NotificationCompat.Builder(ctx, CH_PROGRESS)
            .setSmallIcon(R.drawable.ic_notification)
            .setContentTitle(title)
            .setContentText(text)
            .setOnlyAlertOnce(true)
            .setOngoing(true)
            .setSilent(true)
            .setContentIntent(openApp(ctx, "downloads"))
            .apply { if (progress != null) setProgress(1000, (progress * 1000).toInt(), false) else setProgress(0, 0, true) }
            .addAction(0, "Pause all", pauseAll)
            .setForegroundServiceBehavior(NotificationCompat.FOREGROUND_SERVICE_IMMEDIATE)
            .build()
    }

    private fun post(ctx: Context, id: Int, title: String, text: String, tab: String) {
        if (Build.VERSION.SDK_INT >= 33 && ContextCompat.checkSelfPermission(ctx, Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED) return
        ensureChannels(ctx)
        val n = NotificationCompat.Builder(ctx, CH_EVENTS)
            .setSmallIcon(R.drawable.ic_notification)
            .setContentTitle(title)
            .setContentText(text)
            .setStyle(NotificationCompat.BigTextStyle().bigText(text))
            .setAutoCancel(true)
            .setContentIntent(openApp(ctx, tab))
            .build()
        NotificationManagerCompat.from(ctx).notify(id, n)
    }

    fun completed(ctx: Context, name: String) = post(ctx, name.hashCode(), "Download complete", name, "library")
    fun suspicious(ctx: Context, name: String, why: String) = post(ctx, name.hashCode() + 1, "Paused: suspicious files", "$name — $why", "downloads")
    fun error(ctx: Context, name: String, why: String) = post(ctx, name.hashCode() + 2, "Download problem", "$name — $why", "downloads")
}
