package com.example.eduoptimaolap.data.repository

import com.example.eduoptimaolap.remote.api.olap.DashboardService
import com.example.eduoptimaolap.remote.api.olap.ReportesService
import com.example.eduoptimaolap.data.model.olap.analytics.*
import com.example.eduoptimaolap.data.model.olap.reports.*
import javax.inject.Inject

class OlapRepository @Inject constructor(
    private val dashboardService: DashboardService,
    private val reportesService: ReportesService
) {

    // Dashboard
    suspend fun getDashboardResumen(): DashboardResumen {
        return dashboardService.getResumenDashboard().body() ?: DashboardResumen(
            totalEstudiantes = 0,
            totalMatriculas = 0,
            promedioGeneral = 0.0,
            eventosProximos = 0,
            estudiantesActivos = 0,
            totalProfesores = 0,
            matriculasEsteMes = 0,
            tasaRetencion = 0.0
        )
    }

    suspend fun getGraficaMatriculas(ano: Int? = null): ChartData {
        return dashboardService.getGraficaMatriculas(ano).body() ?: ChartData(
            title = "Matrículas",
            dataPoints = emptyList()
        )
    }

    suspend fun getGraficaNotas(gradoId: Int? = null): ChartData {
        return dashboardService.getGraficaNotas(gradoId).body() ?: ChartData(
            title = "Notas",
            dataPoints = emptyList()
        )
    }

    suspend fun getGraficaEstudiantesPorMunicipio(): ChartData {
        return dashboardService.getGraficaEstudiantesPorMunicipio().body() ?: ChartData(
            title = "Estudiantes por Municipio",
            dataPoints = emptyList()
        )
    }

    suspend fun getAlertasRendimiento(): List<AlertaRendimiento> {
        return dashboardService.getAlertasRendimiento().body() ?: emptyList()
    }

    suspend fun getEventosInminentes(): List<EventoInminente> {
        return dashboardService.getEventosInminentes().body() ?: emptyList()
    }

    // Reportes
    suspend fun getPromedioPorGrado(ano: Int? = null, gradoId: Int? = null): PromedioGradoReporte {
        return reportesService.getPromedioPorGrado(ano, gradoId).body() ?: PromedioGradoReporte(
            datos = emptyList(),
            periodo = ""
        )
    }

    suspend fun getRendimientoEstudiante(estudianteId: Int? = null, periodo: String? = null): RendimientoEstudianteReporte {
        return reportesService.getRendimientoEstudiante(estudianteId, periodo).body() ?: RendimientoEstudianteReporte(
            estudiante = null,
            rendimiento = emptyList(),
            promedioGeneral = 0.0
        )
    }
}