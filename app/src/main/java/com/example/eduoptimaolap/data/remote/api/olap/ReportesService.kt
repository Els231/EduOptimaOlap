package com.example.eduoptimaolap.data.remote.api.olap

import com.example.eduoptimaolap.data.model.olap.analytics.ReporteAnalitico
import retrofit2.http.*

interface ReportesService {

    @GET("reportes")
    suspend fun getReportes(): List<ReporteAnalitico>

    @GET("reportes/{id}")
    suspend fun getReporteById(@Path("id") id: Int): ReporteAnalitico

    @POST("reportes/generar")
    suspend fun generarReporte(@Body request: GenerarReporteRequest): ReporteAnalitico

    @GET("reportes/estadisticas-geografia")
    suspend fun getEstadisticasGeografia(): Map<String, Any>

    @GET("reportes/comparativa-profesores")
    suspend fun getComparativaProfesores(): Map<String, Any>

    @GET("reportes/evolucion-historica")
    suspend fun getEvolucionHistorica(): Map<String, Any>

    @GET("reportes/tendencia-notas")
    suspend fun getTendenciaNotas(): Map<String, Any>
}

data class GenerarReporteRequest(
    val tipo: String,
    val parametros: Map<String, String>,
    val formato: String = "json"
)