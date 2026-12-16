package com.example.gestionsolicitudes.ui.state

import com.example.gestionsolicitudes.model.Solicitud

data class SolicitudUiState(
    val solicitudes: List<Solicitud> = emptyList(),
    val solicitudSeleccionada: Solicitud? = null,
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val successMessage: String? = null
)