package com.example.eduoptimaolap.data.model.olap.analytics


import java.util.Date

data class EventoInminente(
    val id: Int,
    val titulo: String,
    val fecha: Date,
    val tipo: String,
    val descripcion: String,
    val grado: String
)