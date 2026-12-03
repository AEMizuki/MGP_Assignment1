package com.example.mgpa1.ui.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

enum class AccountPageTab(val label: String) {
    PROFILE("Profile"),
    PREFERENCES("Preferences"),
    APPLICATION("Application")
}

class AccountViewModel : ViewModel() {
    private val _username = MutableStateFlow(DEFAULT_USERNAME)
    val username: StateFlow<String> = _username // exposes as read only for ui to read/display

    private val _password = MutableStateFlow(DEFAULT_PASSWORD)
    val password: StateFlow<String> = _password

    private val _selectedTab = MutableStateFlow(AccountPageTab.PROFILE)
    val selectedTab: StateFlow<AccountPageTab> = _selectedTab

    fun updateUsername(newUsername: String) {
        val trimmed = newUsername.trim() // remove spaces before and after name
        if (trimmed.isNotEmpty()) { // prevent user from just having spaces as the name, then update username
            _username.value = trimmed
        }
    }

    fun updatePassword(newPassword: String) {
        _password.value = newPassword
    }

    fun selectTab(tab: AccountPageTab) {
        _selectedTab.value = tab
    }

    companion object {
        const val DEFAULT_USERNAME = "My Username"
        const val DEFAULT_PASSWORD = ""
    }
}
