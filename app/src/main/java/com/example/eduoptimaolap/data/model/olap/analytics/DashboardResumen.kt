package com.example.eduoptimaolap.data.model.olap.analytics

import com.google.gson.annotations.SerializedName

data class DashboardResumen(
    @SerializedName("totalEstudiantes") val totalEstudiantes: Int,
    @SerializedName("totalMatriculas") val totalMatriculas: Int,
    @SerializedName("totalProfesores") val totalProfesores: Int,
    @SerializedName("promedioGeneral") val promedioGeneral: Double,
    @SerializedName("tasaAprobacion") val tasaAprobacion: Double,
    @SerializedName("ingresosTotales") val ingresosTotales: Double,
    @SerializedName("eventosProximos") val eventosProximos: Int,
    @SerializedName("alertasRendimiento") val alertasRendimiento: Int,
    @SerializedName("ultimaActualizacion") val ultimaActualizacion: String
)

data class ChartData(
    @SerializedName("label") val label: String,
    @SerializedName("value") val value: Float,
    @SerializedName("color") val color: String? = null
)

data class ReporteAnalitico(
    @SerializedName("id") val id: Int,
    @SerializedName("titulo") val titulo: String,
    @SerializedName("tipo") val tipo: String,
    @SerializedName("datos") val datos: Map<String, Any>,
    @SerializedName("fechaGeneracion") val fechaGeneracion: String,
    @SerializedName("parametros") val parametros: Map<String, String>
)