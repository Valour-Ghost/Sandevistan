package com.sandevistan.ready.ui.navigation

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.sandevistan.ready.ui.theme.TerminalSurface

val bottomBarItems = listOf(
    "dashboard" to "Dashboard",
    "modules" to "Modules",
    "activity" to "Activity",
    "settings" to "Settings"
)

@Composable
fun SandevistanBottomBar(navController: NavController) {
    TerminalSurface(modifier = Modifier.fillMaxWidth()) {
        NavigationBar(containerColor = Color.Black) {
            bottomBarItems.forEach { (route, label) ->
                val current = navController.currentBackStackEntryAsState().value?.destination?.route
                val selected = current == route
                NavigationBarItem(
                    selected = selected,
                    onClick = {
                        if (current != route) {
                            navController.navigate(route) {
                                popUpTo("dashboard") { saveState = true }
                                launchSingleTop = true
                                restoreState = true
                            }
                        }
                    },
                    icon = {
                        Text(
                            text = if (selected) "\u25CF" else "\u25CB",
                            color = if (selected) Color.White else Color(0xFF666666),
                            fontSize = 20.sp,
                            modifier = Modifier.align(Alignment.CenterVertically)
                        )
                    },
                    label = {
                        Text(
                            text = label,
                            color = if (selected) Color.White else Color(0xFF666666),
                            fontSize = 11.sp
                        )
                    },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = Color.White,
                        selectedTextColor = Color.White,
                        unselectedIconColor = Color(0xFF666666),
                        unselectedTextColor = Color(0xFF666666),
                        indicatorColor = Color(0xFF1A1A1A)
                    )
                )
            }
        }
    }
}
