package com.gestionsolicitudes.solicitudes_service.repository;

import com.gestionsolicitudes.solicitudes_service.model.Solicitud;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;
import java.util.Optional;

public interface SolicitudRepository
        extends MongoRepository<Solicitud, String> {

    Optional<Solicitud> findByCodigo(String codigo);

    List<Solicitud> findByClienteId(String clienteId);

    List<Solicitud> findByTecnicoId(String tecnicoId);

    List<Solicitud> findByCoordinadorId(String coordinadorId);
}