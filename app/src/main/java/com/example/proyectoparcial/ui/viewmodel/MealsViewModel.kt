package com.example.proyectoparcial.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.proyectoparcial.data.remote.dto.MealResponse
import com.example.proyectoparcial.data.repository.MealRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MealsViewModel @Inject constructor(
    private val mealRepository: MealRepository
) : ViewModel() {

    private val _meals = MutableStateFlow<List<MealResponse>>(emptyList())
    val meals: StateFlow<List<MealResponse>> = _meals.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()

    private val _addSuccess = MutableStateFlow(false)
    val addSuccess: StateFlow<Boolean> = _addSuccess.asStateFlow()

    init {
        getMeals()
    }

    fun getMeals() {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            mealRepository.getMeals()
                .onSuccess {
                    _meals.value = it
                    _isLoading.value = false
                }
                .onFailure {
                    _isLoading.value = false
                    _error.value = it.message ?: "Error al cargar comidas"
                }
        }
    }

    fun addMeal(name: String, calories: Int, portion: Int, emoji: String) {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            _addSuccess.value = false
            mealRepository.addMeal(name, calories, portion, emoji)
                .onSuccess {
                    _isLoading.value = false
                    _addSuccess.value = true
                    getMeals() // Refresh list
                }
                .onFailure {
                    _isLoading.value = false
                    _error.value = it.message ?: "Error al guardar comida"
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
