package com.example.moodtracker.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.moodtracker.MoodViewModel
import com.example.moodtracker.components.getIconForMood
import com.example.moodtracker.data.MoodEntryEntity
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MoodDetailScreen(
    navController: NavController,
    viewModel: MoodViewModel,
    moodId: Int
) {
    // 1. Collect the specific mood from the DB
    val moodEntry by viewModel.getMoodById(moodId).collectAsState(initial = null)

    // Local state for editing
    var noteText by remember { mutableStateOf("") }
    var selectedMood by remember { mutableStateOf("") }
    var isDataLoaded by remember { mutableStateOf(false) }

    // 2. When data arrives from DB, populate the text fields (Only once)
    LaunchedEffect(moodEntry) {
        moodEntry?.let {
            if (!isDataLoaded) {
                noteText = it.note
                selectedMood = it.mood
                isDataLoaded = true
            }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Edit Entry") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back")
                    }
                }
            )
        }
    ) { padding ->
        if (moodEntry == null) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        } else {
            Column(
                modifier = Modifier
                    .padding(padding)
                    .padding(16.dp)
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState()),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // --- TIMESTAMP ---
                Text(
                    text = SimpleDateFormat("EEEE, MMMM dd, yyyy 'at' HH:mm", Locale.getDefault())
                        .format(Date(moodEntry!!.date)),
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.secondary
                )

                Spacer(modifier = Modifier.height(24.dp))

                // --- EDIT MOOD (Challenge 3B) ---
                Text("Was your mood actually...", style = MaterialTheme.typography.titleMedium)
                Spacer(modifier = Modifier.height(8.dp))

                // Simple Row of selectable moods
                val moods = listOf("Happy", "Excited", "Neutral", "Tired", "Sad", "Stressed", "Angry")

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    // Let's implement a mini horizontal scroll selector
                    androidx.compose.foundation.lazy.LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items(moods.size) { index ->
                            val moodName = moods[index]
                            val isSelected = moodName == selectedMood
                            FilterChip(
                                selected = isSelected,
                                onClick = { selectedMood = moodName },
                                label = { Text(getIconForMood(moodName)) },
                                leadingIcon = if (isSelected) {
                                    { Text("✓") }
                                } else null
                            )
                        }
                    }
                }

                Text(
                    text = "Current: $selectedMood",
                    style = MaterialTheme.typography.headlineMedium,
                    modifier = Modifier.padding(top = 8.dp)
                )

                Spacer(modifier = Modifier.height(24.dp))

                // --- EDIT NOTE (Challenge 3A) ---
                OutlinedTextField(
                    value = noteText,
                    onValueChange = { noteText = it },
                    label = { Text("Journal Note") },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(200.dp),
                    // FIX: Use textStyle to handle alignment
                    textStyle = LocalTextStyle.current.copy(
                        textAlign = TextAlign.Start
                    )
                )

                Spacer(modifier = Modifier.height(24.dp))

                Button(
                    onClick = {
                        // SAVE CHANGES
                        val updatedEntry = moodEntry!!.copy(
                            note = noteText,
                            mood = selectedMood
                        )
                        viewModel.updateMood(updatedEntry)
                        navController.popBackStack()
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Save Changes")
                }
            }
        }
    }
}
