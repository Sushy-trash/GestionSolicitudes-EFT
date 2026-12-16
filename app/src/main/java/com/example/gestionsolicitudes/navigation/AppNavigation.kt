package com.example.gestionsolicitudes.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument

import com.example.gestionsolicitudes.data.repository.AuthRepository
import com.example.gestionsolicitudes.data.remote.RetrofitClient
import com.example.gestionsolicitudes.security.TokenManager
import com.example.gestionsolicitudes.security.SessionManager
import com.example.gestionsolicitudes.viewmodel.AuthViewModel
import com.example.gestionsolicitudes.viewmodel.AuthViewModelFactory

import com.example.gestionsolicitudes.ui.screen.auth.LoginScreen
import com.example.gestionsolicitudes.ui.screen.auth.RegisterScreen
import com.example.gestionsolicitudes.ui.screen.auth.RecuperarPasswordScreen
import com.example.gestionsolicitudes.ui.screen.auth.RestablecerPasswordScreen

import com.example.gestionsolicitudes.ui.screen.cliente.ClienteScreen
import com.example.gestionsolicitudes.ui.screen.coordinador.CoordinadorScreen
import com.example.gestionsolicitudes.ui.screen.tecnico.TecnicoScreen
import com.example.gestionsolicitudes.ui.screen.administrador.AdminScreen

import com.example.gestionsolicitudes.model.Rol
import com.example.gestionsolicitudes.model.EstadoSolicitud

import com.example.gestionsolicitudes.data.repository.SolicitudRepository
import com.example.gestionsolicitudes.viewmodel.SolicitudViewModel
import com.example.gestionsolicitudes.viewmodel.SolicitudViewModelFactory

import com.example.gestionsolicitudes.data.repository.CatalogoRepository
import com.example.gestionsolicitudes.viewmodel.CatalogoViewModel
import com.example.gestionsolicitudes.viewmodel.CatalogoViewModelFactory

import com.example.gestionsolicitudes.ui.screen.cliente.CrearSolicitudScreen
import com.example.gestionsolicitudes.ui.screen.cliente.MisSolicitudesScreen

import com.example.gestionsolicitudes.ui.screen.common.HistorialScreen
import com.example.gestionsolicitudes.ui.screen.common.DetalleSolicitudScreen
import com.example.gestionsolicitudes.ui.screen.common.PerfilScreen
import com.example.gestionsolicitudes.ui.screen.common.EditarPerfilScreen

import com.example.gestionsolicitudes.ui.screen.coordinador.GestionSolicitudesScreen
import com.example.gestionsolicitudes.ui.screen.coordinador.AsignarTecnicoScreen

import com.example.gestionsolicitudes.data.repository.UsuarioRepository
import com.example.gestionsolicitudes.viewmodel.UsuarioViewModel
import com.example.gestionsolicitudes.viewmodel.UsuarioViewModelFactory

import com.example.gestionsolicitudes.ui.screen.tecnico.SolicitudesAsignadasScreen
import com.example.gestionsolicitudes.ui.screen.tecnico.RegistrarAvanceScreen

import com.example.gestionsolicitudes.ui.screen.administrador.CategoriasScreen
import com.example.gestionsolicitudes.ui.screen.administrador.ServiciosScreen
import com.example.gestionsolicitudes.ui.screen.administrador.EditarCatalogoScreen
import com.example.gestionsolicitudes.ui.screen.administrador.UsuariosScreen
import com.example.gestionsolicitudes.ui.screen.administrador.DetalleUsuarioScreen

import com.example.gestionsolicitudes.data.remote.ExternalRetrofitClient
import com.example.gestionsolicitudes.data.remote.api.ExternalApiService
import com.example.gestionsolicitudes.data.repository.ExternalRepository
import com.example.gestionsolicitudes.viewmodel.ExternalViewModel
import com.example.gestionsolicitudes.viewmodel.ExternalViewModelFactory
import com.example.gestionsolicitudes.ui.screen.common.ExternalPostsScreen

import com.example.gestionsolicitudes.ui.screen.auth.RecuperarPasswordScreen
import com.example.gestionsolicitudes.ui.screen.auth.RestablecerPasswordScreen

import com.example.gestionsolicitudes.ui.screen.administrador.ResumenGeneralScreen

import android.net.Uri
import androidx.compose.ui.platform.LocalContext
import com.example.gestionsolicitudes.data.repository.EvidenciaRepository
import com.example.gestionsolicitudes.viewmodel.EvidenciaViewModel
import com.example.gestionsolicitudes.viewmodel.EvidenciaViewModelFactory

