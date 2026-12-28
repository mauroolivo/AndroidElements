package com.mauroolivo.androidelements

import androidx.compose.ui.test.assertIsFocused
import androidx.compose.ui.test.assertIsNotFocused
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import androidx.test.platform.app.InstrumentationRegistry
import androidx.test.ext.junit.runners.AndroidJUnit4

import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

import org.junit.Assert.*

/**
 * Instrumented test, which will execute on an Android device.
 *
 * See [testing documentation](http://d.android.com/tools/testing).
 */
@RunWith(AndroidJUnit4::class)
class ExampleInstrumentedTest {
    @get:Rule
    val composeRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun useAppContext() {
        // Context of the app under test.
        val appContext = InstrumentationRegistry.getInstrumentation().targetContext
        assertEquals("com.mauroolivo.androidelements", appContext.packageName)
    }

    @Test
    fun settingsButtonIsAccessibleAndClickable() {
        composeRule.onNodeWithContentDescription(composeRule.activity.getString(R.string.settings))
            .performClick()
    }

    @Test
    fun formFocusIsClearedOnlyAfterValidSubmit() {
        val context = composeRule.activity
        val firstName = composeRule.onNodeWithText(context.getString(R.string.first_name))
        val lastName = composeRule.onNodeWithText(context.getString(R.string.last_name))
        val submit = composeRule.onNodeWithText(context.getString(R.string.submit_button))

        firstName.assertIsFocused()
        submit.performClick()
        firstName.assertIsFocused()

        firstName.performTextInput("Jane")
        lastName.performTextInput("Doe")
        lastName.assertIsFocused()
        submit.performClick()
        lastName.assertIsNotFocused()
        composeRule.onNodeWithText(context.getString(R.string.greeting, "Jane Doe")).assertExists()
    }
}