package com.gestionsolicitudes.solicitudes_service.client;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientResponseException;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

@Component
public class ClienteCatalogo {

    private final RestClient restClient;

    public ClienteCatalogo(
            @Value("${app.services.catalogo-url}") String url
    ) {
        this.restClient = RestClient.builder()
                .baseUrl(url)
                .build();
    }

    public void validarCategoria(String id, String token) {

        validar("/api/categorias/{id}", id, token);
    }

    public void validarServicio(String id, String token) {

        validar("/api/servicios/{id}", id, token);
    }

    private void validar(
            String ruta,
            String id,
            String token
    ) {

        try {

            CatalogoResponse respuesta = restClient.get()
                    .uri(ruta, id)
                    .headers(headers ->
                            headers.setBearerAuth(token))
                    .retrieve()
                    .body(CatalogoResponse.class);

            if (respuesta == null || !respuesta.activo()) {

                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "La categoria o servicio no esta activo"
                );
            }

        } catch (RestClientResponseException e) {

            if (e.getStatusCode().value() == 404) {

                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "La categoria o servicio no existe"
                );
            }

            throw new ResponseStatusException(
                    HttpStatus.BAD_GATEWAY,
                    "Error al consultar Catalogo Service"
            );

        } catch (ResourceAccessException e) {

            throw new ResponseStatusException(
                    HttpStatus.SERVICE_UNAVAILABLE,
                    "Catalogo Service no esta disponible"
            );
        }
    }

    public record CatalogoResponse(
            String id,
            String nombre,
            String descripcion,
            boolean activo
    ) {
    }
}