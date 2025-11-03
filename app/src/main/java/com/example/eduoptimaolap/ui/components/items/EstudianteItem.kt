package com.example.eduoptimaolap.ui.components.items

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.School
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.eduoptimaolap.data.model.transaccional.Estudiante

@Composable
fun EstudianteItem(
    estudiante: Estudiante,
    onItemClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .clickable(onClick = onItemClick)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Default.School,
                contentDescription = "Estudiante",
                modifier = Modifier.size(40.dp),
                tint = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.width(16.dp))
            Column {
                Text(
                    text = "${estudiante.nombres} ${estudiante.apellidos}",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = MaterialTheme.typography.titleMedium.fontWeight
                )
                Text(
                    text = "Código: ${estudiante.codigoEstudiante}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                )
                Text(
                    text = "Grado: ${estudiante.gradoId}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
                )
            }
        }
    }
}

@Preview
@Composable
fun EstudianteItemPreview() {
    EstudianteItem(
        estudiante = Estudiante(
            idEstudiante = 1,
            codigoEstudiante = "EST2024001",
            nombres = "Juan Carlos",
            apellidos = "Pérez López",
            fechaNacimiento = "2010-05-15",
            genero = "M",
            direccion = "Managua, Nicaragua",
            telefono = "8888-8888",
            email = "juan@email.com",
            dni = "001-150510-1000A",
            fechaRegistro = "2024-01-15",
            estado = "Activo",
            municipioId = 1,
            tutorId = 1,
            gradoId = 5
        ),
        onItemClick = {}
    )
}