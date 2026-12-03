package com.rithik.openseed.engine

import org.libtorrent4j.AddTorrentParams
import org.libtorrent4j.AlertListener
import org.libtorrent4j.Priority
import org.libtorrent4j.SessionHandle
import org.libtorrent4j.SessionManager
import org.libtorrent4j.SessionParams
import org.libtorrent4j.SettingsPack
import org.libtorrent4j.Sha1Hash
import org.libtorrent4j.TorrentFlags
import org.libtorrent4j.TorrentHandle
import org.libtorrent4j.TorrentInfo
import org.libtorrent4j.TorrentStatus
import org.libtorrent4j.Vectors
import org.libtorrent4j.alerts.Alert
import org.libtorrent4j.alerts.AlertType
import org.libtorrent4j.alerts.SaveResumeDataAlert
import org.libtorrent4j.alerts.TorrentAlert
import org.libtorrent4j.alerts.TorrentErrorAlert
import org.libtorrent4j.swig.error_code
import org.libtorrent4j.swig.libtorrent
import org.libtorrent4j.swig.settings_pack
import org.libtorrent4j.swig.torrent_flags_t
import java.io.File
import java.util.concurrent.ConcurrentHashMap
import java.util.concurrent.CountDownLatch
import java.util.concurrent.TimeUnit
import java.util.concurrent.atomic.AtomicInteger

data class EngineSettings(
    val maxActiveDownloads: Int = 3,
    /** bytes/second, 0 = unlimited */
    val downloadLimit: Int = 0,
    val uploadLimit: Int = 0,
    /** Keep sharing after completion. Off by default to save battery and mobile data. */
    val seedAfterDownload: Boolean = false,
    val maxConnections: Int = 200,
)

enum class DownloadState { QUEUED, CHECKING, METADATA, DOWNLOADING, SEEDING, FINISHED, PAUSED, ERROR }

data class TorrentSnapshot(
    val infoHash: String,
    val name: String,
    val state: DownloadState,
    val progress: Float,
    val downloadRate: Int,
    val uploadRate: Int,
    val totalWanted: Long,
    val totalWantedDone: Long,
    val totalUploaded: Long,
    /** seconds, null when unknown */
    val etaSeconds: Long?,
    val peers: Int,
    val seeds: Int,
    val savePath: String,
    val hasMetadata: Boolean,
    val error: String?,
    val queuePosition: Int,
)

data class FileSnapshot(val index: Int, val path: String, val absolutePath: String, val size: Long, val downloaded: Long, val selected: Boolean)

interface EngineListener {
    fun onAdded(infoHash: String, name: String) {}
    fun onMetadata(infoHash: String, name: String, files: List<Pair<String, Long>>) {}
    fun onFinished(infoHash: String, name: String) {}
    fun onError(infoHash: String, message: String) {}
    fun onRemoved(infoHash: String) {}
}

/**
 * BitTorrent engine built on libtorrent (via libtorrent4j). Supports .torrent files and magnet links,
 * pause/resume, an auto-managed download queue, per-file selection, speed limits and crash-safe
 * resume data (one `<infohash>.resume` file per torrent in [stateDir]).
 */
class TorrentEngine(private val stateDir: File, private val debugLog: ((String) -> Unit)? = null) {
    private val session = SessionManager(false)
    private val listeners = java.util.concurrent.CopyOnWriteArrayList<EngineListener>()
    private val pendingResume = AtomicInteger(0)
    @Volatile private var settings = EngineSettings()
    @Volatile var isRunning = false; private set
    @Volatile private var stopping = false
    private val finishedHandled = ConcurrentHashMap.newKeySet<String>()

    init {
        stateDir.mkdirs()
        session.addListener(object : AlertListener {
            override fun types(): IntArray? = null
            override fun alert(alert: Alert<*>) { if (isRunning && !stopping) handleAlert(alert) }
        })
    }

    fun addListener(l: EngineListener) { listeners += l }
    fun removeListener(l: EngineListener) { listeners -= l }

