package com.sandevistan.ready.core.telemetry

import android.content.Context
import android.os.Build
import com.sandevistan.ready.core.model.DeviceTelemetry
import com.sandevistan.ready.core.model.OperatingMode
import com.sandevistan.ready.core.model.RootStatus

object DeviceTelemetryProvider {

    fun collect(context: Context): DeviceTelemetry {
        val am = context.getSystemService(Context.ACTIVITY_SERVICE) as android.app.ActivityManager
        val memInfo = android.app.ActivityManager.MemoryInfo()
        am.getMemoryInfo(memInfo)

        return DeviceTelemetry(
            manufacturer = Build.MANUFACTURER,
            model = Build.MODEL,
            device = Build.DEVICE,
            board = Build.BOARD,
            hardware = Build.HARDWARE,
            androidVersion = Build.VERSION.RELEASE,
            apiLevel = Build.VERSION.SDK_INT,
            securityPatch = Build.VERSION.SECURITY_PATCH,
            supportedAbis = Build.SUPPORTED_ABIS.toList(),
            operatingMode = OperatingMode.NON_ROOT,
            rootStatus = RootStatus.NOT_ENABLED,
            totalMemoryBytes = memInfo.totalMem.toLong() * 1024L,
            availableMemoryBytes = memInfo.availMem.toLong() * 1024L
        )
    }
}
