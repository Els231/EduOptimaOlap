package com.example.eduoptimaolap.remote.api.transaccional

import com.example.eduoptimaolap.data.model.transaccional.Tutor
import retrofit2.Response
import retrofit2.http.*

interface TutorService {

    @GET("tutores")
    suspend fun obtenerTutores(): Response<List<Tutor>>

    @GET("tutores/{id}")
    suspend fun obtenerTutorPorId(@Path("id") id: String): Response<Tutor>

    @POST("tutores")
    suspend fun crearTutor(@Body tutor: Tutor): Response<Tutor>

    @PUT("tutores/{id}")
    suspend fun actualizarTutor(
        @Path("id") id: String,
        @Body tutor: Tutor
    ): Response<Tutor>

    @DELETE("tutores/{id}")
    suspend fun eliminarTutor(@Path("id") id: String): Response<Void>

    @GET("tutores/buscar")
    suspend fun buscarTutores(@Query("query") query: String): Response<List<Tutor>>
}