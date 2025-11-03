package com.example.eduoptimaolap.data.model.mongodb

import com.google.gson.annotations.SerializedName

data class UsuarioMongo(
    @SerializedName("_id") val id: String,
    @SerializedName("email") val email: String,
    @SerializedName("nombre") val nombre: String,
    @SerializedName("rol") val rol: String,
    @SerializedName("avatar") val avatar: String?,
    @SerializedName("fechaCreacion") val fechaCreacion: String,
    @SerializedName("ultimoAcceso") val ultimoAcceso: String,
    @SerializedName("preferencias") val preferencias: PreferenciasUsuario,
    @SerializedName("estado") val estado: String
)

data class PreferenciasUsuario(
    @SerializedName("tema") val tema: String,
    @SerializedName("notificaciones") val notificaciones: Boolean,
    @SerializedName("idioma") val idioma: String,
    @SerializedName("zonaHoraria") val zonaHoraria: String
)

data class EventoMongo(
    @SerializedName("_id") val id: String,
    @SerializedName("titulo") val titulo: String,
    @SerializedName("descripcion") val descripcion: String,
    @SerializedName("fechaInicio") val fechaInicio: String,
    @SerializedName("fechaFin") val fechaFin: String,
    @SerializedName("tipo") val tipo: String,
    @SerializedName("prioridad") val prioridad: String,
    @SerializedName("estado") val estado: String,
    @SerializedName("creadoPor") val creadoPor: String,
    @SerializedName("fechaCreacion") val fechaCreacion: String
)

data class ConfiguracionMongo(
    @SerializedName("_id") val id: String,
    @SerializedName("clave") val clave: String,
    @SerializedName("valor") val valor: Any,
    @SerializedName("tipo") val tipo: String,
    @SerializedName("descripcion") val descripcion: String,
    @SerializedName("fechaActualizacion") val fechaActualizacion: String
)