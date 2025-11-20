package com.example.moodtracker.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

enum class AppThemeMode {
    System, Light, Dark
}

object ThemeManager {
    // 1. Create the MutableStateFlow (This holds the state)
    private val _themeMode = MutableStateFlow(AppThemeMode.Light)

    // 2. Expose it as a read-only StateFlow (This fixes the ClassCastException)
    val themeMode: StateFlow<AppThemeMode> = _themeMode.asStateFlow()

    @Composable
    fun isDarkTheme(): Boolean {
        val mode = themeMode.collectAsState().value
        return when (mode) {
            AppThemeMode.System -> isSystemInDarkTheme()
            AppThemeMode.Light -> false
            AppThemeMode.Dark -> true
        }
    }

    fun toggleTheme() {
        _themeMode.value = when (_themeMode.value) {
            AppThemeMode.Light -> AppThemeMode.Dark
            AppThemeMode.Dark -> AppThemeMode.Light
            else -> AppThemeMode.Light
        }
    }
}
