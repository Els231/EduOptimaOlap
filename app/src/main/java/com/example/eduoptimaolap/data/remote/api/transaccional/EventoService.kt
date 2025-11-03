package com.example.eduoptimaolap.remote.api.transaccional

import com.example.eduoptimaolap.data.model.transaccional.Evento
import retrofit2.Response
import retrofit2.http.*

interface EventoService {

    @GET("eventos")
    suspend fun obtenerEventos(): Response<List<Evento>>

    @GET("eventos/{id}")
    suspend fun obtenerEventoPorId(@Path("id") id: String): Response<Evento>

    @POST("eventos")
    suspend fun crearEvento(@Body evento: Evento): Response<Evento>

    @PUT("eventos/{id}")
    suspend fun actualizarEvento(
        @Path("id") id: String,
        @Body evento: Evento
    ): Response<Evento>

    @DELETE("eventos/{id}")
    suspend fun eliminarEvento(@Path("id") id: String): Response<Void>

    @GET("eventos/fecha/{fecha}")
    suspend fun obtenerEventosPorFecha(@Path("fecha") fecha: String): Response<List<Evento>>

    @GET("eventos/proximos")
    suspend fun obtenerEventosProximos(): Response<List<Evento>>
}