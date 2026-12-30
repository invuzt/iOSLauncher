package com.example.ioslauncher

import android.app.usage.UsageEvents
import android.app.usage.UsageStatsManager
import android.content.Context

class UsageTracker(private val context: Context) {
    private val usm = context.getSystemService(Context.USAGE_STATS_SERVICE) as UsageStatsManager

    fun mostUsedPackages(limit: Int = 20): List<String> {
        val end = System.currentTimeMillis()
        val start = end - 7L * 24 * 60 * 60 * 1000 // last 7 days
        val events = usm.queryEvents(start, end)
        val counts = mutableMapOf<String, Int>()
        val event = UsageEvents.Event()
        while (events.hasNextEvent()) {
            events.getNextEvent(event)
            if (event.eventType == UsageEvents.Event.MOVE_TO_FOREGROUND) {
                val pkg = event.packageName
                counts[pkg] = (counts[pkg] ?: 0) + 1
            }
        }
        return counts.entries
            .sortedByDescending { it.value }
            .take(limit)
            .map { it.key }
    }
}
EOF
echo done