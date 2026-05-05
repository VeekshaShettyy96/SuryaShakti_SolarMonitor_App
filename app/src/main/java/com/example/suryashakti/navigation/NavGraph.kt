package com.example.suryashakti.navigation

import androidx.compose.runtime.*
import com.example.suryashakti.ui.screens.DashboardScreen
import com.example.suryashakti.ui.screens.InputScreen
import com.example.suryashakti.ui.screens.ReportScreen
import com.example.suryashakti.viewmodel.EnergyViewModel

@Composable
fun NavGraph(
    viewModel: EnergyViewModel
) {

    var screen by remember {
        mutableStateOf("dashboard")
    }

    when (screen) {

        "dashboard" -> {

            DashboardScreen(
                viewModel = viewModel,

                onNavigateToInput = {
                    screen = "input"
                },

                onNavigateToReport = {
                    screen = "report"
                }
            )
        }

        "input" -> {

            InputScreen(
                viewModel = viewModel,

                onBack = {
                    screen = "dashboard"
                }
            )
        }

        "report" -> {

            ReportScreen(
                viewModel = viewModel,

                onBack = {
                    screen = "dashboard"
                }
            )
        }
    }
}