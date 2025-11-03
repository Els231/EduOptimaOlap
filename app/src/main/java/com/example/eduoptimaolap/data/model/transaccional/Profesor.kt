package com.example.eduoptimaolap.data.model.transaccional


data class Profesor(
    val idProfesor: Int,
    val codigoProfesor: String,
    val nombres: String,
    val apellidos: String,
    val sexo: String,
    val cedula: String,
    val ofertaAcademicaId: Int? = null,
    val detalles: List<DetalleOferta>? = null
)