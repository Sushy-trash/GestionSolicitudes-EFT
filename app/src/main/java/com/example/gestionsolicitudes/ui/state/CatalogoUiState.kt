package com.example.gestionsolicitudes.ui.state

import com.example.gestionsolicitudes.model.Categoria
import com.example.gestionsolicitudes.model.Servicio

data class CatalogoUiState(
    val categorias: List<Categoria> = emptyList(),
    val servicios: List<Servicio> = emptyList(),
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val successMessage: String? = null
)