package com.example.eduoptimaolap.data.model.transaccional


data class Calificacion(
    val idCalificacion: Int,
    val codigoCalificacion: String,
    val descripcion: String,
    val valorMinimo: Double,
    val valorMaximo: Double,
    val notas: List<Nota>? = null
)
