package com.example.gestionsolicitudes.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.gestionsolicitudes.data.repository.SolicitudRepository
import com.example.gestionsolicitudes.model.EstadoSolicitud
import com.example.gestionsolicitudes.model.Historial
import com.example.gestionsolicitudes.model.Prioridad
import com.example.gestionsolicitudes.model.Solicitud
import com.example.gestionsolicitudes.ui.state.SolicitudUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class SolicitudViewModel(
    private val repository: SolicitudRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(SolicitudUiState())
    val uiState: StateFlow<SolicitudUiState> = _uiState.asStateFlow()


    // CARGAR SOLICITUDES
    fun cargarSolicitudes() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(
                isLoading = true,
                errorMessage = null
            )

            try {
                val solicitudes = repository.listarSolicitudes()

                _uiState.value = _uiState.value.copy(
                    solicitudes = solicitudes,
                    isLoading = false
                )

            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    errorMessage = e.message
                        ?: "No se pudieron cargar las solicitudes."
                )
            }
        }
    }


    // OBTENER SOLICITUD POR ID
    fun obtenerSolicitud(id: String) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(
                isLoading = true,
                errorMessage = null
            )

            try {
                val solicitud = repository.obtenerSolicitud(id)

                _uiState.value = _uiState.value.copy(
                    solicitudSeleccionada = solicitud,
                    isLoading = false
                )

            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    errorMessage = e.message
                        ?: "No se pudo obtener la solicitud."
                )
            }
        }
    }


    // BUSCAR POR CÓDIGO

    fun buscarPorCodigo(codigo: String) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(
                isLoading = true,
                errorMessage = null
            )

            try {
                val solicitud =
                    repository.obtenerSolicitudPorCodigo(codigo)

                _uiState.value = _uiState.value.copy(
                    solicitudSeleccionada = solicitud,
                    isLoading = false
                )

            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    errorMessage = e.message
                        ?: "No se encontró la solicitud."
                )
            }
        }
    }


    // CREAR SOLICITUD
    fun crearSolicitud(
        titulo: String,
        descripcion: String,
        categoriaId: String,
        servicioId: String
    ) {
        ejecutarOperacion("Solicitud creada correctamente.") {
            val solicitud = repository.crearSolicitud(
                titulo,
                descripcion,
                categoriaId,
                servicioId
            )

            _uiState.value = _uiState.value.copy(
                solicitudes = _uiState.value.solicitudes + solicitud,
                solicitudSeleccionada = solicitud
            )
        }
    }


    // ASIGNAR TÉCNICO

    fun asignarTecnico(
        id: String,
        tecnicoId: String
    ) {
        ejecutarOperacion("Técnico asignado correctamente.") {
            val solicitud = repository.asignarTecnico(id, tecnicoId)
            actualizarSolicitudEnEstado(solicitud)
        }
    }


    // ACTUALIZAR PRIORIDAD

    fun actualizarPrioridad(
        id: String,
        prioridad: Prioridad
    ) {
        ejecutarOperacion("Prioridad actualizada correctamente.") {
            val solicitud = repository.actualizarPrioridad(
                id,
                prioridad
            )

            actualizarSolicitudEnEstado(solicitud)
        }
    }


    // ACTUALIZAR ESTADO
    fun actualizarEstado(
        id: String,
        estado: EstadoSolicitud,
        comentario: String? = null
    ) {
        ejecutarOperacion("Estado actualizado correctamente.") {

            val solicitud = repository.actualizarEstado(
                id,
                estado,
                comentario
            )

            // Actualizar la solicitud seleccionada
            actualizarSolicitudEnEstado(solicitud)

            // Consultar nuevamente el historial
            val historialActualizado = repository.listarHistorial(id)

            _uiState.value = _uiState.value.copy(
                historial = historialActualizado
            )
        }
    }

    // REGISTRAR AVANCE

    // REGISTRAR AVANCE DEL TÉCNICO

    fun registrarAvance(
        id: String,
        comentario: String,
        nuevoEstado: EstadoSolicitud
    ) {
        ejecutarOperacion("Avance registrado correctamente.") {

            val solicitudActual = repository.obtenerSolicitud(id)

            val solicitudActualizada = when {
                // Primera acción del técnico: comenzar el trabajo.
                solicitudActual.estado == EstadoSolicitud.ASIGNADA &&
                        nuevoEstado == EstadoSolicitud.EN_PROCESO -> {

                    repository.actualizarEstado(
                        id = id,
                        estado = nuevoEstado,
                        comentario = comentario
                    )
                }

                // El técnico termina el trabajo.
                solicitudActual.estado == EstadoSolicitud.EN_PROCESO &&
                        nuevoEstado == EstadoSolicitud.RESUELTA -> {

                    repository.actualizarEstado(
                        id = id,
                        estado = nuevoEstado,
                        comentario = comentario
                    )
                }

                // El técnico registra un avance sin cambiar el estado.
                solicitudActual.estado == EstadoSolicitud.EN_PROCESO &&
                        nuevoEstado == EstadoSolicitud.EN_PROCESO -> {

                    repository.registrarAvance(
                        id = id,
                        comentario = comentario
                    )
                }

                else -> {
                    throw IllegalStateException(
                        "La transición de estado seleccionada no está permitida."
                    )
                }
            }

            actualizarSolicitudEnEstado(solicitudActualizada)

            val historialActualizado = repository.listarHistorial(id)

            _uiState.value = _uiState.value.copy(
                historial = historialActualizado
            )
        }
    }

    // CARGAR HISTORIAL DE UNA SOLICITUD
    fun cargarHistorial(solicitudId: String) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(
                isLoading = true,
                errorMessage = null,
                historial = emptyList()
            )

            try {
                val historial = repository.listarHistorial(solicitudId)

                _uiState.value = _uiState.value.copy(
                    historial = historial,
                    isLoading = false
                )

            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    errorMessage = e.message
                        ?: "No se pudo cargar el historial."
                )
            }
        }
    }

    // ACTUALIZAR SOLICITUD EN EL ESTADO
    private fun actualizarSolicitudEnEstado(
        solicitud: Solicitud
    ) {
        val solicitudesActualizadas =
            _uiState.value.solicitudes.map {
                if (it.id == solicitud.id) solicitud else it
            }

        _uiState.value = _uiState.value.copy(
            solicitudes = solicitudesActualizadas,
            solicitudSeleccionada = solicitud
        )
    }

    // EJECUTAR OPERACIONES
    private fun ejecutarOperacion(
        mensajeExito: String,
        operacion: suspend () -> Unit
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

    // LIMPIAR SOLICITUD SELECCIONADA
    fun limpiarSolicitudSeleccionada() {
        _uiState.value = _uiState.value.copy(
            solicitudSeleccionada = null,
            historial = emptyList()
        )
    }
}