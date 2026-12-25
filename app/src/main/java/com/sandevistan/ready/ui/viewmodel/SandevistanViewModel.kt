package com.sandevistan.ready.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.sandevistan.ready.core.data.ActivityRepository
import com.sandevistan.ready.core.model.ActivityEntry
import com.sandevistan.ready.core.model.DeviceTelemetry
import com.sandevistan.ready.core.telemetry.DeviceTelemetryProvider
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.util.UUID

class SandevistanViewModel(application: Application) : AndroidViewModel(application) {

    private val _telemetry = MutableStateFlow(DeviceTelemetryProvider.collect(application))
    val telemetry: StateFlow<DeviceTelemetry> = _telemetry.asStateFlow()

    val activityEntries: StateFlow<List<ActivityEntry>> = ActivityRepository.entries

    fun recordActivity(
        source: String,
        action: String,
        status: String,
        details: String
    ) {
        viewModelScope.launch(Dispatchers.Default) {
            ActivityRepository.record(
                ActivityEntry(
                    id = UUID.randomUUID().toString(),
                    timestamp = System.currentTimeMillis(),
                    source = source,
                    action = action,
                    status = status,
                    details = details
                )
            )
        }
    }

    fun clearActivity() {
        viewModelScope.launch(Dispatchers.Default) {
            ActivityRepository.clear()
        }
    }
}
