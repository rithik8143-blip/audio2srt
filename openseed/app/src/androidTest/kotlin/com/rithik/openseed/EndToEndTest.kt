package com.rithik.openseed

import android.graphics.Bitmap
import android.util.Log
import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.hasSetTextAction
import androidx.compose.ui.test.junit4.createEmptyComposeRule
import androidx.compose.ui.test.onAllNodesWithContentDescription
import androidx.compose.ui.test.onAllNodesWithTag
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performImeAction
import androidx.compose.ui.test.performTextClearance
import androidx.compose.ui.test.performTextInput
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import com.rithik.openseed.engine.DownloadState
import com.rithik.openseed.ui.MainActivity
import android.content.Intent
import org.junit.Before
import org.junit.FixMethodOrder
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.junit.runners.MethodSorters
import java.io.File
import java.io.FileOutputStream

/**
 * Drives the real app on an emulator against the live sources: search, typo tolerance, filters UI,
 * detail page, starting a real BitTorrent download, pause/resume. Screenshots go to files/e2e.
 */
@OptIn(ExperimentalTestApi::class)
@RunWith(AndroidJUnit4::class)
@FixMethodOrder(MethodSorters.NAME_ASCENDING)
class EndToEndTest {
    // MainActivity is singleTask (so magnet links reuse one window). ActivityScenario launches with
    // startActivityForResult, which singleTask answers with an immediate cancel, so start it like the launcher does.
    @get:Rule val rule = createEmptyComposeRule()

    @Before fun launch() {
        val ctx = instr.targetContext
        ctx.startActivity(Intent(ctx, MainActivity::class.java).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK))
        rule.waitUntil(60_000) {
            runCatching { rule.onAllNodesWithText("Search titles, authors, narrators…").fetchSemanticsNodes().isNotEmpty() }.getOrDefault(false)
        }
    }

    private val instr get() = InstrumentationRegistry.getInstrumentation()
    private val app get() = instr.targetContext.applicationContext as OpenSeedApp
    private val dir by lazy { File(instr.targetContext.filesDir, "e2e").apply { mkdirs() } }

    private fun shot(name: String) {
        Thread.sleep(1200)
        runCatching {
            val bmp: Bitmap = instr.uiAutomation.takeScreenshot()
            FileOutputStream(File(dir, "$name.png")).use { bmp.compress(Bitmap.CompressFormat.PNG, 100, it) }
        }.onFailure { Log.e("E2E", "screenshot $name failed", it) }
        Log.i("E2E", "screenshot $name")
    }

    private fun waitTag(tag: String, ms: Long = 90_000) = rule.waitUntil(ms) { rule.onAllNodesWithTag(tag).fetchSemanticsNodes().isNotEmpty() }
    private fun waitText(text: String, ms: Long = 90_000) = rule.waitUntil(ms) { rule.onAllNodesWithText(text, substring = true).fetchSemanticsNodes().isNotEmpty() }

    private fun search(q: String) {
        val field = rule.onNode(hasSetTextAction())
        field.performTextClearance()
        field.performTextInput(q)
        field.performImeAction()
    }

    @Test fun a_homeSearchAndScreens() {
        waitTag("mini", 90_000) // home rows loaded from Internet Archive
        shot("01-home")

        rule.onNodeWithText("Search titles, authors, narrators…").performClick()
        waitTag("search-field", 10_000)
        search("pride and prejudice")
        waitTag("result")
        rule.waitUntil(60_000) { rule.onAllNodesWithText("Searching all sources", substring = true).fetchSemanticsNodes().isEmpty() }
        shot("02-results")

        // Typo-tolerant search
        search("prid and prejudise")
        waitTag("result")
        shot("03-typo-results")

        // Audiobook by narrator/author + category chip
        search("sherlock holmes audiobook")
        waitTag("result")
        shot("04-audiobook-results")

        // Filters sheet
        rule.onAllNodesWithContentDescription("Filters")[0].performClick()
        waitText("File size", 10_000)
        shot("05-filters")
        instr.uiAutomation.performGlobalAction(android.accessibilityservice.AccessibilityService.GLOBAL_ACTION_BACK)

        // Commercial author: no free torrent, but catalog + legal links (never a bare "Nothing found")
        search("Shwetabh Gangwar")
        waitText("book catalog", 90_000)
        shot("05b-commercial-author")

        // Software source
        search("ubuntu")
        waitTag("result")
        shot("06-software-results")

        rule.onAllNodesWithText("Settings")[0].performClick()
        waitText("Storage location", 10_000)
        shot("07-settings")
        rule.onAllNodesWithText("Library")[0].performClick()
        shot("08-library")
    }

    @Test fun b_detailAndRealDownload() {
        rule.onNodeWithText("Search titles, authors, narrators…").performClick()
        waitTag("search-field", 10_000)
        search("pride and prejudice librivox")
        waitTag("result")
        rule.waitUntil(60_000) { rule.onAllNodesWithText("Searching all sources", substring = true).fetchSemanticsNodes().isEmpty() }
        rule.onAllNodesWithTag("result")[0].performClick()
        waitText("Source & license")
        rule.waitUntil(60_000) { rule.onAllNodesWithText("Finding related titles", substring = true).fetchSemanticsNodes().isEmpty() }
        shot("10-detail")

        rule.onNodeWithTag("detail-download").performClick()
        waitTag("confirm-download")
        shot("11-review")
        rule.onNodeWithTag("confirm-download").performClick()

        val downloads = app.container.downloads
        rule.waitUntil(60_000) { downloads.items.value.isNotEmpty() }
        // Real data must arrive: bytes verified by libtorrent's piece hashes.
        rule.waitUntil(240_000) { downloads.items.value.any { (it.live?.totalWantedDone ?: 0) > 0 } }
        val d = downloads.items.value.first()
        Log.i("E2E", "download ${d.name}: ${d.live}")
        shot("12-downloading")

        rule.onAllNodesWithContentDescription("Pause")[0].performClick()
        rule.waitUntil(30_000) { downloads.items.value.first().state == DownloadState.PAUSED }
        shot("13-paused")
        rule.onAllNodesWithContentDescription("Resume")[0].performClick()
        rule.waitUntil(30_000) { downloads.items.value.first().state != DownloadState.PAUSED }
        shot("14-resumed")
    }
}
