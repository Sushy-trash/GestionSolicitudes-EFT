package com.example.gestionsolicitudes.data.remote.dto

data class AuthResponse(
    val token: String,
    val tipo: String,
    val usuario: UsuarioResponse
)