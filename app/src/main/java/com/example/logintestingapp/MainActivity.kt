package com.example.logintestingapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.collectAsState
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.logintestingapp.data.AuthRepositoryImpl
import com.example.logintestingapp.domain.LoginUseCase
import com.example.logintestingapp.presentation.LoginViewModel
import com.example.logintestingapp.ui.LoginScreen

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val loginUseCase = LoginUseCase(AuthRepositoryImpl())

        setContent {
            val loginViewModel: LoginViewModel = viewModel(
                factory = object : ViewModelProvider.Factory {
                    @Suppress("UNCHECKED_CAST")
                    override fun <T : ViewModel> create(
                        modelClass: Class<T>
                    ): T {
                        if (modelClass.isAssignableFrom(LoginViewModel::class.java)) {
                            return LoginViewModel(loginUseCase) as T
                        }
                        throw IllegalArgumentException(
                            "Unknown ViewModel class: ${modelClass.name}"
                        )
                    }
                }
            )

            val loginResult = loginViewModel.loginState.collectAsState()

            LoginScreen(
                onLoginClick = { email, password ->
                    loginViewModel.login(email, password)
                },
                loginResult = loginResult.value
            )
        }
    }
}