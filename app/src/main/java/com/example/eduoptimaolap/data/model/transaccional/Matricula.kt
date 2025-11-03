package com.example.eduoptimaolap.data.model.transaccional

import com.google.gson.annotations.SerializedName

data class Matricula(
    @SerializedName("idMatricula") val idMatricula: Int,
    @SerializedName("codigoMatricula") val codigoMatricula: String,
    @SerializedName("fechaMatricula") val fechaMatricula: String,
    @SerializedName("estado") val estado: String,
    @SerializedName("monto") val monto: Double,
    @SerializedName("descuento") val descuento: Double,
    @SerializedName("total") val total: Double,
    @SerializedName("observaciones") val observaciones: String,
    @SerializedName("estudianteId") val estudianteId: Int,
    @SerializedName("gradoId") val gradoId: Int,
    @SerializedName("turnoId") val turnoId: Int,
    @SerializedName("anioAcademico") val anioAcademico: String,
    @SerializedName("estudiante") val estudiante: Estudiante? = null,
    @SerializedName("grado") val grado: Grado? = null
)

data class MatriculaCreateRequest(
    @SerializedName("codigoMatricula") val codigoMatricula: String,
    @SerializedName("fechaMatricula") val fechaMatricula: String,
    @SerializedName("monto") val monto: Double,
    @SerializedName("descuento") val descuento: Double,
    @SerializedName("observaciones") val observaciones: String,
    @SerializedName("estudianteId") val estudianteId: Int,
    @SerializedName("gradoId") val gradoId: Int,
    @SerializedName("turnoId") val turnoId: Int,
    @SerializedName("anioAcademico") val anioAcademico: String
)

data class Grado(
    @SerializedName("idGrado") val idGrado: Int,
    @SerializedName("nombre") val nombre: String,
    @SerializedName("nivel") val nivel: String,
    @SerializedName("seccion") val seccion: String
)