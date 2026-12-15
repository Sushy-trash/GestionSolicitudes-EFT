package com.gestionsolicitudes.solicitudes_service.repository;

import com.gestionsolicitudes.solicitudes_service.model.Evidencia;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface EvidenciaRepository
        extends MongoRepository<Evidencia, String> {

    List<Evidencia> findBySolicitudId(String solicitudId);
}