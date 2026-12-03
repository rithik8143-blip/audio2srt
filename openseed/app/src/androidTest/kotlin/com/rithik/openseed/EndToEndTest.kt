package com.rithik.openseed

import android.content.Intent
import android.util.Log
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import androidx.test.uiautomator.By
import androidx.test.uiautomator.BySelector
import androidx.test.uiautomator.UiDevice
import androidx.test.uiautomator.UiObject2
import androidx.test.uiautomator.Until
import com.rithik.openseed.engine.DownloadState
import com.rithik.openseed.ui.MainActivity
import org.junit.Before
import org.junit.FixMethodOrder
import org.junit.Test
import org.junit.runner.RunWith
import org.junit.runners.MethodSorters
import java.io.File

/**
 * Drives the installed app like a user (UiAutomator) against the live sources: search, typo tolerance,
 * commercial author -> legal catalog, filters, detail page, a real BitTorrent download, pause/resume.
 * Screenshots go to files/e2e.
 */
@RunWith(AndroidJUnit4::class)
@FixMethodOrder(MethodSorters.NAME_ASCENDING)
class EndToEndTest {
    private val instr get() = InstrumentationRegistry.getInstrumentation()
    private val device by lazy { UiDevice.getInstance(instr) }
    private val app get() = instr.targetContext.applicationContext as OpenSeedApp
    private val dir by lazy { File(instr.targetContext.filesDir, "e2e").apply { mkdirs() } }
    private val pkg = "com.rithik.openseed"

    @Before fun launch() {
        val ctx = instr.targetContext
        // MainActivity is singleTask, so start it like the launcher does (not via ActivityScenario).
        ctx.startActivity(Intent(ctx, MainActivity::class.java).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK))
        dismissSystemDialogs()
        need(By.textContains("Search titles"), 60_000, "home screen")
    }

    /** The CI emulator's own apps (e.g. Pixel Launcher) sometimes show "isn't responding" over everything. */
    private fun dismissSystemDialogs() {
        repeat(3) {
            val anr = device.wait(Until.findObject(By.textContains("isn't responding")), 3_000) ?: return
            Log.i("E2E", "dismissing system dialog: ${anr.text}")
            (device.findObject(By.text("Wait")) ?: device.findObject(By.text("Close app")))?.click()
            Thread.sleep(1000)
        }
    }

    private fun shot(name: String) {
        Thread.sleep(1500)
        device.takeScreenshot(File(dir, "$name.png"))
        Log.i("E2E", "screenshot $name")
    }

    private fun need(sel: BySelector, ms: Long = 90_000, what: String = sel.toString()): UiObject2 =
        device.wait(Until.findObject(sel), ms) ?: run { dismissSystemDialogs(); device.wait(Until.findObject(sel), 10_000) } ?: run { shot("FAIL-" + what.filter { it.isLetterOrDigit() }.take(30)); throw AssertionError("Not found: $what") }

    private fun gone(sel: BySelector, ms: Long = 90_000) { device.wait(Until.gone(sel), ms) }

    private fun search(q: String) {
        val field = need(By.res("search-field"), 10_000, "search field")
        field.click()
        val edit = need(By.clazz("android.widget.EditText"), 5_000, "edit text")
        edit.text = q
        device.pressEnter()
        Thread.sleep(500)
        gone(By.textContains("Searching all sources"))
    }

    private fun tab(label: String) {
        if (device.findObject(By.text(label).pkg(pkg)) == null) { device.pressBack(); Thread.sleep(800) } // keyboard may cover the bar
        need(By.text(label).pkg(pkg), 5_000, "tab $label").click()
    }

    @Test fun a_searchAndScreens() {
        shot("01-home")
        need(By.textContains("Search titles"), 5_000).click()

        search("pride and prejudice")
        need(By.res("result"), what = "results for pride and prejudice")
        shot("02-results")

        search("prid and prejudise")
        need(By.res("result"), what = "typo results")
        shot("03-typo-results")

        search("sherlock holmes audiobook")
        need(By.res("result"), what = "audiobook results")
        shot("04-audiobook-results")

        need(By.desc("Filters"), 5_000).click()
        need(By.text("File size"), 10_000, "filter sheet")
        shot("05-filters")
        device.pressBack()
        Thread.sleep(800)

        // Commercial author: no free torrent, but catalog + legal links (never a bare "Nothing found").
        search("Shwetabh Gangwar")
        need(By.textContains("book catalog"), what = "catalog section")
        shot("06-commercial-author")

        search("ubuntu")
        need(By.res("result"), what = "software results")
        shot("07-software-results")

        tab("Settings")
        need(By.text("Storage location"), 10_000, "settings")
        shot("08-settings")
        tab("Library")
        shot("09-library")
    }

    @Test fun b_detailAndRealDownload() {
        need(By.textContains("Search titles"), 5_000).click()
        search("pride and prejudice audiobook")
        need(By.res("result"), what = "results").click()
        need(By.text("Source & license"), what = "detail page")
        gone(By.textContains("Finding related titles"), 60_000)
        shot("10-detail")

        need(By.res("detail-download"), 10_000, "download button").click()
        need(By.res("confirm-download"), what = "review dialog")
        shot("11-review")
        need(By.res("confirm-download"), 5_000).click()

        val downloads = app.container.downloads
        val end = System.currentTimeMillis() + 240_000
        while (System.currentTimeMillis() < end && downloads.items.value.none { (it.live?.totalWantedDone ?: 0) > 0 }) Thread.sleep(1000)
        val d = downloads.items.value.firstOrNull() ?: throw AssertionError("no download created")
        Log.i("E2E", "download ${d.name}: ${d.live}")
        if ((d.live?.totalWantedDone ?: 0) <= 0) { shot("FAIL-no-progress"); throw AssertionError("no verified data downloaded: ${d.live}") }
        shot("12-downloading")
        if (downloads.items.value.first().isComplete) {
            Log.i("E2E", "download already complete, skipping pause/resume")
            return
        }

        need(By.desc("Pause"), 10_000, "pause button").click()
        val pausedBy = System.currentTimeMillis() + 30_000
        while (System.currentTimeMillis() < pausedBy && downloads.items.value.first().state != DownloadState.PAUSED) Thread.sleep(500)
        if (downloads.items.value.first().state != DownloadState.PAUSED) throw AssertionError("did not pause: ${downloads.items.value.first().state}")
        shot("13-paused")
        need(By.desc("Resume"), 10_000, "resume button").click()
        Thread.sleep(3000)
        shot("14-resumed")
        if (downloads.items.value.first().state == DownloadState.PAUSED) throw AssertionError("did not resume")
    }
}
