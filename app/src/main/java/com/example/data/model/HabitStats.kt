package com.example.data.model

data class HabitStats(
    val streakStartTimestamp: Long,
    val daysClean: Long,
    val hoursClean: Long,
    val minutesClean: Long,
    val secondsClean: Long,
    val totalSecondsClean: Long,
    val bestStreakDays: Long,
    val totalRelapsesRecorded: Int,
    val totalUrgesDefeated: Int,
    val currentMilestone: Milestone?,
    val nextMilestone: Milestone?,
    val progressToNextMilestone: Float // 0.0f to 1.0f
)
