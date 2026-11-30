package com.example.mgpa1.ui.pages

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.text.font.*
import androidx.compose.foundation.*
import androidx.compose.foundation.shape.*
import androidx.compose.foundation.lazy.*
import androidx.compose.ui.unit.*

@Composable
fun AppBrowserPage(modifier: Modifier = Modifier) {
    Column(
        modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp)
            .padding(vertical = 25.dp)
    ) {
        // App Browser Page Title Header
        Text("Welcome to Games Browser!",
            fontWeight = FontWeight.Bold,
            style = MaterialTheme.typography.titleLarge
        )

        Spacer(Modifier.height(12.dp))

        // App Browser Page Title subtext
        Text("Want to get a game, but haven't decided? Save it to your wishlist!",
            style = MaterialTheme.typography.bodySmall
        )
        Spacer(Modifier.height(5.dp))
        HorizontalDivider(thickness = 4.dp)

        Spacer(Modifier.height(24.dp))

        // Featured Game header
        FeaturedGamesSection()

        Spacer(Modifier.height(48.dp))

        // Popular Games header
        PopularGamesSection()
    }
}

@Composable
private fun FeaturedGamesSection() {
    Column {
        Text(text = "Featured Games",
             style = MaterialTheme.typography.titleMedium,
             fontWeight = FontWeight.Bold
        )
        HorizontalDivider(modifier = Modifier.width(128.dp), thickness = 2.dp)

        Spacer(Modifier.height(8.dp))

        GameDisplay(type = "Featured",
                    title = "Phigros",
                    genre = "Rhythm",
                    rating = 7.8
        )
    }
}

@Composable
private fun PopularGamesSection() {
    Column {
        Text(text = "Popular Games",
             style = MaterialTheme.typography.titleMedium,
             fontWeight = FontWeight.Bold
        )
        HorizontalDivider(modifier = Modifier.width(128.dp), thickness = 2.dp)

        Spacer(Modifier.height(8.dp))

        LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            item {
                GameDisplay(title = "Minecraft",
                            genre = "Sandbox",
                            rating = 9.7
                )
            }
            item {
                GameDisplay(title = "Roblox",
                    genre = "Sandbox",
                    rating = 8.5
                )
            }
            item {
                GameDisplay(title = "AstroDX",
                    genre = "Rhythm",
                    rating = 7.4
                )
            }
        }
    }
}

@Composable
fun GameDisplay(type: String = "Standard", title: String, genre: String, rating: Double, modifier: Modifier = Modifier) {
    Column(modifier = modifier.width(150.dp)
                              .background(color = MaterialTheme.colorScheme.surface,
                                          shape = RoundedCornerShape(size = 12.dp))
                              .padding(12.dp)
    ) {
        Box(
            modifier = Modifier.fillMaxWidth()
                .height(120.dp)
                .background(
                    color = MaterialTheme.colorScheme.surfaceVariant,
                    shape = RoundedCornerShape(size = 12.dp)
                ),
            contentAlignment = Alignment.Center
        ) {
            // Game Icon to be inserted in here

            Button(onClick = {},
                   modifier = Modifier.align(Alignment.BottomEnd)
                                      .padding(8.dp)
                                      .height(24.dp),
                   contentPadding = PaddingValues(horizontal = 10.dp,
                                                  vertical = 0.dp),
                   shape = CircleShape
            ) {
                Text(text = "Save", fontSize = 12.sp)
            }
        }

        Spacer(Modifier.height(8.dp))

        Text(text = title,
             style = MaterialTheme.typography.titleSmall,
             fontWeight = FontWeight.Bold
        )
        Text(text = genre,
             style = MaterialTheme.typography.bodySmall,
             color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(Modifier.height(4.dp))

        Row(verticalAlignment = Alignment.CenterVertically) {
            // Rating Icon to be inserted in here

            Spacer(Modifier.width(4.dp))

            Text(text = rating.toString(),
                 style = MaterialTheme.typography.bodySmall
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun Page1Preview() {
    MaterialTheme { AppBrowserPage() }
}
