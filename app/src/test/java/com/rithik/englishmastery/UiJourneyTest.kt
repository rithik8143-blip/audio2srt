package com.rithik.englishmastery

import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.SemanticsProperties
import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.SemanticsMatcher
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.SemanticsNodeInteraction
import androidx.compose.ui.test.hasSetTextAction
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onAllNodesWithContentDescription
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.onFirst
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import androidx.compose.ui.test.performTextInput
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.rithik.englishmastery.core.content.Curriculum
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.annotation.Config

/** Drives the real app UI: onboarding, every tab, a lesson with a correction, and the main sub-screens. */
@OptIn(ExperimentalTestApi::class)
@RunWith(AndroidJUnit4::class)
@Config(sdk = [34], qualifiers = "w411dp-h891dp-xxhdpi")
class UiJourneyTest {

    @get:Rule
    val compose = createAndroidComposeRule<MainActivity>()

    private fun waitFor(text: String, substring: Boolean = false) =
        compose.waitUntil(15_000) { compose.onAllNodesWithText(text, substring = substring).fetchSemanticsNodes().isNotEmpty() }

    private fun click(text: String, substring: Boolean = false): SemanticsNodeInteraction {
        waitFor(text, substring)
        return compose.onAllNodesWithText(text, substring = substring).onFirst().performScrollTo().performClick()
    }

    /** Click a bottom-navigation tab (not any other text that happens to match). */
    private fun tab(label: String) {
        val isTab = SemanticsMatcher.expectValue(SemanticsProperties.Role, Role.Tab)
        compose.onAllNodes(hasText(label) and isTab).onFirst().performClick()
        compose.waitForIdle()
    }

    private fun back() {
        compose.waitUntil(10_000) { compose.onAllNodesWithContentDescription("Back").fetchSemanticsNodes().isNotEmpty() }
        compose.onAllNodesWithContentDescription("Back").onFirst().performClick()
        compose.waitForIdle()
    }

    @Test
    fun beginnerJourneyThroughTheApp() {
        // Onboarding → start as a beginner
        click("Start from the beginning (A1)")
        waitFor("Today's training")
        click("Continue learning", substring = true)
        // The first block is a sentence lesson
        waitFor("Start exercises", substring = true)
        back()

        // Every tab opens
        tab("Learn"); waitFor("Primary skills".uppercase())
        tab("Revise"); waitFor("Revision Centre")
        tab("Mistakes"); waitFor("Mistake Library")
        tab("Progress"); waitFor("Skill-by-skill CEFR profile".uppercase())
        tab("Today"); waitFor("Today's training")

        // Open a grammar lesson and answer the first exercise correctly
        tab("Learn")
        click("Grammar in Practice")
        click("Be: am, is, are")
        click("Start exercises", substring = true)
        val first = Curriculum.data.lesson("gr-a1-be")!!.exercises.first()
        waitFor(first.instruction)
        compose.onNode(hasSetTextAction()).performTextInput(first.answers.first())
        click("Check")
        waitFor("Correct", substring = true)
        click("Continue")
        // Second exercise: give the known wrong answer and see a detailed correction
        val second = Curriculum.data.lesson("gr-a1-be")!!.exercises[1]
        waitFor(second.instruction)
        compose.onNode(hasSetTextAction()).performTextInput("Is")
        click("Check")
        waitFor("Not quite")
        back(); back(); back()

        // Sub-screens: speaking list and a prompt, word bank, topic library, listening, assessments, settings
        tab("Learn")
        click("Speaking prompts")
        waitFor("Speaking prompts")
        click(Curriculum.data.speaking.first { it.level.name == "A1" }.prompt)
        waitFor("Prepare your thoughts".uppercase())
        // Speaking without recording: timer, then self-assessment
        click("Start speaking timer")
        click("Stop timer")
        waitFor("Speak again (repeat the exercise)")
        for (i in 0 until 6) compose.onAllNodesWithText("4")[i].performScrollTo().performClick()
        click("Save self-assessment")
        waitFor("Self-assessment saved", substring = true)
        compose.waitUntil(5_000) { compose.onAllNodesWithText("Start recording").fetchSemanticsNodes().isEmpty() }
        back(); back()

        click("Word bank"); waitFor("busy"); click("busy"); waitFor("Collocations".uppercase()); back(); back()
        click("Topic library"); waitFor("Beginner", substring = true); back()
        click("Listening Comprehension"); waitFor("Import an audio file"); back()

        tab("Progress")
        click("Open assessments")
        click("Weekly skill assessment")
        waitFor("1 / ", substring = true)
        back()
        back()

        tab("Today")
        compose.onNodeWithContentDescription("Settings").performClick()
        waitFor("Mastery threshold", substring = true)
        waitFor("Create backup")
    }
}
