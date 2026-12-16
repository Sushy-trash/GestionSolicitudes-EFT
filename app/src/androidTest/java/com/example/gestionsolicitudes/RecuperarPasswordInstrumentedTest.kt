package com.example.gestionsolicitudes

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import androidx.compose.ui.test.performTextClearance
import com.example.gestionsolicitudes.ui.screen.auth.RecuperarPasswordScreen
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test

class RecuperarPasswordInstrumentedTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun recuperarPassword_debeValidarCorreoAntesDeEnviar() {

        var correoEnviado = ""
        composeTestRule.setContent {
            RecuperarPasswordScreen(
                onEnviarSolicitud = { correo ->
                    correoEnviado = correo
                },
                onIrRestablecer = { },
                onVolverLogin = { }
            )
        }

        composeTestRule
            .onNodeWithText("Recuperar contraseña")
            .assertIsDisplayed()

        // Ingresar un correo inválido
        composeTestRule
            .onNodeWithText("Correo electrónico")
            .performTextInput("correoIncorrecto")

        composeTestRule
            .onNodeWithText("Enviar solicitud")
            .performClick()

        composeTestRule
            .onNodeWithText("Ingresa un correo electrónico válido.")
            .assertIsDisplayed()

        assertEquals("", correoEnviado)

        // Corregir el correo
        composeTestRule
            .onNodeWithText("Correo electrónico")
            .performTextClearance()

        composeTestRule
            .onNodeWithText("Correo electrónico")
            .performTextInput("usuario@gmail.com")

        composeTestRule
            .onNodeWithText("Enviar solicitud")
            .performClick()

        assertEquals("usuario@gmail.com", correoEnviado)
    }
}