package com.example.eduoptimaolap.data.model.transaccional


data class Tutor(
    val idTutores: Int,
    val cedula: String,
    val nombres: String,
    val apellidos: String,
    val lugarTrabajo: String,
    val telefono: String,
    val email: String,
    val salario: Double,
    val ocupacionId: Int,
    val ocupacion: Ocupacion? = null,
    val estudiantes: List<Estudiante>? = null
)