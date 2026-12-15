package com.gestionsolicitudes.catalogo_service.repository;

import com.gestionsolicitudes.catalogo_service.model.Servicio;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface ServicioRepository
        extends MongoRepository<Servicio, String> {

    List<Servicio> findByActivoTrue();

    boolean existsByNombreIgnoreCase(String nombre);
}