package com.sandevistan.ready.ui.screens

import android.os.Build
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.lifecycleScope
import androidx.navigation.NavController
import com.sandevistan.ready.core.data.ActivityRepository
import com.sandevistan.ready.core.model.ModuleDescriptor
import com.sandevistan.ready.core.model.OperatingMode
import com.sandevistan.ready.core.model.RootStatus
import com.sandevistan.ready.core.registry.ModuleRegistry
import com.sandevistan.ready.ui.components.CapabilityListItem
import com.sandevistan.ready.ui.components.ModuleCard
import com.sandevistan.ready.ui.components.SectionDivider
import com.sandevistan.ready.ui.components.TerminalSectionCard
import com.sandevistan.ready.ui.components.TerminalText
import com.sandevistan.ready.ui.viewmodel.SandevistanViewModel

val modules: List<ModuleDescriptor> = ModuleRegistry.modules

@Composable
fun DashboardScreen(padding: PaddingValues, navController: NavController) {
    val viewModel: SandevistanViewModel = viewModel()
    val entries by remember { mutableStateOf(viewModel.activityEntries) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(padding)
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        TerminalText(text = "SANDEVISTAN", color = Color.White, fontSize = 28.sp, bold = true)
        TerminalText(text = "CYBERSECURITY OPERATIONS TERMINAL", color = Color(0xFF9E9E9E), fontSize = 13.sp)
        SectionDivider()

        TerminalSectionCard(
            title = "DEVICE STATUS",
            content = {
                TerminalText(text = "Manufacturer: ${Build.MANUFACTURER}", fontSize = 13.sp)
                TerminalText(text = "Model: ${Build.MODEL}", fontSize = 13.sp)
                TerminalText(text = "Device: ${Build.DEVICE}", fontSize = 13.sp)
                TerminalText(text = "Board: ${Build.BOARD}", fontSize = 13.sp)
                TerminalText(text = "Hardware: ${Build.HARDWARE}", fontSize = 13.sp)
                TerminalText(text = "Android: ${Build.VERSION.RELEASE} (SDK ${Build.VERSION.SDK_INT})", fontSize = 13.sp)
                TerminalText(text = "Security Patch: ${Build.VERSION.SECURITY_PATCH}", fontSize = 13.sp)
                TerminalText(text = "ABIs: ${Build.SUPPORTED_ABIS.joinToString(", ")}", fontSize = 13.sp)
            }
        )
        SectionDivider()

        TerminalSectionCard(
            title = "ROOT MODE STATUS",
            content = {
                TerminalText(text = "Mode: ${OperatingMode.NON_ROOT.label}", color = Color(0xFF9E9E9E), fontSize = 13.sp)
                TerminalText(text = "Status: NOT ENABLED", color = Color.Gray, fontSize = 13.sp)
                TerminalText(text = "Root: NOT VERIFIED - strict non-root enforcement active", color = Color.Gray, fontSize = 13.sp)
            }
        )
        SectionDivider()

        TerminalSectionCard(
            title = "MODULE AVAILABILITY",
            content = {
                modules.forEach { m ->
                    TerminalText(
                        text = "${m.index}. ${m.name} - [${m.status.badge}]",
                        color = Color(0xFF9E9E9E),
                        fontSize = 13.sp
                    )
                }
            }
        )
        SectionDivider()

        TerminalSectionCard(
            title = "RECENT ACTIVITY",
            content = {
                if (entries.isEmpty()) {
                    TerminalText(text = "No activity recorded yet.", color = Color(0xFF9E9E9E), fontSize = 13.sp)
                } else {
                    entries.take(5).forEach { entry ->
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            TerminalText(text = entry.status, color = Color(0xFF9E9E9E), fontSize = 12.sp)
                            Spacer(Modifier.width(8.dp))
                            TerminalText(text = entry.action, color = Color.White, fontSize = 12.sp)
                        }
                    }
                }
            }
        )
        SectionDivider()

        TerminalSectionCard(
            title = "QUICK NAVIGATION",
            content = {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Button(
                        onClick = { navController.navigate("modules") },
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1A1A1A), contentColor = Color.White)
                    ) { Text("Modules") }
                    Button(
                        onClick = { navController.navigate("activity") },
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1A1A1A), contentColor = Color.White)
                    ) { Text("Activity") }
                    Button(
                        onClick = { navController.navigate("settings") },
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1A1A1A), contentColor = Color.White)
                    ) { Text("Settings") }
                }
            }
        )
    }
}

