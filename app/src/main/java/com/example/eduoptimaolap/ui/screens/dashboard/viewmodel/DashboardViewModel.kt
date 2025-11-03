package com.example.eduoptimaolap.ui.screens.dashboard.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.eduoptimaolap.data.model.olap.analytics.DashboardResumen
import com.example.eduoptimaolap.data.repository.DashboardRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DashboardViewModel @Inject constructor(
    private val dashboardRepository: DashboardRepository
) : ViewModel() {

    private val _dashboardState = MutableStateFlow(DashboardState())
    val dashboardState: StateFlow<DashboardState> = _dashboardState.asStateFlow()

    init {
        loadDashboardData()
    }

    fun loadDashboardData() {
        viewModelScope.launch {
            _dashboardState.value = _dashboardState.value.copy(isLoading = true, error = null)
            try {
                // 📊 CONSULTAS OLAP PARA DASHBOARD
                val resumen = dashboardRepository.getDashboardResumen()
                val matriculasChart = dashboardRepository.getMatriculasPorMes()
                val notasChart = dashboardRepository.getEvolucionNotas()
                val estudiantesChart = dashboardRepository.getEstudiantesPorMunicipio()
                val rendimientoGrado = dashboardRepository.getRendimientoPorGrado()

                _dashboardState.value = _dashboardState.value.copy(
                    resumen = resumen,
                    graficaMatriculas = matriculasChart,
                    graficaNotas = notasChart,
                    graficaEstudiantesMunicipio = estudiantesChart,
                    graficaRendimientoGrado = rendimientoGrado,
                    isLoading = false
                )
            } catch (e: Exception) {
                // En caso de error, usar datos demo
                _dashboardState.value = _dashboardState.value.copy(
                    resumen = DashboardResumen(
                        totalEstudiantes = 156,
                        totalMatriculas = 289,
                        totalProfesores = 24,
                        promedioGeneral = 82.5,
                        tasaAprobacion = 88.3,
                        ingresosTotales = 125430.0,
                        eventosProximos = 3,
                        alertasRendimiento = 2,
                        ultimaActualizacion = "2024-01-15"
                    ),
                    isLoading = false
                )
            }
        }
    }

    fun refreshData() {
        loadDashboardData()
    }
}

data class DashboardState(
    val resumen: DashboardResumen? = null,
    val graficaMatriculas: Map<String, Float>? = null,
    val graficaNotas: Map<String, Float>? = null,
    val graficaEstudiantesMunicipio: Map<String, Float>? = null,
    val graficaRendimientoGrado: Map<String, Float>? = null,
    val isLoading: Boolean = false,
    val error: String? = null
)