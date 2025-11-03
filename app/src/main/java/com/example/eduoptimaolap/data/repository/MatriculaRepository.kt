package com.example.eduoptimaolap.data.repository

import com.example.eduoptimaolap.data.model.transaccional.Matricula
import com.example.eduoptimaolap.data.model.transaccional.MatriculaCreateRequest
import com.example.eduoptimaolap.data.remote.api.transaccional.MatriculaService
import javax.inject.Inject

class MatriculaRepository @Inject constructor(
    private val matriculaService: MatriculaService
) {

    suspend fun getMatriculas(): List<Matricula> {
        return matriculaService.getMatriculas()
    }

    suspend fun getMatriculaById(id: Int): Matricula {
        return matriculaService.getMatriculaById(id)
    }

    suspend fun getMatriculasByEstudiante(estudianteId: Int): List<Matricula> {
        return matriculaService.getMatriculasByEstudiante(estudianteId)
    }

    suspend fun getMatriculasByAnio(anio: String): List<Matricula> {
        return matriculaService.getMatriculasByAnio(anio)
    }

    suspend fun createMatricula(matricula: MatriculaCreateRequest): Matricula {
        return matriculaService.createMatricula(matricula)
    }

    suspend fun updateMatricula(id: Int, matricula: MatriculaCreateRequest): Matricula {
        return matriculaService.updateMatricula(id, matricula)
    }

    // GRÁFICAS Y ANALYTICS
    suspend fun getMatriculasPorAnio(): Map<String, Float> {
        return matriculaService.getMatriculasPorAnio()
    }

    suspend fun getMatriculasPorGrado(): Map<String, Float> {
        return matriculaService.getMatriculasPorGrado()
    }

    suspend fun getMatriculasPorMes(): Map<String, Float> {
        return matriculaService.getMatriculasPorMes()
    }

    suspend fun getIngresosMensuales(): Map<String, Float> {
        return matriculaService.getIngresosMensuales()
    }
}