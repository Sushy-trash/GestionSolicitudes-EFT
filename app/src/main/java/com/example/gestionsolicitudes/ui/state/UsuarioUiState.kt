package com.example.gestionsolicitudes.ui.state

import com.example.gestionsolicitudes.model.Usuario

data class UsuarioUiState(

    val usuarios: List<Usuario> = emptyList(),

    val tecnicos: List<Usuario> = emptyList(),

    val usuario: Usuario? = null,

    val isLoading: Boolean = false,

    val errorMessage: String? = null,

    val successMessage: String? = null
)