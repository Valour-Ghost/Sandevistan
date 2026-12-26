package com.sandevistan.ready.ui.navigation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Icon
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
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.sandevistan.ready.ui.theme.SandColors

private data class BottomBarItem(
    val route: String,
    val label: String,
    val icon: ImageVector
)

private val bottomBarItems = listOf(
    BottomBarItem(SandevistanRoute.Dashboard.route, "Dashboard", Icons.Filled.Home),
    BottomBarItem(SandevistanRoute.Modules.route, "Modules", Icons.Filled.Menu),
    BottomBarItem(SandevistanRoute.Activity.route, "Activity", Icons.Filled.List),
    BottomBarItem(SandevistanRoute.Settings.route, "Settings", Icons.Filled.Settings)
)

@Composable
fun SandevistanBottomBar(navController: NavController) {
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route
    if (currentRoute !in bottomBarRoutes) return
    val borderColor = SandColors.BorderStrong

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .navigationBarsPadding()
            .drawBehind {
                drawLine(
                    color = borderColor,
                    start = Offset.Zero,
                    end = Offset(size.width, 0f),
                    strokeWidth = 1.dp.toPx()
                )
            },
        shape = RectangleShape,
        color = SandColors.Surface,
        shadowElevation = 0.dp
    ) {
        NavigationBar(
            containerColor = SandColors.Surface,
            tonalElevation = 0.dp,
            windowInsets = WindowInsets(0, 0, 0, 0)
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
                            Box(
                                Modifier
                                    .size(width = 24.dp, height = 2.dp)
                                    .background(if (selected) SandColors.TextPrimary else Color.Transparent)
                            )
                            Spacer(Modifier.height(5.dp))
                            Icon(
                                imageVector = item.icon,
                                contentDescription = item.label,
                                tint = if (selected) SandColors.TextPrimary else SandColors.TextMuted,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    },
                    label = {
                        Text(
                            text = item.label.uppercase(),
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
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
                        indicatorColor = Color.Transparent
                    )
                )
            }
        }
    }
}
