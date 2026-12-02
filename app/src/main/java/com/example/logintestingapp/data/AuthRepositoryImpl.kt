package com.example.logintestingapp.data

import com.example.logintestingapp.domain.AuthRepository

class AuthRepositoryImpl : AuthRepository {

    override suspend fun login(
        email: String,
        password: String
    ): Boolean {
        // Demonstration only: not real authentication.
        return email == "student@example.com" &&
                password == "password123"
    }
}