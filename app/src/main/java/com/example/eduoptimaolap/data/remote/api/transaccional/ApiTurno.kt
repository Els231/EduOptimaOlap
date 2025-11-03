package com.example.eduoptimaolap.remote.api.transaccional

data class ApiTurno(
    val idTurno: Int? = null,
    val codigoTurno: String,
    val nombreTurno: String,
    val horarioTurno: String,
    val ofertaAcademica: List<ApiOfertaAcademica>? = null
)