    @Synchronized
    fun start(settings: EngineSettings = EngineSettings()) {
        if (isRunning) return
        this.settings = settings
        val sp = buildSettings(settings)
        val params = SessionParams(sp)
        // libtorrent 2's default memory-mapped disk I/O fails with "Permission denied" on Android's FUSE
        // storage; the POSIX backend works everywhere.
        runCatching {
            params.javaClass.methods.first { it.name == "setPosixDiskIO" && it.parameterCount == 0 }.invoke(params)
            debugLog?.invoke("using POSIX disk I/O")
        }.onFailure { debugLog?.invoke("setPosixDiskIO unavailable: $it") }
        session.start(params)
        // Start with an empty (allow-all) IP filter; otherwise .torrent adds that carry the apply_ip_filter
        // flag could be cut off from trackers and HTTP web seeds.
        runCatching {
            val filter = Class.forName("org.libtorrent4j.swig.ip_filter").getDeclaredConstructor().newInstance()
            val swigSession = session.swig()
            swigSession.javaClass.methods.first { it.name == "set_ip_filter" && it.parameterCount == 1 }.invoke(swigSession, filter)
            debugLog?.invoke("ip filter cleared")
        }.onFailure { debugLog?.invoke("set_ip_filter failed: $it") }
        isRunning = true
        restore()
    }

    private fun buildSettings(s: EngineSettings): SettingsPack {
        val sp = SettingsPack()
        sp.activeDownloads(s.maxActiveDownloads)
        sp.activeSeeds(if (s.seedAfterDownload) 4 else 0)
        sp.activeLimit(s.maxActiveDownloads + 4)
        sp.downloadRateLimit(s.downloadLimit)
        sp.uploadRateLimit(s.uploadLimit)
        sp.connectionsLimit(s.maxConnections)
        sp.setInteger(settings_pack.int_types.auto_manage_interval.swigValue(), 5)
        sp.setEnableDht(true)
        sp.setEnableLsd(true)
        sp.setBoolean(settings_pack.bool_types.enable_upnp.swigValue(), true)
        sp.setBoolean(settings_pack.bool_types.enable_natpmp.swigValue(), true)
        runCatching {
            val f = settings_pack.bool_types::class.java.getField("apply_ip_filter_to_trackers").get(null) as settings_pack.bool_types
            sp.setBoolean(f.swigValue(), false)
        }
        // Prefer encrypted peer connections when the other side supports it.
        sp.setInteger(settings_pack.int_types.out_enc_policy.swigValue(), 1)
        sp.setInteger(settings_pack.int_types.in_enc_policy.swigValue(), 1)
        sp.setString(settings_pack.string_types.user_agent.swigValue(), "OpenSeed/1.0 libtorrent/${org.libtorrent4j.LibTorrent.version()}")
        return sp
    }

    fun applySettings(s: EngineSettings) {
        settings = s
        if (isRunning) session.applySettings(buildSettings(s))
    }

    // ------------------------------------------------------------ adding

    /** Adds a .torrent. [selectedFiles] = indices to download (null = all). Returns the info-hash. */
    fun addTorrent(bytes: ByteArray, saveDir: File, selectedFiles: Set<Int>? = null, extraWebSeeds: List<String> = emptyList()): String {
        check(isRunning) { "Engine not started" }
        val ti = TorrentInfo(bytes)
        require(ti.isValid) { "Invalid torrent" }
        val hash = ti.infoHashes().best.toHex()
        saveDir.mkdirs()
        val priorities = selectedFiles?.let { sel ->
            Array(ti.numFiles()) { i -> if (i in sel) Priority.DEFAULT else Priority.IGNORE }
        }
        // libtorrent 2.1 keeps trackers and web seeds in add_torrent_params instead of torrent_info, and the
        // libtorrent4j download(TorrentInfo) helper drops them. Read them from the .torrent and attach them,
        // otherwise web-seeded torrents (e.g. archive.org) never find a source.
        val meta = runCatching { com.rithik.openseed.core.torrent.TorrentMeta.parse(bytes) }.getOrNull()
        if (meta != null || extraWebSeeds.isNotEmpty()) pendingSources[hash] = (meta?.trackers.orEmpty()) to (extraWebSeeds + meta?.webSeeds.orEmpty()).distinct()
        session.download(ti, saveDir, null, priorities, null, torrent_flags_t())
        handle(hash)?.let { attachSources(it) }
        return hash
    }

    private val pendingSources = ConcurrentHashMap<String, Pair<List<String>, List<String>>>()

