package com.sandevistan.ready.ui.navigation

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.sandevistan.ready.ui.theme.SandColors

private data class BottomBarItem(val route: String, val label: String)

private val bottomBarItems = listOf(
    BottomBarItem(SandevistanRoute.Dashboard.route, "Dashboard"),
    BottomBarItem(SandevistanRoute.Modules.route, "Modules"),
    BottomBarItem(SandevistanRoute.Activity.route, "Activity"),
    BottomBarItem(SandevistanRoute.Settings.route, "Settings")
)

@Composable
fun SandevistanBottomBar(navController: NavController) {
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route
    val visible = remember(currentRoute) { currentRoute in bottomBarRoutes }
    if (!visible) return

    NavigationBar(
        modifier = Modifier.fillMaxWidth(),
        containerColor = SandColors.Background,
        contentColor = SandColors.TextPrimary
    ) {
        bottomBarItems.forEach { item ->
            val selected = currentRoute == item.route
            NavigationBarItem(
                selected = selected,
                onClick = {
                    if (!selected) navController.navigateToTab(item.route)
                },
                icon = {
                    Text(
                        text = if (selected) "●" else "○",
                        style = MaterialTheme.typography.titleMedium,
                        color = if (selected) SandColors.TextPrimary else SandColors.TextMuted
                    )
                },
                label = {
                    Text(
                        text = item.label,
                        style = MaterialTheme.typography.labelSmall,
                        maxLines = 1,
                        color = if (selected) SandColors.TextPrimary else SandColors.TextMuted
                    )
                },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = SandColors.TextPrimary,
                    selectedTextColor = SandColors.TextPrimary,
                    unselectedIconColor = SandColors.TextMuted,
                    unselectedTextColor = SandColors.TextMuted,
                    indicatorColor = SandColors.SurfaceElevated
                )
            )
        }
    }
}
