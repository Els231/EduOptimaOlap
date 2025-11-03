package com.example.eduoptimaolap.ui.components.items

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Grade
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.eduoptimaolap.data.model.transaccional.Nota

@Composable
fun NotaItem(
    nota: Nota,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Default.Grade,
                contentDescription = "Nota",
                modifier = Modifier.size(40.dp),
                tint = MaterialTheme.colorScheme.tertiary
            )
            Spacer(modifier = Modifier.width(16.dp))
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = "Promedio: ${"%.1f".format(nota.promedio)}",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = MaterialTheme.typography.titleMedium.fontWeight,
                    color = when {
                        nota.promedio >= 90 -> MaterialTheme.colorScheme.secondary
                        nota.promedio >= 70 -> MaterialTheme.colorScheme.primary
                        else -> MaterialTheme.colorScheme.error
                    }
                )
                Text(
                    text = "Estado: ${nota.estado}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                )
                Spacer(modifier = Modifier.height(4.dp))
                LinearProgressIndicator(
                    progress = (nota.promedio / 100).toFloat(),
                    modifier = Modifier.fillMaxWidth(),
                    color = when {
                        nota.promedio >= 90 -> MaterialTheme.colorScheme.secondary
                        nota.promedio >= 70 -> MaterialTheme.colorScheme.primary
                        else -> MaterialTheme.colorScheme.error
                    }
                )
            }
        }
    }
}

@Preview
@Composable
fun NotaItemPreview() {
    NotaItem(
        nota = Nota(
            idNota = 1,
            nota1 = 85.0,
            nota2 = 90.0,
            nota3 = 88.0,
            nota4 = 92.0,
            promedio = 88.75,
            estado = "Aprobado",
            observaciones = "Excelente rendimiento",
            fechaRegistro = "2024-01-15",
            estudianteId = 1,
            materiaId = 1,
            periodoId = 1
        )
    )
}