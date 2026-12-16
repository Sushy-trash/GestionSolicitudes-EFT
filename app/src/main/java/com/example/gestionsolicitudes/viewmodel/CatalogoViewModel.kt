package com.example.gestionsolicitudes.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.gestionsolicitudes.data.repository.CatalogoRepository
import com.example.gestionsolicitudes.ui.state.CatalogoUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class CatalogoViewModel(
    private val repository: CatalogoRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(CatalogoUiState())
    val uiState: StateFlow<CatalogoUiState> = _uiState.asStateFlow()

    // CARGAR CATÁLOGOS

    fun cargarCatalogos(incluirInactivos: Boolean = false) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(
                isLoading = true,
                errorMessage = null
            )

            try {
                val categorias = if (incluirInactivos) {
                    repository.listarTodasLasCategorias()
                } else {
                    repository.listarCategorias()
                }

                val servicios = if (incluirInactivos) {
                    repository.listarTodosLosServicios()
                } else {
                    repository.listarServicios()
                }

                _uiState.value = _uiState.value.copy(
                    categorias = categorias,
                    servicios = servicios,
                    isLoading = false
                )

            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    errorMessage = e.message
                        ?: "No se pudieron cargar los catálogos."
                )
            }
        }
    }

    // CREAR CATEGORÍA

    fun crearCategoria(nombre: String, descripcion: String) {
        ejecutarOperacion("Categoría creada correctamente.") {
            repository.crearCategoria(nombre, descripcion)
        }
    }

    // ACTUALIZAR CATEGORÍA

    fun actualizarCategoria(
        id: String,
        nombre: String,
        descripcion: String
    ) {
        ejecutarOperacion("Categoría actualizada correctamente.") {
            repository.actualizarCategoria(id, nombre, descripcion)
        }
    }

    // DESACTIVAR CATEGORÍA

    fun eliminarCategoria(id: String) {
        ejecutarOperacion("Categoría desactivada correctamente.") {
            repository.eliminarCategoria(id)
        }
    }

    // ACTIVAR CATEGORÍA

    fun activarCategoria(id: String) {
        ejecutarOperacion("Categoría activada correctamente.") {
            repository.activarCategoria(id)
        }
    }

    // CREAR SERVICIO

    fun crearServicio(nombre: String, descripcion: String) {
        ejecutarOperacion("Servicio creado correctamente.") {
            repository.crearServicio(nombre, descripcion)
        }
    }

    // ACTUALIZAR SERVICIO

    fun actualizarServicio(
        id: String,
        nombre: String,
        descripcion: String
    ) {
        ejecutarOperacion("Servicio actualizado correctamente.") {
            repository.actualizarServicio(id, nombre, descripcion)
        }
    }

    // DESACTIVAR SERVICIO

    fun eliminarServicio(id: String) {
        ejecutarOperacion("Servicio desactivado correctamente.") {
            repository.eliminarServicio(id)
        }
    }

    // ACTIVAR SERVICIO

    fun activarServicio(id: String) {
        ejecutarOperacion("Servicio activado correctamente.") {
            repository.activarServicio(id)
        }
    }

    // EJECUTAR OPERACIONES

    private fun ejecutarOperacion(
        mensajeExito: String,
        operacion: suspend () -> Any?
    ) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(
                isLoading = true,
                errorMessage = null,
                successMessage = null
            )

            try {
                operacion()

                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    successMessage = mensajeExito
                )

                cargarCatalogos(incluirInactivos = true)

            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    errorMessage = e.message
                        ?: "No se pudo completar la operación."
                )
            }
        }
    }

    // LIMPIAR MENSAJES

    fun limpiarMensajes() {
        _uiState.value = _uiState.value.copy(
            errorMessage = null,
            successMessage = null
        )
    }
}