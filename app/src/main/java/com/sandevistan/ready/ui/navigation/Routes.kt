package com.sandevistan.ready.ui.navigation

sealed class SandevistanRoute(val route: String) {
    data object Dashboard : SandevistanRoute("dashboard")
    data object Modules : SandevistanRoute("modules")
    data object Activity : SandevistanRoute("activity")
    data object Settings : SandevistanRoute("settings")

    data object ModuleDetail : SandevistanRoute("module/{moduleId}") {
        const val ARG_MODULE_ID = "moduleId"
        fun create(moduleId: String): String = "module/$moduleId"
    }
}

val bottomBarRoutes: Set<String> = setOf(
    SandevistanRoute.Dashboard.route,
    SandevistanRoute.Modules.route,
    SandevistanRoute.Activity.route,
    SandevistanRoute.Settings.route
)
