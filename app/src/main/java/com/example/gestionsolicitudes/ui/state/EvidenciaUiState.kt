package com.example.gestionsolicitudes.ui.state

import com.example.gestionsolicitudes.model.Evidencia

data class EvidenciaUiState(
    val evidencias: List<Evidencia> = emptyList(),
    val evidenciaSeleccionada: Evidencia? = null,
    val isLoading: Boolean = false,
    val isUploading: Boolean = false,
    val errorMessage: String? = null,
    val successMessage: String? = null
)