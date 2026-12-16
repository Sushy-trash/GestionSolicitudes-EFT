package com.example.gestionsolicitudes.validation

object AuthValidator {

    // VALIDAR CORREO ELECTRÓNICO
    fun validarCorreo(correo: String): String? {

        if (correo.isBlank()) {
            return "Debes ingresar tu correo electrónico."
        }

        val patron = Regex(
            "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$"
        )

        if (!patron.matches(correo.trim())) {
            return "Ingresa un correo electrónico válido."
        }

        return null
    }

    // VALIDAR INICIO DE SESIÓN
    fun validarLogin(
        correo: String,
        password: String
    ): String? {

        validarCorreo(correo)?.let {
            return it
        }

        if (password.isBlank()) {
            return "Debes ingresar tu contraseña."
        }

        return null
    }

    // VALIDAR REGISTRO
    fun validarRegistro(
        nombre: String,
        apellido: String,
        correo: String,
        telefono: String,
        password: String,
        confirmarPassword: String
    ): String? {

        if (nombre.isBlank()) {
            return "Debes ingresar tu nombre."
        }

        if (apellido.isBlank()) {
            return "Debes ingresar tu apellido."
        }

        validarCorreo(correo)?.let {
            return it
        }

        if (telefono.isBlank()) {
            return "Debes ingresar tu teléfono."
        }

        if (password.isBlank()) {
            return "Debes ingresar una contraseña."
        }

        if (password.length < 8) {
            return "La contraseña debe tener al menos 8 caracteres."
        }

        if (confirmarPassword.isBlank()) {
            return "Debes confirmar tu contraseña."
        }

        if (password != confirmarPassword) {
            return "Las contraseñas no coinciden."
        }

        return null
    }
}