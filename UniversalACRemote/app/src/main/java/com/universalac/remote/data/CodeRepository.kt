package com.universalac.remote.data

import android.content.Context
import com.universalac.remote.core.AcState
import com.universalac.remote.core.CodePack
import com.universalac.remote.core.IrSignal
import com.universalac.remote.core.RawCodes
import org.json.JSONObject
import java.io.File

/** Capabilities shown in the UI for a code set. */
data class Capabilities(val swing: Boolean, val turbo: Boolean, val sleep: Boolean, val temps: IntRange) {
    companion object { val ALL = Capabilities(true, true, true, AcState.MIN_TEMP..AcState.MAX_TEMP) }
}

/** User-imported code set (learned / Pronto / Flipper codes keyed by state). */
class CustomCodeSet(val id: String, val name: String, val brand: String, val frequency: Int, val codes: Map<String, String>) {
    fun encode(state: AcState, prev: AcState?): List<IrSignal> {
        val out = ArrayList<IrSignal>()
        val key = RawCodes.lookupKeys(state).firstOrNull { codes.containsKey(it) }
            ?: throw IllegalStateException("No imported code matches \"${state.summary()}\". Add one of: ${RawCodes.lookupKeys(state).take(3).joinToString()}")
        out += RawCodes.parseAny(codes.getValue(key), frequency)
        if (state.power && prev != null) {
            if (state.swing != prev.swing) codes["swing"]?.let { out += RawCodes.parseAny(it, frequency) }
            if (state.turbo != prev.turbo) codes["turbo"]?.let { out += RawCodes.parseAny(it, frequency) }
            if (state.sleep != prev.sleep) codes["sleep"]?.let { out += RawCodes.parseAny(it, frequency) }
        }
        return out
    }

    fun toJson(): JSONObject = JSONObject().apply {
        put("format", FORMAT); put("id", id); put("name", name); put("brand", brand); put("frequency", frequency)
        put("codes", JSONObject().apply { codes.forEach { (k, v) -> put(k, v) } })
    }

    companion object {
        const val FORMAT = "acremote-codes-v1"
        const val PREFIX = "custom:"

        fun fromJson(o: JSONObject): CustomCodeSet {
            require(o.optString("format") == FORMAT) { "Not an $FORMAT file" }
            val c = o.getJSONObject("codes")
            val map = LinkedHashMap<String, String>()
            val it = c.keys(); while (it.hasNext()) { val k = it.next(); map[k.lowercase()] = c.get(k).let { v ->
                if (v is org.json.JSONArray) (0 until v.length()).joinToString(" ") { i -> v.get(i).toString() } else v.toString()
            } }
            require(map.isNotEmpty()) { "No codes in file" }
            map.values.forEach { RawCodes.parseAny(it) } // validate
            val id = o.optString("id").ifEmpty { "import_" + System.currentTimeMillis() }
            return CustomCodeSet(id, o.optString("name", id), o.optString("brand", "Custom"), o.optInt("frequency", 38000), map)
        }
    }
}

/** Loads generated code packs (assets/codes) and user-imported code sets (files/custom). */
class CodeRepository private constructor(private val ctx: Context) {
    private val packs = HashMap<String, CodePack>()
    private val customDir = File(ctx.filesDir, "custom").apply { mkdirs() }

    @Synchronized
    fun pack(id: String): CodePack = packs.getOrPut(id) {
        ctx.assets.open("codes/$id.acir.gz").use { CodePack.parse(id, it) }
    }

    fun packIds(): List<String> = ctx.assets.list("codes")!!.map { it.removeSuffix(".acir.gz") }.sorted()

    fun encode(codesetId: String, state: AcState, prev: AcState?): List<IrSignal> =
        if (codesetId.startsWith(CustomCodeSet.PREFIX)) custom(codesetId.removePrefix(CustomCodeSet.PREFIX)).encode(state, prev)
        else listOf(pack(codesetId).encode(state, prev))

    fun capabilities(codesetId: String): Capabilities {
        if (codesetId.startsWith(CustomCodeSet.PREFIX)) {
            val c = runCatching { custom(codesetId.removePrefix(CustomCodeSet.PREFIX)) }.getOrNull() ?: return Capabilities.ALL
            return Capabilities("swing" in c.codes, "turbo" in c.codes, "sleep" in c.codes, AcState.MIN_TEMP..AcState.MAX_TEMP)
        }
        val p = pack(codesetId)
        return Capabilities(p.supportsSwing, p.supportsTurbo, p.supportsSleep, p.tempRange)
    }

    fun customSets(): List<CustomCodeSet> = customDir.listFiles()?.mapNotNull {
        runCatching { CustomCodeSet.fromJson(JSONObject(it.readText())) }.getOrNull()
    } ?: emptyList()

    fun custom(id: String): CustomCodeSet = CustomCodeSet.fromJson(JSONObject(File(customDir, "$id.json").readText()))

    /** Imports a .json (acremote-codes-v1) or Flipper .ir file. Returns the stored set. */
    fun importCodes(fileName: String, text: String): CustomCodeSet {
        val set = if (text.trimStart().startsWith("{")) {
            CustomCodeSet.fromJson(JSONObject(text))
        } else {
            val signals = RawCodes.parseFlipperIr(text)
            require(signals.isNotEmpty()) { "No raw IR signals found in $fileName" }
            val freq = signals.values.first().frequency
            val codes = signals.mapKeys { it.key.lowercase().replace(' ', '_') }
                .mapValues { it.value.pattern.joinToString(" ") }
            val id = fileName.substringBeforeLast('.').lowercase().replace(Regex("[^a-z0-9_]+"), "_").ifEmpty { "import" }
            CustomCodeSet(id, fileName.substringBeforeLast('.'), "Imported", freq, codes)
        }
        File(customDir, "${set.id}.json").writeText(set.toJson().toString(2))
        return set
    }

    fun deleteCustom(id: String) { File(customDir, "$id.json").delete() }

    companion object {
        @Volatile private var instance: CodeRepository? = null
        fun get(ctx: Context): CodeRepository = instance ?: synchronized(this) {
            instance ?: CodeRepository(ctx.applicationContext).also { instance = it }
        }
    }
}
