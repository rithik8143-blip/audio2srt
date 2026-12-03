package com.rithik.productivity

import android.Manifest
import android.content.pm.PackageManager
import android.util.Log
import androidx.compose.ui.semantics.SemanticsProperties
import androidx.compose.ui.test.SemanticsNodeInteraction
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.hasContentDescription
import androidx.compose.ui.test.hasTestTag
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onAllNodesWithTag
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import androidx.compose.ui.test.performScrollToNode
import androidx.compose.ui.test.performTextClearance
import androidx.compose.ui.test.performTextInput
import androidx.compose.ui.test.onRoot
import androidx.compose.ui.test.printToLog
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import androidx.test.uiautomator.UiDevice
import com.rithik.productivity.ui.MainActivity
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.FixMethodOrder
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.junit.runners.MethodSorters
import java.io.File

/**
 * End-to-end UI flows on a real device/emulator (run by CI with Wi-Fi and mobile data disabled).
 * Screenshots are written to files/e2e so CI can publish them.
 */
@RunWith(AndroidJUnit4::class)
@FixMethodOrder(MethodSorters.NAME_ASCENDING)
class UiFlowTest {
    @get:Rule val rule = createAndroidComposeRule<MainActivity>()

    private val instr get() = InstrumentationRegistry.getInstrumentation()
    private val app get() = instr.targetContext.applicationContext as ProductivityApp
    private val shots by lazy { File(instr.targetContext.filesDir, "e2e").apply { mkdirs() } }

    @Before fun clean() {
        runBlocking { app.container.repository.eraseAllData() }
        rule.waitForIdle()
    }

    private fun shot(name: String) {
        rule.waitForIdle(); Thread.sleep(600)
        UiDevice.getInstance(instr).takeScreenshot(File(shots, "$name.png"))
        Log.i("E2E", "screenshot $name")
    }

    /** Waits; on timeout saves a screenshot and the semantics tree so CI failures can be diagnosed. */
    private fun waitFor(what: String, ms: Long, cond: () -> Boolean) {
        try { rule.waitUntil(ms, cond) } catch (e: Throwable) {
            runCatching { rule.onRoot(useUnmergedTree = true).printToLog("E2E-TREE") }
            runCatching { UiDevice.getInstance(instr).takeScreenshot(File(shots, "FAIL-" + what.filter { it.isLetterOrDigit() }.take(30) + ".png")) }
            throw AssertionError("Timed out waiting for $what", e)
        }
    }

    private fun waitTag(tag: String, ms: Long = 8_000) =
        waitFor("tag $tag", ms) { rule.onAllNodesWithTag(tag, useUnmergedTree = true).fetchSemanticsNodes().isNotEmpty() }

    private fun waitText(text: String, ms: Long = 8_000) =
        waitFor("text $text", ms) { rule.onAllNodes(hasText(text, substring = true), useUnmergedTree = true).fetchSemanticsNodes().isNotEmpty() }

    private fun tag(t: String): SemanticsNodeInteraction = rule.onNodeWithTag(t)

    private fun addTask(title: String, numericalTarget: String? = null, unitTag: String? = null) {
        tag("fab-add").performClick()
        waitTag("field-title")
        tag("field-title").performTextInput(title)
        if (numericalTarget != null) {
            tag("type-numerical").performClick()
            waitTag("field-target")
            tag("field-target").performTextInput(numericalTarget)
            unitTag?.let { tag(it).performScrollTo().performClick() }
        }
        tag("save-top").performClick()
        waitTag("task-$title")
    }

    @Test fun a_navigationAndEmptyStates() {
        waitTag("tab-daily")
        rule.onNodeWithText("No tasks added yet.").assertIsDisplayed()
        rule.onNodeWithText("Start by adding something you want to accomplish today.").assertIsDisplayed()
        tag("progress-percent").assertExists()
        rule.onNodeWithText("Nothing planned yet").assertIsDisplayed() // empty period is not 100%
        shot("01-daily-empty")
        tag("tab-weekly").performClick(); waitText("Add something you want to achieve this week.")
        rule.onNodeWithText("This Week").assertIsDisplayed()
        shot("02-weekly-empty")
        tag("tab-monthly").performClick(); waitText("Add an objective you want to reach this month.")
        shot("03-monthly-empty")
        tag("tab-daily").performClick(); waitText("Start by adding")
    }

