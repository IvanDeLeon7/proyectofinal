package com.example.proyectoparcial.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.proyectoparcial.data.remote.dto.MeasurementResponse
import com.example.proyectoparcial.data.repository.MeasurementRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MeasurementsViewModel @Inject constructor(
    private val measurementRepository: MeasurementRepository
) : ViewModel() {

    private val _measurements = MutableStateFlow<List<MeasurementResponse>>(emptyList())
    val measurements: StateFlow<List<MeasurementResponse>> = _measurements.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()

    private val _addSuccess = MutableStateFlow(false)
    val addSuccess: StateFlow<Boolean> = _addSuccess.asStateFlow()

    init {
        getMeasurements()
    }

    fun getMeasurements() {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            measurementRepository.getMeasurements()
                .onSuccess {
                    _measurements.value = it
                    _isLoading.value = false
                }
                .onFailure {
                    _isLoading.value = false
                    _error.value = it.message ?: "Error al cargar mediciones"
                }
        }
    }

    fun addMeasurement(value: Int, notes: String? = null) {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            _addSuccess.value = false
            measurementRepository.addMeasurement(value = value, notes = notes)
                .onSuccess {
                    _isLoading.value = false
                    _addSuccess.value = true
                    getMeasurements() // Refresh list
                }
                .onFailure {
                    _isLoading.value = false
                    _error.value = it.message ?: "Error al guardar medición"
                }
        }
    }

    fun resetAddSuccess() {
        _addSuccess.value = false
    }

    fun clearError() {
        _error.value = null
    }
}
