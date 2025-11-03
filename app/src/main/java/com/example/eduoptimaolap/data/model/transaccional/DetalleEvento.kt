package com.example.eduoptimaolap.data.model.transaccional


import java.util.Date

data class DetalleEvento(
    val idDetalleEvento: Int,
    val eventoId: Int,
    val fechaInicio: Date,
    val fechaFinal: Date,
    val gradoId: Int,
    val evento: Evento? = null,
    val grado: Grado? = null
)