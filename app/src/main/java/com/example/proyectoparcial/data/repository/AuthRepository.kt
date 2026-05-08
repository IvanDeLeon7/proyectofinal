package com.example.proyectoparcial.data.repository

import com.example.proyectoparcial.data.local.TokenManager
import com.example.proyectoparcial.data.remote.ApiService
import com.example.proyectoparcial.data.remote.dto.LoginRequest
import com.example.proyectoparcial.data.remote.dto.LoginResponse
import com.example.proyectoparcial.data.remote.dto.MessageResponse
import com.example.proyectoparcial.data.remote.dto.RegisterRequest
import com.google.gson.Gson
import kotlinx.coroutines.flow.Flow
import retrofit2.Response
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AuthRepository @Inject constructor(
    private val apiService: ApiService,
    private val tokenManager: TokenManager
) {
    suspend fun login(email: String, password: String): Result<LoginResponse> {
        return try {
            val response = apiService.login(LoginRequest(email, password))
            if (response.isSuccessful && response.body() != null) {
                val loginResponse = response.body()!!
                tokenManager.saveSession(loginResponse.token, loginResponse.userId, loginResponse.email)
                Result.success(loginResponse)
            } else {
                Result.failure(Exception(parseError(response)))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun register(email: String, password: String): Result<String> {
        return try {
            val response = apiService.register(RegisterRequest(email, password))
            if (response.isSuccessful && response.body() != null) {
                Result.success(response.body()!!.message)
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

    suspend fun logout() {
        tokenManager.clearSession()
    }

    fun isLoggedIn(): Flow<Boolean> = tokenManager.isLoggedIn()
}
