package com.example.eduoptimaolap.data.model.transaccional


data class Grado(
    val idGrado: Int,
    val codigoGrado: String,
    val nombreGrado: String,
    val ofertaAcademicaId: Int? = null,
    val ofertaAcademica: OfertaAcademica? = null,
    val detalleEventos: List<DetalleEvento>? = null
)
