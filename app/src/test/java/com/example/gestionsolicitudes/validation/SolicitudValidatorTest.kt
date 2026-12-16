package com.example.gestionsolicitudes.validation

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class SolicitudValidatorTest {

    private val tituloValido = "Problema con conexión"
    private val descripcionValida = "No puedo conectarme al sistema desde mi computador."
    private val categoriaValida = "1"
    private val servicioValido = "1"

    @Test
    fun tituloVacioDebeRetornarError() {
        val resultado = SolicitudValidator.validarSolicitud(
            "", descripcionValida, categoriaValida, servicioValido
        )

        assertEquals("Debes ingresar un título.", resultado)
    }

    @Test
    fun tituloMuyCortoDebeRetornarError() {
        val resultado = SolicitudValidator.validarSolicitud(
            "Test", descripcionValida, categoriaValida, servicioValido
        )

        assertEquals("El título debe tener al menos 5 caracteres.", resultado)
    }

    @Test
    fun tituloMuyLargoDebeRetornarError() {
        val resultado = SolicitudValidator.validarSolicitud(
            "A".repeat(101), descripcionValida, categoriaValida, servicioValido
        )

        assertEquals("El título no puede superar los 100 caracteres.", resultado)
    }

    @Test
    fun descripcionVaciaDebeRetornarError() {
        val resultado = SolicitudValidator.validarSolicitud(
            tituloValido, "", categoriaValida, servicioValido
        )

        assertEquals("Debes ingresar una descripción.", resultado)
    }

    @Test
    fun descripcionMuyCortaDebeRetornarError() {
        val resultado = SolicitudValidator.validarSolicitud(
            tituloValido, "Muy mal", categoriaValida, servicioValido
        )

        assertEquals("La descripción debe tener al menos 10 caracteres.", resultado)
    }

    @Test
    fun descripcionMuyLargaDebeRetornarError() {
        val resultado = SolicitudValidator.validarSolicitud(
            tituloValido, "A".repeat(2001), categoriaValida, servicioValido
        )

        assertEquals("La descripción no puede superar los 2000 caracteres.", resultado)
    }

    @Test
    fun categoriaVaciaDebeRetornarError() {
        val resultado = SolicitudValidator.validarSolicitud(
            tituloValido, descripcionValida, null, servicioValido
        )

        assertEquals("Debes seleccionar una categoría.", resultado)
    }

    @Test
    fun servicioVacioDebeRetornarError() {
        val resultado = SolicitudValidator.validarSolicitud(
            tituloValido, descripcionValida, categoriaValida, null
        )

        assertEquals("Debes seleccionar un servicio.", resultado)
    }

    @Test
    fun solicitudValidaDebeRetornarNull() {
        val resultado = SolicitudValidator.validarSolicitud(
            tituloValido,
            descripcionValida,
            categoriaValida,
            servicioValido
        )

        assertNull(resultado)
    }
}