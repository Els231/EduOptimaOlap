package com.example.eduoptimaolap.data.repository

import com.example.eduoptimaolap.data.model.mongodb.UsuarioMongo
import com.example.eduoptimaolap.data.model.transaccional.LoginRequest
import com.example.eduoptimaolap.data.model.transaccional.LoginResponse
import com.example.eduoptimaolap.data.model.transaccional.RegisterRequest
import com.example.eduoptimaolap.data.model.transaccional.RegisterResponse
import com.example.eduoptimaolap.data.remote.api.mongodb.MongoAuthService
import com.example.eduoptimaolap.data.remote.api.transaccional.AuthService
import javax.inject.Inject

class AuthRepository @Inject constructor(
    private val authService: AuthService,
    private val mongoAuthService: MongoAuthService
) {

    suspend fun login(loginRequest: LoginRequest): LoginResponse {
        return authService.login(loginRequest)
    }

    suspend fun register(registerRequest: RegisterRequest): RegisterResponse {
        return authService.register(registerRequest)
    }

    suspend fun refreshToken(refreshToken: String): LoginResponse {
        return authService.refreshToken(
            com.example.eduoptimaolap.data.remote.api.transaccional.RefreshTokenRequest(refreshToken)
        )
    }

    suspend fun logout(token: String): String {
        val response = authService.logout(
            com.example.eduoptimaolap.data.remote.api.transaccional.LogoutRequest(token)
        )
        return response.message
    }

    // MONGODB OPERATIONS
    suspend fun getUsuarioMongo(id: String): UsuarioMongo {
        return mongoAuthService.getUsuario(id)
    }

    suspend fun updatePreferenciasUsuario(id: String, preferencias: com.example.eduoptimaolap.data.remote.api.mongodb.UpdatePreferenciasRequest): UsuarioMongo {
        return mongoAuthService.updatePreferencias(id, preferencias)
    }

    suspend fun getActividadUsuario(id: String): List<com.example.eduoptimaolap.data.remote.api.mongodb.ActividadUsuario> {
        return mongoAuthService.getActividadUsuario(id)
    }
}