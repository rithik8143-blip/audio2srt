package com.universalac.remote.net

import com.universalac.remote.core.AcMode
import com.universalac.remote.core.AcState
import com.universalac.remote.core.FanSpeed
import org.json.JSONArray
import org.json.JSONObject
import java.io.IOException
import java.net.HttpURLConnection
import java.net.URL

/**
 * Minimal Samsung SmartThings REST client for Wi-Fi Samsung ACs
 * (no IR blaster needed). Uses a Personal Access Token from
 * https://account.smartthings.com/tokens — note SmartThings PATs are only
 * valid for 24 hours, so the user must paste a fresh one when it expires.
 * All calls are blocking: run them on a background thread.
 */
class SmartThings(private val token: String) {

    data class Device(val id: String, val label: String, val isAc: Boolean)
    data class Status(val power: Boolean?, val roomTemp: Double?, val setpoint: Double?, val mode: String?)

    class ApiException(msg: String, val code: Int) : IOException(msg)

    fun listDevices(): List<Device> {
        val items = JSONObject(request("GET", "/devices", null)).optJSONArray("items") ?: JSONArray()
        return (0 until items.length()).map { i ->
            val d = items.getJSONObject(i)
            var ac = false
            val comps = d.optJSONArray("components") ?: JSONArray()
            for (c in 0 until comps.length()) {
                val caps = comps.getJSONObject(c).optJSONArray("capabilities") ?: continue
                for (k in 0 until caps.length()) if (caps.getJSONObject(k).optString("id") == "airConditionerMode") ac = true
            }
            Device(d.getString("deviceId"), d.optString("label").ifEmpty { d.optString("name", "Device") }, ac)
        }.sortedByDescending { it.isAc }
    }

    fun status(deviceId: String): Status {
        val main = JSONObject(request("GET", "/devices/$deviceId/status", null))
            .optJSONObject("components")?.optJSONObject("main") ?: return Status(null, null, null, null)
        fun value(cap: String, attr: String): Any? =
            main.optJSONObject(cap)?.optJSONObject(attr)?.opt("value")?.takeIf { it != JSONObject.NULL }
        return Status(
            power = (value("switch", "switch") as? String)?.let { it == "on" },
            roomTemp = (value("temperatureMeasurement", "temperature") as? Number)?.toDouble(),
            setpoint = (value("thermostatCoolingSetpoint", "coolingSetpoint") as? Number)?.toDouble(),
            mode = value("airConditionerMode", "airConditionerMode") as? String,
        )
    }

    /** Sends the commands needed to move the AC from [prev] to [state]. */
    fun apply(deviceId: String, state: AcState, prev: AcState?) {
        val cmds = JSONArray()
        fun cmd(cap: String, command: String, vararg args: Any) {
            cmds.put(JSONObject().put("component", "main").put("capability", cap).put("command", command)
                .put("arguments", JSONArray().apply { args.forEach { put(it) } }))
        }
        if (!state.power) {
            cmd("switch", "off")
        } else {
            if (prev == null || !prev.power) cmd("switch", "on")
            if (prev == null || prev.mode != state.mode) cmd("airConditionerMode", "setAirConditionerMode", modeName(state.mode))
            if (prev == null || prev.temp != state.temp) cmd("thermostatCoolingSetpoint", "setCoolingSetpoint", state.temp)
            if (prev == null || prev.fan != state.fan || prev.turbo != state.turbo)
                cmd("airConditionerFanMode", "setFanMode", if (state.turbo) "turbo" else fanName(state.fan))
            if (prev == null || prev.swing != state.swing)
                cmd("fanOscillationMode", "setFanOscillationMode", if (state.swing) "all" else "fixed")
        }
        if (cmds.length() == 0) return
        request("POST", "/devices/$deviceId/commands", JSONObject().put("commands", cmds).toString())
    }

    private fun modeName(m: AcMode) = when (m) {
        AcMode.AUTO -> "auto"; AcMode.COOL -> "cool"; AcMode.HEAT -> "heat"; AcMode.DRY -> "dry"; AcMode.FAN -> "wind"
    }

    private fun fanName(f: FanSpeed) = when (f) {
        FanSpeed.AUTO -> "auto"; FanSpeed.LOW -> "low"; FanSpeed.MEDIUM -> "medium"; FanSpeed.HIGH -> "high"
    }

    private fun request(method: String, path: String, body: String?): String {
        val conn = URL("https://api.smartthings.com/v1$path").openConnection() as HttpURLConnection
        try {
            conn.requestMethod = method
            conn.connectTimeout = 10_000; conn.readTimeout = 15_000
            conn.setRequestProperty("Authorization", "Bearer $token")
            conn.setRequestProperty("Accept", "application/json")
            if (body != null) {
                conn.doOutput = true
                conn.setRequestProperty("Content-Type", "application/json")
                conn.outputStream.use { it.write(body.toByteArray()) }
            }
            val code = conn.responseCode
            val text = (if (code in 200..299) conn.inputStream else conn.errorStream)?.bufferedReader()?.use { it.readText() } ?: ""
            if (code == 401) throw ApiException("SmartThings token expired or invalid (tokens last 24 h). Paste a new one in Settings.", code)
            if (code !in 200..299) throw ApiException("SmartThings error $code: ${text.take(200)}", code)
            return text
        } finally {
            conn.disconnect()
        }
    }
}
