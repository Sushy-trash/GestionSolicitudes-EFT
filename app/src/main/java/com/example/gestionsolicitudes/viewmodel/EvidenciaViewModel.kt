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
import android.content.Context
import android.net.Uri
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.RequestBody.Companion.toRequestBody
import java.io.IOException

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

    fun registrarEvidenciaDesdeUri(
        context: Context,
        solicitudId: String,
        uri: Uri,
        descripcion: String
    ) {
        viewModelScope.launch {

            _uiState.value = _uiState.value.copy(
                isUploading = true,
                errorMessage = null,
                successMessage = null
            )

            try {

                val mimeType = context.contentResolver.getType(uri)
                    ?: "image/jpeg"

                val bytes = context.contentResolver
                    .openInputStream(uri)
                    ?.use { it.readBytes() }
                    ?: throw IOException("No se pudo leer la imagen.")

                val nombreArchivo = "evidencia_${System.currentTimeMillis()}.jpg"

                val requestBody = bytes.toRequestBody(
                    mimeType.toMediaTypeOrNull()
                )

                val archivoPart = MultipartBody.Part.createFormData(
                    "archivo",
                    nombreArchivo,
                    requestBody
                )

                val descripcionBody = descripcion.toRequestBody(
                    "text/plain".toMediaTypeOrNull()
                )

                repository.registrar(
                    solicitudId = solicitudId,
                    archivo = archivoPart,
                    descripcion = descripcionBody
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
}