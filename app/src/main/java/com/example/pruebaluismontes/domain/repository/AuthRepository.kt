package com.example.pruebaluismontes.domain.repository

import com.example.pruebaluismontes.domain.model.AuthResult

interface AuthRepository {
    suspend fun register(name: String, email: String, password: String): AuthResult
    suspend fun login(email: String, password: String): AuthResult
}