package com.rithik.academy.backup

import android.content.ContentValues
import android.content.Context
import android.database.Cursor
import android.database.sqlite.SQLiteDatabase
import android.net.Uri
import com.rithik.academy.data.AcademyDb
import com.rithik.academy.data.Prefs
import com.rithik.academy.data.ThemeMode
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONArray
import org.json.JSONObject
import java.security.MessageDigest

/** Pure format/validation logic (unit-tested). */
object BackupFormat {
    const val FORMAT = "academy-backup"
    const val SCHEMA_VERSION = 1

    val TABLES = listOf("lessons", "chapter_progress", "bookmarks", "notes", "threads", "messages", "memory", "sessions",
        "projects", "tasks", "docs", "milestones", "proposals", "assessments", "usage")

    fun sha256(s: String): String = MessageDigest.getInstance("SHA-256").digest(s.toByteArray())
        .joinToString("") { "%02x".format(it) }

    /** `data` is kept as a string so the checksum covers exactly the bytes that were written. */
    fun wrap(data: String, appVersion: String, createdAt: Long): String = JSONObject()
        .put("format", FORMAT)
        .put("schemaVersion", SCHEMA_VERSION)
        .put("appVersion", appVersion)
        .put("createdAt", createdAt)
        .put("sha256", sha256(data))
        .put("data", data)
        .toString()

    sealed class Check {
        data class Ok(val data: JSONObject, val counts: Map<String, Int>, val createdAt: Long, val appVersion: String) : Check()
        data class Bad(val reason: String) : Check()
    }

    fun validate(text: String): Check {
        val root = runCatching { JSONObject(text) }.getOrNull() ?: return Check.Bad("This file is not a backup (not valid JSON).")
        if (root.optString("format") != FORMAT) return Check.Bad("This file is not a Business Academy backup.")
        val v = root.optInt("schemaVersion", -1)
        if (v < 1) return Check.Bad("Backup version is missing.")
        if (v > SCHEMA_VERSION) return Check.Bad("This backup is from a newer app version ($v). Update the app first.")
        val data = root.optString("data")
        if (data.isEmpty()) return Check.Bad("Backup has no data.")
        if (sha256(data) != root.optString("sha256")) return Check.Bad("Backup is damaged (checksum mismatch). Nothing was changed.")
        val obj = runCatching { JSONObject(data) }.getOrNull() ?: return Check.Bad("Backup data is unreadable.")
        val tables = obj.optJSONObject("tables") ?: return Check.Bad("Backup has no tables.")
        val counts = TABLES.associateWith { tables.optJSONArray(it)?.length() ?: 0 }
        return Check.Ok(obj, counts, root.optLong("createdAt"), root.optString("appVersion"))
    }
}

class BackupService(private val context: Context, private val db: AcademyDb, private val prefs: Prefs) {

