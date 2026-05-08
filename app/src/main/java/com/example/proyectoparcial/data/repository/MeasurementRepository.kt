package com.example.proyectoparcial.data.repository

import com.example.proyectoparcial.data.remote.ApiService
import com.example.proyectoparcial.data.remote.dto.CreateMeasurementRequest
import com.example.proyectoparcial.data.remote.dto.MeasurementResponse
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class MeasurementRepository @Inject constructor(
    private val apiService: ApiService
) {
    suspend fun getMeasurements(): Result<List<MeasurementResponse>> {
        return try {
            val response = apiService.getMeasurements()
            if (response.isSuccessful && response.body() != null) {
                Result.success(response.body()!!)
            } else {
                Result.failure(Exception(response.message()))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun addMeasurement(
        value: Int,
        unit: String? = "mg/dL",
        notes: String? = null,
        timestamp: String? = null
    ): Result<MeasurementResponse> {
        return try {
            val request = CreateMeasurementRequest(value, unit, timestamp, notes)
            val response = apiService.addMeasurement(request)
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
