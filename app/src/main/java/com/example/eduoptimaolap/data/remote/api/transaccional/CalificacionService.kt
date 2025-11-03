package com.example.eduoptimaolap.remote.api.transaccional

import com.example.eduoptimaolap.data.model.transaccional.Calificacion
import retrofit2.Response
import retrofit2.http.*

interface CalificacionService {

    @GET("calificaciones")
    suspend fun obtenerCalificaciones(): Response<List<Calificacion>>

    @GET("calificaciones/{id}")
    suspend fun obtenerCalificacionPorId(@Path("id") id: String): Response<Calificacion>

    @POST("calificaciones")
    suspend fun crearCalificacion(@Body calificacion: Calificacion): Response<Calificacion>

    @PUT("calificaciones/{id}")
    suspend fun actualizarCalificacion(
        @Path("id") id: String,
        @Body calificacion: Calificacion
    ): Response<Calificacion>

    @DELETE("calificaciones/{id}")
    suspend fun eliminarCalificacion(@Path("id") id: String): Response<Void>
}