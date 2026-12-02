package com.example.logintestingapp

import com.example.logintestingapp.domain.LoginUseCase
import com.example.logintestingapp.presentation.LoginViewModel
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Rule
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class LoginViewModelTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    private lateinit var loginUseCase: LoginUseCase
    private lateinit var viewModel: LoginViewModel

    @Before
    fun setup() {
        loginUseCase = mockk()
        viewModel = LoginViewModel(loginUseCase)
    }

    @Test
    fun `initial login state is null`() {
        assertEquals(null, viewModel.loginState.value)
    }

    @Test
    fun `successful login updates state`() = runTest {
        coEvery {
            loginUseCase("student@example.com", "password123")
        } returns true

        viewModel.login("student@example.com", "password123")

        advanceUntilIdle()

        assertEquals(true, viewModel.loginState.value)
    }

    @Test
    fun `failed login updates state`() = runTest {
        coEvery {
            loginUseCase(any(), any())
        } returns false

        viewModel.login("student@example.com", "incorrect")

        advanceUntilIdle()

        assertEquals(false, viewModel.loginState.value)
    }
}