package com.example.mgpa1.ui.pages

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.text.font.*
import androidx.compose.foundation.*
import androidx.compose.foundation.shape.*
import androidx.compose.foundation.lazy.*
import androidx.compose.ui.unit.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.mgpa1.ui.datamodel.Game
import com.example.mgpa1.ui.datamodel.SampleGames
import com.example.mgpa1.ui.viewmodel.CollectionViewModel
import com.example.mgpa1.ui.viewmodel.AppSettingsViewModel

@Composable
fun AppBrowserPage(collectionViewModel: CollectionViewModel, settingsViewModel: AppSettingsViewModel, modifier: Modifier = Modifier) {
    var selectedGameId by rememberSaveable { mutableStateOf<Int?>(null) }
    val selectedGame = SampleGames.byId(selectedGameId)

    BackHandler(enabled = selectedGame != null) {
        selectedGameId = null
    }

    if (selectedGame != null) {
        GameDetailPage(
            game = selectedGame,
            onBack = { selectedGameId = null },
            onAddToLibrary = { collectionViewModel.addGame(selectedGame.id) },
            onRemoveFromLibrary = { collectionViewModel.removeGame(selectedGame.id) },
            onAddToWishlist = { /* TODO: Connect to wishlist later when implemented */ },
            isInCollection = collectionViewModel.gameIDs.value.contains(selectedGameId),
            confirmB4Remove = settingsViewModel.confirmB4Remove,
            modifier = modifier
        )
    } else {
        AppBrowserList(
            onGameClick = { game -> selectedGameId = game.id },
            modifier = modifier
        )
    }
}

@Composable
private fun AppBrowserList(
    onGameClick: (Game) -> Unit,
    modifier: Modifier = Modifier
) {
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

        // Featured Game Section
        FeaturedGamesSection(onGameClick = onGameClick)

        Spacer(Modifier.height(24.dp))

        // Popular Games Section
        PopularGamesSection(onGameClick = onGameClick)

        Spacer(Modifier.height(12.dp))

        // Recently Added Section
        RecentlyAddedSection(onGameClick = onGameClick)
    }
}

@Composable
private fun FeaturedGamesSection(onGameClick: (Game) -> Unit) {
    Column {
        Text(text = "Featured Games",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold
        )
        HorizontalDivider(modifier = Modifier.width(128.dp), thickness = 2.dp)

        Spacer(Modifier.height(8.dp))

        SampleGames.featured.forEach { game ->
            FeaturedGameDisplay(game = game,
                onClick = { onGameClick(game) }
            )
        }
    }
}

@Composable
private fun PopularGamesSection(onGameClick: (Game) -> Unit) {
    Column {
        Text(text = "Popular Games",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold
        )
        HorizontalDivider(modifier = Modifier.width(128.dp), thickness = 2.dp)

        LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            items(SampleGames.popular) { game ->
                GameDisplay(game = game,
                    onClick = { onGameClick(game) }
                )
            }
        }
    }
}

@Composable
fun RecentlyAddedSection(onGameClick: (Game) -> Unit) {
    Column {
        Text(text = "Recently Added",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold
        )
        HorizontalDivider(modifier = Modifier.width(128.dp), thickness = 2.dp)

        Spacer(Modifier.height(8.dp))

        SampleGames.recent.forEach { game ->
            RecentGamesDisplay(game = game,
                onClick = { onGameClick(game) }
            )

            Spacer(Modifier.height(8.dp))
        }
    }
}

@Composable
fun FeaturedGameDisplay(game: Game, onClick: () -> Unit, modifier: Modifier = Modifier) {
    Box(modifier = modifier.fillMaxWidth()
        .height(180.dp)
        .clip(RoundedCornerShape(size = 12.dp))
        .background(color = MaterialTheme.colorScheme.onSurfaceVariant,
            shape = RoundedCornerShape(size = 12.dp))
        .clickable(onClick = onClick)
    ) {
        Column(modifier = Modifier.align(Alignment.BottomStart)
            .padding(8.dp)
        ) {
            Text(
                text = game.title,
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.surface,
                fontWeight = FontWeight.Bold
            )

            Spacer(Modifier.height(4.dp))

            Text(
                text = "${game.genre}  |  ★  ${game.rating}",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.surface
            )
        }
    }
}

@Composable
fun GameDisplay(game: Game, onClick: () -> Unit, modifier: Modifier = Modifier) {
    Column(modifier = modifier.width(150.dp)
        .clip(RoundedCornerShape(size = 12.dp))
        .clickable(onClick = onClick)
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
        }

        Spacer(Modifier.height(8.dp))

        Text(text = game.title,
            style = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.Bold
        )
        Text(text = game.genre,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(Modifier.height(4.dp))

        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(text = "★  ${game.rating}",
                style = MaterialTheme.typography.bodySmall
            )
        }
    }
}

@Composable
fun RecentGamesDisplay(game: Game, onClick: () -> Unit, modifier: Modifier = Modifier) {
    Row(modifier = modifier.fillMaxWidth()
        .height(60.dp)
        .clip(RoundedCornerShape(size = 12.dp))
        .clickable(onClick = onClick)
        .background(color = MaterialTheme.colorScheme.surfaceVariant,
            shape = RoundedCornerShape(size = 12.dp))
        .padding(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(modifier = Modifier.size(70.dp)
            .background(color = MaterialTheme.colorScheme.onSurfaceVariant,
                shape = RoundedCornerShape(size = 8.dp))
        ) {
            // Game Icon to be inserted here
        }

        Spacer(Modifier.width(12.dp))

        Column(modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.Center
        ) {
            Text(text = game.title,
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold
            )

            Text(text = game.genre,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        Text(text = "★  ${game.rating}",
            style = MaterialTheme.typography.bodyMedium
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun Page1Preview() {
    MaterialTheme { AppBrowserPage(collectionViewModel = viewModel(),
                                   settingsViewModel = viewModel()) }
}
