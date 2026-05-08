package com.example.proyectoparcial.data.repository

import com.example.proyectoparcial.data.remote.ApiService
import com.example.proyectoparcial.data.remote.dto.PetStatusResponse
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class PetRepository @Inject constructor(
    private val apiService: ApiService
) {
    suspend fun getPetStatus(): Result<PetStatusResponse> {
        return try {
            val response = apiService.getPetStatus()
            if (response.isSuccessful && response.body() != null) {
                Result.success(response.body()!!)
            } else {
                Result.failure(Exception(response.message()))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
