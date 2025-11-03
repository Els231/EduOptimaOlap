package com.example.eduoptimaolap.data.model.transaccional


data class Turno(
    val idTurno: Int,
    val codigoTurno: String,
    val nombreTurno: String,
    val horarioTurno: String,
    val ofertaAcademicaId: Int? = null,
    val ofertaAcademica: OfertaAcademica? = null
)
