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

@Composable
fun ProfessionalBarChart(
    data: Map<String, Float>,
    modifier: Modifier = Modifier,
    barColor: Color = MaterialTheme.colorScheme.primary,
    backgroundColor: Color = MaterialTheme.colorScheme.surface,
    labelColor: Color = MaterialTheme.colorScheme.onSurface,
    maxBars: Int = 8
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

    val displayData = data.take(maxBars)
    val maxValue = displayData.values.maxOrNull() ?: 1f

    Canvas(modifier = modifier) {
        val canvasWidth = size.width
        val canvasHeight = size.height

        // Fondo del gráfico
        drawRect(color = backgroundColor)

        val availableWidth = canvasWidth - 32.dp.toPx()
        val availableHeight = canvasHeight - 60.dp.toPx()

        val totalBars = displayData.size
        val barWidth = (availableWidth / totalBars) * 0.7f
        val spacing = (availableWidth / totalBars) * 0.3f

        displayData.entries.forEachIndexed { index, (label, value) ->
            val barX = index * (barWidth + spacing) + 16.dp.toPx()
            val barHeight = (value / maxValue) * availableHeight
            val barY = canvasHeight - barHeight - 30.dp.toPx()

            // Sombra de la barra
            drawRect(
                color = barColor.copy(alpha = 0.3f),
                topLeft = androidx.compose.ui.geometry.Offset(barX + 2.dp.toPx(), barY + 2.dp.toPx()),
                size = androidx.compose.ui.geometry.Size(barWidth, barHeight)
            )

            // Barra principal
            drawRect(
                color = barColor,
                topLeft = androidx.compose.ui.geometry.Offset(barX, barY),
                size = androidx.compose.ui.geometry.Size(barWidth, barHeight)
            )

            // Valor encima de la barra
            val valueText = if (value == value.toInt().toFloat()) {
                value.toInt().toString()
            } else {
                "%.1f".format(value)
            }

            val valueTextLayout = textMeasurer.measure(valueText)
            drawText(
                textMeasurer = textMeasurer,
                text = valueText,
                topLeft = androidx.compose.ui.geometry.Offset(
                    barX + barWidth / 2 - valueTextLayout.size.width / 2,
                    barY - 20.dp.toPx()
                ),
                color = labelColor
            )

            // Etiqueta debajo
            val labelText = label.take(6) // Limitar longitud
            val labelTextLayout = textMeasurer.measure(labelText)
            drawText(
                textMeasurer = textMeasurer,
                text = labelText,
                topLeft = androidx.compose.ui.geometry.Offset(
                    barX + barWidth / 2 - labelTextLayout.size.width / 2,
                    canvasHeight - 15.dp.toPx()
                ),
                color = labelColor
            )
        }
    }
}