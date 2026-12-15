package com.gestionsolicitudes.solicitudes_service.model;

import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@NoArgsConstructor
@Document(collection = "historiales")
public class Historial {

    @Id
    private String id;

    private String solicitudId;
    private String usuarioId;

    private String comentario;

    private EstadoSolicitud estadoAnterior;
    private EstadoSolicitud estadoNuevo;

    private Long fecha;
}