package com.example.gestionsolicitudes.validation

object UsuarioValidator {

    fun validarDatosPersonales(
        nombre: String,
        apellido: String,
        telefono: String
    ): String? {

        if (nombre.isBlank()) {
            return "Debes ingresar tu nombre."
        }

        if (apellido.isBlank()) {
            return "Debes ingresar tu apellido."
        }

        if (telefono.isBlank()) {
            return "Debes ingresar tu teléfono."
        }

        return null
    }
}