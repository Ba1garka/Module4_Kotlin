package com.example.module6_3.presentation.ui.screen.login


sealed interface LoginIntent {
    data class Login(val username: String, val password: String) : LoginIntent
}