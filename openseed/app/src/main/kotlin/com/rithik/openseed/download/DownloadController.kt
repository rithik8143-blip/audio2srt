package com.rithik.openseed.download

import com.rithik.openseed.core.source.ArchiveWebSeeds

import android.content.Context
import android.os.Build
import android.os.Environment
import androidx.core.content.ContextCompat
import com.rithik.openseed.core.model.Category
import com.rithik.openseed.core.model.TorrentFile
import com.rithik.openseed.core.model.TorrentResult
import com.rithik.openseed.core.torrent.FileSafety
import com.rithik.openseed.core.torrent.MagnetCheck
import com.rithik.openseed.core.torrent.MagnetLink
import com.rithik.openseed.core.torrent.SafetyIssue
import com.rithik.openseed.core.torrent.SafetyReport
import com.rithik.openseed.core.torrent.TorrentMeta
import com.rithik.openseed.core.torrent.TrackerScraper
import com.rithik.openseed.core.util.Http
import com.rithik.openseed.data.AppDatabase
import com.rithik.openseed.data.DownloadEntity
import com.rithik.openseed.data.SettingsRepository
import com.rithik.openseed.data.StorageMode
import com.rithik.openseed.engine.DownloadState
import com.rithik.openseed.engine.EngineListener
import com.rithik.openseed.engine.FileSnapshot
import com.rithik.openseed.engine.TorrentEngine
import com.rithik.openseed.engine.TorrentSnapshot
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File

/** A download as shown in the UI: database record + live engine status. */
data class DownloadItem(val entity: DownloadEntity, val live: TorrentSnapshot?) {
    val hash get() = entity.infoHash
    val name get() = live?.name?.takeIf { it != entity.infoHash } ?: entity.name
    val state: DownloadState get() = live?.state ?: if (entity.completedAt != null) DownloadState.FINISHED else DownloadState.PAUSED
    val isComplete get() = entity.completedAt != null || state == DownloadState.FINISHED || state == DownloadState.SEEDING
    val isActive get() = !entity.removed && !isComplete
    val contentFile: File get() = File(entity.savePath, name)
}

/** A torrent that is ready to be added after the user confirms (file selection + safety review). */
data class PreparedAdd(
    val name: String,
    val infoHash: String,
    val category: Category,
    val result: TorrentResult?,
    val torrentBytes: ByteArray?,
    val magnet: String?,
    val files: List<TorrentFile>,
    val totalSize: Long?,
    val safety: SafetyReport,
    val warnings: List<String>,
    val alreadyAdded: Boolean,
)

