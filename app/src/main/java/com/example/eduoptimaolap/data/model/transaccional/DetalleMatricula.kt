package com.example.eduoptimaolap.data.model.transaccional


data class DetalleMatricula(
    val idDetalleMatricula: Int,
    val matriculaId: Int,
    val ofertaAcademicaId: Int,
    val matricula: Matricula? = null,
    val ofertaAcademica: OfertaAcademica? = null,
    val notas: List<Nota>? = null
)
