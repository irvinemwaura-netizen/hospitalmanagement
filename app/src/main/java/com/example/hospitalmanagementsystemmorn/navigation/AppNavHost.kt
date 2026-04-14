package com.example.hospitalmanagementsystemmorn.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.hospitalmanagementsystemmorn.ui.theme.screens.dashboard.DashboardScreen
import com.example.hospitalmanagementsystemmorn.ui.theme.screens.register.RegisterScreen
import com.example.hospitalmanagementsystemmorn.ui.theme.screens.login.LoginScreen
import com.example.hospitalmanagementsystemmorn.ui.theme.screens.patient.AddPatientScreen

@Composable
fun AppNavHost(
    navController: NavHostController = rememberNavController(),
    startDestination: String = ROUTE_ADD_PATIENT
) {
    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        composable(ROUTE_LOGIN) {
            LoginScreen(navController = navController)
        }

        composable(ROUTE_REGISTER) {
            RegisterScreen(navController = navController)
        }

        composable(ROUTE_DASHBOARD) {
            DashboardScreen(navController)
        }
        composable(ROUTE_ADD_PATIENT) {
            AddPatientScreen(navController)
        }
    }
}