package com.example.eduoptimaolap.remote.api.transaccional

import com.example.eduoptimaolap.data.model.transaccional.Materia
import retrofit2.Response
import retrofit2.http.*

interface MateriaService {

    @GET("materias")
    suspend fun obtenerMaterias(): Response<List<Materia>>

    @GET("materias/{id}")
    suspend fun obtenerMateriaPorId(@Path("id") id: String): Response<Materia>

    @POST("materias")
    suspend fun crearMateria(@Body materia: Materia): Response<Materia>

    @PUT("materias/{id}")
    suspend fun actualizarMateria(
        @Path("id") id: String,
        @Body materia: Materia
    ): Response<Materia>

    @DELETE("materias/{id}")
    suspend fun eliminarMateria(@Path("id") id: String): Response<Void>

    @GET("materias/buscar")
    suspend fun buscarMaterias(@Query("query") query: String): Response<List<Materia>>
}