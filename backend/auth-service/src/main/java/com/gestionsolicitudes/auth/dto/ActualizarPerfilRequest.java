package com.gestionsolicitudes.auth.dto;

import jakarta.validation.constraints.NotBlank;

public record ActualizarPerfilRequest(

        @NotBlank
        String nombre,

        @NotBlank
        String apellido,

        @NotBlank
        String telefono

) {}