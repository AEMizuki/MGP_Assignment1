package com.example.mgpa1.ui.pages

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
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
import androidx.compose.ui.text.input.*
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.mgpa1.ui.viewmodel.AccountPageTab
import com.example.mgpa1.ui.viewmodel.AccountViewModel
import com.example.mgpa1.ui.viewmodel.AppSettingsViewModel
import com.example.mgpa1.ui.viewmodel.ThemeMode

@Composable
fun AccountPage(viewModel: AccountViewModel, settingsViewModel: AppSettingsViewModel, modifier: Modifier = Modifier) {
    val username by viewModel.username.collectAsState()
    val password by viewModel.password.collectAsState()
    val selectedTab by viewModel.selectedTab.collectAsState()
    val themeMode by settingsViewModel.themeMode.collectAsState()
    val confirmB4Remove by settingsViewModel.confirmB4Remove.collectAsState()

    BackHandler(enabled = selectedTab != AccountPageTab.PROFILE) {
        viewModel.selectTab(AccountPageTab.PROFILE)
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
                          onTabSelected = { viewModel.selectTab(it) }
        )

        Spacer(Modifier.height(18.dp))

        when (selectedTab) {
            AccountPageTab.PROFILE -> ProfileSection(username = username,
                                                     password = password,
                                                     onUsernameSave = { viewModel.updateUsername(it) },
                                                     onPasswordSave = { viewModel.updatePassword(it)} )
            AccountPageTab.PREFERENCES -> PreferencesSection(themeMode = themeMode,
                                                             confirmB4Remove = confirmB4Remove,
                                                             onThemeModeChanged = { settingsViewModel.changeThemeMode(it) },
                                                             onRemoveConfirmChanged = { settingsViewModel.changeConfirmB4Remove(it) })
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
                            Text(tab.label)
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun ProfileSection(username: String, password: String, onUsernameSave: (String) -> Unit, onPasswordSave: (String) -> Unit) {
    var editedUsername by rememberSaveable(username) { mutableStateOf(username) }
    var editedPassword by rememberSaveable(password) { mutableStateOf(password) }
    var passwordVisible by rememberSaveable { mutableStateOf(false) }

    // if under 3 char for username then show error
    val usernameError = when {
        editedUsername.isEmpty() -> null
        editedUsername.trim().length < 3 -> "Use at least 3 characters."
        else -> null
    }

    val passwordError = when {
        editedPassword.isEmpty() -> null
        editedPassword.length < 6 -> "Use at least 6 characters."
        else -> null
    }

    Column {
        Text(
            text = "Edit My Profile",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold
        )
        HorizontalDivider(modifier = Modifier.width(120.dp), thickness = 2.dp)

        Spacer(Modifier.height(12.dp))

        OutlinedTextField(modifier = Modifier.fillMaxWidth(),
                          value = editedUsername,
                          onValueChange = { editedUsername = it },
                          label = { Text("Username") },
                          singleLine = true,
                          isError = usernameError != null,
                          supportingText = {
                              usernameError?.let { Text(it) }
                          }
        )

        Spacer(Modifier.height(8.dp))

        Row {
            Spacer(Modifier.weight(1f))

            Button(
                onClick = { onUsernameSave(editedUsername) },
                enabled = editedUsername.isNotEmpty() && usernameError == null
            ) {
                Text(text = "Save")
            }
        }

        Spacer(Modifier.height(8.dp))

        OutlinedTextField(modifier = Modifier.fillMaxWidth(),
                          value = editedPassword,
                          onValueChange = { editedPassword = it },
                          label = { Text("Password") },
                          singleLine = true,
                          isError = passwordError != null,
                          supportingText = {
                              passwordError?.let { Text(it) }
                          },
                          keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                          visualTransformation = if(passwordVisible) {
                              VisualTransformation.None
                          } else {
                              PasswordVisualTransformation()
                          }
        )

        Spacer(Modifier.height(8.dp))

        Row (verticalAlignment = Alignment.CenterVertically) {
            Spacer(Modifier.weight(1f))

            Text(text = if (passwordVisible) "Hide password" else "Show password",
                 style = MaterialTheme.typography.bodySmall
            )

            Spacer(Modifier.width(8.dp))

            Switch(checked = passwordVisible,
                   onCheckedChange = { passwordVisible = !passwordVisible }
            )

            Spacer(Modifier.width(8.dp))

            Button(
                onClick = { onPasswordSave(editedPassword) },
                enabled = editedPassword.isNotEmpty() && passwordError == null
            ) {
                Text(text = "Save")
            }
        }
    }
}

@Composable
fun PreferencesSection(themeMode: ThemeMode, confirmB4Remove: Boolean, onThemeModeChanged: (ThemeMode) -> Unit, onRemoveConfirmChanged: (Boolean) -> Unit) {
    Text(text = "Theme",
         style = MaterialTheme.typography.titleMedium,
         fontWeight = FontWeight.Bold
    )
    HorizontalDivider(modifier = Modifier.width(60.dp), thickness = 2.dp)

    Spacer(Modifier.height(8.dp))

    SecondaryTabRow(modifier = Modifier.clip(shape =  RoundedCornerShape(size = 12.dp)),
                    containerColor = MaterialTheme.colorScheme.surfaceVariant,
                    selectedTabIndex = themeMode.ordinal
    ) {
        ThemeMode.entries.forEach { mode ->
            Tab(selected = themeMode == mode,
                onClick = { onThemeModeChanged(mode) },
                text = {
                    Text(mode.label)
                }
            )
        }
    }

    Spacer(Modifier.height(16.dp))

    Text(text = "Other Settings",
         style = MaterialTheme.typography.titleMedium,
         fontWeight = FontWeight.Bold
    )
    HorizontalDivider(modifier = Modifier.width(120.dp), thickness = 2.dp)

    Spacer(Modifier.height(8.dp))

    Row (modifier = Modifier.fillMaxWidth(),
         verticalAlignment = Alignment.CenterVertically
    ) {
        Column {
            Text(
                text = "Confirm Before Removal",
                style = MaterialTheme.typography.bodyMedium
            )
            Text(
                text = "Ask to confirm when removing items",
                style = MaterialTheme.typography.bodySmall,
                fontWeight = FontWeight.ExtraLight
            )
        }

        Spacer(Modifier.weight(1f))

        Switch(checked = confirmB4Remove,
            onCheckedChange = { onRemoveConfirmChanged(it) }
        )
    }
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
    MaterialTheme { AccountPage(viewModel = viewModel(), settingsViewModel = viewModel()) }
}