    @Test fun b_checkboxTaskCompleteAndUndo() {
        addTask("Read a chapter")
        addTask("Meditate")
        waitText("0 / 2 completed")
        tag("check-Read a chapter").performClick()
        waitText("1 / 2 completed")
        tag("progress-percent").assertExists()
        rule.onNodeWithText("50%").assertExists()
        shot("04-daily-one-done")
        rule.onNodeWithText("Undo").performClick()
        waitText("0 / 2 completed")
        tag("check-Read a chapter").performClick(); tag("check-Meditate").performClick()
        waitText("2 / 2 completed")
        shot("05-daily-all-done")
    }

    @Test fun c_numericalTargetProgress() {
        addTask("Read", numericalTarget = "60", unitTag = "unit-minutes")
        rule.onNode(hasContentDescription("Increase Read")).performClick()
        waitText("5 / 60 minutes")
        // the "+5 minutes · Undo" snackbar can cover the card on small screens; let it go first
        rule.waitUntil(12_000) { rule.onAllNodes(hasText("Undo")).fetchSemanticsNodes().isEmpty() }
        tag("value-Read").performClick()
        waitTag("amount-field")
        tag("amount-field").performTextInput("35")
        tag("amount-set").performClick()
        waitText("35 / 60 minutes")
        shot("06-numerical-card")
        // tap the title (the centre of the card is the clickable "35 / 60" value)
        rule.onNodeWithText("Read", useUnmergedTree = true).performClick()
        waitTag("detail-percent")
        waitText("58.33%")
        waitText("Remaining: 25 minutes")
        shot("07-task-detail")
        rule.onNodeWithContentDescription("Back").performClick()
    }

    @Test fun d_editRenamesCurrentTask() {
        addTask("Read philosophy")
        rule.onNodeWithText("Read philosophy", useUnmergedTree = true).performClick()
        waitTag("edit"); tag("edit").performClick()
        rule.waitUntil(8_000) {
            runCatching { tag("field-title").fetchSemanticsNode().config[SemanticsProperties.EditableText].text == "Read philosophy" }.getOrDefault(false)
        }
        tag("type-numerical").assertExists()
        tag("field-title").performTextClearance()
        tag("field-title").performTextInput("Read books")
        shot("08-editor")
        tag("save-top").performClick()
        waitText("Read books")
        rule.onNodeWithContentDescription("Back").performClick()
        waitTag("task-Read books")
    }

    @Test fun e_historyNavigation() {
        addTask("Walk")
        tag("check-Walk").performClick(); waitText("1 / 1 completed")
        tag("open-history").performClick()
        waitTag("history-label")
        waitText("Current period")
        tag("calendar").assertExists()
        shot("09-history-daily")
        tag("prev").performClick()
        waitText("Past period · read-only")
        tag("next").performClick()
        waitText("Current period")
        rule.onNodeWithContentDescription("Back").performClick()
        tag("tab-weekly").performClick()
        addTask("Gym", numericalTarget = "5", unitTag = "unit-sessions")
        tag("open-history").performClick()
        waitTag("history")
        tag("history").performScrollToNode(hasText("Weekly completion"))
        waitText("Weekly completion")
        shot("10-history-weekly")
        rule.onNodeWithContentDescription("Back").performClick()
        tag("tab-daily").performClick()
    }

    @Test fun f_settingsBackupAndPrivacy() {
        tag("open-settings").performClick()
        waitTag("export")
        tag("import").assertExists()
        rule.onNodeWithText("Backup files are not encrypted", substring = true).assertExists()
        tag("notification-status").performScrollTo().assertExists()
        tag("db-info").performScrollTo().assertExists()
        shot("11-settings")
        rule.onNodeWithContentDescription("Back").performClick()
        waitTag("tab-daily")
    }

    @Test fun g_offlineByDesign() {
        val pm = instr.targetContext.packageManager
        val info = pm.getPackageInfo(instr.targetContext.packageName, PackageManager.GET_PERMISSIONS)
        val perms = info.requestedPermissions.orEmpty().toList()
        Log.i("E2E", "requested permissions: $perms")
        assertFalse("INTERNET must not be requested", Manifest.permission.INTERNET in perms)
        assertFalse(Manifest.permission.ACCESS_NETWORK_STATE in perms)
        // and the core flow works with networking off (CI disables Wi-Fi + data before running)
        addTask("Offline task")
        tag("check-Offline task").performClick()
        waitText("1 / 1 completed")
        assertTrue(rule.onAllNodesWithTag("task-Offline task").fetchSemanticsNodes().isNotEmpty())
        rule.onNode(hasTestTag("tab-weekly")).performClick()
        shot("12-offline")
    }
}
