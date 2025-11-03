package com.example.eduoptimaolap.data.remote.api.transaccional

import com.example.eduoptimaolap.data.model.transaccional.Matricula
import com.example.eduoptimaolap.data.model.transaccional.MatriculaCreateRequest
import retrofit2.http.*

interface MatriculaService {

    @GET("matriculas")
    suspend fun getMatriculas(): List<Matricula>

    @GET("matriculas/{id}")
    suspend fun getMatriculaById(@Path("id") id: Int): Matricula

    @GET("matriculas/estudiante/{estudianteId}")
    suspend fun getMatriculasByEstudiante(@Path("estudianteId") estudianteId: Int): List<Matricula>

    @GET("matriculas/anio/{anio}")
    suspend fun getMatriculasByAnio(@Path("anio") anio: String): List<Matricula>

    @POST("matriculas")
    suspend fun createMatricula(@Body matricula: MatriculaCreateRequest): Matricula

    @PUT("matriculas/{id}")
    suspend fun updateMatricula(@Path("id") id: Int, @Body matricula: MatriculaCreateRequest): Matricula

    // CONSULTAS PARA GRÁFICAS
    @GET("analytics/matriculas/por-anio")
    suspend fun getMatriculasPorAnio(): Map<String, Float>

    @GET("analytics/matriculas/por-grado")
    suspend fun getMatriculasPorGrado(): Map<String, Float>

    @GET("analytics/matriculas/por-mes")
    suspend fun getMatriculasPorMes(): Map<String, Float>

    @GET("analytics/matriculas/ingresos-mensuales")
    suspend fun getIngresosMensuales(): Map<String, Float>
}