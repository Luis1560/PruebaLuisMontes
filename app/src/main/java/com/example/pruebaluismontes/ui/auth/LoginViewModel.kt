package com.example.pruebaluismontes.ui.auth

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
class LoginViewModel @Inject constructor(
    private val authRepository: AuthRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(LoginUiState())
    val uiState: StateFlow<LoginUiState> = _uiState.asStateFlow()

    fun onEmailChange(value: String) {
        _uiState.update { it.copy(email = value, emailError = null, generalError = null) }
    }

    fun onPasswordChange(value: String) {
        _uiState.update { it.copy(password = value, passwordError = null, generalError = null) }
    }

    fun login() {
        val state = _uiState.value

        val emailError = if (state.email.isBlank()) "Ingresa tu correo" else null
        val passwordError = if (state.password.isBlank()) "Ingresa tu contraseña" else null

        if (emailError != null || passwordError != null) {
            _uiState.update { it.copy(emailError = emailError, passwordError = passwordError) }
            return
        }

        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, generalError = null) }

            when (authRepository.login(state.email, state.password)) {
                is AuthResult.Success -> _uiState.update {
                    it.copy(isLoading = false, isLoggedIn = true)
                }

                AuthResult.InvalidCredentials -> _uiState.update {
                    it.copy(isLoading = false, generalError = "Correo o contraseña incorrectos")
                }

                AuthResult.EmailAlreadyExists -> _uiState.update {
                    it.copy(isLoading = false)
                }
            }
        }
    }
}