package com.gestionsolicitudes.solicitudes_service.model;

import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.index.Indexed;

@Data
@NoArgsConstructor
@Document(collection = "solicitudes")
public class Solicitud {

    @Id
    private String id;

    @Indexed(unique = true)
    private String codigo;

    private String titulo;
    private String descripcion;

    private String categoriaId;
    private String servicioId;

    private String clienteId;
    private String coordinadorId;
    private String tecnicoId;

    private EstadoSolicitud estado = EstadoSolicitud.RECIBIDA;

    private Prioridad prioridad = Prioridad.MEDIA;

    private Long fechaCreacion;
    private Long fechaActualizacion;
}