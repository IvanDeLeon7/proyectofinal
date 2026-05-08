package com.example.proyectoparcial.data.remote.dto

data class PetStatusResponse(
    val health: Int,
    val mood: String,
    val lastGlucose: Int?,
    val message: String
)
