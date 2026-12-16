package com.example.gestionsolicitudes.data.remote.dto

data class UsuarioResponse(
    val id: String,
    val nombre: String,
    val apellido: String,
    val correo: String,
    val telefono: String,
    val rol: String,
    val activo: Boolean
)