package com.sandevistan.ready.core.model

import androidx.compose.runtime.Immutable

enum class OperatingMode(val label: String, val description: String) {
    NON_ROOT(
        label = "NON-ROOT",
        description = "Standard unprivileged sandbox execution (Default). Core application operation."
    ),
    ROOT(
        label = "ROOT (OPTIONAL)",
        description = "Elevated execution capabilities for specialized kernel/raw socket operations."
    )
}

enum class RootStatus(val display: String, val detail: String) {
    NOT_ENABLED(
        display = "NOT ENABLED",
        detail = "Application operating in standard non-root mode. No privileged calls requested."
    ),
    NOT_VERIFIED(
        display = "NOT VERIFIED",
        detail = "Device su binary not checked. Strict non-root enforcement active."
    )
}

enum class ImplementationStatus(val badge: String) {
    NOT_IMPLEMENTED("NOT IMPLEMENTED"),
    NOT_AVAILABLE("NOT AVAILABLE")
}

@Immutable
data class Capability(
    val id: String,
    val name: String,
    val requiredMode: OperatingMode = OperatingMode.NON_ROOT,
    val requiredPermissions: List<String> = emptyList(),
    val description: String
)

@Immutable
data class ModuleDescriptor(
    val id: String,
    val index: Int,
    val name: String,
    val codeName: String,
    val category: String,
    val description: String,
    val defaultMode: OperatingMode = OperatingMode.NON_ROOT,
    val capabilities: List<Capability> = emptyList(),
    val status: ImplementationStatus = ImplementationStatus.NOT_IMPLEMENTED
)

@Immutable
data class DeviceTelemetry(
    val manufacturer: String,
    val model: String,
    val device: String,
    val board: String,
    val hardware: String,
    val androidVersion: String,
    val apiLevel: Int,
    val securityPatch: String,
    val supportedAbis: List<String>,
    val operatingMode: OperatingMode = OperatingMode.NON_ROOT,
    val rootStatus: RootStatus = RootStatus.NOT_ENABLED,
    val totalMemoryBytes: Long = 0L,
    val availableMemoryBytes: Long = 0L
)

@Immutable
data class ActivityEntry(
    val id: String,
    val timestamp: Long,
    val source: String,
    val action: String,
    val status: String,
    val details: String
)
