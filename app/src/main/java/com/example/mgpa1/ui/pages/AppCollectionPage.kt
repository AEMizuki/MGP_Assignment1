package com.example.mgpa1.ui.pages

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.text.font.*
import androidx.compose.foundation.lazy.*
import androidx.compose.foundation.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.mgpa1.ui.datamodel.CollectionGames
import com.example.mgpa1.ui.datamodel.Game
import com.example.mgpa1.ui.datamodel.SampleGames
import com.example.mgpa1.ui.viewmodel.CollectionViewModel
import com.example.mgpa1.ui.viewmodel.AppSettingsViewModel

@Composable
fun AppCollectionPage(collectionViewModel: CollectionViewModel, settingsViewModel: AppSettingsViewModel, modifier: Modifier = Modifier) {
    var selectedGameId by rememberSaveable { mutableStateOf<Int?>(null) }
    val selectedGame = SampleGames.byId(selectedGameId)
    val collectedGameIDs = collectionViewModel.gameIDs.value
    val collectedGames = collectedGameIDs.mapNotNull { id -> SampleGames.byId(id) }

    BackHandler(enabled = selectedGame != null) {
        selectedGameId = null
    }

    if (selectedGame != null) {
        GameDetailPage(
            game = selectedGame,
            onBack = { selectedGameId = null },
            onAddToLibrary = { /* TODO: Connect to to library viewmodel */ },
            onRemoveFromLibrary = { collectionViewModel.removeGame(selectedGame.id) },
            onAddToWishlist = { /* TODO: Connect 2 wishlist as well*/ },
            isInCollection = collectionViewModel.gameIDs.value.contains(selectedGameId),
            confirmB4Remove = settingsViewModel.confirmB4Remove,
            modifier = modifier
        )
    } else {
        AppCollectionList(
            onGameClick = { game -> selectedGameId = game.id },
            collectedGames = collectedGames,
            modifier = modifier
        )
    }
}

@Composable
private fun AppCollectionList(
    onGameClick: (Game) -> Unit,
    collectedGames: List<Game>,
    modifier: Modifier = Modifier
) {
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
        CurrentProgressSection(collectedGames = collectedGames)

        Spacer(Modifier.height(24.dp))

        // App Collection Completed List
        CompletedGamesSection(onGameClick = onGameClick)

        Spacer(Modifier.height(12.dp))

        // App Collection Ongoing List
        OngoingGamesSection(onGameClick = onGameClick)

        Spacer(Modifier.height(12.dp))

        // App Collection List
        OwnedGamesSection(onGameClick = onGameClick,
                          collectedGames = collectedGames)
    }
}

@Composable
fun CurrentProgressSection(collectedGames: List<Game>) {
    Column {
        Text("Your Current Progress",
            style = MaterialTheme.typography.titleMedium
        )
        HorizontalDivider(modifier = Modifier.width(176.dp), thickness = 2.dp)

        Spacer(Modifier.height(12.dp))

        LazyRow (horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            item {
                ProgressStat(value = CollectionGames.completed.size, label = "Completed")
            }
            item {
                ProgressStat(value = CollectionGames.ongoing.size, label = "Ongoing")
            }
            item {
                ProgressStat(value = collectedGames.size, label = "Owned")
            }
            item {
                ProgressStat(value = 4, label = "Wishlist")
            }
        }
    }
}

@Composable
fun CompletedGamesSection(onGameClick: (Game) -> Unit) {
    Column {
        Text("Completed Games",
            style = MaterialTheme.typography.titleMedium
        )
        HorizontalDivider(modifier = Modifier.width(144.dp), thickness = 2.dp)

        LazyRow (horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            items(CollectionGames.completed) { game ->
                GameDisplay(game = game,
                    onClick = { onGameClick(game) }
                )
            }
        }
    }
}

@Composable
fun OngoingGamesSection(onGameClick: (Game) -> Unit) {
    Column {
        Text("Ongoing Games",
            style = MaterialTheme.typography.titleMedium
        )
        HorizontalDivider(modifier = Modifier.width(120.dp), thickness = 2.dp)

        LazyRow (horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            items(CollectionGames.ongoing) { game ->
                GameDisplay(game = game,
                    onClick = { onGameClick(game) }
                )
            }
        }
    }
}

@Composable
fun OwnedGamesSection(onGameClick: (Game) -> Unit, collectedGames: List<Game>) {
    Column {
        Text("Owned Games",
            style = MaterialTheme.typography.titleMedium
        )
        HorizontalDivider(modifier = Modifier.width(108.dp), thickness = 2.dp)

        LazyRow (horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            items(collectedGames) { game ->
                GameDisplay(game = game,
                            onClick = { onGameClick(game) }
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
    MaterialTheme { AppCollectionPage(collectionViewModel = viewModel(),
                                      settingsViewModel = viewModel()) }
}