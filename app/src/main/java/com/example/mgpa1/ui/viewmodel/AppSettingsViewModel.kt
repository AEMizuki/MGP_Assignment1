package com.example.mgpa1.ui.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel

enum class ThemeMode (val label: String){
    SYSTEM(label = "System"),
    LIGHT(label = "Light"),
    DARK(label = "Dark")
}

class AppSettingsViewModel : ViewModel() {
    var themeMode by mutableStateOf(ThemeMode.SYSTEM)
        private set

    var confirmB4Remove by mutableStateOf(true)
        private set

    fun changeThemeMode(mode: ThemeMode) {
        themeMode = mode
    }

    fun changeConfirmB4Remove(enabled: Boolean) {
        confirmB4Remove = enabled
    }
}