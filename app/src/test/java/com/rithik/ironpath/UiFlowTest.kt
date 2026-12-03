package com.rithik.ironpath

import android.Manifest
import android.app.Application
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.unit.dp
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.rithik.ironpath.domain.catalog.TEMPLATES_WITH_FAULT_POSE
import com.rithik.ironpath.domain.model.Muscle
import com.rithik.ironpath.domain.model.PoseTemplate
import com.rithik.ironpath.ui.illustration.ExerciseFigure
import com.rithik.ironpath.ui.illustration.IllustrationMode
import com.rithik.ironpath.ui.illustration.MuscleMap
import com.rithik.ironpath.ui.illustration.PoseLibrary
import com.rithik.ironpath.ui.theme.IronPathTheme
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.Shadows.shadowOf
import org.robolectric.annotation.Config

/** End-to-end UI flow through the real app: onboarding → workout → rest timer → finish → summary → library. */
@RunWith(AndroidJUnit4::class)
@Config(sdk = [34], qualifiers = "w411dp-h891dp-xxhdpi")
class UiFlowTest {
    @get:Rule
    val rule = createAndroidComposeRule<MainActivity>()

    @Before
    fun grant() {
        shadowOf(ApplicationProvider.getApplicationContext<Application>()).grantPermissions(Manifest.permission.POST_NOTIFICATIONS)
    }

    private fun dump(): String {
        val tree = runCatching { rule.onAllNodes(isRoot()).onFirst().printToString(maxDepth = 30) }.getOrElse { "no tree: $it" }
        val route = runCatching { rule.activity.window.decorView.toString() }.getOrDefault("")
        return "$route\n$tree"
    }

    private fun waitFor(what: String, timeout: Long = 15_000, condition: () -> Boolean) {
        try {
            rule.waitUntil(timeout, condition)
        } catch (e: Throwable) {
            throw AssertionError("Timed out waiting for: $what\n${dump()}", e)
        }
    }

    private fun waitForTag(tag: String, timeout: Long = 15_000) =
        waitFor("tag '$tag'", timeout) { rule.onAllNodesWithTag(tag).fetchSemanticsNodes().isNotEmpty() }

    private fun exists(tag: String) = rule.onAllNodesWithTag(tag).fetchSemanticsNodes().isNotEmpty()

    @Test
    fun onboardingWorkoutRestFinishAndLibrary() {
        // Onboarding
        waitForTag("onboarding_next")
        rule.onNodeWithTag("field_age").performTextInput("27")
        rule.onNodeWithTag("field_height").performTextInput("176")
        rule.onNodeWithTag("field_weight").performTextInput("70")
        rule.onNodeWithText("Male").performClick()
        repeat(5) { rule.onNodeWithTag("onboarding_next").performClick(); rule.waitForIdle() }
        waitForTag("onboarding_finish")
        rule.onNodeWithText("RECOMMENDED").assertExists()
        rule.onNodeWithTag("onboarding_finish").performClick()

        // Home → start a workout (via Home on training days, via the Training calendar on rest days)
        waitFor("line condition", 20_000) { exists("start_workout") || rule.onAllNodesWithText("RECOVERY DAY").fetchSemanticsNodes().isNotEmpty() }
        if (exists("start_workout")) {
            rule.onNodeWithTag("start_workout").performScrollTo().performClick()
            waitForTag("skip_checkin")
            rule.onNodeWithTag("skip_checkin").performClick()
        } else {
            rule.onNode(hasText("Training") and hasClickAction()).performClick()
            waitFor("line condition", 10_000) { rule.onAllNodesWithText("Upper Body").fetchSemanticsNodes().isNotEmpty() }
            rule.onAllNodesWithText("Upper Body").onFirst().performScrollTo().performClick()
            waitForTag("start_day")
            rule.onNodeWithTag("start_day").performClick()
        }

        // Workout execution
        waitForTag("complete_set", 20_000)
        rule.onNodeWithTag("exercise_name").assertExists()
        rule.onAllNodesWithTag("complete_set").onFirst().performScrollTo().performClick()
        waitForTag("rest_bar")
        rule.onNodeWithTag("rest_time").assertExists()
        rule.onNodeWithTag("skip_rest").performClick()
        waitFor("line condition", 10_000) { !exists("rest_bar") }

        // Pause / resume
        rule.onNodeWithTag("pause").performClick()
        waitForTag("resume")
        rule.onNodeWithTag("resume").performClick()
        waitForTag("pause")

        // Finish early → saved as incomplete
        rule.onNodeWithTag("finish_workout").performClick()
        waitForTag("confirm_finish")
        rule.onNodeWithTag("confirm_finish").performClick()
        waitForTag("summary_status", 20_000)
        rule.onNodeWithText("SAVED AS INCOMPLETE").assertExists()
        rule.onNodeWithTag("summary_done").performScrollTo().performClick()

        // Exercise library: search and open a detail page with all illustration tabs
        // Material 3 clears the icon description when a label is shown, so tabs are found by their label.
        waitFor("Exercises tab", 10_000) { rule.onAllNodes(hasText("Exercises") and hasClickAction()).fetchSemanticsNodes().isNotEmpty() }
        rule.onNode(hasText("Exercises") and hasClickAction()).performClick()
        waitForTag("exercise_search")
        rule.onNodeWithTag("exercise_search").performTextInput("goblet")
        waitFor("line condition", 10_000) { rule.onAllNodesWithText("Goblet Squat").fetchSemanticsNodes().isNotEmpty() }
        rule.onNodeWithText("Goblet Squat").performClick()
        waitForTag("ill_tab_4")
        for (i in 0..4) rule.onNodeWithTag("ill_tab_$i").performClick()
        rule.onNodeWithText("✓ CORRECT").assertExists()
    }
}

/** Every pose template renders in every mode, and fault availability matches the domain flag exactly. */
@RunWith(AndroidJUnit4::class)
@Config(sdk = [34])
class IllustrationTest {
    @get:Rule
    val rule = createComposeRule()

    @Test
    fun everyTemplateHasADrawingAndFaultFlagsMatch() {
        PoseTemplate.entries.forEach { assertNotNull("missing pose for $it", PoseLibrary.spec(it)) }
        assertEquals(TEMPLATES_WITH_FAULT_POSE, PoseLibrary.templatesWithFault)
    }

    @Test
    fun allTemplatesRenderInAllModes() {
        var mode by androidx.compose.runtime.mutableStateOf(IllustrationMode.START)
        rule.setContent {
            IronPathTheme {
                androidx.compose.foundation.layout.Column {
                    PoseTemplate.entries.forEach { t -> ExerciseFigure(t, mode, Modifier.size(40.dp), "fig_$t") }
                    MuscleMap(Muscle.CHEST, listOf(Muscle.TRICEPS), Modifier.size(80.dp))
                }
            }
        }
        for (m in IllustrationMode.entries) {
            mode = m
            rule.waitForIdle()
            rule.onAllNodesWithContentDescription("fig_", substring = true).fetchSemanticsNodes().let { nodes ->
                // Templates without a drawn fault show a labelled placeholder instead of a figure.
                val expected = if (m == IllustrationMode.FAULT) PoseLibrary.templatesWithFault.size else PoseTemplate.entries.size
                assertEquals(expected, nodes.size)
            }
        }
        rule.onAllNodesWithText("PLACEHOLDER").fetchSemanticsNodes().let { assertEquals(PoseTemplate.entries.size - PoseLibrary.templatesWithFault.size, it.size) }
    }
}
