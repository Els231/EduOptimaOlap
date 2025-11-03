package com.example.eduoptimaolap.data.model.transaccional

data class Materia(
    val idMateria: Int,
    val codigoMateria: String,
    val nombreMateria: String,
    val ofertaAcademicaId: Int? = null,

    // Propiedades de navegación
    val detalles: List<DetalleOferta>? = null
)
