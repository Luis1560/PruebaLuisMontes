package com.example.pruebaluismontes.ui.auth

data class LoginUiState(
    val email: String = "",
    val password: String = "",

    val emailError: String? = null,
    val passwordError: String? = null,
    val generalError: String? = null,

    val isLoading: Boolean = false,
    val isLoggedIn: Boolean = false
)