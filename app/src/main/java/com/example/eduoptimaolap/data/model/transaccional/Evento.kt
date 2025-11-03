package com.example.eduoptimaolap.data.model.transaccional

import java.util.Date

data class Evento(
    val idEvento: Int,
    val titulo: String,
    val descripcion: String,
    val fechaInicio: Date,
    val fechaFin: Date,
    val tipoEvento: String,
    val detalleEventos: List<DetalleEvento>? = null
)