package com.gestionsolicitudes.auth.service;

import com.gestionsolicitudes.auth.dto.*;
import com.gestionsolicitudes.auth.model.Rol;
import com.gestionsolicitudes.auth.model.Usuario;
import com.gestionsolicitudes.auth.repository.UsuarioRepository;
import com.gestionsolicitudes.auth.security.JwtService;

import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;

import java.util.Locale;
import java.util.Base64;
import java.util.HexFormat;
import java.security.SecureRandom;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.nio.charset.StandardCharsets;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final MongoTemplate mongoTemplate;

    private final SecureRandom secureRandom =
            new SecureRandom();

    @Value("${app.password-reset.demo-enabled:false}")
    private boolean recuperacionDemo;

    // REGISTRAR USUARIO

    public AuthResponse registrar(RegisterRequest request) {

        String correo = request.correo()
                .trim()
                .toLowerCase(Locale.ROOT);

        if (usuarioRepository.existsByCorreo(correo)) {

            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "El correo ya esta registrado"
            );
        }

        if (request.password().getBytes(
                StandardCharsets.UTF_8
        ).length > 72) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "La password es demasiado larga"
            );
        }

        Usuario usuario = new Usuario();

        usuario.setNombre(request.nombre().trim());
        usuario.setApellido(request.apellido().trim());
        usuario.setCorreo(correo);
        usuario.setTelefono(request.telefono().trim());

        usuario.setPassword(
                passwordEncoder.encode(request.password())
        );

        usuario.setRol(Rol.CLIENTE);
        usuario.setActivo(true);

        try {

            usuario = usuarioRepository.save(usuario);

        } catch (DuplicateKeyException e) {

            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "El correo ya esta registrado"
            );
        }

        return crearRespuesta(usuario);
    }

    // INICIAR SESION

    public AuthResponse login(LoginRequest request) {

        String correo = request.correo()
                .trim()
                .toLowerCase(Locale.ROOT);

        Usuario usuario = usuarioRepository
                .findByCorreo(correo)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.UNAUTHORIZED,
                                "Credenciales incorrectas"
                        )
                );

        if (!usuario.isActivo()
                || !passwordEncoder.matches(
                request.password(),
                usuario.getPassword()
        )) {

            throw new ResponseStatusException(
                    HttpStatus.UNAUTHORIZED,
                    "Credenciales incorrectas"
            );
        }

        return crearRespuesta(usuario);
    }

    // RECUPERAR PASSWORD

    public void recuperarPassword(
            RecuperarPasswordRequest request
    ) {

        validarModoDemo();

        String correo = request.correo()
                .trim()
                .toLowerCase(Locale.ROOT);

        usuarioRepository.findByCorreo(correo)
                .filter(Usuario::isActivo)
                .ifPresent(usuario -> {

                    byte[] bytes = new byte[32];

                    secureRandom.nextBytes(bytes);

                    String token = Base64.getUrlEncoder()
                            .withoutPadding()
                            .encodeToString(bytes);

                    long ahora = System.currentTimeMillis();

                    long expiracion =
                            ahora + 15 * 60 * 1000L;

                    Query query = Query.query(
                            Criteria.where("id")
                                    .is(usuario.getId())
                                    .and("activo").is(true)
                                    .orOperator(
                                            Criteria.where(
                                                    "resetTokenExpiracion"
                                            ).is(null),
                                            Criteria.where(
                                                    "resetTokenExpiracion"
                                            ).lt(ahora + 14 * 60 * 1000L)
                                    )
                    );

                    Update update = new Update()
                            .set(
                                    "resetTokenHash",
                                    generarHash(token)
                            )
                            .set(
                                    "resetTokenExpiracion",
                                    expiracion
                            );

                    long modificados = mongoTemplate
                            .updateFirst(
                                    query,
                                    update,
                                    Usuario.class
                            )
                            .getModifiedCount();

                    if (modificados == 0) {
                        return;
                    }

                    // Simulacion exclusiva para el examen.

                    System.out.println(
                            "=================================="
                    );

                    System.out.println(
                            "RECUPERACION PASSWORD - MODO DEMO"
                    );

                    System.out.println(
                            "Token: " + token
                    );

                    System.out.println(
                            "Validez: 15 minutos"
                    );

                    System.out.println(
                            "=================================="
                    );
                });
    }

    // RESTABLECER PASSWORD

    public void restablecerPassword(
            RestablecerPasswordRequest request
    ) {

        validarModoDemo();

        if (request.nuevaPassword().getBytes(
                StandardCharsets.UTF_8
        ).length > 72) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "La password es demasiado larga"
            );
        }

        if (!request.token().matches(
                "[A-Za-z0-9_-]{43}"
        )) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Token invalido o expirado"
            );
        }

        String tokenHash = generarHash(request.token());

        Query query = Query.query(
                Criteria.where("resetTokenHash")
                        .is(tokenHash)
                        .and("resetTokenExpiracion")
                        .gt(System.currentTimeMillis())
                        .and("activo").is(true)
        );

        Update update = new Update()
                .set(
                        "password",
                        passwordEncoder.encode(
                                request.nuevaPassword()
                        )
                )
                .unset("resetTokenHash")
                .unset("resetTokenExpiracion");

        long modificados = mongoTemplate
                .updateFirst(
                        query,
                        update,
                        Usuario.class
                )
                .getModifiedCount();

        if (modificados == 0) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Token invalido o expirado"
            );
        }
    }

    // GENERAR HASH DEL TOKEN

    private String generarHash(String token) {

        try {

            MessageDigest digest =
                    MessageDigest.getInstance("SHA-256");

            byte[] hash = digest.digest(
                    token.getBytes(StandardCharsets.UTF_8)
            );

            return HexFormat.of().formatHex(hash);

        } catch (NoSuchAlgorithmException e) {

            throw new IllegalStateException(
                    "Error al generar hash",
                    e
            );
        }
    }

    // VALIDAR MODO DEMOSTRACION

    private void validarModoDemo() {

        if (!recuperacionDemo) {

            throw new ResponseStatusException(
                    HttpStatus.SERVICE_UNAVAILABLE,
                    "Recuperacion de password no habilitada"
            );
        }
    }

    // CREAR RESPUESTA JWT

    private AuthResponse crearRespuesta(Usuario usuario) {

        return new AuthResponse(
                jwtService.generarToken(usuario),
                "Bearer",
                UsuarioResponse.desde(usuario)
        );
    }
}