package com.example.gestionsolicitudes.ui.screen.auth

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import com.example.gestionsolicitudes.ui.state.AuthUiState
import com.example.gestionsolicitudes.validation.AuthValidator

@Composable
fun RegisterScreen(
    uiState: AuthUiState,
    onRegister: (String, String, String, String, String) -> Unit,
    onBackToLogin: () -> Unit
) {

    var nombre by rememberSaveable { mutableStateOf("") }
    var apellido by rememberSaveable { mutableStateOf("") }
    var correo by rememberSaveable { mutableStateOf("") }
    var telefono by rememberSaveable { mutableStateOf("") }
    var password by rememberSaveable { mutableStateOf("") }
    var confirmarPassword by rememberSaveable { mutableStateOf("") }

    var validationError by rememberSaveable {
        mutableStateOf<String?>(null)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "Crear cuenta",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Completa tus datos para registrarte",
            style = MaterialTheme.typography.bodyLarge
        )

        Spacer(modifier = Modifier.height(28.dp))

        OutlinedTextField(
            value = nombre,
            onValueChange = {
                nombre = it
                validationError = null
            },
            label = { Text("Nombre") },
            isError = validationError == "Debes ingresar tu nombre.",
            supportingText = {
                if (validationError == "Debes ingresar tu nombre.") {
                    Text(validationError!!)
                }
            },
            singleLine = true,
            enabled = !uiState.isLoading,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = apellido,
            onValueChange = {
                apellido = it
                validationError = null
            },
            label = { Text("Apellido") },
            isError = validationError == "Debes ingresar tu apellido.",
            supportingText = {
                if (validationError == "Debes ingresar tu apellido.") {
                    Text(validationError!!)
                }
            },
            singleLine = true,
            enabled = !uiState.isLoading,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = correo,
            onValueChange = {
                correo = it
                validationError = null
            },
            label = { Text("Correo electrónico") },
            isError = validationError != null &&
                    validationError!!.contains("correo", ignoreCase = true),
            supportingText = {
                if (
                    validationError != null &&
                    validationError!!.contains("correo", ignoreCase = true)
                ) {
                    Text(validationError!!)
                }
            },
            singleLine = true,
            enabled = !uiState.isLoading,
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Email
            ),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = telefono,
            onValueChange = {
                telefono = it
                validationError = null
            },
            label = { Text("Teléfono") },
            isError = validationError == "Debes ingresar tu teléfono.",
            supportingText = {
                if (validationError == "Debes ingresar tu teléfono.") {
                    Text(validationError!!)
                }
            },
            singleLine = true,
            enabled = !uiState.isLoading,
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Phone
            ),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = password,
            onValueChange = {
                password = it
                validationError = null
            },
            label = { Text("Contraseña") },
            isError = validationError != null &&
                    validationError!!.contains("contraseña", ignoreCase = true) &&
                    !validationError!!.contains("coinciden", ignoreCase = true),
            supportingText = {
                if (
                    validationError != null &&
                    validationError!!.contains("contraseña", ignoreCase = true) &&
                    !validationError!!.contains("coinciden", ignoreCase = true)
                ) {
                    Text(validationError!!)
                }
            },
            singleLine = true,
            enabled = !uiState.isLoading,
            visualTransformation = PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Password
            ),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = confirmarPassword,
            onValueChange = {
                confirmarPassword = it
                validationError = null
            },
            label = { Text("Confirmar contraseña") },
            isError = validationError != null &&
                    validationError!!.contains("coinciden", ignoreCase = true),
            supportingText = {
                if (
                    validationError != null &&
                    validationError!!.contains("coinciden", ignoreCase = true)
                ) {
                    Text(validationError!!)
                }
            },
            singleLine = true,
            enabled = !uiState.isLoading,
            visualTransformation = PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Password
            ),
            modifier = Modifier.fillMaxWidth()
        )

        val error = validationError ?: uiState.errorMessage

        if (error != null) {
            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = error,
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodyMedium
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {
                validationError = AuthValidator.validarRegistro(
                    nombre = nombre,
                    apellido = apellido,
                    correo = correo,
                    telefono = telefono,
                    password = password,
                    confirmarPassword = confirmarPassword
                )

                if (validationError == null) {
                    onRegister(
                        nombre.trim(),
                        apellido.trim(),
                        correo.trim(),
                        telefono.trim(),
                        password
                    )
                }
            },
            enabled = !uiState.isLoading,
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp)
        ) {

            if (uiState.isLoading) {
                CircularProgressIndicator(
                    modifier = Modifier.height(24.dp),
                    color = MaterialTheme.colorScheme.onPrimary,
                    strokeWidth = 2.dp
                )
            } else {
                Text("Registrarme")
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        TextButton(
            onClick = onBackToLogin,
            enabled = !uiState.isLoading
        ) {
            Text("Ya tengo una cuenta")
        }
    }
}