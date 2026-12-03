package com.rithik.openseed

import android.app.Application
import android.content.Context
import com.rithik.openseed.core.search.SearchEngine
import com.rithik.openseed.core.source.Sources
import com.rithik.openseed.core.source.WikipediaTitles
import com.rithik.openseed.core.source.BookCatalog
import com.rithik.openseed.core.torrent.TrackerScraper
import com.rithik.openseed.core.util.Http
import com.rithik.openseed.data.AppDatabase
import com.rithik.openseed.data.SearchRepository
import com.rithik.openseed.data.SettingsRepository
import com.rithik.openseed.download.DownloadController
import com.rithik.openseed.download.Notifications
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.asSharedFlow

/** Simple manual dependency container (no DI framework needed for an app this size). */
class AppContainer(context: Context) {
    val http = Http(cacheDir = context.cacheDir, userAgent = "OpenSeed/${BuildConfig.VERSION_NAME} (Android; open-content torrent client)")
    val db = AppDatabase.create(context)
    val settings = SettingsRepository(context)
    val sources = Sources(http, context.cacheDir)
    val searchEngine = SearchEngine(sources, TrackerScraper(http.client), WikipediaTitles(http), BookCatalog(http))
    val search = SearchRepository(searchEngine, db.history(), settings)
    val downloads = DownloadController(context, db, settings, http)

    /** Magnet links / .torrent files opened from other apps, consumed by the UI. */
    private val _incoming = MutableSharedFlow<Incoming>(replay = 1, extraBufferCapacity = 4)
    val incoming: SharedFlow<Incoming> = _incoming.asSharedFlow()
    fun offer(i: Incoming) { _incoming.tryEmit(i) }
    fun consumed() { _incoming.resetReplayCache() }
}

sealed interface Incoming {
    data class Magnet(val uri: String) : Incoming
    data class TorrentBytes(val bytes: ByteArray, val name: String?) : Incoming
}

class OpenSeedApp : Application() {
    lateinit var container: AppContainer
        private set

    override fun onCreate() {
        super.onCreate()
        container = AppContainer(this)
        Notifications.ensureChannels(this)
        // Restore saved torrents so their status is visible and unfinished ones continue.
        if (container.downloads.engine.persistedHashes().isNotEmpty()) {
            container.downloads.ensureStarted()
        }
    }
}
