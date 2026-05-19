package com.example.pr21

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import com.example.pr21.ui.TestTags
import org.junit.Rule
import org.junit.Test

class NavigationTest {
    @get:Rule
    val rule = createAndroidComposeRule<MainActivity>()

    @Test
    fun startDestination_isAnalyses_andBottomNavSwitchesScreens() {
        rule.onNodeWithText("МедЛаб").assertIsDisplayed()

        rule.onNodeWithTag(TestTags.NavHistory).performClick()
        rule.onNodeWithText("История заявок").assertIsDisplayed()

        rule.onNodeWithTag(TestTags.NavProfile).performClick()
        rule.onNodeWithText("Профиль").assertIsDisplayed()

        rule.onNodeWithTag(TestTags.NavAnalyses).performClick()
        rule.onNodeWithText("МедЛаб").assertIsDisplayed()
    }
}

