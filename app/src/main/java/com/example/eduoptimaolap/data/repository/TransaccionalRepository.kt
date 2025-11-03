package com.example.eduoptimaolap.data.repository

import com.example.eduoptimaolap.remote.api.transaccional.*
import com.example.eduoptimaolap.data.model.transaccional.*
import javax.inject.Inject

class TransaccionalRepository @Inject constructor(
    private val estudianteService: EstudianteService,
    private val matriculaService: MatriculaService,
    private val notaService: NotaService,
    private val eventoService: EventoService,
    private val tutorService: TutorService
) {

    // Estudiantes
    suspend fun getEstudiantes(): List<Estudiante> {
        return estudianteService.getEstudiantes().body() ?: emptyList()
    }

    suspend fun getEstudianteById(id: Int): Estudiante? {
        return estudianteService.getEstudianteById(id).body()
    }

    suspend fun createEstudiante(estudiante: Estudiante): Estudiante? {
        return estudianteService.createEstudiante(estudiante).body()
    }

    // Matrículas
    suspend fun getMatriculas(): List<Matricula> {
        return matriculaService.getMatriculas().body() ?: emptyList()
    }

    suspend fun createMatricula(matricula: Matricula): Matricula? {
        return matriculaService.createMatricula(matricula).body()
    }

    // Notas
    suspend fun getNotas(): List<Nota> {
        return notaService.getNotas().body() ?: emptyList()
    }

    suspend fun createNota(nota: Nota): Nota? {
        return notaService.createNota(nota).body()
    }

    // Eventos
    suspend fun getEventos(): List<Evento> {
        return eventoService.getEventos().body() ?: emptyList()
    }

    suspend fun getEventosProximos(): List<Evento> {
        return eventoService.getEventosProximos().body() ?: emptyList()
    }

    // Tutores
    suspend fun getTutores(): List<Tutor> {
        return tutorService.getTutores().body() ?: emptyList()
    }
}