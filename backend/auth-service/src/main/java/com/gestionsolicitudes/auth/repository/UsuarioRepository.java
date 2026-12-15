package com.gestionsolicitudes.auth.repository;

import com.gestionsolicitudes.auth.model.Usuario;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.List;
import com.gestionsolicitudes.auth.model.Rol;

import java.util.Optional;

public interface UsuarioRepository
        extends MongoRepository<Usuario, String> {
    List<Usuario> findByRolAndActivoTrue(Rol rol);

    Optional<Usuario> findByCorreo(String correo);

    boolean existsByCorreo(String correo);
}