    private fun attachSources(h: TorrentHandle) {
        val hash = h.infoHash().toHex()
        val (trackers, seeds) = pendingSources.remove(hash) ?: return
        val existingTrackers = runCatching { h.trackers().map { it.url() }.toSet() }.getOrDefault(emptySet())
        trackers.filter { it !in existingTrackers }.forEach { url ->
            runCatching { h.addTracker(org.libtorrent4j.AnnounceEntry(url)) }
                .onFailure { debugLog?.invoke("addTracker $url failed: $it") }
        }
        seeds.forEach { url -> runCatching { h.addUrlSeed(url) }.onFailure { debugLog?.invoke("addUrlSeed $url failed: $it") } }
        debugLog?.invoke("attached ${trackers.size} trackers, ${seeds.size} web seeds to $hash")
        requestResume(h)
    }

    /** Adds a magnet link; metadata is fetched from peers/DHT/web seeds. Returns the info-hash. */
    fun addMagnet(uri: String, saveDir: File): String {
        check(isRunning) { "Engine not started" }
        val p = AddTorrentParams.parseMagnetUri(uri)
        val hash = p.infoHashes.best.toHex()
        saveDir.mkdirs()
        session.download(uri, saveDir, torrent_flags_t())
        return hash
    }

    // ------------------------------------------------------------ control

    private fun handle(hash: String): TorrentHandle? = if (!isRunning) null else session.find(Sha1Hash.parseHex(hash))?.takeIf { it.isValid }

    fun pause(hash: String) {
        val h = handle(hash) ?: return
        h.unsetFlags(TorrentFlags.AUTO_MANAGED)
        h.pause()
        requestResume(h)
    }

    fun resume(hash: String) {
        val h = handle(hash) ?: return
        finishedHandled -= hash
        h.setFlags(TorrentFlags.AUTO_MANAGED)
        h.resume()
        requestResume(h)
    }

    fun remove(hash: String, deleteFiles: Boolean) {
        val h = handle(hash)
        if (h != null) {
            if (deleteFiles) session.remove(h, SessionHandle.DELETE_FILES) else session.remove(h)
        }
        File(stateDir, "$hash.resume").delete()
        listeners.forEach { it.onRemoved(hash) }
    }

    fun moveUp(hash: String) { handle(hash)?.queuePositionUp() }
    fun moveDown(hash: String) { handle(hash)?.queuePositionDown() }

    fun recheck(hash: String) { handle(hash)?.forceRecheck() }

    fun setSelectedFiles(hash: String, selected: Set<Int>) {
        val h = handle(hash) ?: return
        val ti = h.torrentFile() ?: return
        h.prioritizeFiles(Array(ti.numFiles()) { i -> if (i in selected) Priority.DEFAULT else Priority.IGNORE })
        requestResume(h)
    }

    /** Pause/resume all network activity (e.g. "Wi-Fi only" while on mobile data). */
    fun setNetworkAllowed(allowed: Boolean) {
        if (!isRunning) return
        if (allowed) { if (session.isPaused) session.resume() } else if (!session.isPaused) session.pause()
    }

    fun has(hash: String): Boolean = handle(hash) != null

    /** All valid torrent handles in the session. (The SWIG vector is exposed as a java.util.List.) */
    private fun allHandles(): List<TorrentHandle> {
        val v = session.swig().get_torrents()
        val out = ArrayList<TorrentHandle>()
        for (th in v) { val h = TorrentHandle(th); if (h.isValid) out += h }
        return out
    }

    // ------------------------------------------------------------ status

    fun snapshots(): List<TorrentSnapshot> {
        if (!isRunning) return emptyList()
        val out = ArrayList<TorrentSnapshot>()
        for (h in allHandles()) runCatching { out += snapshot(h) }
        return out.sortedBy { s -> if (s.queuePosition < 0) Int.MAX_VALUE else s.queuePosition }
    }

    fun snapshot(hash: String): TorrentSnapshot? = if (!isRunning) null else handle(hash)?.let { snapshot(it) }

