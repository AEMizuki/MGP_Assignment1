package com.example.mgpa1.ui.pages

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.text.font.*
import androidx.compose.runtime.saveable.*
import androidx.activity.compose.BackHandler

enum class AccountPageTab (val label: String){
    PROFILE(label = "Profile"),
    PREFERENCES(label = "Preferences"),
    APPLICATION(label = "Application")
}

@Composable
fun AccountPage(modifier: Modifier = Modifier) {
    var selectedTab by rememberSaveable { mutableStateOf(AccountPageTab.PROFILE) }
    var username by rememberSaveable { mutableStateOf("My Username") }

    BackHandler(enabled = selectedTab != AccountPageTab.PROFILE) {
        selectedTab = AccountPageTab.PROFILE
    }
    
    Column(
        modifier
            .fillMaxSize()
            .padding(horizontal = 20.dp)
            .padding(vertical = 25.dp)
    ) {
        // Account Page Title Header
        Text("My Account",
            fontWeight = FontWeight.Bold,
            style = MaterialTheme.typography.titleLarge
        )

        Spacer(Modifier.height(12.dp))

        // Account Page Title subtext
        Text("Manage your account preferences",
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            style = MaterialTheme.typography.bodySmall
        )
        Spacer(Modifier.height(5.dp))
        HorizontalDivider(thickness = 4.dp)

        Spacer(Modifier.height(24.dp))

        // Account Main Page Content
        NavigationSection(username = username,
                          selectedTab = selectedTab,
                          onTabSelected = { selectedTab = it }
        )

        Spacer(Modifier.height(18.dp))

        when (selectedTab) {
            AccountPageTab.PROFILE -> ProfileSection(username = username,
                                                     onUsernameSave = { username = it })
            AccountPageTab.PREFERENCES -> PreferencesSection()
            AccountPageTab.APPLICATION -> ApplicationSection()
        }
    }
}

@Composable
fun NavigationSection(username: String, selectedTab: AccountPageTab, onTabSelected: (AccountPageTab) -> Unit) {
    Box (modifier = Modifier.fillMaxWidth()
                            .background(color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        shape = RoundedCornerShape(size = 12.dp))
    ) {
        Column (modifier = Modifier.padding(top = 12.dp)
        ) {
            Row (modifier = Modifier.padding(horizontal = 12.dp),
                 verticalAlignment = Alignment.CenterVertically
            ) {
                Box(Modifier.size(36.dp)
                            .clip(CircleShape)
                            .background(color = MaterialTheme.colorScheme.surfaceVariant))

                Spacer(Modifier.width(8.dp))

                Text(text = username,
                     color = MaterialTheme.colorScheme.surface,
                     style = MaterialTheme.typography.titleSmall,
                     fontWeight = FontWeight.Bold)
            }

            Spacer(Modifier.height(12.dp))

            PrimaryTabRow(modifier = Modifier.clip(shape = RoundedCornerShape(size = 12.dp)),
                          selectedTabIndex = selectedTab.ordinal
            ) {
                AccountPageTab.entries.forEach { tab ->
                    Tab(selected = selectedTab == tab,
                        onClick = { onTabSelected(tab) },
                        text = {
                            Text(
                                when (tab) {
                                    AccountPageTab.PROFILE -> "Profile"
                                    AccountPageTab.PREFERENCES -> "Preferences"
                                    AccountPageTab.APPLICATION -> "Application"
                                }
                            )
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun ProfileSection(username: String, onUsernameSave: (String) -> Unit) {
    var editedUsername by rememberSaveable(username) { mutableStateOf(username) }

    Column {
        Text(
            text = "Edit My Profile",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold
        )
        HorizontalDivider(modifier = Modifier.width(120.dp), thickness = 2.dp)

        Spacer(Modifier.height(12.dp))

        TextField(modifier = Modifier.fillMaxWidth(),
                  value = editedUsername,
                  onValueChange = { editedUsername = it },
                  label = { Text("Username") },
                  singleLine = true
        )

        Spacer(Modifier.height(8.dp))

        Row {
            if (editedUsername.isBlank()) {
                Text(
                    text = "Field is empty!",
                    color = MaterialTheme.colorScheme.error
                )
            } else {
                Text("")
            }

            Spacer(Modifier.weight(1f))

            Button(
                onClick = { onUsernameSave(editedUsername.trim()) },
                enabled = editedUsername.isNotBlank()
            ) {
                Text(text = "Save Changes")
            }
        }
    }
}

@Composable
fun PreferencesSection() {
    Text(text = "Theme",
        style = MaterialTheme.typography.titleMedium,
        fontWeight = FontWeight.Bold
    )
    HorizontalDivider(modifier = Modifier.width(60.dp), thickness = 2.dp)
}

@Composable
fun ApplicationSection() {
    Text(text = "About This Application",
        style = MaterialTheme.typography.titleMedium,
        fontWeight = FontWeight.Bold
    )
    HorizontalDivider(modifier = Modifier.width(180.dp), thickness = 2.dp)

    Spacer(Modifier.height(8.dp))

    Text(text = "This Games Browser Application was developed by " +
                "Ang Zhi En and Ethan Pang from NYP GDT25 and is merely a Beta " +
                "version. Feel free to contact us if there are any issues " +
                "that you encountered while using our app"
    )
}

@Preview(showBackground = true)
@Composable
private fun Page3Preview() {
    MaterialTheme { AccountPage() }
}