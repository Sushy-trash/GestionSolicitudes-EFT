package com.gestionsolicitudes.auth.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record RegisterRequest(

        @NotBlank
        String nombre,

        @NotBlank
        String apellido,

        @NotBlank
        @Email
        String correo,

        @NotBlank
        String telefono,

        @NotBlank
        @Size(min = 8, max = 64)
        String password

) {}