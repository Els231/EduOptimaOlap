package com.example.eduoptimaolap.remote.api.transaccional

import com.example.eduoptimaolap.data.model.transaccional.Ocupacion
import retrofit2.Response
import retrofit2.http.*

interface OcupacionService {

    @GET("ocupaciones")
    suspend fun obtenerOcupaciones(): Response<List<Ocupacion>>

    @GET("ocupaciones/{id}")
    suspend fun obtenerOcupacionPorId(@Path("id") id: String): Response<Ocupacion>

    @POST("ocupaciones")
    suspend fun crearOcupacion(@Body ocupacion: Ocupacion): Response<Ocupacion>

    @PUT("ocupaciones/{id}")
    suspend fun actualizarOcupacion(
        @Path("id") id: String,
        @Body ocupacion: Ocupacion
    ): Response<Ocupacion>

    @DELETE("ocupaciones/{id}")
    suspend fun eliminarOcupacion(@Path("id") id: String): Response<Void>
}