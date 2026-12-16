package com.example.gestionsolicitudes

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import androidx.compose.ui.test.performTextClearance
import com.example.gestionsolicitudes.ui.screen.auth.RestablecerPasswordScreen
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test

class RestablecerPasswordInstrumentedTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun restablecerPassword_debeValidarYEnviarDatosCorrectamente() {

        var tokenEnviado = ""
        var passwordEnviada = ""

        composeTestRule.setContent {
            RestablecerPasswordScreen(
                onRestablecer = { token, password ->
                    tokenEnviado = token
                    passwordEnviada = password
                },
                onVolverLogin = {}
            )
        }

        composeTestRule
            .onNodeWithText("Restablecer contraseña")
            .assertIsDisplayed()

        // Ingresar código
        composeTestRule
            .onNodeWithText("Código de recuperación")
            .performTextInput("CODIGO123")

        // Ingresar contraseña
        composeTestRule
            .onNodeWithText("Nueva contraseña")
            .performTextInput("Password123")

        // Confirmar con una contraseña diferente
        composeTestRule
            .onNodeWithText("Confirmar contraseña")
            .performTextInput("Password456")

        composeTestRule
            .onNodeWithText("Restablecer contraseña")
            .performClick()

        composeTestRule
            .onNodeWithText("Las contraseñas no coinciden.")
            .assertIsDisplayed()

        assertEquals("", tokenEnviado)
        assertEquals("", passwordEnviada)

        // Corregir confirmación
        composeTestRule
            .onNodeWithText("Confirmar contraseña")
            .performTextClearance()

        composeTestRule
            .onNodeWithText("Confirmar contraseña")
            .performTextInput("Password123")

        composeTestRule
            .onNodeWithText("Restablecer contraseña")
            .performClick()

        assertEquals("CODIGO123", tokenEnviado)
        assertEquals("Password123", passwordEnviada)
    }
}