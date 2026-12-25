package com.sandevistan.ready.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sandevistan.ready.core.data.ActivityRepository
import com.sandevistan.ready.core.model.ActivityEntry
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import java.util.UUID

class SandevistanViewModel : ViewModel() {

    val activityEntries: List<ActivityEntry>
        get() = ActivityRepository.all()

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
