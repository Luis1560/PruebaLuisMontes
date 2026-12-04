package com.example.pruebaluismontes.data.security

import java.security.MessageDigest
import java.security.SecureRandom
import javax.inject.Inject

class PasswordHasher @Inject constructor() {

    fun generateSalt(): String {
        val bytes = ByteArray(16)
        SecureRandom().nextBytes(bytes)
        return bytes.toHex()
    }

    fun hash(password: String, salt: String): String {
        val digest = MessageDigest.getInstance("SHA-256")
        val hashBytes = digest.digest((salt + password).toByteArray())
        return hashBytes.toHex()
    }

    private fun ByteArray.toHex(): String {
        return joinToString("") { byte -> "%02x".format(byte) }
    }
}