package com.example.moodtracker.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.moodtracker.MoodViewModel
import com.example.moodtracker.components.MoodHistory
import com.example.moodtracker.components.MoodSelector
import com.example.moodtracker.ui.theme.AppThemeMode

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    viewModel: MoodViewModel,
    onThemeToggle: () -> Unit,
    currentThemeMode: AppThemeMode,
    onMoodClick: (Int) -> Unit,
    onStatsClick: () -> Unit
) {
    // Collect the list of moods from the ViewModel
    // If your ViewModel uses 'moods' instead of 'moodList', change it here
    val moodList by viewModel.moodList.collectAsState(initial = emptyList())

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Mood Tracker") },
                actions = {
                    // Stats Button
                    IconButton(onClick = onStatsClick) {
                        Icon(
                            imageVector = Icons.Default.BarChart,
                            contentDescription = "View Stats"
                        )
                    }
                    // Theme Toggle Button
                    IconButton(onClick = onThemeToggle) {
                        val icon = if (currentThemeMode == AppThemeMode.Dark) {
                            Icons.Default.LightMode
                        } else {
                            Icons.Default.DarkMode
                        }
                        Icon(imageVector = icon, contentDescription = "Toggle Theme")
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // 1. Input Section (Mood Selector)
            Text(
                text = "How are you feeling?",
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.align(Alignment.Start)
            )

            Spacer(modifier = Modifier.height(8.dp))

            MoodSelector(
                onMoodSelected = { mood, note ->
                    viewModel.insertMood(mood, note)
                }
            )

            Spacer(modifier = Modifier.height(24.dp))

            // 2. History Section
            Text(
                text = "Recent History",
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.align(Alignment.Start)
            )

            Spacer(modifier = Modifier.height(8.dp))

            MoodHistory(
                moodList = moodList,
                onDelete = { entry -> viewModel.deleteMood(entry) },
                onItemClick = { entry -> onMoodClick(entry.id) }
            )
        }
    }
}
