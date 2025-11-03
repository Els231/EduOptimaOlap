package com.example.eduoptimaolap.data.repository

import com.example.eduoptimaolap.data.model.transaccional.Nota
import com.example.eduoptimaolap.data.model.transaccional.NotaCreateRequest
import com.example.eduoptimaolap.data.remote.api.transaccional.NotaService
import javax.inject.Inject

class NotaRepository @Inject constructor(
    private val notaService: NotaService
) {

    suspend fun getNotas(): List<Nota> {
        return notaService.getNotas()
    }

    suspend fun getNotaById(id: Int): Nota {
        return notaService.getNotaById(id)
    }

    suspend fun getNotasByEstudiante(estudianteId: Int): List<Nota> {
        return notaService.getNotasByEstudiante(estudianteId)
    }

    suspend fun getNotasByMateria(materiaId: Int): List<Nota> {
        return notaService.getNotasByMateria(materiaId)
    }

    suspend fun createNota(nota: NotaCreateRequest): Nota {
        return notaService.createNota(nota)
    }

    suspend fun updateNota(id: Int, nota: NotaCreateRequest): Nota {
        return notaService.updateNota(id, nota)
    }

    // GRÁFICAS Y ANALYTICS
    suspend fun getDistribucionNotas(): Map<String, Float> {
        return notaService.getDistribucionNotas()
    }

    suspend fun getRendimientoMaterias(): Map<String, Float> {
        return notaService.getRendimientoMaterias()
    }

    suspend fun getEvolucionPromedios(): Map<String, Float> {
        return notaService.getEvolucionPromedios()
    }

    suspend fun getAprobacionPorGrado(): Map<String, Float> {
        return notaService.getAprobacionPorGrado()
    }
}