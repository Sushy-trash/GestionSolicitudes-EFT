package com.example.gestionsolicitudes

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import com.example.gestionsolicitudes.ui.screen.auth.LoginScreen
import com.example.gestionsolicitudes.ui.state.AuthUiState
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test

class LoginInstrumentedTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun login_debeMostrarCamposYPermitirIrARecuperacion() {

        var recuperacionSolicitada = false

        composeTestRule.setContent {
            LoginScreen(
                uiState = AuthUiState(),
                onLogin = { _, _ -> },
                onRegister = {},
                onRecoverPassword = {
                    recuperacionSolicitada = true
                }
            )
        }

        composeTestRule
            .onNodeWithText("Gestión de Solicitudes")
            .assertIsDisplayed()

        composeTestRule
            .onNodeWithText("Correo electrónico")
            .assertIsDisplayed()

        composeTestRule
            .onNodeWithText("Contraseña")
            .assertIsDisplayed()

        composeTestRule
            .onNodeWithText("¿Olvidaste tu contraseña?")
            .performClick()

        assertTrue(recuperacionSolicitada)
    }
}