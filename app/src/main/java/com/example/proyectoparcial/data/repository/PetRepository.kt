package com.example.proyectoparcial.data.repository

import com.example.proyectoparcial.data.remote.ApiService
import com.example.proyectoparcial.data.remote.dto.MessageResponse
import com.example.proyectoparcial.data.remote.dto.PetStatusResponse
import com.google.gson.Gson
import retrofit2.Response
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
                Result.failure(Exception(parseError(response)))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    private fun parseError(response: Response<*>): String {
        return try {
            val errorBody = response.errorBody()?.string()
            val errorResponse = Gson().fromJson(errorBody, MessageResponse::class.java)
            errorResponse.message
        } catch (e: Exception) {
            response.message() ?: "Error desconocido"
        }
    }
}
