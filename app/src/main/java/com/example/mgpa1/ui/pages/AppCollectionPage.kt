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
import androidx.compose.foundation.lazy.*
import androidx.compose.foundation.*

@Composable
fun AppCollectionPage(modifier: Modifier = Modifier) {
    Column(
        modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp)
            .padding(vertical = 25.dp)
    ) {
        // App Collection Page Title Header
        Text("My Collection",
            fontWeight = FontWeight.Bold,
            style = MaterialTheme.typography.titleLarge
        )

        Spacer(Modifier.height(12.dp))

        // App Collection Page Title subtext
        Text("Keep track of the games you love!",
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            style = MaterialTheme.typography.bodySmall
        )
        Spacer(Modifier.height(5.dp))
        HorizontalDivider(thickness = 4.dp)

        Spacer(Modifier.height(24.dp))

        // App Collection Statistics
        CurrentProgressSection()

        Spacer(Modifier.height(24.dp))

        // App Collection Completed List
        CompletedGamesSection()

        Spacer(Modifier.height(12.dp))

        // App Collection Ongoing List
        OngoingGamesSection()

        Spacer(Modifier.height(12.dp))

        // App Collection List
        OwnedGamesSection()
    }
}

@Composable
fun CurrentProgressSection() {
    Column {
        Text("Your Current Progress",
            style = MaterialTheme.typography.titleMedium
        )
        HorizontalDivider(modifier = Modifier.width(176.dp), thickness = 2.dp)

        Spacer(Modifier.height(12.dp))

        LazyRow (horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            item {
                ProgressStat(value = 2, label = "Completed")
            }
            item {
                ProgressStat(value = 2, label = "Ongoing")
            }
            item {
                ProgressStat(value = 4, label = "Owned")
            }
            item {
                ProgressStat(value = 4, label = "Wishlist")
            }
        }
    }
}

@Composable
fun CompletedGamesSection() {
    Column {
        Text("Completed Games",
            style = MaterialTheme.typography.titleMedium
        )
        HorizontalDivider(modifier = Modifier.width(144.dp), thickness = 2.dp)

        LazyRow (horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            item {
                GameDisplay(title = "Hollow Knight",
                            genre = "2D Platformer",
                            rating = 8.4
                )
            }
            item {
                GameDisplay(title = "Celeste",
                            genre = "2D Platformer",
                            rating = 6.8
                )
            }
        }
    }
}
@Composable
fun OngoingGamesSection() {
    Column {
        Text("Ongoing Games",
            style = MaterialTheme.typography.titleMedium
        )
        HorizontalDivider(modifier = Modifier.width(120.dp), thickness = 2.dp)

        LazyRow (horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            item {
                GameDisplay(title = "Geometry Dash",
                            genre = "Rhythm",
                            rating = 7.4
                )
            }
            item {
                GameDisplay(title = "Arcaea",
                            genre = "Rhythm",
                            rating = 8.6
                )
            }
        }
    }
}

@Composable
fun OwnedGamesSection() {
    Column {
        Text("Owned Games",
            style = MaterialTheme.typography.titleMedium
        )
        HorizontalDivider(modifier = Modifier.width(108.dp), thickness = 2.dp)

        LazyRow (horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            item {
                GameDisplay(title = "Silver Palace",
                            genre = "Action RPG",
                            rating = 5.0
                )
            }
            item {
                GameDisplay(title = "Arknights",
                            genre = "Idle TD",
                            rating = 7.0
                )
            }
        }
    }
}

@Composable
private fun ProgressStat(value: Int, label: String, modifier: Modifier = Modifier) {
    Column(modifier = Modifier.width(100.dp)
                              .background(color = MaterialTheme.colorScheme.surface,
                                          shape = RoundedCornerShape(size = 12.dp)),
           horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier.fillMaxWidth()
                .height(60.dp)
                .background(
                    color = MaterialTheme.colorScheme.surfaceVariant,
                    shape = RoundedCornerShape(size = 12.dp)
                ),
            contentAlignment = Alignment.Center
        ) {
            Column (horizontalAlignment = Alignment.CenterHorizontally) {
                Text(value.toString(), style = MaterialTheme.typography.headlineSmall)
                Text(label, style = MaterialTheme.typography.bodySmall)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun Page2Preview() {
    MaterialTheme { AppCollectionPage() }
}