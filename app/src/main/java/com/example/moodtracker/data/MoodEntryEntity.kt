package com.example.moodtracker.data

import androidx.room.Entity
import androidx.room.PrimaryKey

// FIX: Ensure tableName is explicitly set to "mood_table"
@Entity(tableName = "mood_table")
data class MoodEntryEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val mood: String,
    val date: Long,
    val note: String = "" // <--- Add this new field with a default empty value
)