@Composable
fun AppNavigation() {

    val navController = rememberNavController()
    val context = LocalContext.current

// Administrador del token
    val tokenManager = TokenManager(context)

    val token by tokenManager.tokenFlow.collectAsState(
        initial = null
    )

// Repositorio de autenticación
    val authRepository = AuthRepository(
        RetrofitClient.authService(),
        tokenManager,
        SessionManager(context)
    )

// Repositorio de solicitudes
    val solicitudRepository = SolicitudRepository(
        RetrofitClient.solicitudApiService {
            token
        }
    )

// Repositorio de evidencias
    val evidenciaRepository = EvidenciaRepository(
        RetrofitClient.evidenciaApiService {
            token
        }
    )

// Factory de evidencias
    val evidenciaFactory = EvidenciaViewModelFactory(
        evidenciaRepository
    )

// ViewModel de evidencias
    val evidenciaViewModel: EvidenciaViewModel = viewModel(
        factory = evidenciaFactory
    )

// Factory de solicitudes
    val solicitudFactory = SolicitudViewModelFactory(
        solicitudRepository
    )

// ViewModel de solicitudes
    val solicitudViewModel: SolicitudViewModel = viewModel(
        factory = solicitudFactory
    )

// Repositorio de usuarios
    val usuarioRepository = UsuarioRepository(
        RetrofitClient.usuarioApiService {
            token
        }
    )

// Factory de usuarios
    val usuarioFactory = UsuarioViewModelFactory(
        usuarioRepository
    )

// ViewModel de usuarios
    val usuarioViewModel: UsuarioViewModel = viewModel(
        factory = usuarioFactory
    )

    val factory = AuthViewModelFactory(authRepository)

    val authViewModel: AuthViewModel = viewModel(
        factory = factory
    )

// Repositorio de catálogos
    val catalogoRepository = CatalogoRepository(
        RetrofitClient.catalogoApiService {
            token
        }
    )
// Factory de catálogos
    val catalogoFactory = CatalogoViewModelFactory(
        catalogoRepository
    )

// ViewModel de catálogos
    val catalogoViewModel: CatalogoViewModel = viewModel(
        factory = catalogoFactory
    )

    val uiState by authViewModel.uiState.collectAsState()

    // API externa
    val externalApiService = ExternalRetrofitClient.retrofit
        .create(ExternalApiService::class.java)

    val externalRepository = ExternalRepository(
        externalApiService
    )

    val externalFactory = ExternalViewModelFactory(
        externalRepository
    )

    val externalViewModel: ExternalViewModel = viewModel(
        factory = externalFactory
    )

    // Redirigir según el rol después de iniciar sesión.
    LaunchedEffect(uiState.isAuthenticated, uiState.userRole) {

        if (uiState.isAuthenticated) {

            val destino = when (uiState.userRole) {
                Rol.ADMINISTRADOR.name -> Routes.ADMINISTRADOR
                Rol.COORDINADOR.name -> Routes.COORDINADOR
                Rol.TECNICO.name -> Routes.TECNICO
                Rol.CLIENTE.name -> Routes.CLIENTE
                else -> Routes.LOGIN
            }

            navController.navigate(destino) {
                popUpTo(Routes.LOGIN) {
                    inclusive = true
                }
                launchSingleTop = true
            }
        }
    }

    NavHost(
        navController = navController,
        startDestination = Routes.LOGIN
    ) {

        // ---------------------------------
        // AUTENTICACIÓN
        // ---------------------------------

        composable(Routes.LOGIN) {

            LoginScreen(
                uiState = uiState,

                onLogin = { correo, password ->
                    authViewModel.login(correo, password)
                },

                onRegister = {
                    authViewModel.limpiarError()
                    navController.navigate(Routes.REGISTER)
                },

                onRecoverPassword = {
                    navController.navigate(Routes.RECOVER_PASSWORD)
                }
            )
        }

        composable(Routes.REGISTER) {

            RegisterScreen(
                uiState = uiState,

                onRegister = { nombre, apellido, correo, telefono, password ->
                    authViewModel.registrar(
                        nombre,
                        apellido,
                        correo,
                        telefono,
                        password
                    )
                },

                onBackToLogin = {
                    authViewModel.limpiarError()
                    navController.popBackStack()
                }
            )
        }

        composable(Routes.RECOVER_PASSWORD) {

            RecuperarPasswordScreen(

                onEnviarSolicitud = { correo ->
                    authViewModel.recuperarPassword(correo)
                },

                onIrRestablecer = {
                    navController.navigate(Routes.RESET_PASSWORD)
                },

                onVolverLogin = {
                    authViewModel.limpiarMensajesPassword()
                    navController.popBackStack()
                },

                isLoading = uiState.isPasswordResetLoading,
                errorMessage = uiState.passwordResetError,
                successMessage = uiState.passwordResetSuccess
            )
        }

        composable(Routes.RESET_PASSWORD) {

            RestablecerPasswordScreen(

                onRestablecer = { token, nuevaPassword ->
                    authViewModel.restablecerPassword(
                        token = token,
                        nuevaPassword = nuevaPassword
                    )
                },

                onVolverLogin = {
                    authViewModel.limpiarMensajesPassword()

                    navController.navigate(Routes.LOGIN) {
                        popUpTo(Routes.LOGIN) {
                            inclusive = false
                        }
                        launchSingleTop = true
                    }
                },

                isLoading = uiState.isPasswordResetLoading,
                errorMessage = uiState.passwordResetError,
                successMessage = uiState.passwordResetSuccess
            )
        }

        composable(Routes.RESET_PASSWORD) {

            RestablecerPasswordScreen(
                onRestablecer = { token, nuevaPassword ->
                    // Pendiente de conectar con AuthService.
                },
                onVolverLogin = {
                    navController.popBackStack(Routes.LOGIN, false)
                }
            )
        }

        // ---------------------------------
        // PANEL CLIENTE
        // ---------------------------------

        composable(Routes.CLIENTE) {

            ClienteScreen(
                nombreUsuario = uiState.userName ?: "Cliente",

                onMisSolicitudes = {
                    navController.navigate(Routes.MIS_SOLICITUDES)
                },

                onCrearSolicitud = {
                    navController.navigate(Routes.CREAR_SOLICITUD)
                },

                onPerfil = {
                    navController.navigate(Routes.PERFIL)
                },

                onPublicacionesExternas = {
                    navController.navigate(Routes.EXTERNAL_POSTS)
                },

                onCerrarSesion = {
                    authViewModel.cerrarSesion()

                    navController.navigate(Routes.LOGIN) {
                        popUpTo(navController.graph.id) {
                            inclusive = true
                        }
                        launchSingleTop = true
                    }
                }
            )
        }

        // ---------------------------------
        // PANEL COORDINADOR
        // ---------------------------------

        composable(Routes.COORDINADOR) {

            CoordinadorScreen(
                nombreUsuario = uiState.userName ?: "Coordinador",

                onTodasLasSolicitudes = {
                    navController.navigate(Routes.GESTION_SOLICITUDES)
                },

                onSolicitudesPendientes = {
                    navController.navigate(Routes.GESTION_SOLICITUDES)
                },

                onSolicitudesAtrasadas = {
                    navController.navigate(Routes.GESTION_SOLICITUDES)
                },

                onHistorial = {
                    navController.navigate(Routes.GESTION_SOLICITUDES)
                },

                onPerfil = {
                    navController.navigate(Routes.PERFIL)
                },

                onCerrarSesion = {
                    authViewModel.cerrarSesion()

                    navController.navigate(Routes.LOGIN) {
                        popUpTo(navController.graph.id) {
                            inclusive = true
                        }
                        launchSingleTop = true
                    }
                }
            )
        }

        // ---------------------------------
        // PANEL TÉCNICO
        // ---------------------------------

        composable(Routes.TECNICO) {

            TecnicoScreen(
                nombreUsuario = uiState.userName ?: "Técnico",

                onSolicitudesAsignadas = {
                    navController.navigate(Routes.SOLICITUDES_ASIGNADAS)
                },

                onHistorial = {
                    navController.navigate(Routes.SOLICITUDES_ASIGNADAS)
                },

                onPerfil = {
                    navController.navigate(Routes.PERFIL)
                },

                onCerrarSesion = {
                    authViewModel.cerrarSesion()

                    navController.navigate(Routes.LOGIN) {
                        popUpTo(navController.graph.id) {
                            inclusive = true
                        }
                        launchSingleTop = true
                    }
                }
            )
        }

        // ---------------------------------
        // PANEL ADMINISTRADOR
        // ---------------------------------

        composable(Routes.ADMINISTRADOR) {

            AdminScreen(
                nombreUsuario = uiState.userName ?: "Administrador",

                onGestionSolicitudes = {
                    navController.navigate(Routes.GESTION_SOLICITUDES)
                },

                onGestionUsuarios = {
                    navController.navigate(Routes.GESTION_USUARIOS)
                },

                onGestionCatalogos = {
                    navController.navigate(Routes.GESTION_CATEGORIAS)
                },

                onResumenGeneral = {
                    navController.navigate(Routes.RESUMEN_GENERAL)
                },

                onPerfil = {
                    navController.navigate(Routes.PERFIL)
                },

                onCerrarSesion = {
                    authViewModel.cerrarSesion()

                    navController.navigate(Routes.LOGIN) {
                        popUpTo(navController.graph.id) {
                            inclusive = true
                        }
                        launchSingleTop = true
                    }
                }
            )
        }

        // ---------------------------------
        // GESTIÓN DE USUARIOS
        // ---------------------------------

        composable(Routes.GESTION_USUARIOS) {

            val usuarioState by usuarioViewModel.uiState.collectAsState()

            LaunchedEffect(Unit) {
                usuarioViewModel.cargarUsuarios()
            }

            UsuariosScreen(
                usuarios = usuarioState.usuarios,
                isLoading = usuarioState.isLoading,
                errorMessage = usuarioState.errorMessage,

                onActualizar = {
                    usuarioViewModel.cargarUsuarios()
                },

                onSeleccionarUsuario = { id ->
                    usuarioViewModel.limpiarMensajes()

                    navController.navigate(
                        Routes.detalleUsuario(id)
                    )
                },

                onVolver = {
                    navController.popBackStack()
                }
            )
        }

        // ---------------------------------
        // DETALLE DE USUARIO
        // ---------------------------------

        composable(
            route = Routes.DETALLE_USUARIO,
            arguments = listOf(
                navArgument("usuarioId") {
                    type = NavType.StringType
                }
            )
        ) { backStackEntry ->

            val usuarioId = backStackEntry.arguments
                ?.getString("usuarioId")
                ?: return@composable

            val usuarioState by usuarioViewModel.uiState.collectAsState()

            LaunchedEffect(usuarioId) {
                usuarioViewModel.cargarUsuario(usuarioId)
            }

            DetalleUsuarioScreen(
                usuario = usuarioState.usuario,
                isLoading = usuarioState.isLoading,
                errorMessage = usuarioState.errorMessage,
                successMessage = usuarioState.successMessage,

                onCambiarRol = { rol ->
                    usuarioViewModel.cambiarRol(
                        id = usuarioId,
                        rol = rol
                    )
                },

                onVolver = {
                    usuarioViewModel.limpiarMensajes()
                    navController.popBackStack()
                }
            )
        }

        // ---------------------------------
        // GESTIÓN DE CATEGORÍAS
        // ---------------------------------

        composable(Routes.GESTION_CATEGORIAS) {

            val catalogoState by catalogoViewModel.uiState.collectAsState()

            LaunchedEffect(Unit) {
                catalogoViewModel.cargarCatalogos(incluirInactivos = true)
            }

            CategoriasScreen(
                categorias = catalogoState.categorias,

                onCrearCategoria = {
                    catalogoViewModel.limpiarMensajes()
                    navController.navigate(Routes.CREAR_CATEGORIA)
                },

                onSeleccionarCategoria = { id ->
                    catalogoViewModel.limpiarMensajes()
                    navController.navigate(Routes.editarCategoria(id))
                },

                onVerServicios = {
                    navController.navigate(Routes.GESTION_SERVICIOS)
                },

                onActivarCategoria = { id ->
                    catalogoViewModel.activarCategoria(id)
                },

                onDesactivarCategoria = { id ->
                    catalogoViewModel.eliminarCategoria(id)
                },

                onVolver = {
                    navController.popBackStack()
                }
            )
        }

        // ---------------------------------
        // GESTIÓN DE SERVICIOS
        // ---------------------------------

        composable(Routes.GESTION_SERVICIOS) {

            val catalogoState by catalogoViewModel.uiState.collectAsState()

            LaunchedEffect(Unit) {
                catalogoViewModel.cargarCatalogos(incluirInactivos = true)
            }

            ServiciosScreen(
                servicios = catalogoState.servicios,

                onCrearServicio = {
                    catalogoViewModel.limpiarMensajes()
                    navController.navigate(Routes.CREAR_SERVICIO)
                },

                onSeleccionarServicio = { id ->
                    catalogoViewModel.limpiarMensajes()
                    navController.navigate(Routes.editarServicio(id))
                },

                onActivarServicio = { id ->
                    catalogoViewModel.activarServicio(id)
                },

                onDesactivarServicio = { id ->
                    catalogoViewModel.eliminarServicio(id)
                },

                onVolver = {
                    navController.popBackStack()
                }
            )
        }

        // ---------------------------------
        // CREAR CATEGORÍA
        // ---------------------------------

        composable(Routes.CREAR_CATEGORIA) {

            val state by catalogoViewModel.uiState.collectAsState()

            LaunchedEffect(state.successMessage) {
                if (state.successMessage != null) {
                    navController.popBackStack()
                    catalogoViewModel.limpiarMensajes()
                }
            }

            EditarCatalogoScreen(
                titulo = "Crear categoría",
                isLoading = state.isLoading,
                errorMessage = state.errorMessage,
                successMessage = state.successMessage,

                onGuardar = { nombre, descripcion ->
                    catalogoViewModel.crearCategoria(nombre, descripcion)
                },

                onVolver = {
                    catalogoViewModel.limpiarMensajes()
                    navController.popBackStack()
                }
            )
        }

        // ---------------------------------
        // EDITAR CATEGORÍA
        // ---------------------------------

        composable(
            route = Routes.EDITAR_CATEGORIA,
            arguments = listOf(
                navArgument("categoriaId") {
                    type = NavType.StringType
                }
            )
        ) { entry ->

            val id = entry.arguments?.getString("categoriaId") ?: return@composable
            val state by catalogoViewModel.uiState.collectAsState()

            val categoria = state.categorias.find { it.id == id }

            LaunchedEffect(state.successMessage) {
                if (state.successMessage != null) {
                    navController.popBackStack()
                    catalogoViewModel.limpiarMensajes()
                }
            }

            if (categoria != null) {

                EditarCatalogoScreen(
                    titulo = "Editar categoría",
                    nombreInicial = categoria.nombre,
                    descripcionInicial = categoria.descripcion,
                    isLoading = state.isLoading,
                    errorMessage = state.errorMessage,
                    successMessage = state.successMessage,

                    onGuardar = { nombre, descripcion ->
                        catalogoViewModel.actualizarCategoria(
                            id,
                            nombre,
                            descripcion
                        )
                    },

                    onVolver = {
                        catalogoViewModel.limpiarMensajes()
                        navController.popBackStack()
                    }
                )

            } else {
                androidx.compose.material3.CircularProgressIndicator()
            }
        }

        // CREAR SERVICIO

        composable(Routes.CREAR_SERVICIO) {

            val state by catalogoViewModel.uiState.collectAsState()

            LaunchedEffect(state.successMessage) {
                if (state.successMessage != null) {
                    navController.popBackStack()
                    catalogoViewModel.limpiarMensajes()
                }
            }

            EditarCatalogoScreen(
                titulo = "Crear servicio",
                isLoading = state.isLoading,
                errorMessage = state.errorMessage,
                successMessage = state.successMessage,

                onGuardar = { nombre, descripcion ->
                    catalogoViewModel.crearServicio(nombre, descripcion)
                },

                onVolver = {
                    catalogoViewModel.limpiarMensajes()
                    navController.popBackStack()
                }
            )
        }

        // ---------------------------------
        // EDITAR SERVICIO
        // ---------------------------------

        composable(
            route = Routes.EDITAR_SERVICIO,
            arguments = listOf(
                navArgument("servicioId") {
                    type = NavType.StringType
                }
            )
        ) { entry ->

            val id = entry.arguments?.getString("servicioId") ?: return@composable
            val state by catalogoViewModel.uiState.collectAsState()

            val servicio = state.servicios.find { it.id == id }

            LaunchedEffect(state.successMessage) {
                if (state.successMessage != null) {
                    navController.popBackStack()
                    catalogoViewModel.limpiarMensajes()
                }
            }

            if (servicio != null) {

                EditarCatalogoScreen(
                    titulo = "Editar servicio",
                    nombreInicial = servicio.nombre,
                    descripcionInicial = servicio.descripcion,
                    isLoading = state.isLoading,
                    errorMessage = state.errorMessage,
                    successMessage = state.successMessage,

                    onGuardar = { nombre, descripcion ->
                        catalogoViewModel.actualizarServicio(
                            id,
                            nombre,
                            descripcion
                        )
                    },

                    onVolver = {
                        catalogoViewModel.limpiarMensajes()
                        navController.popBackStack()
                    }
                )

            } else {
                androidx.compose.material3.CircularProgressIndicator()
            }
        }

        // ---------------------------------
        // PERFIL DEL USUARIO
        // ---------------------------------

        composable(Routes.PERFIL) {

            val usuarioState by usuarioViewModel.uiState.collectAsState()

            LaunchedEffect(Unit) {
                usuarioViewModel.cargarPerfil()
            }

            val usuario = usuarioState.usuario

            if (usuario != null) {

                PerfilScreen(
                    usuario = usuario,

                    onEditarPerfil = {
                        navController.navigate(Routes.EDITAR_PERFIL)
                    },

                    onVolver = {
                        navController.popBackStack()
                    },

                    onCerrarSesion = {
                        authViewModel.cerrarSesion()

                        navController.navigate(Routes.LOGIN) {
                            popUpTo(navController.graph.id) {
                                inclusive = true
                            }
                            launchSingleTop = true
                        }
                    }
                )

            } else if (usuarioState.isLoading) {

                androidx.compose.material3.CircularProgressIndicator()

            } else {

                androidx.compose.material3.Text(
                    text = usuarioState.errorMessage
                        ?: "No se pudo cargar el perfil."
                )
            }
        }

        // ---------------------------------
        // EDITAR PERFIL
        // ---------------------------------

        composable(Routes.EDITAR_PERFIL) {

            val usuarioState by usuarioViewModel.uiState.collectAsState()

            val usuario = usuarioState.usuario

            if (usuario != null) {

                EditarPerfilScreen(
                    nombreActual = usuario.nombre,
                    apellidoActual = usuario.apellido,
                    telefonoActual = usuario.telefono,

                    isLoading = usuarioState.isLoading,
                    errorMessage = usuarioState.errorMessage,
                    successMessage = usuarioState.successMessage,

                    onGuardar = { nombre, apellido, telefono ->

                        usuarioViewModel.actualizarPerfil(
                            nombre = nombre,
                            apellido = apellido,
                            telefono = telefono
                        )
                    },

                    onVolver = {
                        usuarioViewModel.limpiarMensajes()
                        navController.popBackStack()
                    }
                )

            } else {

                androidx.compose.material3.CircularProgressIndicator()

            }
        }

        // ---------------------------------
        // GESTIÓN DE SOLICITUDES
        // ---------------------------------

        composable(Routes.GESTION_SOLICITUDES) {

            val solicitudUiState by solicitudViewModel.uiState.collectAsState()

            // Cargar solicitudes al entrar
            LaunchedEffect(Unit) {
                solicitudViewModel.cargarSolicitudes()
            }

            GestionSolicitudesScreen(
                solicitudes = solicitudUiState.solicitudes,

                onSeleccionarSolicitud = { id ->
                    navController.navigate(
                        Routes.detalleSolicitud(id)
                    )
                },

                onVolver = {
                    navController.popBackStack()
                }
            )
        }

        // ---------------------------------
        // SOLICITUDES ASIGNADAS
        // ---------------------------------

        composable(Routes.SOLICITUDES_ASIGNADAS) {

            val solicitudUiState by solicitudViewModel.uiState.collectAsState()

            LaunchedEffect(Unit) {
                solicitudViewModel.cargarSolicitudes()
            }

            SolicitudesAsignadasScreen(
                solicitudes = solicitudUiState.solicitudes.filter {
                    it.tecnicoId == uiState.userId
                },

                onSeleccionarSolicitud = { id ->
                    navController.navigate("${Routes.REGISTRAR_AVANCE}/$id")
                },

                onVolver = {
                    navController.popBackStack()
                }
            )
        }

        // ---------------------------------
        // REGISTRAR AVANCE
        // ---------------------------------

        composable(
            route = "${Routes.REGISTRAR_AVANCE}/{solicitudId}",
            arguments = listOf(
                navArgument("solicitudId") {
                    type = NavType.StringType
                }
            )
        ) { backStackEntry ->

            val solicitudId = backStackEntry.arguments
                ?.getString("solicitudId")
                ?: return@composable

            val solicitudUiState by solicitudViewModel.uiState.collectAsState()

            LaunchedEffect(solicitudId) {
                solicitudViewModel.obtenerSolicitud(solicitudId)
                solicitudViewModel.cargarHistorial(solicitudId)
            }

            val solicitud = solicitudUiState.solicitudSeleccionada

            if (solicitud != null && solicitud.id == solicitudId) {

                RegistrarAvanceScreen(
                    solicitud = solicitud,
                    historial = solicitudUiState.historial,

                    onRegistrarAvance = { comentario, nuevoEstado ->
                        solicitudViewModel.registrarAvance(
                            id = solicitudId,
                            comentario = comentario,
                            nuevoEstado = nuevoEstado
                        )
                    },

                    onVolver = {
                        navController.popBackStack()
                    }
                )

            } else {

                androidx.compose.material3.CircularProgressIndicator()

            }
        }

        // ---------------------------------
        // CREAR SOLICITUD
        // ---------------------------------

        composable(Routes.CREAR_SOLICITUD) {

            val catalogoUiState by catalogoViewModel.uiState.collectAsState()
            val solicitudUiState by solicitudViewModel.uiState.collectAsState()

            // Cargar categorías y servicios al entrar
            LaunchedEffect(Unit) {
                catalogoViewModel.cargarCatalogos()
            }

            // Volver al panel cuando la solicitud se haya creado
            LaunchedEffect(solicitudUiState.successMessage) {
                if (solicitudUiState.successMessage != null) {
                    solicitudViewModel.limpiarMensajes()
                    navController.popBackStack()
                }
            }

            CrearSolicitudScreen(
                categorias = catalogoUiState.categorias,
                servicios = catalogoUiState.servicios,

                onGuardar = { titulo, descripcion, categoriaId, servicioId ->

                    solicitudViewModel.crearSolicitud(
                        titulo = titulo,
                        descripcion = descripcion,
                        categoriaId = categoriaId,
                        servicioId = servicioId
                    )
                },

                onVolver = {
                    navController.popBackStack()
                }
            )
        }

        // ---------------------------------
        // MIS SOLICITUDES
        // ---------------------------------

        composable(Routes.MIS_SOLICITUDES) {

            val solicitudUiState by solicitudViewModel.uiState.collectAsState()
            val catalogoUiState by catalogoViewModel.uiState.collectAsState()

            // Cargar solicitudes y catálogos
            LaunchedEffect(Unit) {
                solicitudViewModel.cargarSolicitudes()
                catalogoViewModel.cargarCatalogos()
            }

            MisSolicitudesScreen(
                solicitudes = solicitudUiState.solicitudes,

                nombreCategoria = { categoriaId ->
                    catalogoUiState.categorias
                        .firstOrNull { it.id == categoriaId }
                        ?.nombre ?: "Categoría no disponible"
                },

                nombreServicio = { servicioId ->
                    catalogoUiState.servicios
                        .firstOrNull { it.id == servicioId }
                        ?.nombre ?: "Servicio no disponible"
                },

                onSeleccionarSolicitud = { id ->
                    navController.navigate(
                        Routes.detalleSolicitud(id)
                    )
                },

                onVolver = {
                    navController.popBackStack()
                }
            )
        }

        // ---------------------------------
        // DETALLE DE SOLICITUD
        // ---------------------------------

        composable(
            route = Routes.DETALLE_SOLICITUD,
            arguments = listOf(
                navArgument("solicitudId") {
                    type = NavType.StringType
                }
            )
        ) { backStackEntry ->

            val solicitudId = backStackEntry.arguments
                ?.getString("solicitudId")
                ?: return@composable

            val solicitudState by solicitudViewModel.uiState.collectAsState()
            val catalogoState by catalogoViewModel.uiState.collectAsState()
            val evidenciaState by evidenciaViewModel.uiState.collectAsState()

            val context = LocalContext.current

            LaunchedEffect(solicitudId) {
                solicitudViewModel.obtenerSolicitud(solicitudId)
                solicitudViewModel.cargarHistorial(solicitudId)
                catalogoViewModel.cargarCatalogos()
                evidenciaViewModel.cargarEvidencias(solicitudId)
            }

            val solicitud = solicitudState.solicitudSeleccionada

            if (solicitud != null && solicitud.id == solicitudId) {
                DetalleSolicitudScreen(
                    solicitud = solicitud,

                    nombreCategoria = catalogoState.categorias
                        .firstOrNull { it.id == solicitud.categoriaId }
                        ?.nombre ?: "Categoría no disponible",

                    nombreServicio = catalogoState.servicios
                        .firstOrNull { it.id == solicitud.servicioId }
                        ?.nombre ?: "Servicio no disponible",

                    historial = solicitudState.historial,

                    isLoading = solicitudState.isLoading,
                    errorMessage = solicitudState.errorMessage,
                    successMessage = solicitudState.successMessage,

                    mostrarAccionesCliente = uiState.userRole == Rol.CLIENTE.name,

                    mostrarAccionesCoordinador =
                        uiState.userRole == Rol.COORDINADOR.name ||
                                uiState.userRole == Rol.ADMINISTRADOR.name,

                    evidencias = evidenciaState.evidencias,

                    isUploadingEvidence = evidenciaState.isUploading,

                    evidenceError = evidenciaState.errorMessage,

                    evidenceSuccess = evidenciaState.successMessage,

                    onCargarEvidencias = {
                        evidenciaViewModel.cargarEvidencias(solicitudId)
                    },

                    onSubirEvidencia = { uri, descripcion ->

                        evidenciaViewModel.registrarEvidenciaDesdeUri(
                            context = context,
                            solicitudId = solicitudId,
                            uri = uri,
                            descripcion = descripcion
                        )
                    },

                    onAsignarTecnico = {
                        navController.navigate(
                            "${Routes.ASIGNAR_TECNICO}/${solicitud.id}"
                        )
                    },

                    onVerHistorial = {
                        navController.navigate(
                            Routes.historial(solicitud.id)
                        )
                    },

                    onConfirmarResolucion = {
                        solicitudViewModel.actualizarEstado(
                            id = solicitud.id,
                            estado = EstadoSolicitud.CERRADA,
                            comentario = "El cliente confirma la resolución de la solicitud."
                        )
                    },

                    onSolicitarReapertura = {
                        solicitudViewModel.actualizarEstado(
                            id = solicitud.id,
                            estado = EstadoSolicitud.EN_PROCESO,
                            comentario = "El cliente solicita la reapertura de la solicitud."
                        )
                    },

                    onVolver = {
                        solicitudViewModel.limpiarSolicitudSeleccionada()
                        navController.popBackStack()
                    }
                )

            } else {
                androidx.compose.material3.CircularProgressIndicator()
            }
        }

        // ---------------------------------
        // ASIGNAR TÉCNICO
        // ---------------------------------

        composable(
            route = "${Routes.ASIGNAR_TECNICO}/{solicitudId}",
            arguments = listOf(
                navArgument("solicitudId") {
                    type = NavType.StringType
                }
            )
        ) { backStackEntry ->

            val solicitudId = backStackEntry.arguments
                ?.getString("solicitudId")
                ?: return@composable

            val solicitudState by solicitudViewModel.uiState.collectAsState()
            val usuarioState by usuarioViewModel.uiState.collectAsState()

            LaunchedEffect(solicitudId) {
                solicitudViewModel.obtenerSolicitud(solicitudId)
                usuarioViewModel.cargarTecnicos()
            }

            val solicitud = solicitudState.solicitudSeleccionada

            if (solicitud != null && solicitud.id == solicitudId) {

                AsignarTecnicoScreen(
                    solicitud = solicitud,
                    tecnicos = usuarioState.tecnicos,

                    onAsignarTecnico = { tecnicoId ->
                        solicitudViewModel.asignarTecnico(
                            id = solicitud.id,
                            tecnicoId = tecnicoId
                        )
                    },

                    onCambiarPrioridad = { prioridad ->
                        solicitudViewModel.actualizarPrioridad(
                            id = solicitud.id,
                            prioridad = prioridad
                        )
                    },

                    onVolver = {
                        navController.popBackStack()
                    }
                )

            } else {
                androidx.compose.material3.CircularProgressIndicator()
            }
        }

        // ---------------------------------
        // HISTORIAL DE SOLICITUD
        // ---------------------------------

        composable(
            route = Routes.HISTORIAL,
            arguments = listOf(
                navArgument("solicitudId") {
                    type = NavType.StringType
                }
            )
        ) { backStackEntry ->

            val solicitudId = backStackEntry.arguments
                ?.getString("solicitudId")
                ?: return@composable

            val solicitudUiState by solicitudViewModel.uiState.collectAsState()

            // Cargar historial de la solicitud
            LaunchedEffect(solicitudId) {
                solicitudViewModel.cargarHistorial(solicitudId)
            }

            if (solicitudUiState.isLoading) {

                androidx.compose.material3.CircularProgressIndicator()

            } else if (solicitudUiState.errorMessage != null) {

                androidx.compose.material3.Text(
                    text = solicitudUiState.errorMessage
                        ?: "No se pudo cargar el historial."
                )

            } else {

                HistorialScreen(
                    historial = solicitudUiState.historial,
                    onVolver = {
                        navController.popBackStack()
                    }
                )
            }
        }

        // ---------------------------------
        // PUBLICACIONES DE API EXTERNA
        // ---------------------------------

        composable(Routes.EXTERNAL_POSTS) {

            val externalState by externalViewModel.uiState.collectAsState()

            LaunchedEffect(Unit) {
                externalViewModel.cargarPosts()
            }

            ExternalPostsScreen(
                posts = externalState.posts,
                isLoading = externalState.isLoading,
                errorMessage = externalState.errorMessage,

                onRetry = {
                    externalViewModel.cargarPosts()
                },

                onVolver = {
                    navController.popBackStack()
                }
            )
        }

        // ---------------------------------
        // RESUMEN GENERAL
        // ---------------------------------

        composable(Routes.RESUMEN_GENERAL) {

            val solicitudState by solicitudViewModel.uiState.collectAsState()
            val catalogoState by catalogoViewModel.uiState.collectAsState()
            val usuarioState by usuarioViewModel.uiState.collectAsState()

            LaunchedEffect(Unit) {
                solicitudViewModel.cargarSolicitudes()
                catalogoViewModel.cargarCatalogos(incluirInactivos = true)
                usuarioViewModel.cargarTecnicos()
            }

            ResumenGeneralScreen(
                solicitudes = solicitudState.solicitudes,
                usuarios = usuarioState.tecnicos,
                categorias = catalogoState.categorias,
                servicios = catalogoState.servicios,
                onVolver = {
                    navController.popBackStack()
                }
            )
        }
    }
}