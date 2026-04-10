package com.example.module33

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith


@RunWith(AndroidJUnit4::class)
class TodoListDisplayTest {

    @get:Rule
    val composeTestRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun allThreeTasksFromJsonAreDisplayed() {

        Thread.sleep(1000)

        composeTestRule.onNodeWithText("Купить молоко").assertIsDisplayed()
        composeTestRule.onNodeWithText("Позвонить маме").assertIsDisplayed()
        composeTestRule.onNodeWithText("Сделать ДЗ по Android").assertIsDisplayed()
    }

    @Test
    fun checkboxTogglesStatus() {

        Thread.sleep(1000)

        val checkbox1 = composeTestRule.onNodeWithTag("checkbox_1")
        checkbox1.assertIsOff()

        checkbox1.performClick()
        Thread.sleep(1000)
        val checkbox1AfterClick = composeTestRule.onNodeWithTag("checkbox_1")
        checkbox1AfterClick.assertIsOn()

        checkbox1.performClick()
        Thread.sleep(1000)
        val checkbox1Final = composeTestRule.onNodeWithTag("checkbox_1")
        checkbox1Final.assertIsOff()
    }

    @Test
    fun navigationToListDetailAndBack() {
        Thread.sleep(1000)

        composeTestRule.onNodeWithText("Купить молоко").assertIsDisplayed()
        composeTestRule.onNodeWithTag("todo_item_1").assertIsDisplayed()

        composeTestRule.onNodeWithTag("todo_item_1").performClick()
        Thread.sleep(1000)

        composeTestRule.onNodeWithText("Todo Details").assertIsDisplayed()

        composeTestRule.onNodeWithTag("back_button").performClick()
        Thread.sleep(10000)

    }
}



