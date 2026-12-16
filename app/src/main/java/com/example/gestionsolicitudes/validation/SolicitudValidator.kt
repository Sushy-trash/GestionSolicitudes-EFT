package com.example.gestionsolicitudes.validation

object SolicitudValidator {

    fun validarSolicitud(
        titulo: String,
        descripcion: String,
        categoriaId: String?,
        servicioId: String?
    ): String? {

        if (titulo.isBlank()) {
            return "Debes ingresar un título."
        }

        if (titulo.trim().length < 5) {
            return "El título debe tener al menos 5 caracteres."
        }

        if (titulo.trim().length > 100) {
            return "El título no puede superar los 100 caracteres."
        }

        if (descripcion.isBlank()) {
            return "Debes ingresar una descripción."
        }

        if (descripcion.trim().length < 10) {
            return "La descripción debe tener al menos 10 caracteres."
        }

        if (descripcion.trim().length > 2000) {
            return "La descripción no puede superar los 2000 caracteres."
        }

        if (categoriaId.isNullOrBlank()) {
            return "Debes seleccionar una categoría."
        }

        if (servicioId.isNullOrBlank()) {
            return "Debes seleccionar un servicio."
        }

        return null
    }
}