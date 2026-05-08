package com.example.proyectoparcial.data.repository

import com.example.proyectoparcial.data.remote.ApiService
import com.example.proyectoparcial.data.remote.dto.CreateMealRequest
import com.example.proyectoparcial.data.remote.dto.MealResponse
import com.example.proyectoparcial.data.remote.dto.MessageResponse
import com.google.gson.Gson
import retrofit2.Response
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class MealRepository @Inject constructor(
    private val apiService: ApiService
) {
    suspend fun getMeals(): Result<List<MealResponse>> {
        return try {
            val response = apiService.getMeals()
            if (response.isSuccessful && response.body() != null) {
                Result.success(response.body()!!)
            } else {
                Result.failure(Exception(parseError(response)))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun addMeal(
        name: String,
        calories: Int,
        portion: Int,
        emoji: String
    ): Result<MealResponse> {
        return try {
            val request = CreateMealRequest(name, calories, portion, emoji)
            val response = apiService.addMeal(request)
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
