package com.example.gestionsolicitudes.ui.screen.auth

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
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

@Composable
fun RestablecerPasswordScreen(
    onRestablecer: (String, String) -> Unit,
    onVolverLogin: () -> Unit,
    isLoading: Boolean = false,
    errorMessage: String? = null,
    successMessage: String? = null
) {

    var token by rememberSaveable {
        mutableStateOf("")
    }

    var nuevaPassword by rememberSaveable {
        mutableStateOf("")
    }

    var confirmarPassword by rememberSaveable {
        mutableStateOf("")
    }

    var validationError by rememberSaveable {
        mutableStateOf<String?>(null)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "Restablecer contraseña",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Ingresa el código de recuperación y tu nueva contraseña.",
            style = MaterialTheme.typography.bodyLarge
        )

        Spacer(modifier = Modifier.height(24.dp))

        OutlinedTextField(
            value = token,
            onValueChange = {
                token = it
                validationError = null
            },
            label = {
                Text("Código de recuperación")
            },
            singleLine = true,
            enabled = !isLoading && successMessage == null,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = nuevaPassword,
            onValueChange = {
                nuevaPassword = it
                validationError = null
            },
            label = {
                Text("Nueva contraseña")
            },
            singleLine = true,
            enabled = !isLoading && successMessage == null,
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
            label = {
                Text("Confirmar contraseña")
            },
            singleLine = true,
            enabled = !isLoading && successMessage == null,
            visualTransformation = PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Password
            ),
            modifier = Modifier.fillMaxWidth()
        )

        if (validationError != null) {
            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = validationError!!,
                color = MaterialTheme.colorScheme.error
            )
        }

        if (errorMessage != null) {
            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = errorMessage,
                color = MaterialTheme.colorScheme.error
            )
        }

        if (successMessage != null) {
            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = successMessage,
                color = MaterialTheme.colorScheme.primary
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {

                validationError = when {
                    token.isBlank() ->
                        "Debes ingresar el código de recuperación."

                    nuevaPassword.length < 8 ->
                        "La contraseña debe tener al menos 8 caracteres."

                    nuevaPassword.length > 64 ->
                        "La contraseña no puede superar los 64 caracteres."

                    confirmarPassword != nuevaPassword ->
                        "Las contraseñas no coinciden."

                    else -> null
                }

                if (validationError == null) {
                    onRestablecer(
                        token.trim(),
                        nuevaPassword
                    )
                }
            },
            enabled = !isLoading &&
                    successMessage == null,
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp)
        ) {

            if (isLoading) {
                CircularProgressIndicator(
                    modifier = Modifier.height(24.dp),
                    color = MaterialTheme.colorScheme.onPrimary,
                    strokeWidth = 2.dp
                )
            } else {
                Text("Restablecer contraseña")
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        TextButton(
            onClick = onVolverLogin,
            enabled = !isLoading
        ) {
            Text("Volver al inicio de sesión")
        }
    }
}