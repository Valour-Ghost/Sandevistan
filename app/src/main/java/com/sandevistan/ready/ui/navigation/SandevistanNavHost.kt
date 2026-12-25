package com.sandevistan.ready.ui.navigation

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.sandevistan.ready.ui.screens.ActivityScreen
import com.sandevistan.ready.ui.screens.DashboardScreen
import com.sandevistan.ready.ui.screens.ModuleScreen
import com.sandevistan.ready.ui.screens.ModulesScreen
import com.sandevistan.ready.ui.screens.SettingsScreen
import com.sandevistan.ready.ui.theme.TerminalSurface

@Composable
fun SandevistanNavHost() {
    val navController = rememberNavController()
    Scaffold(
        bottomBar = { SandevistanBottomBar(navController) }
    ) { padding ->
        TerminalSurface(modifier = Modifier.fillMaxSize()) {
            NavHost(navController = navController, startDestination = "dashboard") {
                composable("dashboard") { DashboardScreen(padding, navController) }
                composable("modules") { ModulesScreen(navController) }
                composable("activity") { ActivityScreen() }
                composable("settings") { SettingsScreen() }
                composable(
                    "module/{id}",
                    arguments = listOf(navArgument("id") { type = NavType.StringType })
                ) { backStack ->
                    val id = backStack.arguments?.getString("id") ?: ""
                    ModuleScreen(id = id, onBack = {
                        navController.popBackStack("dashboard", inclusive = false)
                    })
                }
            }
        }
    }
}
