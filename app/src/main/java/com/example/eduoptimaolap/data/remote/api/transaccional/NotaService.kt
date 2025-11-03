package com.example.eduoptimaolap.data.remote.api.transaccional

import com.example.eduoptimaolap.data.model.transaccional.Nota
import com.example.eduoptimaolap.data.model.transaccional.NotaCreateRequest
import retrofit2.http.*

interface NotaService {

    @GET("notas")
    suspend fun getNotas(): List<Nota>

    @GET("notas/{id}")
    suspend fun getNotaById(@Path("id") id: Int): Nota

    @GET("notas/estudiante/{estudianteId}")
    suspend fun getNotasByEstudiante(@Path("estudianteId") estudianteId: Int): List<Nota>

    @GET("notas/materia/{materiaId}")
    suspend fun getNotasByMateria(@Path("materiaId") materiaId: Int): List<Nota>

    @POST("notas")
    suspend fun createNota(@Body nota: NotaCreateRequest): Nota

    @PUT("notas/{id}")
    suspend fun updateNota(@Path("id") id: Int, @Body nota: NotaCreateRequest): Nota

    // CONSULTAS PARA GRÁFICAS
    @GET("analytics/notas/distribucion")
    suspend fun getDistribucionNotas(): Map<String, Float>

    @GET("analytics/notas/rendimiento-materias")
    suspend fun getRendimientoMaterias(): Map<String, Float>

    @GET("analytics/notas/evolucion-promedios")
    suspend fun getEvolucionPromedios(): Map<String, Float>

    @GET("analytics/notas/aprobacion-por-grado")
    suspend fun getAprobacionPorGrado(): Map<String, Float>
}