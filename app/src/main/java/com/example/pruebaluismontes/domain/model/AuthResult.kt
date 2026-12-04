package com.example.pruebaluismontes.domain.model

sealed interface AuthResult {
    data class Success(val user: UserModel) : AuthResult
    data object EmailAlreadyExists : AuthResult
    data object InvalidCredentials : AuthResult
}