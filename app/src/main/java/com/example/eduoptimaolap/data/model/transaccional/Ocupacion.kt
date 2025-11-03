package com.example.eduoptimaolap.data.model.transaccional

data class Ocupacion(
    val idOcupacion: Int,
    val codigoOcupacion: String,
    val nombreOcupacion: String,
    val tutores: List<Tutor>? = null
)
