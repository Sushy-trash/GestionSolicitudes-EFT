package com.gestionsolicitudes.solicitudes_service.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import com.gestionsolicitudes.solicitudes_service.model.EstadoSolicitud;

public record ActualizarEstadoRequest(

        @NotNull
        EstadoSolicitud estado,

        @Size(max = 2000)
        String comentario

) {
}