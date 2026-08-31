package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "urge_entries")
data class UrgeEntry(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val timestamp: Long = System.currentTimeMillis(),
    val intensity: Int = 3, // 1 to 5
    val overcome: Boolean = true,
    val strategyUsed: String = "Deep Breathing",
    val notes: String = ""
)
