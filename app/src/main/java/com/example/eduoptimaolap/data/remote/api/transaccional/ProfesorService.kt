package com.example.eduoptimaolap.remote.api.transaccional

import com.example.eduoptimaolap.data.model.transaccional.Profesor
import retrofit2.Response
import retrofit2.http.*

interface ProfesorService {

    @GET("profesores")
    suspend fun obtenerProfesores(): Response<List<Profesor>>

    @GET("profesores/{id}")
    suspend fun obtenerProfesorPorId(@Path("id") id: String): Response<Profesor>

    @POST("profesores")
    suspend fun crearProfesor(@Body profesor: Profesor): Response<Profesor>

    @PUT("profesores/{id}")
    suspend fun actualizarProfesor(
        @Path("id") id: String,
        @Body profesor: Profesor
    ): Response<Profesor>

    @DELETE("profesores/{id}")
    suspend fun eliminarProfesor(@Path("id") id: String): Response<Void>

    @GET("profesores/buscar")
    suspend fun buscarProfesores(@Query("query") query: String): Response<List<Profesor>>
}