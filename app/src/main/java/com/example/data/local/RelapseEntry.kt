package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "relapse_entries")
data class RelapseEntry(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val timestamp: Long = System.currentTimeMillis(),
    val trigger: String = "Boredom",
    val location: String = "Bedroom",
    val mood: String = "Bored",
    val notes: String = ""
)
