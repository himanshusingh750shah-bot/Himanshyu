package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "daily_checkins")
data class DailyCheckIn(
    @PrimaryKey
    val dateKey: String, // Format: YYYY-MM-DD
    val timestamp: Long = System.currentTimeMillis(),
    val pledgeCompleted: Boolean = true,
    val urgeLevel: Int = 0, // 0 = None, 1 = Low, 2 = Medium, 3 = High
    val mood: String = "Peaceful",
    val journalNote: String = ""
)
