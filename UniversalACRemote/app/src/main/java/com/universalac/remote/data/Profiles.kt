package com.universalac.remote.data

import android.content.Context
import com.universalac.remote.core.AcMode
import com.universalac.remote.core.AcState
import com.universalac.remote.core.FanSpeed
import org.json.JSONArray
import org.json.JSONObject
import java.util.UUID

enum class Connection { IR, SMARTTHINGS }

data class Favourite(val name: String, val state: AcState)

data class AcTimer(val turnOn: Boolean, val atMillis: Long)

data class Profile(
    val id: String = UUID.randomUUID().toString(),
    val name: String,
    val brandId: String,
    val codesetId: String,
    val connection: Connection = Connection.IR,
    val smartThingsDeviceId: String? = null,
    /** True once the user confirmed the AC responded during setup. */
    val verified: Boolean = false,
    val state: AcState = AcState(),
    val favourites: List<Favourite> = emptyList(),
    val timer: AcTimer? = null,
)

/** Persists device profiles, favourites and settings as JSON in SharedPreferences. */
class ProfileStore(ctx: Context) {
    private val prefs = ctx.applicationContext.getSharedPreferences("ac_remote", Context.MODE_PRIVATE)

    fun all(): List<Profile> {
        val raw = prefs.getString("profiles", null) ?: return emptyList()
        return runCatching {
            val arr = JSONArray(raw)
            (0 until arr.length()).map { profileFrom(arr.getJSONObject(it)) }
        }.getOrDefault(emptyList())
    }

    fun get(id: String?): Profile? = all().firstOrNull { it.id == id }

    fun active(): Profile? {
        val list = all()
        return list.firstOrNull { it.id == prefs.getString("active", null) } ?: list.firstOrNull()
    }

    fun setActive(id: String) = prefs.edit().putString("active", id).apply()

    fun save(p: Profile) {
        val list = all().toMutableList()
        val i = list.indexOfFirst { it.id == p.id }
        if (i >= 0) list[i] = p else list += p
        write(list)
    }

    fun delete(id: String) = write(all().filterNot { it.id == id })

    private fun write(list: List<Profile>) {
        val arr = JSONArray()
        list.forEach { arr.put(profileTo(it)) }
        prefs.edit().putString("profiles", arr.toString()).apply()
    }

    var smartThingsToken: String?
        get() = prefs.getString("st_token", null)
        set(v) { prefs.edit().putString("st_token", v).apply() }

    var haptics: Boolean
        get() = prefs.getBoolean("haptics", true)
        set(v) { prefs.edit().putBoolean("haptics", v).apply() }

    /** Send every IR frame twice (helps with weak emitters / long distance). */
    var doubleSend: Boolean
        get() = prefs.getBoolean("double_send", false)
        set(v) { prefs.edit().putBoolean("double_send", v).apply() }

    companion object {
        fun stateTo(s: AcState) = JSONObject().apply {
            put("power", s.power); put("mode", s.mode.name); put("temp", s.temp)
            put("fan", s.fan.name); put("swing", s.swing); put("turbo", s.turbo); put("sleep", s.sleep)
        }

        fun stateFrom(o: JSONObject?): AcState {
            if (o == null) return AcState()
            return AcState(
                power = o.optBoolean("power"),
                mode = runCatching { AcMode.valueOf(o.optString("mode")) }.getOrDefault(AcMode.COOL),
                temp = o.optInt("temp", 24).coerceIn(AcState.MIN_TEMP, AcState.MAX_TEMP),
                fan = runCatching { FanSpeed.valueOf(o.optString("fan")) }.getOrDefault(FanSpeed.AUTO),
                swing = o.optBoolean("swing"), turbo = o.optBoolean("turbo"), sleep = o.optBoolean("sleep"),
            )
        }

        private fun profileTo(p: Profile) = JSONObject().apply {
            put("id", p.id); put("name", p.name); put("brand", p.brandId); put("codeset", p.codesetId)
            put("conn", p.connection.name); put("st", p.smartThingsDeviceId ?: "")
            put("verified", p.verified); put("state", stateTo(p.state))
            put("favs", JSONArray().apply {
                p.favourites.forEach { f -> put(JSONObject().put("name", f.name).put("state", stateTo(f.state))) }
            })
            p.timer?.let { put("timer", JSONObject().put("on", it.turnOn).put("at", it.atMillis)) }
        }

        private fun profileFrom(o: JSONObject): Profile {
            val favs = o.optJSONArray("favs") ?: JSONArray()
            val t = o.optJSONObject("timer")
            return Profile(
                id = o.getString("id"),
                name = o.optString("name", "AC"),
                brandId = o.optString("brand"),
                codesetId = o.optString("codeset"),
                connection = runCatching { Connection.valueOf(o.optString("conn")) }.getOrDefault(Connection.IR),
                smartThingsDeviceId = o.optString("st").takeIf { it.isNotEmpty() },
                verified = o.optBoolean("verified"),
                state = stateFrom(o.optJSONObject("state")),
                favourites = (0 until favs.length()).map {
                    val f = favs.getJSONObject(it); Favourite(f.optString("name"), stateFrom(f.optJSONObject("state")))
                },
                timer = t?.let { AcTimer(it.optBoolean("on"), it.optLong("at")) }
                    ?.takeIf { it.atMillis > System.currentTimeMillis() },
            )
        }
    }
}
