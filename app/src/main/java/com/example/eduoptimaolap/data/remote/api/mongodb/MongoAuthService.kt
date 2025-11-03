package com.example.eduoptimaolap.data.remote.api.mongodb

import com.example.eduoptimaolap.data.model.mongodb.UsuarioMongo
import retrofit2.http.*

interface MongoAuthService {

    @GET("usuarios/{id}")
    suspend fun getUsuario(@Path("id") id: String): UsuarioMongo

    @PUT("usuarios/{id}")
    suspend fun updateUsuario(@Path("id") id: String, @Body usuario: UpdateUsuarioRequest): UsuarioMongo

    @PUT("usuarios/{id}/preferencias")
    suspend fun updatePreferencias(@Path("id") id: String, @Body preferencias: UpdatePreferenciasRequest): UsuarioMongo

    @GET("usuarios/{id}/actividad")
    suspend fun getActividadUsuario(@Path("id") id: String): List<ActividadUsuario>
}

data class UpdateUsuarioRequest(
    val nombre: String,
    val email: String,
    val avatar: String?
)

data class UpdatePreferenciasRequest(
    val tema: String,
    val notificaciones: Boolean,
    val idioma: String,
    val zonaHoraria: String
)

data class ActividadUsuario(
    val id: String,
    val accion: String,
    val fecha: String,
    val detalles: Map<String, Any>
)