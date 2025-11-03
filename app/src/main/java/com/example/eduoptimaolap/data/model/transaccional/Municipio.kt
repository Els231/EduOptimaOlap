package com.example.eduoptimaolap.data.model.transaccional


data class Municipio(
    val idMunicipio: Int,
    val codigoMunicipio: String,
    val nombreMunicipio: String,
    val departamentoId: Int,
    val departamento: Departamento? = null,
    val estudiantes: List<Estudiante>? = null
)
