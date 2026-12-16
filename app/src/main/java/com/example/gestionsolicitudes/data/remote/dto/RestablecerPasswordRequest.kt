package com.example.gestionsolicitudes.data.remote.dto

data class RestablecerPasswordRequest(
    val token: String,
    val nuevaPassword: String
)