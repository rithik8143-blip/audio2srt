package com.rithik.academy

import android.app.Application
import com.rithik.academy.ai.AiOrchestrator
import com.rithik.academy.backup.BackupService
import com.rithik.academy.curriculum.Curriculum
import com.rithik.academy.data.AcademyDb
import com.rithik.academy.data.Prefs
import com.rithik.academy.data.SecretStore
import com.rithik.academy.mentor.LearnService
import com.rithik.academy.mentor.MentorMode
import com.rithik.academy.mentor.MentorService
import com.rithik.academy.reminders.Reminders
import com.rithik.academy.workspace.RoadmapService
import com.rithik.academy.workspace.WorkspaceSeed
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch

/** Manual service locator. Each piece is swappable later (e.g. a backend AI provider for the public version). */
class AcademyApp : Application() {
    val scope = CoroutineScope(SupervisorJob() + Dispatchers.Default)
    lateinit var db: AcademyDb; private set
    lateinit var prefs: Prefs; private set
    lateinit var secrets: SecretStore; private set
    lateinit var curriculum: Curriculum; private set
    lateinit var ai: AiOrchestrator; private set
    lateinit var mentor: MentorService; private set
    lateinit var learn: LearnService; private set
    lateinit var roadmap: RoadmapService; private set
    lateinit var backup: BackupService; private set

    override fun onCreate() {
        super.onCreate()
        db = AcademyDb.create(this)
        prefs = Prefs(this)
        secrets = SecretStore(this)
        curriculum = Curriculum.parse(assets.open("curriculum.json").bufferedReader().use { it.readText() })
        ai = AiOrchestrator(this, prefs, secrets, db.usage())
        mentor = MentorService(scope, db, prefs, ai, curriculum)
        learn = LearnService(db, prefs, curriculum)
        roadmap = RoadmapService(db)
        backup = BackupService(this, db, prefs)
        scope.launch {
            WorkspaceSeed.seedIfEmpty(db)
            cleanupTemporaryChats()
        }
        Reminders.schedule(this)
    }

    /** Spec §9: don't keep every temporary conversation forever. Unsaved chats idle for 60 days are removed. */
    private suspend fun cleanupTemporaryChats() {
        val cutoff = System.currentTimeMillis() - 60L * 24 * 3600 * 1000
        for (id in db.chat().staleThreadIds(cutoff)) {
            val t = db.chat().threadNow(id) ?: continue
            if (t.mode == MentorMode.AUDIT.name || t.mode == MentorMode.LEVEL_EXAM.name) continue
            db.chat().deleteMessagesOf(id)
            db.chat().deleteThread(id)
        }
    }

    val versionName: String
        get() = runCatching { packageManager.getPackageInfo(packageName, 0).versionName }.getOrNull() ?: "?"
}
