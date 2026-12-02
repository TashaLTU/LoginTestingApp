package com.example.logintestingapp.domain

class LoginUseCase(
    private val repository: AuthRepository
) {
    suspend operator fun invoke(
        email: String,
        password: String
    ): Boolean {
        if (email.isBlank() || password.isBlank()) {
            return false
        }

        return repository.login(email, password)
    }
}