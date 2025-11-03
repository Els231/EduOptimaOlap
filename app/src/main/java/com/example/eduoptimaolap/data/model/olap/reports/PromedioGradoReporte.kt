package com.example.eduoptimaolap.data.model.olap.reports


data class PromedioGradoReporte(
    val datos: List<PromedioGrado>,
    val periodo: String,
    val promedioGeneral: Double
)

data class PromedioGrado(
    val grado: String,
    val promedio: Double,
    val cantidadEstudiantes: Int,
    var tendencia: Tendencia
)