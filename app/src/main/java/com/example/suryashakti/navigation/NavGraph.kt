package com.example.suryashakti.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.*
import com.example.suryashakti.ui.screens.DashboardScreen
import com.example.suryashakti.ui.screens.InputScreen
import com.example.suryashakti.ui.screens.LoginScreen
import com.example.suryashakti.ui.screens.Report30DaysScreen
import com.example.suryashakti.ui.screens.ReportScreen
import com.example.suryashakti.viewmodel.EnergyViewModel

@Composable
fun NavGraph(
    viewModel: EnergyViewModel
) {

    val navController = rememberNavController()

    NavHost(
        navController = navController,

        // START PAGE
        startDestination = "login"
    ) {

        composable("login") {

            LoginScreen(

                onLoginSuccess = {

                    navController.navigate("dashboard")
                }
            )
        }

        composable("dashboard") {

            DashboardScreen(

                viewModel = viewModel,

                onNavigateToInput = {

                    navController.navigate("input")
                },

                onNavigateToReport = {

                    navController.navigate("report")
                },

                onNavigateTo30DayReport = {

                    navController.navigate("30day")
                }
            )
        }

        composable("input") {

            InputScreen(

                viewModel = viewModel,

                onBack = {

                    navController.popBackStack()
                }
            )
        }

        composable("report") {

            ReportScreen(

                viewModel = viewModel,

                onBack = {

                    navController.popBackStack()
                }
            )
        }

        composable("30day") {

            Report30DaysScreen(

                viewModel = viewModel,

                onBack = {

                    navController.popBackStack()
                }
            )
        }
    }
}