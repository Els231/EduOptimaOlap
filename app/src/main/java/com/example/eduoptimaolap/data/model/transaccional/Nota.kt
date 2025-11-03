package com.example.eduoptimaolap.data.model.transaccional

import com.google.gson.annotations.SerializedName

data class Nota(
    @SerializedName("idNota") val idNota: Int,
    @SerializedName("nota1") val nota1: Double,
    @SerializedName("nota2") val nota2: Double,
    @SerializedName("nota3") val nota3: Double,
    @SerializedName("nota4") val nota4: Double,
    @SerializedName("promedio") val promedio: Double,
    @SerializedName("estado") val estado: String,
    @SerializedName("observaciones") val observaciones: String,
    @SerializedName("fechaRegistro") val fechaRegistro: String,
    @SerializedName("estudianteId") val estudianteId: Int,
    @SerializedName("materiaId") val materiaId: Int,
    @SerializedName("periodoId") val periodoId: Int,
    @SerializedName("estudiante") val estudiante: Estudiante? = null,
    @SerializedName("materia") val materia: Materia? = null
)

data class NotaCreateRequest(
    @SerializedName("nota1") val nota1: Double,
    @SerializedName("nota2") val nota2: Double,
    @SerializedName("nota3") val nota3: Double,
    @SerializedName("nota4") val nota4: Double,
    @SerializedName("observaciones") val observaciones: String,
    @SerializedName("estudianteId") val estudianteId: Int,
    @SerializedName("materiaId") val materiaId: Int,
    @SerializedName("periodoId") val periodoId: Int
)

data class Materia(
    @SerializedName("idMateria") val idMateria: Int,
    @SerializedName("nombre") val nombre: String,
    @SerializedName("codigo") val codigo: String,
    @SerializedName("creditos") val creditos: Int,
    @SerializedName("horas") val horas: Int
)