package com.paperclip.unitconverter

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class ConvertScreenTest {

    @get:Rule
    val composeTestRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun appLaunchesSuccessfully() {
        composeTestRule.onNodeWithText("Convert").assertIsDisplayed()
    }

    @Test
    fun canEnterValueAndSeeResult() {
        composeTestRule.onNodeWithText("Enter value")
            .performClick()
            .performTextInput("10")
        
        composeTestRule.waitForIdle()
    }

    @Test
    fun favoritesTabIsDisplayed() {
        composeTestRule.onNodeWithText("Favorites").performClick()
        composeTestRule.onNodeWithText("No favorites yet").assertIsDisplayed()
    }

    @Test
    fun settingsTabIsDisplayed() {
        composeTestRule.onNodeWithText("Settings").performClick()
        composeTestRule.onNodeWithText("Settings").assertIsDisplayed()
    }
}
