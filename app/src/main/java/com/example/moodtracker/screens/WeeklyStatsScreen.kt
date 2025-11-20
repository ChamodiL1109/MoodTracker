package com.example.moodtracker.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.moodtracker.MoodViewModel
import com.patrykandpatrick.vico.compose.axis.horizontal.bottomAxis
import com.patrykandpatrick.vico.compose.axis.vertical.startAxis
import com.patrykandpatrick.vico.compose.chart.Chart
import com.patrykandpatrick.vico.compose.chart.column.columnChart
import com.patrykandpatrick.vico.compose.style.currentChartStyle
import com.patrykandpatrick.vico.core.entry.entryModelOf
import com.patrykandpatrick.vico.core.entry.entryOf
import com.patrykandpatrick.vico.core.component.text.textComponent

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WeeklyStatsScreen(
    navController: NavController,
    viewModel: MoodViewModel
) {
    // 1. Collect the processed stats
    val statsMap by viewModel.getWeeklyStats().collectAsState(initial = emptyMap())

    // Get current theme colors to pass to the chart
    val textColor = MaterialTheme.colorScheme.onBackground
    val primaryColor = MaterialTheme.colorScheme.primary

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Weekly Report") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Mood Frequency (Last 7 Days)",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onBackground // Explicitly set color
            )

            Spacer(modifier = Modifier.height(32.dp))

            if (statsMap.isEmpty()) {
                Text(
                    "No data available for this week yet.",
                    color = MaterialTheme.colorScheme.onBackground
                )
            } else {
                // 2. Prepare Data for Vico Chart
                val chartEntries = remember(statsMap) {
                    val entries = statsMap.entries.mapIndexed { index, entry ->
                        entryOf(index.toFloat(), entry.value.toFloat())
                    }
                    entryModelOf(entries)
                }

                // 3. Create the Chart with Styled Axes
                Chart(
                    chart = columnChart(
                        // Set the color of the bars
                        columns = currentChartStyle.columnChart.columns
                    ),
                    model = chartEntries,
                    startAxis = startAxis(
                        // Style the vertical numbers
                        label = textComponent {
                            this.color = textColor.toArgb()
                        }
                    ),
                    bottomAxis = bottomAxis(
                        // Style the horizontal labels
                        label = textComponent {
                            this.color = textColor.toArgb()
                        },
                        valueFormatter = { value, _ ->
                            statsMap.keys.elementAtOrNull(value.toInt()) ?: ""
                        }
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(300.dp)//
                )

                Spacer(modifier = Modifier.height(24.dp))

                // Simple Legend
                Text(
                    "Legend:",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.onBackground
                )
                statsMap.forEach { (mood, count) ->
                    Text(
                        "$mood: $count times",
                        color = MaterialTheme.colorScheme.onBackground
                    )
                }
            }
        }
    }
}
