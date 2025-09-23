package com.example.test.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.test.ui.screens.*

sealed class Screen(val route: String) {
    object Login : Screen("login")
    object EmailLogin : Screen("email_login")
    object PhoneLogin : Screen("phone_login")
    object Register : Screen("register")
    object OtpVerification : Screen("otp_verification/{phone}") {
        fun createRoute(phone: String) = "otp_verification/$phone"
    }
}

@Composable
fun AppNavGraph(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Screen.Login.route
    ) {
        // Login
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

        // EmailLogin
        composable(Screen.EmailLogin.route) {
            EmailLoginScreen(
                onBack = { navController.popBackStack() }
            )
        }

        // PhoneLogin
        composable(Screen.PhoneLogin.route) {
            PhoneLoginScreen(
                onBack = { navController.popBackStack() },
                onRequestOtp = { phone ->
                    navController.navigate(Screen.OtpVerification.createRoute(phone))
                }
            )
        }

        // Register
        composable(Screen.Register.route) {
            RegisterScreen(
                onBack = { navController.popBackStack() },
                onLoginNow = { navController.popBackStack(Screen.Login.route, false) }
            )
        }

        // OtpVerification
        composable(Screen.OtpVerification.route) { backStackEntry ->
            val phone = backStackEntry.arguments?.getString("phone") ?: ""
            OtpVerificationScreen(
                phoneNumber = phone,
                onBack = { navController.popBackStack() }
            )
        }
    }
}
