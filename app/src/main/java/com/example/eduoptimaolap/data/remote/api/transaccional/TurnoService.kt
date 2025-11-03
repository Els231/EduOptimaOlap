package com.example.eduoptimaolap.remote.api.transaccional

import com.example.eduoptimaolap.data.model.transaccional.Turno
import retrofit2.Response
import retrofit2.http.*

interface TurnoService {

    @GET("turnos")
    suspend fun obtenerTurnos(): Response<List<Turno>>

    @GET("turnos/{id}")
    suspend fun obtenerTurnoPorId(@Path("id") id: String): Response<Turno>

    @POST("turnos")
    suspend fun crearTurno(@Body turno: Turno): Response<Turno>

    @PUT("turnos/{id}")
    suspend fun actualizarTurno(
        @Path("id") id: String,
        @Body turno: Turno
    ): Response<Turno>

    @DELETE("turnos/{id}")
    suspend fun eliminarTurno(@Path("id") id: String): Response<Void>
}