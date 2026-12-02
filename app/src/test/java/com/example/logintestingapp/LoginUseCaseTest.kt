package com.example.logintestingapp

import com.example.logintestingapp.domain.AuthRepository
import com.example.logintestingapp.domain.LoginUseCase
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

class LoginUseCaseTest {

    private lateinit var repository: AuthRepository
    private lateinit var loginUseCase: LoginUseCase

    @Before
    fun setup() {
        repository = mockk()
        loginUseCase = LoginUseCase(repository)
    }

    @Test
    fun `valid credentials return true`() = runTest {
        coEvery {
            repository.login("student@example.com", "password123")
        } returns true

        val result = loginUseCase(
            "student@example.com",
            "password123"
        )

        assertEquals(true, result)
    }

    @Test
    fun `invalid credentials return false`() = runTest {
        coEvery {
            repository.login(any(), any())
        } returns false

        val result = loginUseCase(
            "student@example.com",
            "incorrect"
        )

        assertEquals(false, result)
    }

    @Test
    fun `empty email returns false`() = runTest {
        val result = loginUseCase("", "password123")

        assertEquals(false, result)
    }

    @Test
    fun `empty password returns false`() = runTest {
        val result = loginUseCase("student@example.com", "")

        assertEquals(false, result)
    }
}