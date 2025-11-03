package com.example.eduoptimaolap.data.remote.api.olap

import com.example.eduoptimaolap.data.model.olap.analytics.DashboardResumen
import retrofit2.http.GET

interface DashboardService {

    @GET("dashboard/resumen")
    suspend fun getDashboardResumen(): DashboardResumen

    @GET("dashboard/matriculas-mes")
    suspend fun getMatriculasPorMes(): Map<String, Float>

    @GET("dashboard/evolucion-notas")
    suspend fun getEvolucionNotas(): Map<String, Float>

    @GET("dashboard/estudiantes-municipio")
    suspend fun getEstudiantesPorMunicipio(): Map<String, Float>

    @GET("dashboard/rendimiento-grado")
    suspend fun getRendimientoPorGrado(): Map<String, Float>

    @GET("dashboard/ingresos-trimestrales")
    suspend fun getIngresosTrimestrales(): Map<String, Float>

    @GET("dashboard/tendencias-aprobacion")
    suspend fun getTendenciasAprobacion(): Map<String, Float>

    @GET("dashboard/eventos-proximos")
    suspend fun getEventosProximos(): List<EventoInminente>
}

data class EventoInminente(
    val id: Int,
    val titulo: String,
    val fecha: String,
    val tipo: String,
    val prioridad: String
)