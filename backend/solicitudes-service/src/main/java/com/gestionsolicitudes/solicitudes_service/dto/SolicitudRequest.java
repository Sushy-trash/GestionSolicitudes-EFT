package com.gestionsolicitudes.solicitudes_service.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record SolicitudRequest(

        @NotBlank
        @Size(min = 5, max = 100)
        String titulo,

        @NotBlank
        @Size(min = 10, max = 2000)
        String descripcion,

        @NotBlank
        String categoriaId,

        @NotBlank
        String servicioId

) {
}