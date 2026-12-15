package com.gestionsolicitudes.solicitudes_service.service;

import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import com.gestionsolicitudes.solicitudes_service.model.EstadoSolicitud;

@Service
public class EstadoSolicitudService {

    public void validarTransicion(
            EstadoSolicitud actual,
            EstadoSolicitud nuevo,
            String rol
    ) {

        boolean permitida = switch (rol) {

            case "COORDINADOR" ->
                    validarCoordinador(actual, nuevo);

            case "TECNICO" ->
                    validarTecnico(actual, nuevo);

            case "CLIENTE" ->
                    validarCliente(actual, nuevo);

            default -> false;
        };

        if (!permitida) {

            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Transicion no permitida para el rol "
                            + rol
            );
        }
    }

    private boolean validarCoordinador(
            EstadoSolicitud actual,
            EstadoSolicitud nuevo
    ) {

        return switch (actual) {

            case RECIBIDA ->
                    nuevo == EstadoSolicitud.EN_REVISION
                            || nuevo == EstadoSolicitud.CANCELADA;

            case EN_REVISION ->
                    nuevo == EstadoSolicitud.PENDIENTE_DE_INFORMACION
                            || nuevo == EstadoSolicitud.CANCELADA;

            case ASIGNADA, EN_PROCESO ->
                    nuevo == EstadoSolicitud.CANCELADA;

            case PENDIENTE_DE_INFORMACION ->
                    nuevo == EstadoSolicitud.EN_REVISION
                            || nuevo == EstadoSolicitud.CANCELADA;

            case RESUELTA ->
                    nuevo == EstadoSolicitud.CERRADA
                            || nuevo == EstadoSolicitud.EN_PROCESO;

            default -> false;
        };
    }

    private boolean validarTecnico(
            EstadoSolicitud actual,
            EstadoSolicitud nuevo
    ) {

        return switch (actual) {

            case ASIGNADA ->
                    nuevo == EstadoSolicitud.EN_PROCESO;

            case EN_PROCESO ->
                    nuevo == EstadoSolicitud.RESUELTA;

            default -> false;
        };
    }

    private boolean validarCliente(
            EstadoSolicitud actual,
            EstadoSolicitud nuevo
    ) {

        return actual == EstadoSolicitud.RESUELTA
                && (
                nuevo == EstadoSolicitud.CERRADA
                        || nuevo == EstadoSolicitud.EN_PROCESO
        );
    }
}