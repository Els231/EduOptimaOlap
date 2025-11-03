package com.example.eduoptimaolap.remote.api.transaccional

import com.example.eduoptimaolap.data.model.transaccional.Departamento
import retrofit2.Response
import retrofit2.http.*

interface DepartamentoService {

    @GET("departamentos")
    suspend fun obtenerDepartamentos(): Response<List<Departamento>>

    @GET("departamentos/{id}")
    suspend fun obtenerDepartamentoPorId(@Path("id") id: String): Response<Departamento>

    @POST("departamentos")
    suspend fun crearDepartamento(@Body departamento: Departamento): Response<Departamento>

    @PUT("departamentos/{id}")
    suspend fun actualizarDepartamento(
        @Path("id") id: String,
        @Body departamento: Departamento
    ): Response<Departamento>

    @DELETE("departamentos/{id}")
    suspend fun eliminarDepartamento(@Path("id") id: String): Response<Void>
}