package com.example.literack

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.literack.data.LiterackTheme
import com.literack.screen.DaftarScreen
import com.literack.screen.LoginScreen
import com.literack.screen.DashboardScreen // Placeholder

// Route Definitions
object Routes {
    const val LOGIN = "login"
    const val REGISTER = "register"
    const val DASHBOARD = "dashboard"
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            LiterackTheme {
                LiterackApp()
            }
        }
    }
}

@Composable
fun LiterackApp() {
    val navController = rememberNavController()

    // Using a simple in-memory ViewModel for state management
    // In a real app, use Hilt/Koin for proper dependency injection
    val viewModel = AuthViewModel()

    NavHost(navController = navController, startDestination = Routes.LOGIN) {
        composable(Routes.LOGIN) {
            LoginScreen(
                viewModel = viewModel,
                onNavigateToRegister = { navController.navigate(Routes.REGISTER) },
                onLoginSuccess = { navController.navigate(Routes.DASHBOARD) }
            )
        }
        composable(Routes.REGISTER) {
            DaftarScreen(
                viewModel = viewModel,
                onNavigateToLogin = { navController.navigate(Routes.LOGIN) },
                onRegistrationSuccess = { navController.navigate(Routes.DASHBOARD) } // Navigate after auto-login
            )
        }
        composable(Routes.DASHBOARD) {
            // Placeholder Dashboard
            DashboardScreen(
                viewModel = viewModel,
                onLogout = {
                    viewModel.handleLogout()
                    navController.navigate(Routes.LOGIN) {
                        popUpTo(Routes.LOGIN) { inclusive = true }
                    }
                }
            )
        }
    }
}