    private fun snapshot(h: TorrentHandle): TorrentSnapshot {
        val st = h.status()
        val flags = st.flags()
        val paused = flags.and_(TorrentFlags.PAUSED).non_zero()
        val autoManaged = flags.and_(TorrentFlags.AUTO_MANAGED).non_zero()
        val err = st.errorCode()?.takeIf { it.value != 0 }?.message
        val complete = st.isFinished || st.isSeeding || st.state() == TorrentStatus.State.FINISHED || st.state() == TorrentStatus.State.SEEDING
        val state = when {
            err != null -> DownloadState.ERROR
            complete && paused -> DownloadState.FINISHED
            paused && !autoManaged -> DownloadState.PAUSED
            paused && autoManaged -> DownloadState.QUEUED
            st.state() == TorrentStatus.State.DOWNLOADING_METADATA -> DownloadState.METADATA
            st.state() == TorrentStatus.State.CHECKING_FILES || st.state() == TorrentStatus.State.CHECKING_RESUME_DATA -> DownloadState.CHECKING
            complete -> if (settings.seedAfterDownload) DownloadState.SEEDING else DownloadState.FINISHED
            else -> DownloadState.DOWNLOADING
        }
        val remaining = st.totalWanted() - st.totalWantedDone()
        val idle = state == DownloadState.PAUSED || state == DownloadState.QUEUED || state == DownloadState.FINISHED
        val rate = if (idle) 0 else st.downloadPayloadRate()
        val eta = if (state == DownloadState.DOWNLOADING && rate > 0 && remaining > 0) remaining / rate else null
        return TorrentSnapshot(
            infoHash = h.infoHash().toHex(),
            name = st.name().ifBlank { h.infoHash().toHex() },
            state = state,
            progress = if (complete) 1f else st.progress(),
            downloadRate = rate,
            uploadRate = if (state == DownloadState.PAUSED || state == DownloadState.QUEUED) 0 else st.uploadPayloadRate(),
            totalWanted = st.totalWanted(),
            totalWantedDone = st.totalWantedDone(),
            totalUploaded = st.allTimeUpload(),
            etaSeconds = eta,
            peers = st.numPeers(),
            seeds = st.numSeeds(),
            savePath = h.savePath(),
            hasMetadata = st.hasMetadata(),
            error = err,
            queuePosition = st.queuePosition(),
        )
    }

    fun files(hash: String): List<FileSnapshot> {
        val h = handle(hash) ?: return emptyList()
        val ti = h.torrentFile() ?: return emptyList()
        val fs = ti.files()
        val progress = h.fileProgress()
        val prios = h.filePriorities()
        val save = h.savePath()
        return (0 until fs.numFiles()).filterNot { fs.padFileAt(it) }.map { i ->
            FileSnapshot(
                index = i,
                path = fs.filePath(i),
                absolutePath = fs.filePath(i, save),
                size = fs.fileSize(i),
                downloaded = progress.getOrElse(i) { 0L },
                selected = prios.getOrNull(i) != Priority.IGNORE,
            )
        }
    }

    /** Human-readable connection state for diagnostics (trackers, web seeds, peers). */
    fun debugInfo(hash: String): String {
        val h = handle(hash) ?: return "no handle"
        val parts = mutableListOf<String>()
        runCatching { val f = h.status().flags(); parts += "paused=${f.and_(TorrentFlags.PAUSED).non_zero()} auto=${f.and_(TorrentFlags.AUTO_MANAGED).non_zero()}" }
        runCatching { parts += "trackers=" + h.trackers().joinToString { it.url() } }
        runCatching { parts += "urlSeeds=" + h.urlSeeds().toString() }
        runCatching { parts += "peers=" + h.peerInfo().joinToString { "${it.ip()} ${it.client()} dl=${it.downSpeed()}" } }
        runCatching { val st = h.status(); parts += "state=${st.state()} done=${st.totalWantedDone()}/${st.totalWanted()} err=${st.errorCode()?.message}" }
        return parts.joinToString("\n  ")
    }

    /** Magnet with trackers and web seeds of an active torrent (for sharing). */
    fun magnetOf(hash: String): String? = handle(hash)?.makeMagnetUri()

    // ------------------------------------------------------------ alerts & persistence

    private fun isQuiet(t: AlertType): Boolean = t.name.let { n ->
        "LOG" in n || "STATS" in n || n.startsWith("BLOCK") || n.startsWith("DHT") || n == "PIECE_FINISHED" || n == "STATE_UPDATE" || n == "INCOMING_REQUEST"
    }

