package com.example.gestionsolicitudes.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.gestionsolicitudes.data.repository.AuthRepository
import com.example.gestionsolicitudes.ui.state.AuthUiState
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
    val uiState: StateFlow<AuthUiState> = _uiState.asStateFlow()

    // INICIAR SESIÓN
    fun login(correo: String, password: String) {
        viewModelScope.launch {
            _uiState.value = AuthUiState(isLoading = true)

            try {
                val response = authRepository.login(correo, password)

                _uiState.value = AuthUiState(
                    isAuthenticated = true,
                    userId = response.usuario.id,
                    userName = "${response.usuario.nombre} ${response.usuario.apellido}",
                    userRole = response.usuario.rol
                )

            } catch (e: HttpException) {
                _uiState.value = AuthUiState(
                    errorMessage = when (e.code()) {
                        401 -> "Correo o contraseña incorrectos."
                        400 -> "Los datos ingresados no son válidos."
                        else -> "Error del servidor: ${e.code()}"
                    }
                )

            } catch (e: IOException) {
                _uiState.value = AuthUiState(
                    errorMessage = "No se pudo conectar con el servidor."
                )

            } catch (e: Exception) {
                _uiState.value = AuthUiState(
                    errorMessage = "Ocurrió un error inesperado."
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
                    correo = correo,
                    telefono = telefono,
                    password = password
                )

                _uiState.value = AuthUiState(
                    isAuthenticated = true,
                    userId = response.usuario.id,
                    userName = "${response.usuario.nombre} ${response.usuario.apellido}",
                    userRole = response.usuario.rol
                )

            } catch (e: HttpException) {
                _uiState.value = AuthUiState(
                    errorMessage = when (e.code()) {
                        400 -> "No fue posible registrar. Revisa los datos ingresados."
                        409 -> "Ya existe una cuenta con ese correo."
                        else -> "Error del servidor: ${e.code()}"
                    }
                )

            } catch (e: IOException) {
                _uiState.value = AuthUiState(
                    errorMessage = "No se pudo conectar con el servidor."
                )

            } catch (e: Exception) {
                _uiState.value = AuthUiState(
                    errorMessage = "Ocurrió un error inesperado."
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


    //CERRAR SESIÓN
    fun cerrarSesion() {
        viewModelScope.launch {
            authRepository.cerrarSesion()
            _uiState.value = AuthUiState()
        }
    }

    fun recuperarPassword(correo: String){
        viewModelScope.launch{
            _uiState.value =_uiState.value.copy(isPasswordResetLoading = true, passwordResetError = null, passwordResetSuccess = null)
            try{
                val mensaje = authRepository.recuperarPassword(correo)
                _uiState.value = _uiState.value.copy(isPasswordResetLoading = false, passwordResetSuccess = mensaje)
            } catch(e: Exception){
                _uiState.value = _uiState.value.copy(isPasswordResetLoading = false, passwordResetError = "No se pudo recuperar la contraseña.")
            }
        }
    }

    fun restablecerPassword(token: String, nuevaPassword: String){
        viewModelScope.launch{
            _uiState.value =_uiState.value.copy(isPasswordResetLoading = true, passwordResetError = null, passwordResetSuccess = null)
            try{
                val mensaje = authRepository.restablecerPassword(token, nuevaPassword)
                _uiState.value = _uiState.value.copy(isPasswordResetLoading = false, passwordResetSuccess = mensaje)
            } catch(e: Exception){
                _uiState.value = _uiState.value.copy(isPasswordResetLoading = false, passwordResetError = "No se pudo restablecer la contraseña.")
            }
        }
    }

    fun limpiarMensajesPassword(){
        _uiState.value = _uiState.value.copy(passwordResetError = null, passwordResetSuccess = null)
    }
}

