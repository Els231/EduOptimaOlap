package com.example.eduoptimaolap.ui.screens.matriculas.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.eduoptimaolap.data.model.transaccional.Matricula
import com.example.eduoptimaolap.data.repository.MatriculaRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MatriculaViewModel @Inject constructor(
    private val matriculaRepository: MatriculaRepository
) : ViewModel() {

    private val _matriculas = MutableStateFlow<List<Matricula>>(emptyList())
    val matriculas: StateFlow<List<Matricula>> = _matriculas.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()

    init {
        loadMatriculasData()
    }

    fun loadMatriculasData() {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val matriculasList = matriculaRepository.getMatriculas()
                _matriculas.value = matriculasList
            } catch (e: Exception) {
                _error.value = "Error al cargar matrículas: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun refreshData() {
        loadMatriculasData()
    }
}