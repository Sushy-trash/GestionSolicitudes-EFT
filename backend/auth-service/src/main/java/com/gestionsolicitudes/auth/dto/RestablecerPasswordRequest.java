package com.gestionsolicitudes.auth.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record RestablecerPasswordRequest(

        @NotBlank(message = "El token es obligatorio")
        String token,

        @NotBlank(message = "La password es obligatoria")
        @Size(
                min = 8,
                max = 64,
                message = "La password debe tener entre 8 y 64 caracteres"
        )
        String nuevaPassword

) {}