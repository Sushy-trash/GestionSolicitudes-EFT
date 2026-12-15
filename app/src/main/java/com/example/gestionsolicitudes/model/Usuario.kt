package com.example.gestionsolicitudes.model

data class Usuario(
    val id: String = "",
    val nombre: String = "",
    val apellido: String = "",
    val correo: String = "",
    val telefono: String = "",
    val rol: Rol = Rol.CLIENTE,
    val activo: Boolean = true
)