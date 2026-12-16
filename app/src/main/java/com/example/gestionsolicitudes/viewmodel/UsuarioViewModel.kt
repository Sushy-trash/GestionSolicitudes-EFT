package com.example.gestionsolicitudes.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope

import com.example.gestionsolicitudes.data.repository.UsuarioRepository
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


    // LIMPIAR MENSAJES

    fun limpiarMensajes() {

        _uiState.value = _uiState.value.copy(
            errorMessage = null,
            successMessage = null
        )
    }
}