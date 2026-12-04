package com.rithik.englishmastery

import android.database.sqlite.SQLiteDatabase
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.rithik.englishmastery.data.AppDatabase
import com.rithik.englishmastery.data.MistakeEntity
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.annotation.Config

/** Upgrading from v1 (with the recordings table) to v2 drops only that table and keeps all learning data. */
@RunWith(AndroidJUnit4::class)
@Config(sdk = [34])
class MigrationTest {
    @Test
    fun v1ToV2KeepsProgressAndDropsRecordings() = runBlocking {
        val ctx = ApplicationProvider.getApplicationContext<android.content.Context>()
        val name = "migration-test.db"
        fun build() = Room.databaseBuilder(ctx, AppDatabase::class.java, name).addMigrations(AppDatabase.MIGRATION_1_2).build()

        // Create current tables with some progress, then turn the file back into a v1 database.
        build().apply {
            dao().upsertMistake(MistakeEntity(signature = "sva:x", exerciseId = "e", category = "SUBJECT_VERB_AGREEMENT", ruleId = "sva",
                original = "She go.", corrected = "She goes.", wrongPart = "She go", rightPart = "She goes", explanation = "x", ruleText = null,
                exerciseCategory = "x", skill = "GRAMMAR", level = "A1", firstSeen = 1, lastSeen = 1, count = 2, status = "NEW"))
            close()
        }
        val path = ctx.getDatabasePath(name).path
        SQLiteDatabase.openDatabase(path, null, SQLiteDatabase.OPEN_READWRITE).apply {
            execSQL("CREATE TABLE IF NOT EXISTS `recordings` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `promptId` TEXT NOT NULL, `fileName` TEXT NOT NULL)")
            execSQL("INSERT INTO recordings (promptId, fileName) VALUES ('sp-ev-a1', 'a.wav')")
            version = 1
            close()
        }

        val db = build()
        assertEquals(1, db.dao().mistakes().first().size)
        assertEquals(2, db.dao().mistakes().first().first().count)
        val c = db.openHelper.readableDatabase.query("SELECT name FROM sqlite_master WHERE type='table' AND name='recordings'")
        assertFalse("recordings table should be gone", c.moveToFirst())
        c.close()
        assertEquals(2, db.openHelper.readableDatabase.version)
        db.close()
    }
}
