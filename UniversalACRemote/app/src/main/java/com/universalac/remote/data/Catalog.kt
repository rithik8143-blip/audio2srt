package com.universalac.remote.data

import android.content.Context
import android.graphics.Color
import org.json.JSONObject

/** How strongly a code set is associated with a brand. */
enum class MatchLevel(val label: String) {
    DOCUMENTED("Reference-tested for this brand"),
    RELATED("Sister-brand protocol"),
    GENERIC("Generic OEM code set – try it"),
    CUSTOM("Your imported codes"),
}

data class CodesetInfo(val id: String, val name: String, val reference: String)

data class Brand(
    val id: String,
    val name: String,
    val color: Int,
    val documented: List<String>,
    val related: List<String>,
    val wifi: String?,
)

data class Candidate(val codeset: CodesetInfo, val level: MatchLevel)

/** Brand → code-set catalog, loaded from assets/catalog.json (edit that file to add brands). */
class Catalog private constructor(
    val brands: List<Brand>,
    val codesets: Map<String, CodesetInfo>,
    private val oemGeneric: List<String>,
    val sourceNote: String,
) {
    fun brand(id: String): Brand? = brands.firstOrNull { it.id == id }

    fun codeset(id: String): CodesetInfo? = codesets[id]

    /** Ordered list of code sets to try for a brand: documented first, then related, then generic OEM sets. */
    fun candidates(brand: Brand, includeAll: Boolean = false): List<Candidate> {
        val out = LinkedHashMap<String, Candidate>()
        brand.documented.forEach { id -> codesets[id]?.let { out[id] = Candidate(it, MatchLevel.DOCUMENTED) } }
        brand.related.forEach { id -> codesets[id]?.let { if (id !in out) out[id] = Candidate(it, MatchLevel.RELATED) } }
        oemGeneric.forEach { id -> codesets[id]?.let { if (id !in out) out[id] = Candidate(it, MatchLevel.GENERIC) } }
        if (includeAll) codesets.values.forEach { if (it.id !in out) out[it.id] = Candidate(it, MatchLevel.GENERIC) }
        return out.values.toList()
    }

    companion object {
        @Volatile private var instance: Catalog? = null

        fun get(ctx: Context): Catalog = instance ?: synchronized(this) {
            instance ?: load(ctx).also { instance = it }
        }

        private fun load(ctx: Context): Catalog {
            val text = ctx.assets.open("catalog.json").bufferedReader().use { it.readText() }
            val root = JSONObject(text)
            val cs = root.getJSONObject("codesets")
            val codesets = LinkedHashMap<String, CodesetInfo>()
            val keys = cs.keys()
            while (keys.hasNext()) {
                val k = keys.next()
                val o = cs.getJSONObject(k)
                codesets[k] = CodesetInfo(k, o.getString("name"), o.optString("reference"))
            }
            fun strList(o: JSONObject, key: String): List<String> {
                val a = o.optJSONArray(key) ?: return emptyList()
                return (0 until a.length()).map { a.getString(it) }
            }
            val brandsArr = root.getJSONArray("brands")
            val brands = (0 until brandsArr.length()).map { i ->
                val b = brandsArr.getJSONObject(i)
                Brand(
                    id = b.getString("id"),
                    name = b.getString("name"),
                    color = runCatching { Color.parseColor(b.optString("color", "#3B82F6")) }.getOrDefault(Color.BLUE),
                    documented = strList(b, "documented"),
                    related = strList(b, "related"),
                    wifi = b.optString("wifi").takeIf { it.isNotEmpty() },
                )
            }
            return Catalog(brands, codesets, strList(root, "oem_generic"), root.optString("source"))
        }
    }
}
