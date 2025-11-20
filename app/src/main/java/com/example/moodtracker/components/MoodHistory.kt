package com.example.moodtracker.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.unit.dp
import com.example.moodtracker.data.MoodEntryEntity
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun MoodHistory(
    moodList: List<MoodEntryEntity>,
    onDelete: (MoodEntryEntity) -> Unit,
    onItemClick: (MoodEntryEntity) -> Unit // 1. NEW PARAMETER
) {
    // Wrap everything in a Surface for page background color
    Surface(
        color = Color(0xFFF8F9FA), // Light page background
        modifier = Modifier.fillMaxSize()
    ) {
        if (moodList.isEmpty()) {
            // --- EMPTY STATE UI ---
            Column(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = "📝",
                    style = MaterialTheme.typography.displayLarge
                )
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = "No moods logged yet.",
                    style = MaterialTheme.typography.titleMedium,
                    color = Color.Gray
                )
                Text(
                    text = "How are you feeling today?",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.Gray.copy(alpha = 0.7f)
                )
            }
        } else {
            // --- EXISTING LIST UI ---
            LazyColumn(
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(moodList) { mood ->
                    MoodHistoryItem(
                        mood = mood,
                        onDelete = { onDelete(mood) },
                        onClick = { onItemClick(mood) } // 2. Pass the click event
                    )
                }
            }
        }
    }
}

@Composable
fun MoodHistoryItem(
    mood: MoodEntryEntity,
    onDelete: () -> Unit,
    onClick: () -> Unit // 3. NEW PARAMETER
) {
    // Get dynamic color based on mood
    val backgroundColor = getBackgroundColorForMood(mood.mood)

    Card(
        onClick = onClick, // 4. Make the Card Clickable
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        // Apply the dynamic color
        colors = CardDefaults.cardColors(containerColor = backgroundColor)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Icon
            Text(
                text = getIconForMood(mood.mood),
                style = MaterialTheme.typography.headlineMedium,
                modifier = Modifier.padding(end = 16.dp)
            )

            Column(modifier = Modifier.weight(1f)) {
                // Mood Name
                Text(
                    text = mood.mood,
                    style = MaterialTheme.typography.titleMedium,
                    color = Color.Black // Force black text for readability on pastel colors
                )

                // Date
                Text(
                    text = SimpleDateFormat("MMM dd, h:mm a", Locale.getDefault()).format(Date(mood.date)),
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.DarkGray
                )

                // Note
                if (mood.note.isNotEmpty()) {
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "📝 ${mood.note}",
                        style = MaterialTheme.typography.bodyMedium,
                        fontStyle = FontStyle.Italic,
                        color = Color.Black.copy(alpha = 0.7f)
                    )
                }
            }

            // Delete Button
            IconButton(onClick = onDelete) {
                Icon(
                    imageVector = Icons.Default.Delete,
                    contentDescription = "Delete",
                    tint = Color.Black.copy(alpha = 0.6f) // Dark icon to match pastel bg
                )
            }
        }
    }
}

// --- HELPER FUNCTIONS ---

fun getIconForMood(moodName: String): String {
    return when (moodName) {
        "Happy" -> "😊"
        "Excited" -> "🤩"
        "Neutral" -> "😐"
        "Tired" -> "😴"
        "Sad" -> "😢"
        "Stressed" -> "😫"
        "Angry" -> "😡"
        else -> "❓"
    }
}

fun getBackgroundColorForMood(moodName: String): Color {
    return when (moodName) {
        "Happy" -> Color(0xFFFFF9C4)      // Pastel Yellow
        "Excited" -> Color(0xFFFFE0B2)    // Pastel Orange
        "Neutral" -> Color(0xFFF5F5F5)    // Light Gray
        "Tired" -> Color(0xFFE1BEE7)      // Pastel Purple
        "Sad" -> Color(0xFFBBDEFB)        // Pastel Blue
        "Stressed" -> Color(0xFFFFCDD2)   // Pastel Red
        "Angry" -> Color(0xFFFFAB91)      // Deep Pastel Red
        else -> Color(0xFFFFFFFF)         // White
    }
}