    suspend fun export(uri: Uri, appVersion: String): Map<String, Int> = withContext(Dispatchers.IO) {
        val sql = db.openHelper.readableDatabase
        val tables = JSONObject()
        val counts = LinkedHashMap<String, Int>()
        for (t in BackupFormat.TABLES) {
            val rows = JSONArray()
            sql.query("SELECT * FROM `$t`").use { c ->
                while (c.moveToNext()) {
                    val row = JSONObject()
                    for (i in 0 until c.columnCount) {
                        val name = c.getColumnName(i)
                        when (c.getType(i)) {
                            Cursor.FIELD_TYPE_NULL -> row.put(name, JSONObject.NULL)
                            Cursor.FIELD_TYPE_INTEGER -> row.put(name, c.getLong(i))
                            Cursor.FIELD_TYPE_FLOAT -> row.put(name, c.getDouble(i))
                            Cursor.FIELD_TYPE_STRING -> row.put(name, c.getString(i))
                            else -> Unit
                        }
                    }
                    rows.put(row)
                }
            }
            tables.put(t, rows)
            counts[t] = rows.length()
        }
        val s = prefs.current
        // API keys are deliberately NOT included.
        val p = JSONObject()
            .put("theme", s.theme.name).put("monthlyBudgetInr", s.monthlyBudgetInr).put("inrPerUsd", s.inrPerUsd)
            .put("reminderEnabled", s.reminderEnabled).put("reminderHour", s.reminderHour).put("reminderMinute", s.reminderMinute)
            .put("auditDone", s.auditDone).put("auditThreadId", s.auditThreadId)
            .put("currentLevel", s.currentLevel).put("currentChapter", s.currentChapter).put("unlockedLevel", s.unlockedLevel)
        val data = JSONObject().put("tables", tables).put("prefs", p).toString()
        val text = BackupFormat.wrap(data, appVersion, System.currentTimeMillis())
        context.contentResolver.openOutputStream(uri, "wt")?.use { it.write(text.toByteArray()) }
            ?: error("Could not open the file for writing.")
        // Read back and verify what was written.
        val back = context.contentResolver.openInputStream(uri)?.use { it.readBytes().decodeToString() }
        check(back != null && BackupFormat.validate(back) is BackupFormat.Check.Ok) { "Backup was written but failed verification." }
        counts
    }

    suspend fun inspect(uri: Uri): BackupFormat.Check = withContext(Dispatchers.IO) {
        val text = runCatching { context.contentResolver.openInputStream(uri)?.use { it.readBytes().decodeToString() } }.getOrNull()
            ?: return@withContext BackupFormat.Check.Bad("Could not read that file.")
        BackupFormat.validate(text)
    }

    /** Replaces all local data in one transaction. If anything fails, nothing changes. */
    suspend fun restore(ok: BackupFormat.Check.Ok) = withContext(Dispatchers.IO) {
        val tables = ok.data.getJSONObject("tables")
        db.runInTransaction(Runnable {
            val sql = db.openHelper.writableDatabase
            for (t in BackupFormat.TABLES) {
                sql.delete(t, null, null)
                val rows = tables.optJSONArray(t) ?: continue
                for (i in 0 until rows.length()) {
                    val row = rows.getJSONObject(i)
                    val cv = ContentValues()
                    row.keys().forEach { k ->
                        when (val v = row.get(k)) {
                            JSONObject.NULL -> cv.putNull(k)
                            is Int -> cv.put(k, v.toLong())
                            is Long -> cv.put(k, v)
                            is Double -> cv.put(k, v)
                            is Boolean -> cv.put(k, if (v) 1L else 0L)
                            is Number -> cv.put(k, v.toDouble())
                            else -> cv.put(k, v.toString())
                        }
                    }
                    sql.insert(t, SQLiteDatabase.CONFLICT_REPLACE, cv)
                }
            }
        })
        ok.data.optJSONObject("prefs")?.let { p ->
            prefs.update {
                it.copy(
                    theme = runCatching { ThemeMode.valueOf(p.optString("theme")) }.getOrDefault(it.theme),
                    monthlyBudgetInr = p.optInt("monthlyBudgetInr", it.monthlyBudgetInr),
                    inrPerUsd = p.optDouble("inrPerUsd", it.inrPerUsd),
                    reminderEnabled = p.optBoolean("reminderEnabled", it.reminderEnabled),
                    reminderHour = p.optInt("reminderHour", it.reminderHour),
                    reminderMinute = p.optInt("reminderMinute", it.reminderMinute),
                    auditDone = p.optBoolean("auditDone", it.auditDone),
                    auditThreadId = p.optLong("auditThreadId", it.auditThreadId),
                    currentLevel = p.optInt("currentLevel", it.currentLevel),
                    currentChapter = p.optInt("currentChapter", it.currentChapter),
                    unlockedLevel = p.optInt("unlockedLevel", it.unlockedLevel),
                )
            }
        }
    }
}
