package com.example.test.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.test.ui.screens.EmailLoginScreen
import com.example.test.ui.screens.LoginScreen
import com.example.test.ui.screens.PhoneLoginScreen
import com.example.test.ui.screens.RegisterScreen

sealed class Screen(val route: String) {
    object Login : Screen("login")
    object EmailLogin : Screen("email_login")
    object PhoneLogin : Screen("phone_login")
    object Register : Screen("register")
}

@Composable
fun AppNavGraph(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Screen.Login.route
    ) {
        // Màn hình Login
        composable(Screen.Login.route) {
            LoginScreen(
                onNavigateToEmail = {
                    navController.navigate(Screen.EmailLogin.route)
                },
                onNavigateToPhone = {
                    navController.navigate(Screen.PhoneLogin.route)
                },
                onNavigateToRegister = {
                    navController.navigate(Screen.Register.route)
                }
            )
        }

        // Màn hình EmailLogin
        composable(Screen.EmailLogin.route) {
            EmailLoginScreen(
                onBack = {
                    navController.popBackStack() // 👈 quay về LoginScreen
                }
            )
        }

        // Màn hình PhoneLogin
        composable(Screen.PhoneLogin.route) {
            PhoneLoginScreen(
                onBack = {
                    navController.popBackStack()
                }
            )
        }

        // Màn hình Register
        composable(Screen.Register.route) {
            RegisterScreen(
                onBack = {
                    navController.popBackStack()
                },
                onLoginNow = {
                    // Quay lại LoginScreen
                    navController.popBackStack(Screen.Login.route, false)
                }
            )
        }
    }
}
