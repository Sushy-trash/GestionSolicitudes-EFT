package com.example.gestionsolicitudes.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.gestionsolicitudes.data.repository.ExternalRepository
import com.example.gestionsolicitudes.ui.state.ExternalUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ExternalViewModel(
    private val repository: ExternalRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(ExternalUiState())
    val uiState: StateFlow<ExternalUiState> = _uiState.asStateFlow()

    fun cargarPosts() {
        viewModelScope.launch {

            _uiState.value = _uiState.value.copy(
                isLoading = true,
                errorMessage = null
            )

            try {
                val posts = repository.obtenerPosts()

                _uiState.value = _uiState.value.copy(
                    posts = posts,
                    isLoading = false,
                    errorMessage = null
                )

            } catch (e: Exception) {

                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    errorMessage = e.message
                        ?: "No se pudieron cargar las publicaciones."
                )
            }
        }
    }
}

/**
 * Factory para crear el ExternalViewModel
 * con su repositorio correspondiente.
 */
class ExternalViewModelFactory(
    private val repository: ExternalRepository
) : androidx.lifecycle.ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(ExternalViewModel::class.java)) {
            return ExternalViewModel(repository) as T
        }

        throw IllegalArgumentException(
            "ViewModel desconocido: ${modelClass.name}"
        )
    }
}