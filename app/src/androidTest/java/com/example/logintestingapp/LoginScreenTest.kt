package com.example.logintestingapp

import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import androidx.compose.ui.test.assertIsDisplayed
import com.example.logintestingapp.ui.LoginScreen
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test

class LoginScreenTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun loginScreen_displaysAllElements() {

        composeTestRule.setContent {
            LoginScreen(
                onLoginClick = { _, _ -> }
            )
        }

        composeTestRule
            .onNodeWithText("Sign In")
            .assertIsDisplayed()

        composeTestRule
            .onNodeWithText("Email")
            .assertIsDisplayed()

        composeTestRule
            .onNodeWithText("Password")
            .assertIsDisplayed()

        composeTestRule
            .onNodeWithText("Login")
            .assertIsDisplayed()
    }

    @Test
    fun loginButton_triggersCallback() {

        var actualEmail = ""
        var actualPassword = ""

        composeTestRule.setContent {
            LoginScreen(
                onLoginClick = { email, password ->
                    actualEmail = email
                    actualPassword = password
                }
            )
        }

        composeTestRule
            .onNodeWithText("Email")
            .performTextInput("test@gmail.com")

        composeTestRule
            .onNodeWithText("Password")
            .performTextInput("password123")

        composeTestRule
            .onNodeWithText("Login")
            .performClick()

        assertEquals("test@gmail.com", actualEmail)
        assertEquals("password123", actualPassword)
    }

    @Test
    fun loginSuccessMessage_isDisplayed() {

        composeTestRule.setContent {
            LoginScreen(
                onLoginClick = { _, _ -> },
                loginResult = true
            )
        }

        composeTestRule
            .onNodeWithText("Login successful!")
            .assertIsDisplayed()
    }

    @Test
    fun loginFailureMessage_isDisplayed() {

        composeTestRule.setContent {
            LoginScreen(
                onLoginClick = { _, _ -> },
                loginResult = false
            )
        }

        composeTestRule
            .onNodeWithText("Invalid credentials")
            .assertIsDisplayed()
    }
}