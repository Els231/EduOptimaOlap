package com.example.eduoptimaolap.data.remote.api.transaccional

import com.example.eduoptimaolap.data.model.transaccional.Estudiante
import com.example.eduoptimaolap.data.model.transaccional.EstudianteCreateRequest
import retrofit2.Response
import retrofit2.http.*

interface EstudianteService {

    // CONSULTAS PRINCIPALES
    @GET("estudiantes")
    suspend fun getEstudiantes(): List<Estudiante>

    @GET("estudiantes/{id}")
    suspend fun getEstudianteById(@Path("id") id: Int): Estudiante

    @GET("estudiantes/municipio/{municipioId}")
    suspend fun getEstudiantesByMunicipio(@Path("municipioId") municipioId: Int): List<Estudiante>

    @GET("estudiantes/grado/{gradoId}")
    suspend fun getEstudiantesByGrado(@Path("gradoId") gradoId: Int): List<Estudiante>

    @POST("estudiantes")
    suspend fun createEstudiante(@Body estudiante: EstudianteCreateRequest): Estudiante

    @PUT("estudiantes/{id}")
    suspend fun updateEstudiante(@Path("id") id: Int, @Body estudiante: EstudianteCreateRequest): Estudiante

    @DELETE("estudiantes/{id}")
    suspend fun deleteEstudiante(@Path("id") id: Int): DeleteResponse

    // CONSULTAS PARA GRÁFICAS
    @GET("analytics/estudiantes/distribucion-edades")
    suspend fun getDistribucionEdades(): Map<String, Float>

    @GET("analytics/estudiantes/por-genero")
    suspend fun getEstudiantesPorGenero(): Map<String, Float>

    @GET("analytics/estudiantes/por-municipio")
    suspend fun getEstudiantesPorMunicipioChart(): Map<String, Float>

    @GET("analytics/estudiantes/por-grado")
    suspend fun getEstudiantesPorGradoChart(): Map<String, Float>
}

data class DeleteResponse(
    val message: String,
    val deleted: Boolean
)