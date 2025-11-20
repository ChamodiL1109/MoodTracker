package com.example.moodtracker.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun MoodSelector(
    onMoodSelected: (String, String) -> Unit
) {
    var noteText by remember { mutableStateOf("") }
    var selectedMood by remember { mutableStateOf("") }

    // 1. Define your list of moods here
    val moods = listOf(
        "Happy" to "😊",
        "Excited" to "🤩",
        "Neutral" to "😐",
        "Tired" to "😴",
        "Sad" to "😢",
        "Stressed" to "😫",
        "Angry" to "😡"
    )

    Column(horizontalAlignment = Alignment.CenterHorizontally) {

        Text(
            text = "How are you feeling?",
            style = MaterialTheme.typography.labelLarge,
            modifier = Modifier.padding(bottom = 8.dp)
        )

        // 2. Use LazyRow to make the buttons scrollable horizontally
        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            contentPadding = PaddingValues(horizontal = 16.dp)
        ) {
            items(moods) { (moodName, icon) ->
                OutlinedButton(
                    onClick = { selectedMood = moodName },
                    colors = ButtonDefaults.outlinedButtonColors(
                        containerColor = if (selectedMood == moodName)
                            MaterialTheme.colorScheme.primaryContainer
                        else MaterialTheme.colorScheme.surface
                    )
                ) {
                    Text(text = icon, style = MaterialTheme.typography.titleLarge)
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        if (selectedMood.isNotEmpty()) {
            Text(
                text = "Selected: $selectedMood",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.primary
            )
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Note Input
        OutlinedTextField(
            value = noteText,
            onValueChange = { noteText = it },
            label = { Text("Add a note (optional)") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Save Button
        Button(
            onClick = {
                if (selectedMood.isNotEmpty()) {
                    onMoodSelected(selectedMood, noteText)
                    // Reset fields after saving
                    selectedMood = ""
                    noteText = ""
                }
            },
            enabled = selectedMood.isNotEmpty(),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Save Entry")
        }
    }
}
