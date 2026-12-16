package com.example.gestionsolicitudes.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.gestionsolicitudes.data.repository.EvidenciaRepository
import com.example.gestionsolicitudes.ui.state.EvidenciaUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import okhttp3.MultipartBody
import okhttp3.RequestBody

class EvidenciaViewModel(
    private val repository: EvidenciaRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(EvidenciaUiState())
    val uiState: StateFlow<EvidenciaUiState> = _uiState.asStateFlow()

    fun cargarEvidencias(solicitudId: String) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(
                isLoading = true,
                errorMessage = null
            )

            try {
                val evidencias = repository.listar(solicitudId)

                _uiState.value = _uiState.value.copy(
                    evidencias = evidencias,
                    isLoading = false
                )
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    errorMessage = e.message
                        ?: "No se pudieron cargar las evidencias."
                )
            }
        }
    }

    fun registrarEvidencia(
        solicitudId: String,
        archivo: MultipartBody.Part,
        descripcion: RequestBody
    ) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(
                isUploading = true,
                errorMessage = null,
                successMessage = null
            )

            try {
                repository.registrar(
                    solicitudId,
                    archivo,
                    descripcion
                )

                val evidencias = repository.listar(solicitudId)

                _uiState.value = _uiState.value.copy(
                    evidencias = evidencias,
                    isUploading = false,
                    successMessage = "Evidencia registrada correctamente."
                )
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isUploading = false,
                    errorMessage = e.message
                        ?: "No se pudo registrar la evidencia."
                )
            }
        }
    }

    fun obtenerEvidencia(
        solicitudId: String,
        evidenciaId: String
    ) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(
                isLoading = true,
                errorMessage = null
            )

            try {
                val evidencia = repository.obtenerPorId(
                    solicitudId,
                    evidenciaId
                )

                _uiState.value = _uiState.value.copy(
                    evidenciaSeleccionada = evidencia,
                    isLoading = false
                )
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    errorMessage = e.message
                        ?: "No se pudo obtener la evidencia."
                )
            }
        }
    }

    fun limpiarMensajes() {
        _uiState.value = _uiState.value.copy(
            errorMessage = null,
            successMessage = null
        )
    }
}