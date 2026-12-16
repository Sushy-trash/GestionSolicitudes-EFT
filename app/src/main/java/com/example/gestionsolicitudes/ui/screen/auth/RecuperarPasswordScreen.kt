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
import androidx.compose.ui.unit.dp

@Composable
fun RecuperarPasswordScreen(
    onEnviarSolicitud: (String) -> Unit,
    onIrRestablecer: () -> Unit,
    onVolverLogin: () -> Unit,
    isLoading: Boolean = false,
    errorMessage: String? = null,
    successMessage: String? = null
) {

    var correo by rememberSaveable {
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
            text = "Recuperar contraseña",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Ingresa el correo electrónico asociado a tu cuenta.",
            style = MaterialTheme.typography.bodyLarge
        )

        Spacer(modifier = Modifier.height(24.dp))

        OutlinedTextField(
            value = correo,
            onValueChange = {
                correo = it
                validationError = null
            },
            label = {
                Text("Correo electrónico")
            },
            placeholder = {
                Text("ejemplo@correo.com")
            },
            singleLine = true,
            enabled = !isLoading,
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Email
            ),
            isError = validationError != null,
            supportingText = {
                validationError?.let {
                    Text(it)
                }
            },
            modifier = Modifier.fillMaxWidth()
        )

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

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Ingresa el código que aparece en la consola del servicio de autenticación para continuar.",
                style = MaterialTheme.typography.bodySmall
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = {
                val correoLimpio = correo.trim()

                validationError = when {
                    correoLimpio.isBlank() ->
                        "Debes ingresar tu correo electrónico."

                    !android.util.Patterns.EMAIL_ADDRESS
                        .matcher(correoLimpio)
                        .matches() ->
                        "Ingresa un correo electrónico válido."

                    else -> null
                }

                if (validationError == null) {
                    onEnviarSolicitud(correoLimpio)
                }
            },
            enabled = correo.isNotBlank() &&
                    !isLoading &&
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
                Text("Enviar solicitud")
            }
        }

        if (successMessage != null) {

            Spacer(modifier = Modifier.height(12.dp))

            Button(
                onClick = onIrRestablecer,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp)
            ) {
                Text("Ingresar código de recuperación")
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