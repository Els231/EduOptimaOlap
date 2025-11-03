package com.example.eduoptimaolap.ui.screens.auth.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.eduoptimaolap.data.model.transaccional.LoginRequest
import com.example.eduoptimaolap.data.model.transaccional.RegisterRequest
import com.example.eduoptimaolap.data.repository.AuthRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AuthViewModel @Inject constructor(
    private val authRepository: AuthRepository
) : ViewModel() {

    private val _isAuthenticated = MutableStateFlow(false)
    val isAuthenticated: StateFlow<Boolean> = _isAuthenticated.asStateFlow()

    private val _isRegistered = MutableStateFlow(false)
    val isRegistered: StateFlow<Boolean> = _isRegistered.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()

    fun login(email: String, password: String) {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            try {
                val loginRequest = LoginRequest(email = email, password = password)
                val response = authRepository.login(loginRequest)
                // Aquí guardarías el token en SharedPreferences
                _isAuthenticated.value = true
            } catch (e: Exception) {
                _error.value = "Error al iniciar sesión: ${e.message ?: "Credenciales incorrectas"}"
                _isAuthenticated.value = false
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun register(nombre: String, email: String, password: String) {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            try {
                val registerRequest = RegisterRequest(
                    nombre = nombre,
                    email = email,
                    password = password
                )
                val response = authRepository.register(registerRequest)
                _isRegistered.value = true
            } catch (e: Exception) {
                _error.value = "Error al registrar: ${e.message ?: "Intente nuevamente"}"
                _isRegistered.value = false
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun setError(message: String) {
        _error.value = message
    }

    fun clearError() {
        _error.value = null
    }

    fun logout() {
        _isAuthenticated.value = false
        _isRegistered.value = false
        // Aquí limpiarías el token de SharedPreferences
    }
}