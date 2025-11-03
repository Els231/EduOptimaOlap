package com.example.eduoptimaolap.ui.components.charts

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.text.TextMeasurer
import androidx.compose.ui.text.drawText
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.unit.dp
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun ProfessionalPieChart(
    data: Map<String, Float>,
    modifier: Modifier = Modifier,
    colors: List<Color> = listOf(
        MaterialTheme.colorScheme.primary,
        MaterialTheme.colorScheme.secondary,
        MaterialTheme.colorScheme.tertiary,
        MaterialTheme.colorScheme.error,
        MaterialTheme.colorScheme.primary.copy(alpha = 0.7f),
        MaterialTheme.colorScheme.secondary.copy(alpha = 0.7f)
    )
) {
    val textMeasurer = rememberTextMeasurer()

    if (data.isEmpty()) {
        Box(
            modifier = modifier,
            contentAlignment = Alignment.Center
        ) {
            androidx.compose.material3.Text(
                "No hay datos disponibles",
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
            )
        }
        return
    }

    val total = data.values.sum()
    if (total == 0f) return

    Canvas(modifier = modifier) {
        val canvasWidth = size.width
        val canvasHeight = size.height
        val centerX = canvasWidth / 2
        val centerY = canvasHeight / 2
        val radius = (canvasWidth.coerceAtMost(canvasHeight) / 2) * 0.8f
        val legendSpacing = 8.dp.toPx()

        var startAngle = -90f // Comenzar desde arriba

        data.entries.forEachIndexed { index, (label, value) ->
            val sweepAngle = (value / total) * 360f
            val color = colors.getOrElse(index) { colors.last() }

            // Dibujar segmento del pastel
            drawArc(
                color = color,
                startAngle = startAngle,
                sweepAngle = sweepAngle,
                useCenter = true,
                size = androidx.compose.ui.geometry.Size(radius * 2, radius * 2),
                topLeft = androidx.compose.ui.geometry.Offset(centerX - radius, centerY - radius)
            )

            // Leyenda
            val legendY = 20.dp.toPx() + index * 25.dp.toPx()
            val legendX = canvasWidth - 80.dp.toPx()

            // Cuadrado de color en leyenda
            drawRect(
                color = color,
                topLeft = androidx.compose.ui.geometry.Offset(legendX, legendY),
                size = androidx.compose.ui.geometry.Size(12.dp.toPx(), 12.dp.toPx())
            )

            // Texto de leyenda
            val percentage = (value / total) * 100
            val legendText = "$label (${"%.1f".format(percentage)}%)"
            drawText(
                textMeasurer = textMeasurer,
                text = legendText,
                topLeft = androidx.compose.ui.geometry.Offset(legendX + 20.dp.toPx(), legendY - 8.dp.toPx())
            )

            startAngle += sweepAngle
        }
    }
}