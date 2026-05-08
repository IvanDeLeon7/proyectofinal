package com.example.proyectoparcial.data.remote.dto

data class CreateMealRequest(
    val name: String,
    val calories: Int,
    val portion: Int,
    val emoji: String,
    val timestamp: String? = null
)

data class MealResponse(
    val _id: String,
    val userId: String,
    val name: String,
    val calories: Int,
    val portion: Int,
    val emoji: String,
    val timestamp: String,
    val createdAt: String,
    val updatedAt: String
)
