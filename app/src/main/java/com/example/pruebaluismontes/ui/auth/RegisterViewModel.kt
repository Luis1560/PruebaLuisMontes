package com.example.pruebaluismontes.ui.auth

import android.util.Patterns
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pruebaluismontes.domain.model.AuthResult
import com.example.pruebaluismontes.domain.repository.AuthRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class RegisterViewModel @Inject constructor(
    private val authRepository: AuthRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(RegisterUiState())
    val uiState: StateFlow<RegisterUiState> = _uiState.asStateFlow()

    // Un evento por cada campo: guarda lo escrito y BORRA su error
    fun onNameChange(value: String) {
        _uiState.update { it.copy(name = value, nameError = null) }
    }

    fun onEmailChange(value: String) {
        _uiState.update { it.copy(email = value, emailError = null) }
    }

    fun onPasswordChange(value: String) {
        _uiState.update { it.copy(password = value, passwordError = null) }
    }

    fun onConfirmPasswordChange(value: String) {
        _uiState.update { it.copy(confirmPassword = value, confirmPasswordError = null) }
    }

    // Validar y registrar
    fun register() {
        val state = _uiState.value

        val nameError = if (state.name.isBlank()) "Ingresa tu nombre" else null

        val emailError = when {
            state.email.isBlank() -> "Ingresa tu correo"
            !Patterns.EMAIL_ADDRESS.matcher(state.email.trim()).matches() -> "Correo no válido"
            else -> null
        }

        val passwordError = if (state.password.length < 6) "Mínimo 6 caracteres" else null

        val confirmPasswordError =
            if (state.confirmPassword != state.password) "Las contraseñas no coinciden" else null

        val hasErrors = listOf(nameError, emailError, passwordError, confirmPasswordError)
            .any { it != null }

        if (hasErrors) {
            _uiState.update {
                it.copy(
                    nameError = nameError,
                    emailError = emailError,
                    passwordError = passwordError,
                    confirmPasswordError = confirmPasswordError
                )
            }
            return
        }

        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }

            when (authRepository.register(state.name, state.email, state.password)) {
                is AuthResult.Success -> _uiState.update {
                    it.copy(isLoading = false, isRegistered = true)
                }
                AuthResult.EmailAlreadyExists -> _uiState.update {
                    it.copy(isLoading = false, emailError = "Este correo ya está registrado")
                }
                AuthResult.InvalidCredentials -> _uiState.update {
                    it.copy(isLoading = false)
                }
            }
        }
    }
}