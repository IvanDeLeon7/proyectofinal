package com.example.proyectoparcial.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.proyectoparcial.data.remote.dto.PetStatusResponse
import com.example.proyectoparcial.data.repository.PetRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class PetViewModel @Inject constructor(
    private val petRepository: PetRepository
) : ViewModel() {

    private val _petStatus = MutableStateFlow<PetStatusResponse?>(null)
    val petStatus: StateFlow<PetStatusResponse?> = _petStatus.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()


    // Datos de guardado de la personalización de la mascota
    private val _generoSeleccionado = MutableStateFlow(0)       // 0 = niña, 1 = niño
    val generoSeleccionado: StateFlow<Int> = _generoSeleccionado.asStateFlow()

    private val _accesorioSel = MutableStateFlow(-1)            // -1 = sin accesorio
    val accesorioSel: StateFlow<Int> = _accesorioSel.asStateFlow()

    private val _nombreMascota = MutableStateFlow("Buddly")
    val nombreMascota: StateFlow<String> = _nombreMascota.asStateFlow()

    init {
        getPetStatus()
    }
    fun getPetStatus() {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            petRepository.getPetStatus()
                .onSuccess {
                    _petStatus.value = it
                    _isLoading.value = false
                }
                .onFailure {
                    _isLoading.value = false
                    _error.value = it.message ?: "Error al obtener estado de la mascota"
                }
        }
    }

    fun guardarPersonalizacion(genero: Int, accesorio: Int, nombre: String) {
        _generoSeleccionado.value = genero
        _accesorioSel.value = accesorio
        _nombreMascota.value = nombre
    }
}
