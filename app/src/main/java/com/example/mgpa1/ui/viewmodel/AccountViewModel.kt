package com.example.mgpa1.ui.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

enum class AccountPageTab(val label: String) {
    PROFILE("Profile"),
    PREFERENCES("Preferences"),
    APPLICATION("Application")
}

class AccountViewModel : ViewModel() {
    var username by mutableStateOf(DEFAULT_USERNAME)
        private set

    var password by mutableStateOf(DEFAULT_PASSWORD)

    var selectedTab by mutableStateOf(AccountPageTab.PROFILE)
        private set

    fun updateUsername(newUsername: String) {
        val trimmed = newUsername.trim()
        if (trimmed.isNotEmpty()) {
            username = trimmed
        }
    }

    fun updatePassword(newPassword: String) {
        password = newPassword
    }

    fun selectTab(tab: AccountPageTab) {
        selectedTab = tab
    }

    companion object {
        const val DEFAULT_USERNAME = "My Username"
        const val DEFAULT_PASSWORD = ""
    }
}