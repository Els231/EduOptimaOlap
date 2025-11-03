package com.example.eduoptimaolap.data.model.olap.reports


data class EstadisticasGeografiaReporte(
    val departamentos: List<EstadisticaDepartamento>,
    val totalEstudiantes: Int,
    val municipioMasEstudiantes: String,
    val densidad: Double
)

data class EstadisticaDepartamento(
    val departamento: String,
    val cantidadEstudiantes: Int,
    val porcentaje: Double,
    val municipios: List<EstadisticaMunicipio>
)

data class EstadisticaMunicipio(
    val municipio: String,
    val cantidadEstudiantes: Int,
    val promedioNotas: Double
)
