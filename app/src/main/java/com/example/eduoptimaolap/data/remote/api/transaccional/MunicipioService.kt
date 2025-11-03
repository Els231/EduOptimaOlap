package com.example.eduoptimaolap.remote.api.transaccional

import com.example.eduoptimaolap.data.model.transaccional.Municipio
import retrofit2.Response
import retrofit2.http.*

interface MunicipioService {

    @GET("municipios")
    suspend fun obtenerMunicipios(): Response<List<Municipio>>

    @GET("municipios/{id}")
    suspend fun obtenerMunicipioPorId(@Path("id") id: String): Response<Municipio>

    @POST("municipios")
    suspend fun crearMunicipio(@Body municipio: Municipio): Response<Municipio>

    @PUT("municipios/{id}")
    suspend fun actualizarMunicipio(
        @Path("id") id: String,
        @Body municipio: Municipio
    ): Response<Municipio>

    @DELETE("municipios/{id}")
    suspend fun eliminarMunicipio(@Path("id") id: String): Response<Void>

    @GET("municipios/departamento/{departamentoId}")
    suspend fun obtenerMunicipiosPorDepartamento(@Path("departamentoId") departamentoId: String): Response<List<Municipio>>
}