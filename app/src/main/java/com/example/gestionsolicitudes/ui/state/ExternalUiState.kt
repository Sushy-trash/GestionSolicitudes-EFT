package com.example.gestionsolicitudes.ui.state

import com.example.gestionsolicitudes.model.ExternalPost

data class ExternalUiState(
    val posts: List<ExternalPost> = emptyList(),
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)