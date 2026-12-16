package com.example.gestionsolicitudes.data.remote.dto

data class RegisterRequest(
    val nombre: String,
    val apellido: String,
    val correo: String,
    val telefono: String,
    val password: String
)