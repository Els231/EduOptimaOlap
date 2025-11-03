package com.example.eduoptimaolap.data.model.transaccional

data class Departamento(
    val idDepartamento: Int,
    val codigoDepartamento: String,
    val nombreDepartamento: String,
    val municipios: List<Municipio>? = null
)