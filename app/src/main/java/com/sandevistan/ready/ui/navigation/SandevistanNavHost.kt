package com.sandevistan.ready.ui.navigation

import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.lifecycle.viewmodel.compose.viewModel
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
import com.sandevistan.ready.ui.viewmodel.SandevistanViewModel

@Composable
fun SandevistanNavHost() {
    val navController = rememberNavController()
    val viewModel: SandevistanViewModel = viewModel()
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = { SandevistanBottomBar(navController) },
        containerColor = Color.Black
    ) { padding ->
        NavHost(
            navController = navController,
            startDestination = SandevistanRoute.Dashboard.route,
            modifier = Modifier.fillMaxSize(),
            enterTransition = { EnterTransition.None },
            exitTransition = { ExitTransition.None },
            popEnterTransition = { EnterTransition.None },
            popExitTransition = { ExitTransition.None }
        ) {
            composable(SandevistanRoute.Dashboard.route) {
                DashboardScreen(
                    padding = padding,
                    navController = navController,
                    viewModel = viewModel
                )
            }
            composable(SandevistanRoute.Modules.route) {
                ModulesScreen(
                    padding = padding,
                    onModuleClick = { moduleId ->
                        navController.navigate(SandevistanRoute.ModuleDetail.create(moduleId))
                    }
                )
            }
            composable(SandevistanRoute.Activity.route) {
                ActivityScreen(
                    padding = padding,
                    viewModel = viewModel
                )
            }
            composable(SandevistanRoute.Settings.route) {
                SettingsScreen(
                    padding = padding,
                    viewModel = viewModel,
                    onBackToDashboard = { navController.navigateToTab(SandevistanRoute.Dashboard.route) }
                )
            }
            composable(
                route = SandevistanRoute.ModuleDetail.route,
                arguments = listOf(navArgument(SandevistanRoute.ModuleDetail.ARG_MODULE_ID) {
                    type = NavType.StringType
                })
            ) { backStack ->
                val id = backStack.arguments?.getString(SandevistanRoute.ModuleDetail.ARG_MODULE_ID) ?: ""
                ModuleScreen(
                    id = id,
                    padding = padding,
                    viewModel = viewModel,
                    onBack = { navController.popBackStack() }
                )
            }
        }
    }
}
