package com.gestionsolicitudes.solicitudes_service.dto;

import jakarta.validation.constraints.NotBlank;

public record AsignarTecnicoRequest(

        @NotBlank
        String tecnicoId

) {
}