package com.example.eduoptimaolap.remote.api.transaccional

import com.example.eduoptimaolap.data.model.transaccional.DetalleMatricula
import retrofit2.Response
import retrofit2.http.*

interface DetalleMatriculaService {

    @GET("detalle-matricula")
    suspend fun obtenerDetallesMatricula(): Response<List<DetalleMatricula>>

    @GET("detalle-matricula/{id}")
    suspend fun obtenerDetalleMatriculaPorId(@Path("id") id: String): Response<DetalleMatricula>

    @POST("detalle-matricula")
    suspend fun crearDetalleMatricula(@Body detalleMatricula: DetalleMatricula): Response<DetalleMatricula>

    @PUT("detalle-matricula/{id}")
    suspend fun actualizarDetalleMatricula(
        @Path("id") id: String,
        @Body detalleMatricula: DetalleMatricula
    ): Response<DetalleMatricula>

    @DELETE("detalle-matricula/{id}")
    suspend fun eliminarDetalleMatricula(@Path("id") id: String): Response<Void>

    @GET("detalle-matricula/matricula/{matriculaId}")
    suspend fun obtenerDetallesPorMatricula(@Path("matriculaId") matriculaId: String): Response<List<DetalleMatricula>>
}