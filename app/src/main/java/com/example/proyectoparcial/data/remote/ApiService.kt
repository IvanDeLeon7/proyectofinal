package com.example.proyectoparcial.data.remote

import com.example.proyectoparcial.data.remote.dto.*
import retrofit2.Response
import retrofit2.http.*

interface ApiService {

    @POST("api/auth/register")
    suspend fun register(@Body request: RegisterRequest): Response<MessageResponse>

    @POST("api/auth/login")
    suspend fun login(@Body request: LoginRequest): Response<LoginResponse>

    @GET("api/measurements")
    suspend fun getMeasurements(): Response<List<MeasurementResponse>>

    @POST("api/measurements")
    suspend fun addMeasurement(@Body request: CreateMeasurementRequest): Response<MeasurementResponse>

    @GET("api/pet/status")
    suspend fun getPetStatus(): Response<PetStatusResponse>

    @GET("api/meals")
    suspend fun getMeals(): Response<List<MealResponse>>

    @POST("api/meals")
    suspend fun addMeal(@Body request: CreateMealRequest): Response<MealResponse>
}
