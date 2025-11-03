package com.example.eduoptimaolap.ui.screens.dashboard

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.eduoptimaolap.ui.components.charts.ProfessionalBarChart
import com.example.eduoptimaolap.ui.components.charts.ProfessionalLineChart
import com.example.eduoptimaolap.ui.components.charts.ProfessionalPieChart
import com.example.eduoptimaolap.ui.components.common.ErrorScreen
import com.example.eduoptimaolap.ui.components.common.LoadingIndicator
import com.example.eduoptimaolap.ui.screens.dashboard.viewmodel.DashboardViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen(
    onEstudiantesClick: () -> Unit,
    onMatriculasClick: () -> Unit,
    onNotasClick: () -> Unit,
    onLogout: () -> Unit,
    viewModel: DashboardViewModel = hiltViewModel()
) {
    val dashboardState by viewModel.dashboardState.collectAsStateWithLifecycle()

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        text = "📊 Dashboard EduOptima",
                        fontWeight = FontWeight.Bold
                    )
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            )
        }
    ) { paddingValues ->
        when {
            dashboardState.isLoading -> LoadingIndicator(Modifier.padding(paddingValues))
            dashboardState.error != null -> ErrorScreen(
                message = dashboardState.error!!,
                onRetry = { viewModel.refreshData() },
                modifier = Modifier.padding(paddingValues)
            )
            else -> LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // TARJETAS DE RESUMEN
                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        SummaryCard(
                            title = "Estudiantes",
                            value = dashboardState.resumen?.totalEstudiantes?.toString() ?: "156",
                            icon = Icons.Default.School,
                            onClick = onEstudiantesClick,
                            modifier = Modifier.weight(1f)
                        )
                        SummaryCard(
                            title = "Matrículas",
                            value = dashboardState.resumen?.totalMatriculas?.toString() ?: "289",
                            icon = Icons.Default.Assignment,
                            onClick = onMatriculasClick,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }

                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        SummaryCard(
                            title = "Promedio",
                            value = String.format("%.1f", dashboardState.resumen?.promedioGeneral ?: 82.5),
                            icon = Icons.Default.BarChart,
                            onClick = onNotasClick,
                            modifier = Modifier.weight(1f)
                        )
                        SummaryCard(
                            title = "Eventos",
                            value = dashboardState.resumen?.eventosProximos?.toString() ?: "3",
                            icon = Icons.Default.Event,
                            onClick = { /* Navegar a eventos */ },
                            modifier = Modifier.weight(1f)
                        )
                    }
                }

                // GRÁFICA DE MATRÍCULAS POR MES
                item {
                    ChartCard(
                        title = "📈 Matrículas por Mes",
                        chartData = dashboardState.graficaMatriculas ?: getMatriculasDemoData()
                    ) {
                        ProfessionalBarChart(
                            data = dashboardState.graficaMatriculas ?: getMatriculasDemoData(),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(200.dp)
                        )
                    }
                }

                // GRÁFICA DE RENDIMIENTO POR GRADO
                item {
                    ChartCard(
                        title = "🎯 Rendimiento por Grado",
                        chartData = dashboardState.graficaRendimientoGrado ?: getRendimientoDemoData()
                    ) {
                        ProfessionalPieChart(
                            data = dashboardState.graficaRendimientoGrado ?: getRendimientoDemoData(),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(250.dp)
                        )
                    }
                }

                // GRÁFICA DE EVOLUCIÓN DE NOTAS
                item {
                    ChartCard(
                        title = "📊 Evolución de Notas",
                        chartData = dashboardState.graficaNotas ?: getNotasDemoData()
                    ) {
                        ProfessionalLineChart(
                            data = dashboardState.graficaNotas ?: getNotasDemoData(),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(200.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun SummaryCard(
    title: String,
    value: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        onClick = onClick,
        modifier = modifier,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        )
    ) {
        Column(
            modifier = Modifier.padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(
                imageVector = icon,
                contentDescription = title,
                modifier = Modifier.size(36.dp),
                tint = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = value,
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
            Text(
                text = title,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
            )
        }
    }
}

@Composable
fun ChartCard(
    title: String,
    chartData: Map<String, Float>,
    content: @Composable () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.height(16.dp))
            content()
        }
    }
}

// Datos demo para cuando no hay conexión
private fun getMatriculasDemoData(): Map<String, Float> = mapOf(
    "Ene" to 45f, "Feb" to 52f, "Mar" to 38f, "Abr" to 61f,
    "May" to 55f, "Jun" to 49f, "Jul" to 42f, "Ago" to 58f
)

private fun getRendimientoDemoData(): Map<String, Float> = mapOf(
    "1er Grado" to 85f, "2do Grado" to 78f, "3er Grado" to 92f,
    "4to Grado" to 88f, "5to Grado" to 76f, "6to Grado" to 90f
)

private fun getNotasDemoData(): Map<String, Float> = mapOf(
    "Ene" to 75f, "Feb" to 78f, "Mar" to 82f, "Abr" to 85f,
    "May" to 88f, "Jun" to 90f, "Jul" to 87f, "Ago" to 92f
)