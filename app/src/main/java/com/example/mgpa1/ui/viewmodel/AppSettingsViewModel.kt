package com.example.mgpa1.ui.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

enum class ThemeMode (val label: String){
    SYSTEM(label = "System"),
    LIGHT(label = "Light"),
    DARK(label = "Dark")
}

class AppSettingsViewModel : ViewModel() {
    private val _themeMode = MutableStateFlow(ThemeMode.SYSTEM)
    val themeMode: StateFlow<ThemeMode> = _themeMode

    private val _confirmB4Remove = MutableStateFlow(true)
    val confirmB4Remove: StateFlow<Boolean> = _confirmB4Remove

    fun changeThemeMode(mode: ThemeMode) {
        _themeMode.value = mode
    }

    fun changeConfirmB4Remove(enabled: Boolean) {
        _confirmB4Remove.value = enabled
    }
}
