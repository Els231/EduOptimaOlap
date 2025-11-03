package com.example.eduoptimaolap.data.repository

import com.example.eduoptimaolap.data.model.olap.analytics.DashboardResumen
import com.example.eduoptimaolap.data.model.olap.analytics.ReporteAnalitico
import com.example.eduoptimaolap.data.remote.api.olap.DashboardService
import com.example.eduoptimaolap.data.remote.api.olap.ReportesService
import javax.inject.Inject

class DashboardRepository @Inject constructor(
    private val dashboardService: DashboardService,
    private val reportesService: ReportesService
) {

    suspend fun getDashboardResumen(): DashboardResumen {
        return try {
            dashboardService.getDashboardResumen()
        } catch (e: Exception) {
            // Datos demo en caso de error
            DashboardResumen(
                totalEstudiantes = 156,
                totalMatriculas = 289,
                totalProfesores = 24,
                promedioGeneral = 82.5,
                tasaAprobacion = 88.3,
                ingresosTotales = 125430.0,
                eventosProximos = 3,
                alertasRendimiento = 2,
                ultimaActualizacion = "2024-01-15"
            )
        }
    }

    suspend fun getMatriculasPorMes(): Map<String, Float> {
        return try {
            dashboardService.getMatriculasPorMes()
        } catch (e: Exception) {
            // Datos demo
            mapOf(
                "Ene" to 45f, "Feb" to 52f, "Mar" to 38f, "Abr" to 61f,
                "May" to 55f, "Jun" to 49f, "Jul" to 42f, "Ago" to 58f,
                "Sep" to 51f, "Oct" to 47f, "Nov" to 53f, "Dic" to 44f
            )
        }
    }

    suspend fun getEvolucionNotas(): Map<String, Float> {
        return try {
            dashboardService.getEvolucionNotas()
        } catch (e: Exception) {
            // Datos demo
            mapOf(
                "Ene" to 75f, "Feb" to 78f, "Mar" to 82f, "Abr" to 85f,
                "May" to 88f, "Jun" to 90f, "Jul" to 87f, "Ago" to 92f
            )
        }
    }

    suspend fun getEstudiantesPorMunicipio(): Map<String, Float> {
        return try {
            dashboardService.getEstudiantesPorMunicipio()
        } catch (e: Exception) {
            // Datos demo
            mapOf(
                "Managua" to 65f, "León" to 28f, "Masaya" to 32f,
                "Granada" to 18f, "Estelí" to 25f, "Chinandega" to 22f
            )
        }
    }

    suspend fun getRendimientoPorGrado(): Map<String, Float> {
        return try {
            dashboardService.getRendimientoPorGrado()
        } catch (e: Exception) {
            // Datos demo
            mapOf(
                "1er Grado" to 85f, "2do Grado" to 78f, "3er Grado" to 92f,
                "4to Grado" to 88f, "5to Grado" to 76f, "6to Grado" to 90f
            )
        }
    }

    suspend fun getIngresosTrimestrales(): Map<String, Float> {
        return try {
            dashboardService.getIngresosTrimestrales()
        } catch (e: Exception) {
            // Datos demo
            mapOf(
                "Q1" to 45230f, "Q2" to 38560f, "Q3" to 41890f, "Q4" to 48750f
            )
        }
    }

    suspend fun getTendenciasAprobacion(): Map<String, Float> {
        return try {
            dashboardService.getTendenciasAprobacion()
        } catch (e: Exception) {
            // Datos demo
            mapOf(
                "2021" to 78f, "2022" to 82f, "2023" to 85f, "2024" to 88f
            )
        }
    }

    suspend fun getEventosProximos(): List<com.example.eduoptimaolap.data.remote.api.olap.EventoInminente> {
        return try {
            dashboardService.getEventosProximos()
        } catch (e: Exception) {
            // Datos demo
            emptyList()
        }
    }

    // REPORTES
    suspend fun getReportes(): List<ReporteAnalitico> {
        return try {
            reportesService.getReportes()
        } catch (e: Exception) {
            emptyList()
        }
    }

    suspend fun generarReporte(tipo: String, parametros: Map<String, String>): ReporteAnalitico {
        return try {
            reportesService.generarReporte(
                com.example.eduoptimaolap.data.remote.api.olap.GenerarReporteRequest(
                    tipo = tipo,
                    parametros = parametros
                )
            )
        } catch (e: Exception) {
            ReporteAnalitico(
                id = 1,
                titulo = "Reporte Demo",
                tipo = tipo,
                datos = emptyMap(),
                fechaGeneracion = "2024-01-15",
                parametros = parametros
            )
        }
    }

    suspend fun getEstadisticasGeografia(): Map<String, Any> {
        return try {
            reportesService.getEstadisticasGeografia()
        } catch (e: Exception) {
            emptyMap()
        }
    }

    suspend fun getComparativaProfesores(): Map<String, Any> {
        return try {
            reportesService.getComparativaProfesores()
        } catch (e: Exception) {
            emptyMap()
        }
    }

    suspend fun getEvolucionHistorica(): Map<String, Any> {
        return try {
            reportesService.getEvolucionHistorica()
        } catch (e: Exception) {
            emptyMap()
        }
    }

    suspend fun getTendenciaNotas(): Map<String, Any> {
        return try {
            reportesService.getTendenciaNotas()
        } catch (e: Exception) {
            emptyMap()
        }
    }
}