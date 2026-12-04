package com.example.pruebaluismontes.data.repository

import android.database.sqlite.SQLiteConstraintException
import com.example.pruebaluismontes.data.local.dao.UserDao
import com.example.pruebaluismontes.data.local.entity.UserEntity
import com.example.pruebaluismontes.data.security.PasswordHasher
import com.example.pruebaluismontes.domain.model.AuthResult
import com.example.pruebaluismontes.domain.model.UserModel
import com.example.pruebaluismontes.domain.repository.AuthRepository
import javax.inject.Inject

class AuthRepositoryImpl @Inject constructor(
    private val userDao: UserDao,
    private val passwordHasher: PasswordHasher
) : AuthRepository {

    override suspend fun register(name: String, email: String, password: String): AuthResult {
        val normalizedEmail = email.trim().lowercase()

        if (userDao.getByEmail(normalizedEmail) != null) {
            return AuthResult.EmailAlreadyExists
        }

        val salt = passwordHasher.generateSalt()
        val user = UserEntity(
            name = name.trim(),
            email = normalizedEmail,
            passwordHash = passwordHasher.hash(password, salt),
            salt = salt
        )

        return try {
            val newId = userDao.insert(user)
            AuthResult.Success(UserModel(id = newId.toInt(), name = user.name, email = user.email))
        } catch (e: SQLiteConstraintException) {
            AuthResult.EmailAlreadyExists
        }
    }

    override suspend fun login(email: String, password: String): AuthResult {
        val user = userDao.getByEmail(email.trim().lowercase())
            ?: return AuthResult.InvalidCredentials

        val hashedInput = passwordHasher.hash(password, user.salt)

        return if (hashedInput == user.passwordHash) {
            AuthResult.Success(UserModel(id = user.id, name = user.name, email = user.email))
        } else {
            AuthResult.InvalidCredentials
        }
    }
}