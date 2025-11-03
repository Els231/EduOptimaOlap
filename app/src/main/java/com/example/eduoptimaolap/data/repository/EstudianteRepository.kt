package com.example.eduoptimaolap.data.repository

import com.example.eduoptimaolap.data.model.transaccional.Estudiante
import com.example.eduoptimaolap.data.model.transaccional.EstudianteCreateRequest
import com.example.eduoptimaolap.data.remote.api.transaccional.EstudianteService
import javax.inject.Inject

class EstudianteRepository @Inject constructor(
    private val estudianteService: EstudianteService
) {

    suspend fun getEstudiantes(): List<Estudiante> {
        return estudianteService.getEstudiantes()
    }

    suspend fun getEstudianteById(id: Int): Estudiante {
        return estudianteService.getEstudianteById(id)
    }

    suspend fun getEstudiantesByMunicipio(municipioId: Int): List<Estudiante> {
        return estudianteService.getEstudiantesByMunicipio(municipioId)
    }

    suspend fun getEstudiantesByGrado(gradoId: Int): List<Estudiante> {
        return estudianteService.getEstudiantesByGrado(gradoId)
    }

    suspend fun createEstudiante(estudiante: EstudianteCreateRequest): Estudiante {
        return estudianteService.createEstudiante(estudiante)
    }

    suspend fun updateEstudiante(id: Int, estudiante: EstudianteCreateRequest): Estudiante {
        return estudianteService.updateEstudiante(id, estudiante)
    }

    suspend fun deleteEstudiante(id: Int): String {
        val response = estudianteService.deleteEstudiante(id)
        return response.message
    }

    // GRÁFICAS Y ANALYTICS
    suspend fun getDistribucionEdades(): Map<String, Float> {
        return estudianteService.getDistribucionEdades()
    }

    suspend fun getEstudiantesPorGenero(): Map<String, Float> {
        return estudianteService.getEstudiantesPorGenero()
    }

    suspend fun getEstudiantesPorMunicipioChart(): Map<String, Float> {
        return estudianteService.getEstudiantesPorMunicipioChart()
    }

    suspend fun getEstudiantesPorGradoChart(): Map<String, Float> {
        return estudianteService.getEstudiantesPorGradoChart()
    }
}