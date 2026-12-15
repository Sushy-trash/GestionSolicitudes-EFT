package com.gestionsolicitudes.solicitudes_service.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record RegistrarAvanceRequest(

        @NotBlank
        @Size(min = 5, max = 2000)
        String comentario

) {
}