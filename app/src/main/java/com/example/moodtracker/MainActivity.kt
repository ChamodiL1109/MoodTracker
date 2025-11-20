package com.example.moodtracker

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.moodtracker.screens.MoodDetailScreen
import com.example.moodtracker.screens.WeeklyStatsScreen
import com.example.moodtracker.ui.theme.MoodTrackerTheme
import com.example.moodtracker.ui.theme.ThemeManager
import com.example.moodtracker.screens.HomeScreen



class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val viewModel = ViewModelProvider(this)[MoodViewModel::class.java]

        setContent {
            // FIX 1: Initialize the navController here
            val navController = rememberNavController()

            val currentMode by ThemeManager.themeMode.collectAsState()

            MoodTrackerTheme(themeMode = currentMode) {

                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    containerColor = MaterialTheme.colorScheme.background
                ) { innerPadding ->
                    // Navigation Host
                    NavHost(
                        navController = navController, // Now this reference exists
                        startDestination = "home",
                        modifier = Modifier.padding(innerPadding)
                    ) {
                        // --- HOME SCREEN ROUTE ---
                        composable("home") {
                            HomeScreen(
                                viewModel = viewModel,
                                onThemeToggle = { ThemeManager.toggleTheme() },
                                currentThemeMode = currentMode,
                                onMoodClick = { moodId ->
                                    navController.navigate("detail/$moodId")
                                },
                                onStatsClick = {
                                    navController.navigate("stats")
                                }
                            )
                        }

                        // --- DETAIL SCREEN ROUTE ---
                        composable("detail/{moodId}") { backStackEntry ->
                            val moodId = backStackEntry.arguments?.getString("moodId")?.toIntOrNull()
                            if (moodId != null) {
                                MoodDetailScreen(
                                    navController = navController,
                                    viewModel = viewModel,
                                    moodId = moodId
                                )
                            }
                        }

                        // --- WEEKLY STATS ROUTE ---
                        composable("stats") {
                            WeeklyStatsScreen(
                                navController = navController,
                                viewModel = viewModel
                            )
                        }
                    }
                }
            }
        }
    }
}