    private fun handleAlert(alert: Alert<*>) {
        debugLog?.let { log -> if (!isQuiet(alert.type())) runCatching { log("[${alert.type()}] ${alert.message()}") } }
        try {
            when (alert.type()) {
                AlertType.ADD_TORRENT -> {
                    val h = (alert as TorrentAlert<*>).handle()
                    if (h.isValid) {
                        attachSources(h)
                        val hash = h.infoHash().toHex()
                        // Torrents are added auto-managed: start them now and let the queue enforce the limit.
                        if (h.status().flags().and_(TorrentFlags.AUTO_MANAGED).non_zero()) h.resume()
                        listeners.forEach { it.onAdded(hash, h.name) }
                        requestResume(h)
                    }
                }
                AlertType.METADATA_RECEIVED -> {
                    val h = (alert as TorrentAlert<*>).handle()
                    val ti = h.torrentFile()
                    if (ti != null) {
                        val fs = ti.files()
                        val files = (0 until fs.numFiles()).filterNot { fs.padFileAt(it) }.map { fs.filePath(it) to fs.fileSize(it) }
                        listeners.forEach { it.onMetadata(h.infoHash().toHex(), ti.name(), files) }
                    }
                    requestResume(h)
                }
                AlertType.TORRENT_FINISHED -> {
                    val h = (alert as TorrentAlert<*>).handle()
                    val hash = h.infoHash().toHex()
                    val st = h.status()
                    // libtorrent also fires "finished" after a resume of a complete torrent; only report real completions once.
                    if (st.totalWanted() > 0 && finishedHandled.add(hash)) {
                        if (!settings.seedAfterDownload) {
                            h.unsetFlags(TorrentFlags.AUTO_MANAGED)
                            h.pause()
                        }
                        listeners.forEach { it.onFinished(hash, h.name) }
                    }
                    requestResume(h)
                }
                AlertType.TORRENT_ERROR -> {
                    val a = alert as TorrentErrorAlert
                    listeners.forEach { it.onError(a.handle().infoHash().toHex(), a.error().message ?: a.message()) }
                }
                AlertType.FILE_ERROR, AlertType.METADATA_FAILED -> {
                    val a = alert as TorrentAlert<*>
                    listeners.forEach { it.onError(a.handle().infoHash().toHex(), alert.message()) }
                }
                AlertType.SAVE_RESUME_DATA -> {
                    val a = alert as SaveResumeDataAlert
                    val hash = a.handle().infoHash().toHex()
                    val data = AddTorrentParams.writeResumeDataBuf(a.params())
                    val tmp = File(stateDir, "$hash.resume.tmp")
                    tmp.writeBytes(data)
                    tmp.renameTo(File(stateDir, "$hash.resume"))
                    pendingResume.decrementAndGet()
                }
                AlertType.SAVE_RESUME_DATA_FAILED -> pendingResume.decrementAndGet()
                else -> Unit
            }
        } catch (t: Throwable) {
            System.err.println("OpenSeed engine alert error: $t")
        }
    }

    private fun requestResume(h: TorrentHandle) {
        if (!h.isValid) return
        pendingResume.incrementAndGet()
        h.saveResumeData(TorrentHandle.SAVE_INFO_DICT)
    }

    /** Persist progress of all torrents (call periodically and before stopping). */
    fun saveAll() {
        if (!isRunning) return
        for (h in allHandles()) if (h.needSaveResumeData()) requestResume(h)
    }

    private fun restore() {
        val files = stateDir.listFiles { f -> f.name.endsWith(".resume") } ?: return
        for (f in files) {
            try {
                val ec = error_code()
                val p = libtorrent.read_resume_data_ex(Vectors.bytes2byte_vector(f.readBytes()), ec)
                if (ec.value() != 0) {
                    System.err.println("Bad resume file ${f.name}: ${ec.message()}")
                    continue
                }
                session.swig().async_add_torrent(p)
            } catch (t: Throwable) {
                System.err.println("Could not restore ${f.name}: $t")
            }
        }
    }

    /** Hashes we have resume data for (i.e. torrents that will be restored on next start). */
    fun persistedHashes(): List<String> = stateDir.listFiles { f -> f.name.endsWith(".resume") }?.map { it.name.removeSuffix(".resume") }.orEmpty()

    @Synchronized
    fun stop() {
        if (!isRunning || stopping) return
        session.pause()
        for (h in allHandles()) requestResume(h)
        val deadline = System.currentTimeMillis() + 5000
        while (pendingResume.get() > 0 && System.currentTimeMillis() < deadline) Thread.sleep(50)
        // Stop handling alerts / answering snapshot calls before the native session is torn down.
        stopping = true
        isRunning = false
        Thread.sleep(200)
        session.stop()
        stopping = false
    }

    val totalDownloadRate: Long get() = if (isRunning) session.downloadRate() else 0
    val totalUploadRate: Long get() = if (isRunning) session.uploadRate() else 0

    companion object {
        fun version(): String = org.libtorrent4j.LibTorrent.version()

        @Suppress("unused")
        private fun await(latch: CountDownLatch, seconds: Long) = latch.await(seconds, TimeUnit.SECONDS)
    }
}
