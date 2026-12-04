package com.rithik.academy

import android.app.Application
import com.rithik.academy.backup.BackupService
import com.rithik.academy.content.ContentRepository
import com.rithik.academy.curriculum.Curriculum
import com.rithik.academy.data.AcademyDb
import com.rithik.academy.data.Prefs
import com.rithik.academy.docs.DocumentService
import com.rithik.academy.mentor.LearnService
import com.rithik.academy.reminders.Reminders
import com.rithik.academy.workspace.RoadmapService
import com.rithik.academy.workspace.WorkspaceSeed
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch
import java.security.KeyStore

/**
 * Manual service locator. Fully offline: no network permission, no AI providers.
 * An optional local model can be added later as another service without touching the screens.
 */
class AcademyApp : Application() {
    val scope = CoroutineScope(SupervisorJob() + Dispatchers.Default)
    lateinit var db: AcademyDb; private set
    lateinit var prefs: Prefs; private set
    lateinit var curriculum: Curriculum; private set
    lateinit var content: ContentRepository; private set
    lateinit var learn: LearnService; private set
    lateinit var roadmap: RoadmapService; private set
    lateinit var backup: BackupService; private set
    lateinit var documents: DocumentService; private set

    override fun onCreate() {
        super.onCreate()
        db = AcademyDb.create(this)
        prefs = Prefs(this)
        curriculum = Curriculum.parse(assets.open("curriculum.json").bufferedReader().use { it.readText() })
        content = ContentRepository { path -> runCatching { assets.open(path).bufferedReader().use { it.readText() } }.getOrNull() }
        learn = LearnService(db, prefs, curriculum, content)
        roadmap = RoadmapService(db)
        backup = BackupService(this, db, prefs)
        documents = DocumentService(this, db)
        if (!prefs.current.offlineMigrated) migrateToOffline()
        scope.launch { WorkspaceSeed.seedIfEmpty(db) }
        Reminders.schedule(this)
    }

    /** One-time cleanup of the v1 cloud-AI era: wipe stored API keys and their Keystore key. User data is kept. */
    private fun migrateToOffline() {
        runCatching { deleteSharedPreferences("academy_secrets") }
        runCatching {
            KeyStore.getInstance("AndroidKeyStore").apply { load(null) }.deleteEntry("academy_api_keys")
        }
        prefs.dropLegacyKeys()
        prefs.update { it.copy(offlineMigrated = true) }
    }

    val versionName: String
        get() = runCatching { packageManager.getPackageInfo(packageName, 0).versionName }.getOrNull() ?: "?"

}
