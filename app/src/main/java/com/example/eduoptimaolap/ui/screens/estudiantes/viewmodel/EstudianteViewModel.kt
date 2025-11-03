package com.example.eduoptimaolap.ui.screens.estudiantes.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.eduoptimaolap.data.model.transaccional.Estudiante
import com.example.eduoptimaolap.data.repository.EstudianteRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class EstudianteViewModel @Inject constructor(
    private val estudianteRepository: EstudianteRepository
) : ViewModel() {

    private val _estudiantes = MutableStateFlow<List<Estudiante>>(emptyList())
    val estudiantes: StateFlow<List<Estudiante>> = _estudiantes.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()

    init {
        loadEstudiantesData()
    }

    fun loadEstudiantesData() {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val estudiantesList = estudianteRepository.getEstudiantes()
                _estudiantes.value = estudiantesList
            } catch (e: Exception) {
                _error.value = "Error al cargar estudiantes: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun refreshData() {
        loadEstudiantesData()
    }
}