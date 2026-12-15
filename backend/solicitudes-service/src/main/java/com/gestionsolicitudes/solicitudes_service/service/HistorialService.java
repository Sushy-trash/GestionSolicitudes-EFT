package com.gestionsolicitudes.solicitudes_service.service;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;

import com.gestionsolicitudes.solicitudes_service.model.Historial;
import com.gestionsolicitudes.solicitudes_service.model.EstadoSolicitud;
import com.gestionsolicitudes.solicitudes_service.repository.HistorialRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class HistorialService {

    private final HistorialRepository historialRepository;

    public Historial registrar(
            String solicitudId,
            String usuarioId,
            String comentario,
            EstadoSolicitud estadoAnterior,
            EstadoSolicitud estadoNuevo
    ) {

        Historial historial = new Historial();

        historial.setSolicitudId(solicitudId);
        historial.setUsuarioId(usuarioId);
        historial.setComentario(comentario);
        historial.setEstadoAnterior(estadoAnterior);
        historial.setEstadoNuevo(estadoNuevo);
        historial.setFecha(System.currentTimeMillis());

        return historialRepository.save(historial);
    }

    public List<Historial> listarPorSolicitud(
            String solicitudId
    ) {

        return historialRepository
                .findBySolicitudIdOrderByFechaDesc(solicitudId);
    }
}