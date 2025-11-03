package com.example.eduoptimaolap.remote.api.transaccional

import com.example.eduoptimaolap.data.model.transaccional.DetalleOferta
import retrofit2.Response
import retrofit2.http.*

interface DetalleOfertaService {

    @GET("detalle-oferta")
    suspend fun obtenerDetallesOferta(): Response<List<DetalleOferta>>

    @GET("detalle-oferta/{id}")
    suspend fun obtenerDetalleOfertaPorId(@Path("id") id: String): Response<DetalleOferta>

    @POST("detalle-oferta")
    suspend fun crearDetalleOferta(@Body detalleOferta: DetalleOferta): Response<DetalleOferta>

    @PUT("detalle-oferta/{id}")
    suspend fun actualizarDetalleOferta(
        @Path("id") id: String,
        @Body detalleOferta: DetalleOferta
    ): Response<DetalleOferta>

    @DELETE("detalle-oferta/{id}")
    suspend fun eliminarDetalleOferta(@Path("id") id: String): Response<Void>

    @GET("detalle-oferta/oferta/{ofertaId}")
    suspend fun obtenerDetallesPorOferta(@Path("ofertaId") ofertaId: String): Response<List<DetalleOferta>>
}