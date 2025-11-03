package com.example.eduoptimaolap.data.model.transaccional

data class DetalleOferta(
    val id: Int,
    val profesorIdProfesor: Int,
    val materialIdMateria: Int,
    val ofertaAcademicaId: Int,

    // Propiedades de navegación
    val profesor: Profesor? = null,
    val materia: Materia? = null,
    val ofertaAcademica: OfertaAcademica? = null,
    val detalleMatriculas: List<DetalleMatricula>? = null
)
