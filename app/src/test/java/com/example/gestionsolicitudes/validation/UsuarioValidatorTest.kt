package com.example.gestionsolicitudes.validation

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class UsuarioValidatorTest {

    @Test
    fun nombreVacioDebeRetornarError() {
        val resultado = UsuarioValidator.validarDatosPersonales(
            nombre = "",
            apellido = "González",
            telefono = "912345678"
        )

        assertEquals("Debes ingresar tu nombre.", resultado)
    }

    @Test
    fun apellidoVacioDebeRetornarError() {
        val resultado = UsuarioValidator.validarDatosPersonales(
            nombre = "Paula",
            apellido = "",
            telefono = "912345678"
        )

        assertEquals("Debes ingresar tu apellido.", resultado)
    }

    @Test
    fun telefonoVacioDebeRetornarError() {
        val resultado = UsuarioValidator.validarDatosPersonales(
            nombre = "Paula",
            apellido = "González",
            telefono = ""
        )

        assertEquals("Debes ingresar tu teléfono.", resultado)
    }

    @Test
    fun todosLosCamposVaciosDebenRetornarErrorDeNombre() {
        val resultado = UsuarioValidator.validarDatosPersonales(
            nombre = "",
            apellido = "",
            telefono = ""
        )

        assertEquals("Debes ingresar tu nombre.", resultado)
    }

    @Test
    fun datosPersonalesValidosDebenRetornarNull() {
        val resultado = UsuarioValidator.validarDatosPersonales(
            nombre = "Paula",
            apellido = "González",
            telefono = "912345678"
        )

        assertNull(resultado)
    }
}