@Composable
fun ModulesScreen(navController: NavController) {
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp).verticalScroll(rememberScrollState())
    ) {
        TerminalText(text = "MODULES", color = Color.White, fontSize = 22.sp, bold = true)
        TerminalText(text = "Select a module to open its dedicated screen.", color = Color(0xFF9E9E9E), fontSize = 13.sp)
        SectionDivider()
        modules.forEach { m ->
            ModuleCard(
                descriptor = m,
                onClick = { navController.navigate("module/${m.id}") },
                modifier = Modifier.padding(vertical = 8.dp)
            )
        }
        SectionDivider()
        Button(
            onClick = { navController.popBackStack("dashboard", inclusive = false) },
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1A1A1A), contentColor = Color.White)
        ) { Text("Back to Dashboard") }
    }
}

@Composable
fun ModuleScreen(id: String, onBack: () -> Unit) {
    val m = modules.firstOrNull { it.id == id } ?: modules.first()
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp).verticalScroll(rememberScrollState())
    ) {
        TerminalText(text = m.name.uppercase(), color = Color.White, fontSize = 22.sp, bold = true)
        TerminalText(text = m.codeName, color = Color(0xFF9E9E9E), fontSize = 13.sp)
        TerminalText(text = m.category, color = Color(0xFF9E9E9E), fontSize = 11.sp)
        SectionDivider()
        TerminalSectionCard(
            title = "DESCRIPTION",
            content = {
                TerminalText(text = m.description, color = Color.White, fontSize = 13.sp)
            }
        )
        SectionDivider()
        TerminalSectionCard(
            title = "OPERATING MODE",
            content = {
                TerminalText(text = "Default: ${m.defaultMode.label}", color = Color(0xFF9E9E9E), fontSize = 13.sp)
                TerminalText(text = "Root: ${RootStatus.NOT_ENABLED.display}", color = Color.Gray, fontSize = 13.sp)
            }
        )
        SectionDivider()
        TerminalSectionCard(
            title = "CAPABILITIES",
            content = {
                if (m.capabilities.isEmpty()) {
                    TerminalText(text = "No capabilities declared.", color = Color(0xFF9E9E9E), fontSize = 12.sp)
                } else {
                    m.capabilities.forEach { cap ->
                        CapabilityListItem(capability = cap, modifier = Modifier.fillMaxWidth())
                    }
                }
            }
        )
        SectionDivider()
        TerminalSectionCard(
            title = "IMPLEMENTATION STATUS",
            content = {
                TerminalText(text = m.status.badge, color = Color(0xFF9E9E9E), fontSize = 16.sp, bold = true)
                TerminalText(text = "No fabricated results will be displayed.", color = Color.Gray, fontSize = 12.sp)
            }
        )
        SectionDivider()
        Button(
            onClick = onBack,
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1A1A1A), contentColor = Color.White)
        ) { Text("Back to Dashboard") }
    }
}

@Composable
fun ActivityScreen() {
    val viewModel: SandevistanViewModel = viewModel()
    val entries by remember { mutableStateOf(viewModel.activityEntries) }

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp).verticalScroll(rememberScrollState())
    ) {
        TerminalText(text = "ACTIVITY", color = Color.White, fontSize = 22.sp, bold = true)
        TerminalText(text = "Local activity log and operation history.", color = Color(0xFF9E9E9E), fontSize = 13.sp)
        SectionDivider()
        if (entries.isEmpty()) {
            TerminalSectionCard(
                title = "EMPTY STATE",
                content = {
                    TerminalText(text = "No activity has been recorded yet.", color = Color(0xFF9E9E9E), fontSize = 14.sp)
                    TerminalText(text = "Activity entries will appear here as modules are used.", color = Color.Gray, fontSize = 12.sp)
                }
            )
        } else {
            entries.forEach { entry ->
                Card(
                    modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFF0D0D0D))
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            TerminalText(text = entry.source, color = Color.White, fontSize = 13.sp, bold = true)
                            TerminalText(text = entry.status, color = Color(0xFF9E9E9E), fontSize = 11.sp)
                        }
                        Spacer(Modifier.height(4.dp))
                        TerminalText(text = entry.action, color = Color.White, fontSize = 13.sp)
                        Spacer(Modifier.height(4.dp))
                        TerminalText(text = entry.details, color = Color(0xFF9E9E9E), fontSize = 11.sp)
                    }
                }
            }
        }
        SectionDivider()
        Button(
            onClick = { viewModel.clearActivity() },
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1A1A1A), contentColor = Color.White)
        ) { Text("Clear Log") }
    }
}

