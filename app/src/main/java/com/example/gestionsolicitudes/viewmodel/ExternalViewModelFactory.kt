package com.example.gestionsolicitudes.viewmodel

import androidx.lifecycle.ViewModel
import com.example.gestionsolicitudes.data.repository.ExternalRepository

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