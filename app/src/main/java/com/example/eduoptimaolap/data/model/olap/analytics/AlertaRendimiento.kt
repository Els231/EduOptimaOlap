package com.example.eduoptimaolap.data.model.olap.analytics

data class AlertaRendimiento(
    val estudianteId: Int,
    val estudianteNombre: String,
    val grado: String,
    val promedio: Double,
    val tendencia: Tendencia,
    val materiaCritica: String
)

enum class Tendencia {
    MEJORANDO, ESTABLE, BAJANDO, CRITICO
}
