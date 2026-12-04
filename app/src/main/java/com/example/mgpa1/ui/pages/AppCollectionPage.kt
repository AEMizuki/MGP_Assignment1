package com.example.mgpa1.ui.pages

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.*
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.mgpa1.ui.components.ErrorScreen
import com.example.mgpa1.ui.components.PlaceholderBlock
import com.example.mgpa1.ui.datamodel.Game
import com.example.mgpa1.ui.datamodel.SampleGames
import com.example.mgpa1.ui.viewmodel.BrowserUiState
import com.example.mgpa1.ui.viewmodel.BrowserViewModel
import com.example.mgpa1.ui.viewmodel.CollectionViewModel
import com.example.mgpa1.ui.viewmodel.AppSettingsViewModel
import com.example.mgpa1.ui.viewmodel.WishlistViewModel

@Composable
fun AppCollectionPage(
    browserViewModel: BrowserViewModel,
    collectionViewModel: CollectionViewModel,
    wishlistViewModel: WishlistViewModel,
    settingsViewModel: AppSettingsViewModel,
    modifier: Modifier = Modifier
) {
    var selectedGameId by rememberSaveable { mutableStateOf<Int?>(null) }
    val browserState by browserViewModel.state.collectAsState()
    val collectedGameIds by collectionViewModel.gameIDs.collectAsState()
    val wishlistedGameIds by wishlistViewModel.gameIDs.collectAsState()
    val confirmB4Remove by settingsViewModel.confirmB4Remove.collectAsState()
    val allGames = (browserState as? BrowserUiState.Ready)?.games?.all.orEmpty()
    val collectedGames = collectedGameIds.mapNotNull { id ->
        allGames.firstOrNull { it.id == id }
    }

    BackHandler(enabled = selectedGameId != null) {
        selectedGameId = null
    }

    when (val currentState = browserState) {
        BrowserUiState.Loading -> CollectionLoadingScreen(modifier)

        is BrowserUiState.Failed -> ErrorScreen(
            message = currentState.message,
            onRetry = browserViewModel::load,
            modifier = modifier
        )

        is BrowserUiState.Ready -> {
            val selectedGame = currentState.games.byId(selectedGameId)

            if (selectedGame != null) {
                GameDetailPage(
                    game = selectedGame,
                    onBack = { selectedGameId = null },
                    onAddToLibrary = { collectionViewModel.addGame(selectedGame.id) },
                    onRemoveFromLibrary = { collectionViewModel.removeGame(selectedGame.id) },
                    onAddToWishlist = { wishlistViewModel.addGame(selectedGame.id) },
                    onRemoveFromWishlist = { wishlistViewModel.removeGame(selectedGame.id) },
                    isInCollection = collectedGameIds.contains(selectedGame.id),
                    isInWishlist = wishlistedGameIds.contains(selectedGame.id),
                    confirmB4Remove = confirmB4Remove,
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
        CollectionHeader()

        Spacer(Modifier.height(24.dp))

        // App Collection List
        OwnedGamesSection(onGameClick = onGameClick,
                          collectedGames = collectedGames)
    }
}

@Composable
private fun CollectionHeader() {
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
}

@Composable
private fun OwnedGamesSection(onGameClick: (Game) -> Unit, collectedGames: List<Game>) {
    Column {
        Text("Owned Games",
             style = MaterialTheme.typography.titleMedium
        )
        HorizontalDivider(modifier = Modifier.width(108.dp), thickness = 2.dp)

        Spacer(Modifier.height(12.dp))

        if (collectedGames.isEmpty()) {
            Text(
                text = "No games in your library yet. Add one from Discover.",
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                style = MaterialTheme.typography.bodySmall
            )
        } else {
            LazyRow (horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                items(collectedGames) { game ->
                    GameDisplay(game = game,
                                onClick = { onGameClick(game) }
                    )
                }
            }
        }
    }
}

@Composable // loading screen
private fun CollectionLoadingScreen(modifier: Modifier = Modifier) {
    Column(modifier = modifier.fillMaxSize()
                              .verticalScroll(rememberScrollState())
                              .padding(horizontal = 20.dp)
                              .padding(vertical = 25.dp)
    ) {
        CollectionHeader()

        Spacer(Modifier.height(24.dp))

        Text("Owned Games",
             style = MaterialTheme.typography.titleMedium
        )
        HorizontalDivider(modifier = Modifier.width(108.dp), thickness = 2.dp)

        Spacer(Modifier.height(12.dp))

        LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            items(3) {
                Modifier.PlaceholderBlock(height = 180.dp, width = 150.dp)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun Page2Preview() {
    MaterialTheme {
        AppCollectionList(
            onGameClick = {},
            collectedGames = listOf(SampleGames.phigros, SampleGames.minecraft)
        )
    }
}
