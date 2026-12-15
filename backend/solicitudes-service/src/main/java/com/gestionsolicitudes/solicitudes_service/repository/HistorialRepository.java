package com.gestionsolicitudes.solicitudes_service.repository;

import com.gestionsolicitudes.solicitudes_service.model.Historial;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface HistorialRepository
        extends MongoRepository<Historial, String> {

    List<Historial> findBySolicitudIdOrderByFechaDesc(
            String solicitudId
    );
}