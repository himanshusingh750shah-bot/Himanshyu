package com.example.data.model

import com.example.data.local.RelapseEntry

data class DayStatus(
    val dayOfMonth: Int,
    val dateKey: String, // YYYY-MM-DD
    val timestamp: Long,
    val relapsesCount: Int,
    val isClean: Boolean,
    val isToday: Boolean,
    val isFuture: Boolean
)

data class MonthSummary(
    val year: Int,
    val month: Int, // 1 to 12
    val title: String, // e.g. "August 2026" / "अगस्त 2026"
    val totalDaysInMonth: Int,
    val pastDaysCount: Int, // days elapsed so far in this month
    val totalRelapses: Int,
    val cleanDaysCount: Int,
    val cleanPercentage: Int, // 0 to 100
    val days: List<DayStatus>,
    val triggerCounts: Map<String, Int>,
    val relapses: List<RelapseEntry>
)

data class MonthComparisonItem(
    val monthLabel: String,
    val relapsesCount: Int,
    val cleanPercentage: Int,
    val isCurrentMonth: Boolean
)
