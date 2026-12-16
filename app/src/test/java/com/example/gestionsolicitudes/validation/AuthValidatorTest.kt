package com.example.gestionsolicitudes.validation

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class AuthValidatorTest {

    @Test
    fun validarCorreoVacioDebeRetornarError() {
        val resultado = AuthValidator.validarCorreo("")

        assertEquals(
            "Debes ingresar tu correo electrónico.",
            resultado
        )
    }

    @Test
    fun validarCorreoIncorrectoDebeRetornarError() {
        val resultado = AuthValidator.validarCorreo("correoIncorrecto")

        assertEquals(
            "Ingresa un correo electrónico válido.",
            resultado
        )
    }

    @Test
    fun validarCorreoCorrectoDebeRetornarNull() {
        val resultado = AuthValidator.validarCorreo("usuario@gmail.com")

        assertNull(resultado)
    }

    @Test
    fun validarLoginSinPasswordDebeRetornarError() {
        val resultado = AuthValidator.validarLogin(
            "usuario@gmail.com",
            ""
        )

        assertEquals(
            "Debes ingresar tu contraseña.",
            resultado
        )
    }

    @Test
    fun validarLoginCorrectoDebeRetornarNull() {
        val resultado = AuthValidator.validarLogin(
            "usuario@gmail.com",
            "Password123"
        )

        assertNull(resultado)
    }

    @Test
    fun validarRegistroConCamposVaciosDebeRetornarError() {
        val resultado = AuthValidator.validarRegistro(
            nombre = "",
            apellido = "",
            correo = "",
            telefono = "",
            password = "",
            confirmarPassword = ""
        )

        assertEquals(
            "Debes ingresar tu nombre.",
            resultado
        )
    }

    @Test
    fun validarRegistroConPasswordCortaDebeRetornarError() {
        val resultado = AuthValidator.validarRegistro(
            nombre = "Paula",
            apellido = "González",
            correo = "paula@gmail.com",
            telefono = "912345678",
            password = "123",
            confirmarPassword = "123"
        )

        assertEquals(
            "La contraseña debe tener al menos 8 caracteres.",
            resultado
        )
    }

    @Test
    fun validarRegistroConPasswordDistintasDebeRetornarError() {
        val resultado = AuthValidator.validarRegistro(
            nombre = "Paula",
            apellido = "González",
            correo = "paula@gmail.com",
            telefono = "912345678",
            password = "Password123",
            confirmarPassword = "Password456"
        )

        assertEquals(
            "Las contraseñas no coinciden.",
            resultado
        )
    }

    @Test
    fun validarRegistroCorrectoDebeRetornarNull() {
        val resultado = AuthValidator.validarRegistro(
            nombre = "Paula",
            apellido = "González",
            correo = "paula@gmail.com",
            telefono = "912345678",
            password = "Password123",
            confirmarPassword = "Password123"
        )

        assertNull(resultado)
    }
}