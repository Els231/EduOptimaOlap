package com.example.eduoptimaolap.data.model.transaccional

import com.google.gson.annotations.SerializedName

data class Estudiante(
    @SerializedName("idEstudiante") val idEstudiante: Int,
    @SerializedName("codigoEstudiante") val codigoEstudiante: String,
    @SerializedName("nombres") val nombres: String,
    @SerializedName("apellidos") val apellidos: String,
    @SerializedName("fechaNacimiento") val fechaNacimiento: String,
    @SerializedName("genero") val genero: String,
    @SerializedName("direccion") val direccion: String,
    @SerializedName("telefono") val telefono: String,
    @SerializedName("email") val email: String,
    @SerializedName("dni") val dni: String,
    @SerializedName("fechaRegistro") val fechaRegistro: String,
    @SerializedName("estado") val estado: String,
    @SerializedName("municipioId") val municipioId: Int,
    @SerializedName("tutorId") val tutorId: Int,
    @SerializedName("gradoId") val gradoId: Int
)

data class EstudianteCreateRequest(
    @SerializedName("codigoEstudiante") val codigoEstudiante: String,
    @SerializedName("nombres") val nombres: String,
    @SerializedName("apellidos") val apellidos: String,
    @SerializedName("fechaNacimiento") val fechaNacimiento: String,
    @SerializedName("genero") val genero: String,
    @SerializedName("direccion") val direccion: String,
    @SerializedName("telefono") val telefono: String,
    @SerializedName("email") val email: String,
    @SerializedName("dni") val dni: String,
    @SerializedName("municipioId") val municipioId: Int,
    @SerializedName("tutorId") val tutorId: Int,
    @SerializedName("gradoId") val gradoId: Int
)