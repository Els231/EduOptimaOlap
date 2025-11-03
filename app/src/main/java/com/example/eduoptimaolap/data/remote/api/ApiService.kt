package com.example.eduoptimaolap.remote.api.transaccional.*

import retrofit2.Response
import retrofit2.http.*

interface ApiService {

    // Endpoints para Estudiantes
    @GET("api/estudiantes")
    suspend fun getEstudiantes(): Response<List<EstudianteService>>

    @POST("api/estudiantes")
    suspend fun createEstudiante(@Body estudiante: EstudianteService): Response<EstudianteService>

    @PUT("api/estudiantes/{id}")
    suspend fun updateEstudiante(@Path("id") id: Int, @Body estudiante: EstudianteService): Response<EstudianteService>

    @DELETE("api/estudiantes/{id}")
    suspend fun deleteEstudiante(@Path("id") id: Int): Response<Void>

    // Endpoints para Tutores
    @GET("api/tutores")
    suspend fun getTutores(): Response<List<TutorService>>

    @POST("api/tutores")
    suspend fun createTutor(@Body tutor: TutorService): Response<TutorService>

    // Endpoints para Matrículas
    @GET("api/matriculas")
    suspend fun getMatriculas(): Response<List<MatriculaService>>

    @POST("api/matriculas")
    suspend fun createMatricula(@Body matricula: MatriculaService): Response<MatriculaService>

    // Endpoints para Notas
    @GET("api/notas")
    suspend fun getNotas(): Response<List<NotaService>>

    @POST("api/notas")
    suspend fun createNota(@Body nota: NotaService): Response<NotaService>


    // Endpoints para Eventos
    @GET("api/eventos")
    suspend fun getEventos(): Response<List<EventoService>>

    @POST("api/eventos")
    suspend fun createEvento(@Body evento: EventoService): Response<EventoService>

    // Autenticación
    @POST("api/auth/login")
    suspend fun login(@Body loginRequest: LoginRequest): Response<LoginResponse>

    @POST("api/auth/register")
    suspend fun register(@Body registerRequest: RegisterRequest): Response<LoginResponse>
}