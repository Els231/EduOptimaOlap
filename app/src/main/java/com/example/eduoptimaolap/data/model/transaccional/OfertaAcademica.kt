package com.example.eduoptimaolap.data.model.transaccional

import java.util.Date

data class OfertaAcademica(
    val idOfertaAcademica: Int,
    val codigoOferta: String,
    val fechaOferta: Date,
    val anoOferta: Int,
    val descripcionOferta: String,
    val turnoId: Int,
    val gradoId: Int,
    val turno: Turno? = null,
    val grado: Grado? = null,
    val detalles: List<DetalleOferta>? = null
)
