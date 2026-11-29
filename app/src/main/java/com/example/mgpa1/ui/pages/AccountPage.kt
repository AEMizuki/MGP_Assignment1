package com.example.mgpa1.ui.pages

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.text.font.*

@Composable
fun AccountPage(modifier: Modifier = Modifier) {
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

        // Account Profile
        Text("Profile",
            style = MaterialTheme.typography.titleMedium
        )
        HorizontalDivider(modifier = Modifier.width(60.dp), thickness = 2.dp)

        Spacer(Modifier.height(48.dp))

        // Account Preferences
        Text("Preferences",
            style = MaterialTheme.typography.titleMedium
        )
        HorizontalDivider(modifier = Modifier.width(96.dp), thickness = 2.dp)

        Spacer(Modifier.height(48.dp))

        // About Application
        Text("Application",
            style = MaterialTheme.typography.titleMedium
        )
        HorizontalDivider(modifier = Modifier.width(96.dp), thickness = 2.dp)
    }
}

@Composable
private fun Stat(value: String, label: String, modifier: Modifier = Modifier) {
    Column(modifier, horizontalAlignment = Alignment.CenterHorizontally) {
        Text(value, style = MaterialTheme.typography.headlineSmall)
        Text(label, style = MaterialTheme.typography.bodySmall)
    }
}

@Preview(showBackground = true)
@Composable
private fun Page3Preview() {
    MaterialTheme { AccountPage() }
}