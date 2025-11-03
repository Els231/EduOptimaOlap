package com.example.eduoptimaolap.data.remote.api.mongodb

import com.example.eduoptimaolap.data.model.mongodb.EventoMongo
import retrofit2.http.*

interface MongoEventoService {

    @GET("eventos")
    suspend fun getEventos(): List<EventoMongo>

    @GET("eventos/{id}")
    suspend fun getEventoById(@Path("id") id: String): EventoMongo

    @POST("eventos")
    suspend fun createEvento(@Body evento: CreateEventoRequest): EventoMongo

    @PUT("eventos/{id}")
    suspend fun updateEvento(@Path("id") id: String, @Body evento: UpdateEventoRequest): EventoMongo

    @DELETE("eventos/{id}")
    suspend fun deleteEvento(@Path("id") id: String): DeleteResponse

    @GET("eventos/proximos")
    suspend fun getEventosProximos(): List<EventoMongo>

    @GET("eventos/tipo/{tipo}")
    suspend fun getEventosByTipo(@Path("tipo") tipo: String): List<EventoMongo>
}

data class CreateEventoRequest(
    val titulo: String,
    val descripcion: String,
    val fechaInicio: String,
    val fechaFin: String,
    val tipo: String,
    val prioridad: String,
    val creadoPor: String
)

data class UpdateEventoRequest(
    val titulo: String,
    val descripcion: String,
    val fechaInicio: String,
    val fechaFin: String,
    val tipo: String,
    val prioridad: String,
    val estado: String
)

data class DeleteResponse(
    val message: String,
    val deleted: Boolean
)