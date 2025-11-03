package com.example.eduoptimaolap.remote.api.transaccional

import com.example.eduoptimaolap.data.model.transaccional.DetalleEvento
import retrofit2.Response
import retrofit2.http.*

interface DetalleEventoService {

    @GET("api/detalle-evento")
    suspend fun getDetallesEvento(): Response<List<DetalleEvento>>

    @GET("api/detalle-evento/evento/{eventoId}")
    suspend fun getDetallesByEvento(@Path("eventoId") eventoId: Int): Response<List<DetalleEvento>>

    @POST("api/detalle-evento")
    suspend fun createDetalleEvento(@Body detalle: DetalleEvento): Response<DetalleEvento>
}