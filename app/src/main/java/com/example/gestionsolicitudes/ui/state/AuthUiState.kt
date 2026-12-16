package com.example.gestionsolicitudes.ui.state

data class AuthUiState(
    val isLoading: Boolean = false,
    val isAuthenticated: Boolean = false,
    val errorMessage: String? = null,
    val userId: String? = null,
    val userName: String? = null,
    val userRole: String? = null,

    // Recuperación de contraseña
    val isPasswordResetLoading: Boolean = false,
    val passwordResetError: String? = null,
    val passwordResetSuccess: String? = null
)