package com.example.eduoptimaolap.remote.api.transaccional

import com.example.eduoptimaolap.data.model.transaccional.Grado
import retrofit2.Response
import retrofit2.http.*

interface GradoService {

    @GET("grados")
    suspend fun obtenerGrados(): Response<List<Grado>>

    @GET("grados/{id}")
    suspend fun obtenerGradoPorId(@Path("id") id: String): Response<Grado>

    @POST("grados")
    suspend fun crearGrado(@Body grado: Grado): Response<Grado>

    @PUT("grados/{id}")
    suspend fun actualizarGrado(
        @Path("id") id: String,
        @Body grado: Grado
    ): Response<Grado>

    @DELETE("grados/{id}")
    suspend fun eliminarGrado(@Path("id") id: String): Response<Void>
}