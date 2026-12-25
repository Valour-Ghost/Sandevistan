package com.sandevistan.ready.core.data

import com.sandevistan.ready.core.model.ActivityEntry
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

object ActivityRepository {

    private val _entries = MutableStateFlow<List<ActivityEntry>>(emptyList())
    val entries: StateFlow<List<ActivityEntry>> = _entries.asStateFlow()

    fun record(entry: ActivityEntry) {
        _entries.value = (_entries.value + entry).sortedByDescending { it.timestamp }
    }

    fun all(): List<ActivityEntry> = _entries.value

    fun clear() {
        _entries.value = emptyList()
    }
}
