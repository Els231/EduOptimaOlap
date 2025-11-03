package com.example.eduoptimaolap.ui.screens.matriculas

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.eduoptimaolap.ui.components.common.ErrorScreen
import com.example.eduoptimaolap.ui.components.common.LoadingIndicator
import com.example.eduoptimaolap.ui.components.items.MatriculaItem
import com.example.eduoptimaolap.ui.screens.matriculas.viewmodel.MatriculaViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MatriculaListScreen(
    onBackClick: () -> Unit,
    viewModel: MatriculaViewModel = hiltViewModel()
) {
    val matriculas by viewModel.matriculas.collectAsStateWithLifecycle()
    val isLoading by viewModel.isLoading.collectAsStateWithLifecycle()
    val error by viewModel.error.collectAsStateWithLifecycle()

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        text = "📝 Gestión de Matrículas",
                        fontWeight = FontWeight.Bold
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(Icons.Default.ArrowBack, "Volver")
                    }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            )
        }
    ) { paddingValues ->
        when {
            isLoading -> LoadingIndicator(Modifier.padding(paddingValues))
            error != null -> ErrorScreen(
                message = error!!,
                onRetry = { viewModel.loadMatriculasData() },
                modifier = Modifier.padding(paddingValues)
            )
            else -> Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .padding(16.dp)
            ) {
                // LISTA DE MATRÍCULAS
                if (matriculas.isEmpty()) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .weight(1f),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "No hay matrículas registradas",
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                        )
                    }
                } else {
                    LazyColumn(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items(matriculas) { matricula ->
                            MatriculaItem(
                                matricula = matricula,
                                onItemClick = { /* Navegar a detalle */ }
                            )
                        }
                    }
                }

                // RESUMEN FINANCIERO
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 16.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {
                        Text(
                            text = "Resumen Financiero",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column {
                                Text(
                                    text = "Total Matrículas",
                                    style = MaterialTheme.typography.bodySmall
                                )
                                Text(
                                    text = matriculas.size.toString(),
                                    style = MaterialTheme.typography.bodyLarge,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            Column {
                                Text(
                                    text = "Ingresos Totales",
                                    style = MaterialTheme.typography.bodySmall
                                )
                                Text(
                                    text = "C$ ${matriculas.sumOf { it.total }}",
                                    style = MaterialTheme.typography.bodyLarge,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.secondary
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}