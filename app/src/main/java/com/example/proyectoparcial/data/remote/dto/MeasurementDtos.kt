package com.example.proyectoparcial.data.remote.dto

data class MeasurementResponse(
    val _id: String,
    val userId: String,
    val value: Int,
    val unit: String,
    val timestamp: String,
    val notes: String?,
    val createdAt: String,
    val updatedAt: String
)

data class CreateMeasurementRequest(
    val value: Int,
    val unit: String? = "mg/dL",
    val timestamp: String? = null,
    val notes: String? = null
)
