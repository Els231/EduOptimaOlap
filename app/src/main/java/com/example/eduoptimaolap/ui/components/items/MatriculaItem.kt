package com.example.eduoptimaolap.ui.components.items

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Assignment
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.eduoptimaolap.data.model.transaccional.Matricula

@Composable
fun MatriculaItem(
    matricula: Matricula,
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
                imageVector = Icons.Default.Assignment,
                contentDescription = "Matrícula",
                modifier = Modifier.size(40.dp),
                tint = MaterialTheme.colorScheme.secondary
            )
            Spacer(modifier = Modifier.width(16.dp))
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = "Matrícula: ${matricula.codigoMatricula}",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = MaterialTheme.typography.titleMedium.fontWeight
                )
                Text(
                    text = "Fecha: ${matricula.fechaMatricula}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                )
                Text(
                    text = "Estado: ${matricula.estado}",
                    style = MaterialTheme.typography.bodySmall,
                    color = when (matricula.estado) {
                        "Activa" -> MaterialTheme.colorScheme.secondary
                        "Pendiente" -> MaterialTheme.colorScheme.tertiary
                        else -> MaterialTheme.colorScheme.error
                    }
                )
            }
            Text(
                text = "C$ ${matricula.total}",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = MaterialTheme.typography.titleMedium.fontWeight,
                color = MaterialTheme.colorScheme.primary
            )
        }
    }
}

@Preview
@Composable
fun MatriculaItemPreview() {
    MatriculaItem(
        matricula = Matricula(
            idMatricula = 1,
            codigoMatricula = "MAT2024001",
            fechaMatricula = "2024-01-15",
            estado = "Activa",
            monto = 500.0,
            descuento = 50.0,
            total = 450.0,
            observaciones = "Matrícula regular",
            estudianteId = 1,
            gradoId = 5,
            turnoId = 1,
            anioAcademico = "2024"
        ),
        onItemClick = {}
    )
}