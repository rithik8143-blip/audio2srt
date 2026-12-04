package com.rithik.academy.data

import android.content.Context
import android.security.keystore.KeyGenParameterSpec
import android.security.keystore.KeyProperties
import android.util.Base64
import com.rithik.academy.ai.ProviderId
import com.rithik.academy.ai.Tier
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import java.security.KeyStore
import javax.crypto.Cipher
import javax.crypto.KeyGenerator
import javax.crypto.SecretKey
import javax.crypto.spec.GCMParameterSpec

enum class ThemeMode { SYSTEM, LIGHT, DARK }

data class Settings(
    val theme: ThemeMode = ThemeMode.SYSTEM,
    val preferredProvider: ProviderId = ProviderId.GEMINI,
    /** "PROVIDER:TIER" -> model id. Empty means the built-in default. */
    val modelOverrides: Map<String, String> = emptyMap(),
    val monthlyBudgetInr: Int = 500,
    val inrPerUsd: Double = 90.0,
    val reminderEnabled: Boolean = false,
    val reminderHour: Int = 20,
    val reminderMinute: Int = 0,
    val auditDone: Boolean = false,
    val auditThreadId: Long = 0,
    val currentLevel: Int = 1,
    val currentChapter: Int = 1,
    /** Highest level the learner may study. Raised only by passing a level exam (Phase 5). */
    val unlockedLevel: Int = 1,
    val autoResearch: Boolean = true,
) {
    fun modelFor(p: ProviderId, t: Tier): String? = modelOverrides["${p.name}:${t.name}"]?.takeIf { it.isNotBlank() }
}

/** Small settings store on SharedPreferences, exposed as a StateFlow (same pattern as the other apps in this repo). */
class Prefs(context: Context) {
    private val sp = context.getSharedPreferences("academy_settings", Context.MODE_PRIVATE)
    private val state = MutableStateFlow(load())
    val flow: StateFlow<Settings> = state
    val current: Settings get() = state.value

    private fun load(): Settings {
        val overrides = sp.getStringSet("modelOverrides", emptySet())!!.mapNotNull {
            val i = it.indexOf('=')
            if (i > 0) it.substring(0, i) to it.substring(i + 1) else null
        }.toMap()
        return Settings(
            theme = runCatching { ThemeMode.valueOf(sp.getString("theme", null) ?: "SYSTEM") }.getOrDefault(ThemeMode.SYSTEM),
            preferredProvider = runCatching { ProviderId.valueOf(sp.getString("provider", null) ?: "GEMINI") }.getOrDefault(ProviderId.GEMINI),
            modelOverrides = overrides,
            monthlyBudgetInr = sp.getInt("budget", 500),
            inrPerUsd = sp.getFloat("inrPerUsd", 90f).toDouble(),
            reminderEnabled = sp.getBoolean("reminderEnabled", false),
            reminderHour = sp.getInt("reminderHour", 20),
            reminderMinute = sp.getInt("reminderMinute", 0),
            auditDone = sp.getBoolean("auditDone", false),
            auditThreadId = sp.getLong("auditThreadId", 0),
            currentLevel = sp.getInt("currentLevel", 1),
            currentChapter = sp.getInt("currentChapter", 1),
            unlockedLevel = sp.getInt("unlockedLevel", 1),
            autoResearch = sp.getBoolean("autoResearch", true),
        )
    }

    fun update(f: (Settings) -> Settings) {
        val s = f(state.value)
        sp.edit()
            .putString("theme", s.theme.name)
            .putString("provider", s.preferredProvider.name)
            .putStringSet("modelOverrides", s.modelOverrides.map { "${it.key}=${it.value}" }.toSet())
            .putInt("budget", s.monthlyBudgetInr)
            .putFloat("inrPerUsd", s.inrPerUsd.toFloat())
            .putBoolean("reminderEnabled", s.reminderEnabled)
            .putInt("reminderHour", s.reminderHour)
            .putInt("reminderMinute", s.reminderMinute)
            .putBoolean("auditDone", s.auditDone)
            .putLong("auditThreadId", s.auditThreadId)
            .putInt("currentLevel", s.currentLevel)
            .putInt("currentChapter", s.currentChapter)
            .putInt("unlockedLevel", s.unlockedLevel)
            .putBoolean("autoResearch", s.autoResearch)
            .apply()
        state.value = s
    }
}

/**
 * API keys, encrypted with an AES-GCM key that never leaves Android Keystore.
 * Keys are never written to backups or logs.
 */
class SecretStore(context: Context) {
    private val sp = context.getSharedPreferences("academy_secrets", Context.MODE_PRIVATE)
    private val alias = "academy_api_keys"
    private val version = MutableStateFlow(0)
    /** Bumps whenever a key changes, so the UI can refresh "configured" badges. */
    val changes: StateFlow<Int> = version

    private fun key(): SecretKey {
        val ks = KeyStore.getInstance("AndroidKeyStore").apply { load(null) }
        (ks.getEntry(alias, null) as? KeyStore.SecretKeyEntry)?.let { return it.secretKey }
        val gen = KeyGenerator.getInstance(KeyProperties.KEY_ALGORITHM_AES, "AndroidKeyStore")
        gen.init(
            KeyGenParameterSpec.Builder(alias, KeyProperties.PURPOSE_ENCRYPT or KeyProperties.PURPOSE_DECRYPT)
                .setBlockModes(KeyProperties.BLOCK_MODE_GCM)
                .setEncryptionPaddings(KeyProperties.ENCRYPTION_PADDING_NONE)
                .setKeySize(256)
                .build()
        )
        return gen.generateKey()
    }

    fun set(provider: ProviderId, apiKey: String?) {
        if (apiKey.isNullOrBlank()) {
            sp.edit().remove(provider.name).apply()
        } else {
            val c = Cipher.getInstance("AES/GCM/NoPadding")
            c.init(Cipher.ENCRYPT_MODE, key())
            val enc = c.doFinal(apiKey.trim().toByteArray())
            val packed = Base64.encodeToString(c.iv, Base64.NO_WRAP) + ":" + Base64.encodeToString(enc, Base64.NO_WRAP)
            sp.edit().putString(provider.name, packed).apply()
        }
        version.value++
    }

    fun get(provider: ProviderId): String? {
        val packed = sp.getString(provider.name, null) ?: return null
        return runCatching {
            val (iv, enc) = packed.split(":").let { Base64.decode(it[0], Base64.NO_WRAP) to Base64.decode(it[1], Base64.NO_WRAP) }
            val c = Cipher.getInstance("AES/GCM/NoPadding")
            c.init(Cipher.DECRYPT_MODE, key(), GCMParameterSpec(128, iv))
            String(c.doFinal(enc))
        }.getOrNull()
    }

    fun has(provider: ProviderId) = sp.contains(provider.name)
}
