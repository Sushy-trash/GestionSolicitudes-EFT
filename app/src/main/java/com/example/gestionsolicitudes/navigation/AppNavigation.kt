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

import com.example.gestionsolicitudes.ui.screen.cliente.ClienteScreen
import com.example.gestionsolicitudes.ui.screen.coordinador.CoordinadorScreen
import com.example.gestionsolicitudes.ui.screen.tecnico.TecnicoScreen
import com.example.gestionsolicitudes.ui.screen.administrador.AdminScreen

import com.example.gestionsolicitudes.model.Rol

import com.example.gestionsolicitudes.data.repository.SolicitudRepository
import com.example.gestionsolicitudes.viewmodel.SolicitudViewModel
import com.example.gestionsolicitudes.viewmodel.SolicitudViewModelFactory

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

// Factory de solicitudes
    val solicitudFactory = SolicitudViewModelFactory(
        solicitudRepository
    )

// ViewModel de solicitudes
    val solicitudViewModel: SolicitudViewModel = viewModel(
        factory = solicitudFactory
    )

    val factory = AuthViewModelFactory(authRepository)

    val authViewModel: AuthViewModel = viewModel(
        factory = factory
    )

    val uiState by authViewModel.uiState.collectAsState()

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
                    navController.navigate(Routes.HISTORIAL)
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
                    navController.navigate(Routes.HISTORIAL)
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
    }
}