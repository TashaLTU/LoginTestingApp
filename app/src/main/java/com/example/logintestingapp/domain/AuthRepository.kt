package com.example.logintestingapp.domain

interface AuthRepository {
    suspend fun login(
        email: String,
        password: String
    ): Boolean
}