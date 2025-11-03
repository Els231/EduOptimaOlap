package com.example.eduoptimaolap.data.model.olap.reports

data class RendimientoEstudianteReporte(
    val estudiante: EstudianteResumen?,
    val rendimiento: List<RendimientoMateria>,
    val promedioGeneral: Double,
    val posicionRanking: Int,
    val totalEstudiantes: Int
)

data class EstudianteResumen(
    val id: Int,
    val nombre: String,
    val grado: String,
    val municipio: String
)

data class RendimientoMateria(
    val materia: String,
    val promedio: Double,
    val notas: List<Double>,
    val tendencia: Tendencia
)