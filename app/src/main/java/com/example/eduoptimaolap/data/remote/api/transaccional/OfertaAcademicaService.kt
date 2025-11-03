package com.example.eduoptimaolap.remote.api.transaccional

import com.example.eduoptimaolap.data.model.transaccional.OfertaAcademica
import retrofit2.Response
import retrofit2.http.*

interface OfertaAcademicaService {

    @GET("ofertas-academicas")
    suspend fun obtenerOfertasAcademicas(): Response<List<OfertaAcademica>>

    @GET("ofertas-academicas/{id}")
    suspend fun obtenerOfertaAcademicaPorId(@Path("id") id: String): Response<OfertaAcademica>

    @POST("ofertas-academicas")
    suspend fun crearOfertaAcademica(@Body oferta: OfertaAcademica): Response<OfertaAcademica>

    @PUT("ofertas-academicas/{id}")
    suspend fun actualizarOfertaAcademica(
        @Path("id") id: String,
        @Body oferta: OfertaAcademica
    ): Response<OfertaAcademica>

    @DELETE("ofertas-academicas/{id}")
    suspend fun eliminarOfertaAcademica(@Path("id") id: String): Response<Void>

    @GET("ofertas-academicas/grado/{gradoId}")
    suspend fun obtenerOfertasPorGrado(@Path("gradoId") gradoId: String): Response<List<OfertaAcademica>>

    @GET("ofertas-academicas/turno/{turnoId}")
    suspend fun obtenerOfertasPorTurno(@Path("turnoId") turnoId: String): Response<List<OfertaAcademica>>
}