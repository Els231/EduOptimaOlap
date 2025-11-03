package com.example.eduoptimaolap

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.navigation.NavDestination
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.eduoptimaolap.ui.screens.auth.LoginScreen
import com.example.eduoptimaolap.ui.screens.auth.RegisterScreen
import com.example.eduoptimaolap.ui.screens.dashboard.DashboardScreen
import com.example.eduoptimaolap.ui.screens.estudiantes.EstudianteListScreen
import com.example.eduoptimaolap.ui.screens.matriculas.MatriculaListScreen
import com.example.eduoptimaolap.ui.screens.notas.NotaListScreen

@Composable
fun AppNavigation(navController: NavHostController = rememberNavController()) {
    val currentBackStack by navController.currentBackStackEntryAsState()
    val currentDestination = currentBackStack?.destination

    // Determinar si mostrar el menú lateral (no mostrar en login/register)
    val showBottomBar = when (currentDestination?.route) {
        "login", "register" -> false
        else -> true
    }

    Scaffold(
        bottomBar = {
            if (showBottomBar) {
                NavigationBar {
                    val navBackStackEntry by navController.currentBackStackEntryAsState()
                    val currentDestination = navBackStackEntry?.destination

                    listOf(
                        NavItem(Destination.Dashboard, Icons.Default.Dashboard, "Dashboard"),
                        NavItem(Destination.Estudiantes, Icons.Default.School, "Estudiantes"),
                        NavItem(Destination.Matriculas, Icons.Default.Assignment, "Matrículas"),
                        NavItem(Destination.Notas, Icons.Default.Grade, "Notas"),
                    ).forEach { navItem ->
                        NavigationBarItem(
                            icon = { Icon(navItem.icon, contentDescription = navItem.title) },
                            label = { Text(navItem.title) },
                            selected = currentDestination?.hierarchy?.any { it.route == navItem.destination.route } == true,
                            onClick = {
                                navController.navigate(navItem.destination.route) {
                                    // Configuración de navegación para evitar múltiples instancias
                                    launchSingleTop = true
                                    restoreState = true

                                    // Pop up to the start destination of the graph to
                                    // avoid building up a large stack of destinations
                                    // on the back stack as users select items
                                    popUpTo(navController.graph.findStartDestination().id) {
                                        saveState = true
                                    }
                                }
                            }
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Destination.Login.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(Destination.Login.route) {
                LoginScreen(
                    onLoginSuccess = {
                        navController.navigate(Destination.Dashboard.route) {
                            popUpTo(Destination.Login.route) { inclusive = true }
                        }
                    },
                    onNavigateToRegister = {
                        navController.navigate(Destination.Register.route)
                    }
                )
            }

            composable(Destination.Register.route) {
                RegisterScreen(
                    onRegisterSuccess = {
                        navController.navigate(Destination.Dashboard.route) {
                            popUpTo(Destination.Register.route) { inclusive = true }
                        }
                    },
                    onNavigateToLogin = {
                        navController.navigate(Destination.Login.route) {
                            popUpTo(Destination.Register.route) { inclusive = true }
                        }
                    }
                )
            }

            composable(Destination.Dashboard.route) {
                DashboardScreen(
                    onEstudiantesClick = { navController.navigate(Destination.Estudiantes.route) },
                    onMatriculasClick = { navController.navigate(Destination.Matriculas.route) },
                    onNotasClick = { navController.navigate(Destination.Notas.route) },
                    onLogout = {
                        navController.navigate(Destination.Login.route) {
                            popUpTo(0)
                        }
                    }
                )
            }

            composable(Destination.Estudiantes.route) {
                EstudianteListScreen(
                    onBackClick = { navController.popBackStack() }
                )
            }

            composable(Destination.Matriculas.route) {
                MatriculaListScreen(
                    onBackClick = { navController.popBackStack() }
                )
            }

            composable(Destination.Notas.route) {
                NotaListScreen(
                    onBackClick = { navController.popBackStack() }
                )
            }
        }
    }
}

// Definición de destinos de navegación
sealed class Destination(val route: String) {
    object Login : Destination("login")
    object Register : Destination("register")
    object Dashboard : Destination("dashboard")
    object Estudiantes : Destination("estudiantes")
    object Matriculas : Destination("matriculas")
    object Notas : Destination("notas")
}

data class NavItem(
    val destination: Destination,
    val icon: androidx.compose.ui.graphics.vector.ImageVector,
    val title: String
)