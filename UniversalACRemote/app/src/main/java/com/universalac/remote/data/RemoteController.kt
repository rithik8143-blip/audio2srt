package com.universalac.remote.data

import android.app.AlarmManager
import android.app.PendingIntent
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.os.Handler
import android.os.Looper
import com.universalac.remote.core.AcState
import com.universalac.remote.ir.IrTransmitter
import com.universalac.remote.net.SmartThings
import java.util.concurrent.Executors

/** Routes a state change to the phone's IR blaster or to SmartThings. */
class RemoteController(ctx: Context) {
    private val app = ctx.applicationContext
    val ir = IrTransmitter(app)
    private val store = ProfileStore(app)
    private val codes = CodeRepository.get(app)
    private val main = Handler(Looper.getMainLooper())

    /**
     * Sends [state] for [profile] (the previous state is profile.state) and
     * persists it. [done] runs on the main thread with an error message or null.
     */
    fun send(profile: Profile, state: AcState, done: ((String?) -> Unit)? = null) {
        val prev = profile.state
        store.save(profile.copy(state = state))
        worker.execute {
            val err = sendBlocking(profile, state, prev)
            if (done != null) main.post { done(err) }
        }
    }

    /** Sends without saving (used by the setup wizard). Blocking variant returns an error or null. */
    fun sendBlocking(profile: Profile, state: AcState, prev: AcState?): String? = try {
        when (profile.connection) {
            Connection.IR -> {
                val signals = codes.encode(profile.codesetId, state, prev)
                ir.transmit(signals, if (store.doubleSend) 2 else 1)
            }
            Connection.SMARTTHINGS -> {
                val token = store.smartThingsToken ?: throw IllegalStateException("Add a SmartThings token in Settings first.")
                val dev = profile.smartThingsDeviceId ?: throw IllegalStateException("No SmartThings device linked.")
                SmartThings(token).apply(dev, state, prev)
            }
        }
        null
    } catch (e: Exception) {
        e.message ?: e.javaClass.simpleName
    }

    fun sendAsync(profile: Profile, state: AcState, prev: AcState?, done: (String?) -> Unit) {
        worker.execute {
            val err = sendBlocking(profile, state, prev)
            main.post { done(err) }
        }
    }

    companion object {
        /** Single worker keeps IR frames strictly ordered. */
        val worker = Executors.newSingleThreadExecutor()
    }
}

/**
 * Phone-side ON/OFF timer: at the chosen time the phone sends the command.
 * (AC protocols encode timers differently per model, so a phone-side timer is
 * the only behaviour that works identically for every brand.) The phone must
 * still be in line of sight of the AC for IR profiles.
 */
object TimerScheduler {
    private const val ACTION = "com.universalac.remote.TIMER"

    private fun pending(ctx: Context, profileId: String, create: Boolean): PendingIntent? {
        val i = Intent(ctx, TimerReceiver::class.java).setAction(ACTION).putExtra("profile", profileId)
        val flags = PendingIntent.FLAG_IMMUTABLE or (if (create) PendingIntent.FLAG_UPDATE_CURRENT else PendingIntent.FLAG_NO_CREATE)
        return PendingIntent.getBroadcast(ctx, profileId.hashCode(), i, flags)
    }

    fun schedule(ctx: Context, profile: Profile, turnOn: Boolean, atMillis: Long) {
        val store = ProfileStore(ctx)
        store.save(profile.copy(timer = AcTimer(turnOn, atMillis)))
        val am = ctx.getSystemService(Context.ALARM_SERVICE) as AlarmManager
        val pi = pending(ctx, profile.id, true)!!
        try {
            am.setExactAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, atMillis, pi)
        } catch (e: SecurityException) {
            // Exact alarms not permitted on this device: fall back to an inexact alarm.
            am.setAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, atMillis, pi)
        }
    }

    fun cancel(ctx: Context, profile: Profile) {
        pending(ctx, profile.id, false)?.let {
            (ctx.getSystemService(Context.ALARM_SERVICE) as AlarmManager).cancel(it); it.cancel()
        }
        ProfileStore(ctx).save(profile.copy(timer = null))
    }

    /** Re-arms timers after reboot. */
    fun rescheduleAll(ctx: Context) {
        ProfileStore(ctx).all().forEach { p -> p.timer?.let { schedule(ctx, p, it.turnOn, it.atMillis) } }
    }
}

class TimerReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action == Intent.ACTION_BOOT_COMPLETED) { TimerScheduler.rescheduleAll(context); return }
        val id = intent.getStringExtra("profile") ?: return
        val store = ProfileStore(context)
        val profile = store.get(id) ?: return
        val t = profile.timer ?: return
        val result = goAsync()
        val target = profile.state.copy(power = t.turnOn)
        val cleared = profile.copy(timer = null)
        store.save(cleared)
        RemoteController(context).send(cleared, target) { result.finish() }
    }
}
