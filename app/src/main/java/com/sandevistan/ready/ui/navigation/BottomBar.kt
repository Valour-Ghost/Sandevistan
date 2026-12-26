package com.sandevistan.ready.ui.navigation

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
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
    if (currentRoute !in bottomBarRoutes) return

    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp),
        color = SandColors.Surface,
        border = BorderStroke(1.dp, SandColors.Border)
    ) {
        NavigationBar(
            containerColor = Color.Transparent,
            tonalElevation = 0.dp
        ) {
            bottomBarItems.forEach { item ->
                val selected = currentRoute == item.route
                NavigationBarItem(
                    selected = selected,
                    onClick = {
                        if (!selected) navController.navigateToTab(item.route)
                    },
                    icon = {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(
                                text = if (selected) "●" else "○",
                                style = MaterialTheme.typography.titleMedium,
                                color = if (selected) SandColors.TextPrimary else SandColors.TextMuted
                            )
                            Box(
                                modifier = Modifier
                                    .padding(top = 2.dp)
                                    .width(if (selected) 18.dp else 0.dp)
                                    .height(2.dp)
                                    .clip(RoundedCornerShape(50))
                                    .then(
                                        if (selected) Modifier.padding(0.dp)
                                        else Modifier
                                    )
                            )
                        }
                    },
                    label = {
                        Text(
                            text = item.label,
                            style = MaterialTheme.typography.labelMedium,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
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
}
