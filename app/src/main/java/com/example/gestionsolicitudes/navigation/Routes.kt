package com.example.gestionsolicitudes.navigation

object Routes {

    // Autenticación
    const val LOGIN = "login"
    const val REGISTER = "register"
    const val RECOVER_PASSWORD = "recover_password"

    // Paneles principales
    const val CLIENTE = "cliente"
    const val COORDINADOR = "coordinador"
    const val TECNICO = "tecnico"
    const val ADMINISTRADOR = "administrador"

    // Cliente
    const val CREAR_SOLICITUD = "crear_solicitud"
    const val MIS_SOLICITUDES = "mis_solicitudes"
    const val PERFIL = "perfil"

    const val EDITAR_PERFIL = "editar_perfil"

    // Coordinador
    const val GESTION_SOLICITUDES = "gestion_solicitudes"
    const val ASIGNAR_TECNICO = "asignar_tecnico"

    // Técnico
    const val SOLICITUDES_ASIGNADAS = "solicitudes_asignadas"
    const val REGISTRAR_AVANCE = "registrar_avance"

    // Administrador
    const val GESTION_USUARIOS = "gestion_usuarios"
    const val GESTION_CATEGORIAS = "gestion_categorias"
    const val GESTION_SERVICIOS = "gestion_servicios"
    const val RESUMEN_GENERAL = "resumen_general"

    // Crear y editar categorías
    const val CREAR_CATEGORIA = "crear_categoria"
    const val EDITAR_CATEGORIA = "editar_categoria/{categoriaId}"

    // Crear y editar servicios
    const val CREAR_SERVICIO = "crear_servicio"
    const val EDITAR_SERVICIO = "editar_servicio/{servicioId}"

    fun editarCategoria(id: String) = "editar_categoria/$id"

    fun editarServicio(id: String) = "editar_servicio/$id"

    // Pantallas comunes
    const val DETALLE_SOLICITUD = "detalle_solicitud/{solicitudId}"

    fun detalleSolicitud(solicitudId: String): String {
        return "detalle_solicitud/$solicitudId"
    }
    const val HISTORIAL = "historial/{solicitudId}"

    fun historial(solicitudId: String): String {
        return "historial/$solicitudId"
    }

    const val EXTERNAL_POSTS = "external_posts"

    const val RESET_PASSWORD = "reset_password"

    const val DETALLE_USUARIO = "detalle_usuario/{usuarioId}"

    fun detalleUsuario(usuarioId: String): String {
        return "detalle_usuario/$usuarioId"
    }
}