class DownloadController(
    private val context: Context,
    private val db: AppDatabase,
    private val settings: SettingsRepository,
    private val http: Http,
) {
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Default)
    val engine = TorrentEngine(
        File(context.filesDir, "torrents"),
        debugLog = if (com.rithik.openseed.BuildConfig.DEBUG) { msg -> android.util.Log.d("OpenSeedEngine", msg) } else null,
    )
    private val dao = db.downloads()
    private val snapshots = MutableStateFlow<Map<String, TorrentSnapshot>>(emptyMap())
    private val _networkBlocked = MutableStateFlow(false)
    val networkBlocked: StateFlow<Boolean> = _networkBlocked.asStateFlow()
    private var pollJob: Job? = null
    private val scraper = TrackerScraper(http.client)

    val items: StateFlow<List<DownloadItem>> = combine(dao.observeAll(), snapshots) { entities, snaps ->
        entities.map { DownloadItem(it, snaps[it.infoHash]) }
    }.stateIn(scope, SharingStarted.Eagerly, emptyList())

    val totalRates: StateFlow<Pair<Long, Long>> = snapshots.map { m ->
        m.values.sumOf { it.downloadRate.toLong() } to m.values.sumOf { it.uploadRate.toLong() }
    }.distinctUntilChanged().stateIn(scope, SharingStarted.Eagerly, 0L to 0L)

    init {
        engine.addListener(object : EngineListener {
            override fun onMetadata(infoHash: String, name: String, files: List<Pair<String, Long>>) {
                scope.launch {
                    dao.updateMeta(infoHash, name, files.sumOf { it.second })
                    val e = dao.get(infoHash) ?: return@launch
                    val cat = runCatching { Category.valueOf(e.category) }.getOrDefault(Category.OTHER)
                    val report = FileSafety.check(files.map { TorrentFile(it.first, it.second) }, cat)
                    report.worst?.let { lvl -> dao.setSafety(infoHash, lvl.name, report.issues.first().message) }
                    if (report.isDangerous) {
                        // Magnet links reveal their files only now: stop before anything suspicious is written.
                        engine.pause(infoHash)
                        Notifications.suspicious(context, name, report.issues.first().message)
                    }
                }
            }

            override fun onFinished(infoHash: String, name: String) {
                scope.launch {
                    val before = dao.get(infoHash)
                    dao.markCompleted(infoHash, System.currentTimeMillis())
                    if (before != null && before.completedAt == null && settings.current().notifyComplete) {
                        Notifications.completed(context, name)
                    }
                }
            }

            override fun onError(infoHash: String, message: String) {
                scope.launch { Notifications.error(context, infoHash.take(8), message) }
            }
        })
    }

    /** Start the engine (restores saved torrents) and begin polling status. Safe to call repeatedly. */
    fun ensureStarted() {
        scope.launch {
            val s = settings.current()
            engine.start(s.engine())
            startPolling()
        }
    }

    private fun startPolling() {
        if (pollJob?.isActive == true) return
        pollJob = scope.launch {
            var tick = 0
            while (isActive) {
                if (engine.isRunning) {
                    snapshots.value = engine.snapshots().associateBy { it.infoHash }
                    if (++tick % 30 == 0) engine.saveAll()
                }
                delay(1000)
            }
        }
    }

    suspend fun applySettings() {
        val s = settings.current()
        if (engine.isRunning) engine.applySettings(s.engine())
    }

    fun setNetworkAllowed(allowed: Boolean) {
        _networkBlocked.value = !allowed
        engine.setNetworkAllowed(allowed)
    }

    // ------------------------------------------------------------------ storage

    suspend fun saveDir(): File {
        val s = settings.current()
        val publicOk = s.storage == StorageMode.PUBLIC && hasPublicStorageAccess()
        val dir = if (publicOk) {
            File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS), "OpenSeed")
        } else {
            File(context.getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS) ?: File(context.filesDir, "downloads"), "OpenSeed")
        }
        dir.mkdirs()
        return dir
    }

    fun hasPublicStorageAccess(): Boolean = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
        Environment.isExternalStorageManager()
    } else {
        ContextCompat.checkSelfPermission(context, android.Manifest.permission.WRITE_EXTERNAL_STORAGE) == android.content.pm.PackageManager.PERMISSION_GRANTED
    }

    // ------------------------------------------------------------------ preparing

    suspend fun prepare(result: TorrentResult): PreparedAdd = withContext(Dispatchers.IO) {
        val url = result.torrentUrl
        if (url != null) {
            val bytes = http.get(url, 16L * 1024 * 1024)
            prepareBytes(bytes, result.category, result)
        } else {
            prepareMagnet(result.magnet ?: error("This result has no torrent or magnet link"), result.category, result)
        }
    }

    fun prepareBytes(bytes: ByteArray, category: Category?, result: TorrentResult? = null): PreparedAdd {
        val meta = TorrentMeta.parse(bytes)
        val cat = category ?: guessCategory(meta.files)
        val warnings = mutableListOf<String>()
        if (meta.isPrivate) warnings += "Private torrent: it only works with its own tracker."
        if (meta.trackers.isEmpty() && meta.webSeeds.isEmpty()) warnings += "No trackers or web seeds: relies on DHT, may be slow to start."
        return PreparedAdd(
            name = meta.name,
            infoHash = meta.infoHash,
            category = cat,
            result = result,
            torrentBytes = bytes,
            magnet = null,
            files = meta.files,
            totalSize = meta.totalSize,
            safety = FileSafety.check(meta.files, cat),
            warnings = warnings,
            alreadyAdded = engine.has(meta.infoHash) || items.value.any { it.hash == meta.infoHash && !it.entity.removed },
        )
    }

    fun prepareMagnet(uri: String, category: Category? = null, result: TorrentResult? = null): PreparedAdd {
        val check = MagnetLink.validate(uri)
        if (check is MagnetCheck.Invalid) throw IllegalArgumentException(check.reason)
        check as MagnetCheck.Valid
        // Add well-known public trackers to tracker-less magnets so the download can start.
        val finalUri = if (check.trackers.isEmpty()) {
            MagnetLink.build(check.infoHash, check.name, TrackerScraper.PUBLIC_TRACKERS, check.webSeeds)
        } else uri.trim()
        return PreparedAdd(
            name = check.name ?: result?.title ?: check.infoHash,
            infoHash = check.infoHash,
            category = category ?: Category.OTHER,
            result = result,
            torrentBytes = null,
            magnet = finalUri,
            files = emptyList(),
            totalSize = check.exactLength ?: result?.sizeBytes,
            safety = SafetyReport(listOf(SafetyIssue(SafetyIssue.Level.INFO, "File list arrives after the download starts. Suspicious files will pause it automatically."))),
            warnings = check.warnings,
            alreadyAdded = engine.has(check.infoHash),
        )
    }

    private fun guessCategory(files: List<TorrentFile>): Category {
        val ext = files.groupingBy { FileSafety.ext(it.path) }.eachCount()
        fun has(vararg e: String) = e.any { (ext[it] ?: 0) > 0 }
        return when {
            has("m4b") || (has("mp3") && files.size > 8) -> Category.AUDIOBOOKS
            has("mp3", "flac", "ogg", "m4a", "wav") -> Category.MUSIC
            has("mp4", "mkv", "avi", "webm", "ogv", "mov") -> Category.MOVIES
            has("epub", "pdf", "mobi", "djvu", "azw3") -> Category.BOOKS
            has("iso", "img", "exe", "dmg", "deb", "apk", "appimage") -> Category.SOFTWARE
            else -> Category.OTHER
        }
    }

    // ------------------------------------------------------------------ actions

    /** Adds the prepared torrent. [selected] = file indices to download (null = all). */
    suspend fun start(p: PreparedAdd, selected: Set<Int>?): String = withContext(Dispatchers.IO) {
        val s = settings.current()
        engine.start(s.engine())
        startPolling()
        val dir = saveDir()
        val hash = if (p.torrentBytes != null) {
            val mirrors = runCatching { ArchiveWebSeeds.current(http, TorrentMeta.parse(p.torrentBytes)) }.getOrDefault(emptyList())
            engine.addTorrent(p.torrentBytes, dir, selected, mirrors)
        } else engine.addMagnet(p.magnet!!, dir)
        val size = if (selected != null) p.files.filterIndexed { i, _ -> i in selected }.sumOf { it.size } else p.totalSize ?: 0
        val worst = p.safety.worst?.takeIf { p.files.isNotEmpty() }
        dao.upsert(
            DownloadEntity(
                infoHash = hash,
                name = p.name,
                category = p.category.name,
                sourceName = p.result?.sourceName,
                detailsUrl = p.result?.detailsUrl,
                torrentUrl = p.result?.torrentUrl,
                magnet = p.magnet ?: p.result?.magnet,
                savePath = dir.absolutePath,
                addedAt = System.currentTimeMillis(),
                totalBytes = size,
                safetyLevel = worst?.name,
                safetyNote = p.safety.issues.firstOrNull()?.message?.takeIf { worst != null },
            ),
        )
        DownloadService.start(context)
        hash
    }

    fun pause(hash: String) = scope.launch { engine.pause(hash) }
    fun resume(hash: String) = scope.launch {
        val s = settings.current()
        engine.start(s.engine())
        startPolling()
        engine.resume(hash)
        DownloadService.start(context)
    }

    fun moveUp(hash: String) = scope.launch { engine.moveUp(hash) }
    fun moveDown(hash: String) = scope.launch { engine.moveDown(hash) }
    fun recheck(hash: String) = scope.launch { engine.recheck(hash) }

    /** Remove from the list. With [deleteFiles] the downloaded data is deleted too. */
    fun remove(item: DownloadItem, deleteFiles: Boolean) = scope.launch {
        if (engine.has(item.hash)) engine.remove(item.hash, deleteFiles)
        else if (deleteFiles) item.contentFile.deleteRecursively()
        if (deleteFiles) dao.delete(item.hash) else dao.markRemoved(item.hash)
    }

    suspend fun clearHistory() = dao.clearRemoved()

    fun files(item: DownloadItem): List<FileSnapshot> {
        val live = engine.files(item.hash)
        if (live.isNotEmpty()) return live
        // Engine no longer tracks it (e.g. removed from list): list what is on disk.
        val root = item.contentFile
        if (!root.exists()) return emptyList()
        val base = File(item.entity.savePath)
        return root.walkTopDown().filter { it.isFile }.mapIndexed { i, f ->
            FileSnapshot(i, f.relativeTo(base).path, f.absolutePath, f.length(), f.length(), true)
        }.toList()
    }

    fun magnetFor(item: DownloadItem): String? = engine.magnetOf(item.hash) ?: item.entity.magnet

    /** Live swarm statistics for a result before downloading (used by the detail screen). */
    suspend fun swarm(r: TorrentResult) = r.infoHash?.let { scraper.scrape(it, r.trackers) }

    val activeCount: Int get() = items.value.count { it.isActive && it.state != DownloadState.PAUSED && it.state != DownloadState.ERROR }

    fun shutdown() {
        pollJob?.cancel()
        if (engine.isRunning) engine.stop()
    }
}
