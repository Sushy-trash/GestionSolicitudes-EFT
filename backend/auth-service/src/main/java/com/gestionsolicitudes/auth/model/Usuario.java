package com.gestionsolicitudes.auth.model;

import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.index.Indexed;

@Data
@NoArgsConstructor
@Document(collection = "usuarios")
public class Usuario {

    @Id
    private String id;

    private String nombre;
    private String apellido;

    @Indexed(unique = true)
    private String correo;

    private String telefono;
    private String password;

    private Rol rol = Rol.CLIENTE;

    private boolean activo = true;

    // Recuperacion de password
    private String resetTokenHash;
    private Long resetTokenExpiracion;
}