package com.example.gestionsolicitudes.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope

import com.example.gestionsolicitudes.data.repository.UsuarioRepository
import com.example.gestionsolicitudes.model.Rol
import com.example.gestionsolicitudes.ui.state.UsuarioUiState

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class UsuarioViewModel(
    private val repository: UsuarioRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(UsuarioUiState())

    val uiState: StateFlow<UsuarioUiState> =
        _uiState.asStateFlow()

    // LISTAR TODOS LOS USUARIOS

    fun cargarUsuarios() {

        viewModelScope.launch {

            _uiState.value = _uiState.value.copy(
                isLoading = true,
                errorMessage = null,
                successMessage = null
            )

            try {

                val usuarios = repository.listarUsuarios()

                _uiState.value = _uiState.value.copy(
                    usuarios = usuarios,
                    isLoading = false
                )

            } catch (e: Exception) {

                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    errorMessage = e.message
                        ?: "No se pudieron cargar los usuarios."
                )
            }
        }
    }

    // CARGAR UN USUARIO

    fun cargarUsuario(id: String) {

        viewModelScope.launch {

            _uiState.value = _uiState.value.copy(
                isLoading = true,
                errorMessage = null,
                successMessage = null
            )

            try {

                val usuario = repository.obtenerUsuario(id)

                _uiState.value = _uiState.value.copy(
                    usuario = usuario,
                    isLoading = false
                )

            } catch (e: Exception) {

                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    errorMessage = e.message
                        ?: "No se pudo obtener el usuario."
                )
            }
        }
    }

    // CAMBIAR ROL

    fun cambiarRol(
        id: String,
        rol: Rol
    ) {

        viewModelScope.launch {

            _uiState.value = _uiState.value.copy(
                isLoading = true,
                errorMessage = null,
                successMessage = null
            )

            try {

                val actualizado = repository.cambiarRol(id, rol)

                val usuariosActualizados =
                    _uiState.value.usuarios.map { usuario ->
                        if (usuario.id == actualizado.id) {
                            actualizado
                        } else {
                            usuario
                        }
                    }

                val tecnicosActualizados =
                    _uiState.value.tecnicos.map { tecnico ->
                        if (tecnico.id == actualizado.id) {
                            actualizado
                        } else {
                            tecnico
                        }
                    }

                _uiState.value = _uiState.value.copy(
                    usuarios = usuariosActualizados,
                    tecnicos = tecnicosActualizados,
                    usuario = actualizado,
                    isLoading = false,
                    successMessage = "Rol actualizado correctamente."
                )

            } catch (e: Exception) {

                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    errorMessage = e.message
                        ?: "No se pudo cambiar el rol."
                )
            }
        }
    }

    // CARGAR TÉCNICOS

    fun cargarTecnicos() {

        viewModelScope.launch {

            _uiState.value = _uiState.value.copy(
                isLoading = true,
                errorMessage = null,
                successMessage = null
            )

            try {

                val tecnicos = repository.listarTecnicos()

                _uiState.value = _uiState.value.copy(
                    tecnicos = tecnicos,
                    isLoading = false
                )

            } catch (e: Exception) {

                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    errorMessage = e.message
                        ?: "No se pudieron cargar los técnicos."
                )
            }
        }
    }

    // CARGAR PERFIL

    fun cargarPerfil() {

        viewModelScope.launch {

            _uiState.value = _uiState.value.copy(
                isLoading = true,
                errorMessage = null,
                successMessage = null
            )

            try {

                val usuario = repository.obtenerPerfil()

                _uiState.value = _uiState.value.copy(
                    usuario = usuario,
                    isLoading = false
                )

            } catch (e: Exception) {

                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    errorMessage = e.message
                        ?: "No se pudo cargar el perfil."
                )
            }
        }
    }

    // ACTUALIZAR PERFIL

    fun actualizarPerfil(
        nombre: String,
        apellido: String,
        telefono: String
    ) {

        if (
            nombre.isBlank() ||
            apellido.isBlank() ||
            telefono.isBlank()
        ) {
            _uiState.value = _uiState.value.copy(
                errorMessage = "Todos los campos son obligatorios.",
                successMessage = null
            )
            return
        }

        viewModelScope.launch {

            _uiState.value = _uiState.value.copy(
                isLoading = true,
                errorMessage = null,
                successMessage = null
            )

            try {

                val actualizado = repository.actualizarPerfil(
                    nombre.trim(),
                    apellido.trim(),
                    telefono.trim()
                )

                _uiState.value = _uiState.value.copy(
                    usuario = actualizado,
                    isLoading = false,
                    successMessage = "Perfil actualizado correctamente."
                )

            } catch (e: Exception) {

                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    errorMessage = e.message
                        ?: "No se pudo actualizar el perfil."
                )
            }
        }
    }

    // LIMPIAR MENSAJES

    fun limpiarMensajes() {

        _uiState.value = _uiState.value.copy(
            errorMessage = null,
            successMessage = null
        )
    }
}