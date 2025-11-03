package com.example.eduoptimaolap.ui.screens.estudiantes

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.eduoptimaolap.ui.components.common.ErrorScreen
import com.example.eduoptimaolap.ui.components.common.LoadingIndicator
import com.example.eduoptimaolap.ui.components.items.EstudianteItem
import com.example.eduoptimaolap.ui.screens.estudiantes.viewmodel.EstudianteViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EstudianteListScreen(
    onBackClick: () -> Unit,
    viewModel: EstudianteViewModel = hiltViewModel()
) {
    val estudiantes by viewModel.estudiantes.collectAsStateWithLifecycle()
    val isLoading by viewModel.isLoading.collectAsStateWithLifecycle()
    val error by viewModel.error.collectAsStateWithLifecycle()
    var searchText by remember { mutableStateOf(TextFieldValue("")) }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        text = "👨‍🎓 Gestión de Estudiantes",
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
                onRetry = { viewModel.loadEstudiantesData() },
                modifier = Modifier.padding(paddingValues)
            )
            else -> Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .padding(16.dp)
            ) {
                // BARRA DE BÚSQUEDA
                OutlinedTextField(
                    value = searchText,
                    onValueChange = { searchText = it },
                    label = { Text("🔍 Buscar estudiante...") },
                    leadingIcon = {
                        Icon(Icons.Default.Search, contentDescription = "Buscar")
                    },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )

                Spacer(modifier = Modifier.height(16.dp))

                // LISTA DE ESTUDIANTES
                val filteredEstudiantes = if (searchText.text.isBlank()) {
                    estudiantes
                } else {
                    estudiantes.filter { estudiante ->
                        estudiante.nombres.contains(searchText.text, ignoreCase = true) ||
                                estudiante.apellidos.contains(searchText.text, ignoreCase = true) ||
                                estudiante.codigoEstudiante.contains(searchText.text, ignoreCase = true)
                    }
                }

                if (filteredEstudiantes.isEmpty()) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .weight(1f),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = if (searchText.text.isNotBlank()) {
                                "No se encontraron estudiantes con \"${searchText.text}\""
                            } else {
                                "No hay estudiantes registrados"
                            },
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                        )
                    }
                } else {
                    LazyColumn(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items(filteredEstudiantes) { estudiante ->
                            EstudianteItem(
                                estudiante = estudiante,
                                onItemClick = { /* Navegar a detalle */ }
                            )
                        }
                    }
                }

                // ESTADÍSTICAS RÁPIDAS
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 16.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        horizontalArrangement = Arrangement.SpaceAround
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(
                                text = estudiantes.size.toString(),
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Text(
                                text = "Total",
                                style = MaterialTheme.typography.bodySmall
                            )
                        }
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(
                                text = "85%",
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.secondary
                            )
                            Text(
                                text = "Activos",
                                style = MaterialTheme.typography.bodySmall
                            )
                        }
                    }
                }
            }
        }
    }
}