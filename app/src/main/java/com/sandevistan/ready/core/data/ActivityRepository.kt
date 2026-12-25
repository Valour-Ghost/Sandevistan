package com.sandevistan.ready.core.data

import com.sandevistan.ready.core.model.ActivityEntry
import java.util.concurrent.ConcurrentLinkedQueue

object ActivityRepository {

    private val entries = ConcurrentLinkedQueue<ActivityEntry>()

    fun record(entry: ActivityEntry) {
        entries.offer(entry)
    }

    fun all(): List<ActivityEntry> = entries.toList().sortedByDescending { it.timestamp }

    fun clear() {
        entries.clear()
    }
}
