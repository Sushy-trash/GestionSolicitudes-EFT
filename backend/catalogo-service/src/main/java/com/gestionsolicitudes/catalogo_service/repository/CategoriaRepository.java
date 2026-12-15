package com.gestionsolicitudes.catalogo_service.repository;

import com.gestionsolicitudes.catalogo_service.model.Categoria;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface CategoriaRepository
        extends MongoRepository<Categoria, String> {

    List<Categoria> findByActivoTrue();

    boolean existsByNombreIgnoreCase(String nombre);
}