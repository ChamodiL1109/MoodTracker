package com.example.moodtracker

data class MoodEntry(
    val id: Long = System.currentTimeMillis(),
    val mood: String,
    val timestamp: String =
        java.text.SimpleDateFormat("dd MMM yyyy, hh:mm a").format(java.util.Date())
)
