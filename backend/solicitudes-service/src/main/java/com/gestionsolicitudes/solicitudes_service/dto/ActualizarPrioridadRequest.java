package com.gestionsolicitudes.solicitudes_service.dto;

import jakarta.validation.constraints.NotNull;

import com.gestionsolicitudes.solicitudes_service.model.Prioridad;

public record ActualizarPrioridadRequest(

        @NotNull
        Prioridad prioridad

) {
}