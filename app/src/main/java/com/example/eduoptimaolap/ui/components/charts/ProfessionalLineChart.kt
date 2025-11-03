package com.example.eduoptimaolap.ui.components.charts

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.dp

@Composable
fun ProfessionalLineChart(
    data: Map<String, Float>,
    modifier: Modifier = Modifier,
    lineColor: Color = MaterialTheme.colorScheme.primary,
    pointColor: Color = MaterialTheme.colorScheme.secondary,
    backgroundColor: Color = MaterialTheme.colorScheme.surface
) {
    if (data.isEmpty()) {
        Box(
            modifier = modifier,
            contentAlignment = androidx.compose.ui.Alignment.Center
        ) {
            androidx.compose.material3.Text(
                "No hay datos disponibles",
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
            )
        }
        return
    }

    val values = data.values.toList()
    val labels = data.keys.toList()
    val maxValue = values.maxOrNull() ?: 1f
    val pointRadius = 4.dp
    val lineWidth = 3.dp

    Canvas(modifier = modifier) {
        // Fondo
        drawRect(color = backgroundColor)

        val canvasWidth = size.width
        val canvasHeight = size.height
        val pointCount = values.size

        if (pointCount < 2) return@Canvas

        val path = Path()
        val xStep = (canvasWidth - 32.dp.toPx()) / (pointCount - 1)
        val availableHeight = canvasHeight - 60.dp.toPx()

        // Dibujar línea
        values.forEachIndexed { index, value ->
            val x = index * xStep + 16.dp.toPx()
            val y = canvasHeight - (value / maxValue) * availableHeight - 30.dp.toPx()

            if (index == 0) {
                path.moveTo(x, y)
            } else {
                path.lineTo(x, y)
            }

            // Dibujar puntos
            drawCircle(
                color = pointColor,
                radius = pointRadius.toPx(),
                center = androidx.compose.ui.geometry.Offset(x, y)
            )
        }

        // Dibujar línea con sombra
        drawPath(
            path = path,
            color = lineColor.copy(alpha = 0.3f),
            style = Stroke(width = lineWidth.toPx() + 2.dp.toPx())
        )

        // Dibujar línea principal
        drawPath(
            path = path,
            color = lineColor,
            style = Stroke(width = lineWidth.toPx())
        )
    }
}