@Composable
fun SettingsScreen() {
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp).verticalScroll(rememberScrollState())
    ) {
        TerminalText(text = "SETTINGS", color = Color.White, fontSize = 22.sp, bold = true)
        TerminalText(text = "Application configuration and device information.", color = Color(0xFF9E9E9E), fontSize = 13.sp)
        SectionDivider()

        TerminalSectionCard(
            title = "APPLICATION INFORMATION",
            content = {
                TerminalText(text = "Name: SANDEVISTAN", color = Color.White, fontSize = 13.sp)
                TerminalText(text = "Package: com.sandevistan.ready", color = Color.White, fontSize = 13.sp)
                TerminalText(text = "Version: 1.0.0 (build 1)", color = Color.White, fontSize = 13.sp)
                TerminalText(text = "Language: Kotlin", color = Color.White, fontSize = 13.sp)
                TerminalText(text = "UI: Jetpack Compose", color = Color.White, fontSize = 13.sp)
            }
        )
        SectionDivider()

        TerminalSectionCard(
            title = "DEVICE INFORMATION",
            content = {
                TerminalText(text = "Android: ${Build.VERSION.RELEASE} (API ${Build.VERSION.SDK_INT})", color = Color.White, fontSize = 13.sp)
                TerminalText(text = "Manufacturer: ${Build.MANUFACTURER}", color = Color.White, fontSize = 13.sp)
                TerminalText(text = "Model: ${Build.MODEL}", color = Color.White, fontSize = 13.sp)
                TerminalText(text = "Device: ${Build.DEVICE}", color = Color.White, fontSize = 13.sp)
                TerminalText(text = "Board: ${Build.BOARD}", color = Color.White, fontSize = 13.sp)
                TerminalText(text = "Hardware: ${Build.HARDWARE}", color = Color.White, fontSize = 13.sp)
                TerminalText(text = "Security Patch: ${Build.VERSION.SECURITY_PATCH}", color = Color.White, fontSize = 13.sp)
                TerminalText(text = "ABIs: ${Build.SUPPORTED_ABIS.joinToString(", ")}", color = Color.White, fontSize = 13.sp)
            }
        )
        SectionDivider()

        TerminalSectionCard(
            title = "OPERATING MODE INFORMATION",
            content = {
                TerminalText(text = "Default Mode: ${OperatingMode.NON_ROOT.label}", color = Color.White, fontSize = 13.sp)
                TerminalText(text = "Description: ${OperatingMode.NON_ROOT.description}", color = Color(0xFF9E9E9E), fontSize = 12.sp)
                TerminalText(text = "Root Mode: ${RootStatus.NOT_ENABLED.display}", color = Color.Gray, fontSize = 13.sp)
                TerminalText(text = "Root Detail: ${RootStatus.NOT_ENABLED.detail}", color = Color.Gray, fontSize = 12.sp)
                TerminalText(text = "Privileged commands: None requested", color = Color.Gray, fontSize = 12.sp)
                TerminalText(text = "Core functionality does not depend on root.", color = Color(0xFF9E9E9E), fontSize = 12.sp)
            }
        )
        SectionDivider()

        TerminalSectionCard(
            title = "THEME INFORMATION",
            content = {
                TerminalText(text = "Theme: Monochrome Terminal", color = Color.White, fontSize = 13.sp)
                TerminalText(text = "Background: Deep black (#000000)", color = Color(0xFF9E9E9E), fontSize = 12.sp)
                TerminalText(text = "Primary Text: White (#FFFFFF)", color = Color(0xFF9E9E9E), fontSize = 12.sp)
                TerminalText(text = "Secondary Text: Neutral grey (#9E9E9E)", color = Color(0xFF9E9E9E), fontSize = 12.sp)
                TerminalText(text = "Borders: Monochrome (#333333)", color = Color(0xFF9E9E9E), fontSize = 12.sp)
                TerminalText(text = "Typography: Monospaced for terminal elements", color = Color(0xFF9E9E9E), fontSize = 12.sp)
                TerminalText(text = "No colored glow or accent colors.", color = Color.Gray, fontSize = 12.sp)
            }
        )
        SectionDivider()

        TerminalSectionCard(
            title = "VERSION INFORMATION",
            content = {
                TerminalText(text = "App Version: 1.0.0", color = Color.White, fontSize = 13.sp)
                TerminalText(text = "Version Code: 1", color = Color.White, fontSize = 13.sp)
                TerminalText(text = "Milestone: 1 - Dashboard & Navigation", color = Color.White, fontSize = 13.sp)
                TerminalText(text = "Min SDK: 26 (Android 8.0)", color = Color.White, fontSize = 13.sp)
                TerminalText(text = "Target SDK: 35 (Android 16)", color = Color.White, fontSize = 13.sp)
            }
        )
        SectionDivider()

        Button(
            onClick = { /* placeholder */ },
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1A1A1A), contentColor = Color.White)
        ) { Text("Back to Dashboard") }
    }
}
