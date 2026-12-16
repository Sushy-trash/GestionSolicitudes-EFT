package com.example.gestionsolicitudes.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.gestionsolicitudes.data.repository.AuthRepository
import com.example.gestionsolicitudes.ui.state.AuthUiState
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import retrofit2.HttpException
import java.io.IOException

class AuthViewModel(
    private val authRepository: AuthRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(AuthUiState())

    val uiState: StateFlow<AuthUiState> =
        _uiState.asStateFlow()

    // INICIAR SESIÓN

    fun login(correo: String, password: String) {

        viewModelScope.launch {

            _uiState.value = AuthUiState(isLoading = true)

            try {

                val response = authRepository.login(
                    correo.trim(),
                    password
                )

                Log.d("AUTH_LOGIN", "Login completado correctamente")

                _uiState.value = AuthUiState(
                    isAuthenticated = true,
                    userId = response.usuario.id,
                    userName = "${response.usuario.nombre} ${response.usuario.apellido}",
                    userRole = response.usuario.rol
                )

            } catch (e: CancellationException) {

                throw e

            } catch (e: HttpException) {

                Log.e("AUTH_LOGIN", "Error HTTP: ${e.code()}", e)

                _uiState.value = AuthUiState(
                    errorMessage = when (e.code()) {
                        401 -> "Correo o contraseña incorrectos."
                        400 -> "Los datos ingresados no son válidos."
                        403 -> "Acceso denegado."
                        500 -> "Error interno del servidor."
                        else -> "Error del servidor: ${e.code()}"
                    }
                )

            } catch (e: IOException) {

                Log.e("AUTH_LOGIN", "Error durante el login", e)

                _uiState.value = AuthUiState(
                    errorMessage = "Error: ${e.javaClass.simpleName}"
                )

            } catch (e: Exception) {

                Log.e("AUTH_LOGIN", "Error inesperado durante el login", e)

                _uiState.value = AuthUiState(
                    errorMessage = "Error inesperado: ${e.javaClass.simpleName}"
                )
            }
        }
    }

    // REGISTRAR USUARIO

    fun registrar(
        nombre: String,
        apellido: String,
        correo: String,
        telefono: String,
        password: String
    ) {

        viewModelScope.launch {

            _uiState.value = AuthUiState(isLoading = true)

            try {

                val response = authRepository.registrar(
                    nombre = nombre,
                    apellido = apellido,
                    correo = correo.trim(),
                    telefono = telefono,
                    password = password
                )

                Log.d("AUTH_REGISTER", "Registro completado correctamente")

                _uiState.value = AuthUiState(
                    isAuthenticated = true,
                    userId = response.usuario.id,
                    userName = "${response.usuario.nombre} ${response.usuario.apellido}",
                    userRole = response.usuario.rol
                )

            } catch (e: CancellationException) {

                throw e

            } catch (e: HttpException) {

                Log.e("AUTH_REGISTER", "Error HTTP: ${e.code()}", e)

                _uiState.value = AuthUiState(
                    errorMessage = when (e.code()) {
                        400 -> "No fue posible registrar. Revisa los datos ingresados."
                        409 -> "Ya existe una cuenta con ese correo."
                        500 -> "Error interno del servidor."
                        else -> "Error del servidor: ${e.code()}"
                    }
                )

            } catch (e: IOException) {

                Log.e("AUTH_REGISTER", "Error durante el registro", e)

                _uiState.value = AuthUiState(
                    errorMessage = "Error: ${e.javaClass.simpleName}"
                )

            } catch (e: Exception) {

                Log.e("AUTH_REGISTER", "Error inesperado durante el registro", e)

                _uiState.value = AuthUiState(
                    errorMessage = "Error inesperado: ${e.javaClass.simpleName}"
                )
            }
        }
    }

    // LIMPIAR MENSAJES DE ERROR

    fun limpiarError() {

        _uiState.value = _uiState.value.copy(
            errorMessage = null
        )
    }

    // CERRAR SESIÓN

    fun cerrarSesion() {

        viewModelScope.launch {

            authRepository.cerrarSesion()

            _uiState.value = AuthUiState()
        }
    }
}