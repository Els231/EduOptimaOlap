package com.example.eduoptimaolap.data.model.olap.analytics


data class ChartData(
    val title: String,
    val dataPoints: List<DataPoint>,
    val type: ChartType = ChartType.BAR
)

data class DataPoint(
    val label: String,
    val value: Double
)

enum class ChartType {
    BAR, LINE, PIE
}