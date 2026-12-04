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
import com.example.mgpa1.ui.components.ErrorScreen
import com.example.mgpa1.ui.components.PlaceholderBlock
import com.example.mgpa1.ui.datamodel.Game
import com.example.mgpa1.ui.datamodel.SampleGames
import com.example.mgpa1.ui.viewmodel.BrowserUiState
import com.example.mgpa1.ui.viewmodel.BrowserViewModel
import com.example.mgpa1.ui.viewmodel.CollectionViewModel
import com.example.mgpa1.ui.viewmodel.AppSettingsViewModel
import com.example.mgpa1.ui.viewmodel.WishlistViewModel
import coil.compose.AsyncImage
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

@Composable
fun AppBrowserPage(
    collectionViewModel: CollectionViewModel,
    wishlistViewModel: WishlistViewModel,
    settingsViewModel: AppSettingsViewModel,
    browserViewModel: BrowserViewModel,
    modifier: Modifier = Modifier
) {
    var selectedGameId by rememberSaveable { mutableStateOf<Int?>(null) }
    val state by browserViewModel.state.collectAsState()
    val collectedGameIds by collectionViewModel.gameIDs.collectAsState()
    val wishlistedGameIds by wishlistViewModel.gameIDs.collectAsState()
    val confirmB4Remove by settingsViewModel.confirmB4Remove.collectAsState()
    val selectedGame = (state as? BrowserUiState.Ready)?.games?.byId(selectedGameId)

    BackHandler(enabled = selectedGame != null) {
        selectedGameId = null
    }

    when (val currentState = state) {
        BrowserUiState.Loading -> BrowserLoadingScreen(modifier)

        is BrowserUiState.Failed -> ErrorScreen(
            message = currentState.message,
            onRetry = browserViewModel::load,
            modifier = modifier
        )

        is BrowserUiState.Ready -> {
            val currentGame = currentState.games.byId(selectedGameId)

            if (currentGame != null) {
                GameDetailPage(
                    game = currentGame,
                    onBack = { selectedGameId = null },
                    onAddToLibrary = { collectionViewModel.addGame(currentGame.id) },
                    onRemoveFromLibrary = { collectionViewModel.removeGame(currentGame.id) },
                    onAddToWishlist = { wishlistViewModel.addGame(currentGame.id) },
                    onRemoveFromWishlist = { wishlistViewModel.removeGame(currentGame.id) },
                    isInCollection = collectedGameIds.contains(currentGame.id),
                    isInWishlist = wishlistedGameIds.contains(currentGame.id),
                    confirmB4Remove = confirmB4Remove,
                    modifier = modifier
                )
            } else {
                AppBrowserList(
                    featured = currentState.games.featured,
                    popular = currentState.games.popular,
                    recent = currentState.games.recent,
                    onGameClick = { game -> selectedGameId = game.id },
                    modifier = modifier
                )
            }
        }
    }
}

@Composable
private fun AppBrowserList(
    featured: List<Game>,
    popular: List<Game>,
    recent: List<Game>,
    onGameClick: (Game) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier.fillMaxSize()
                   .verticalScroll(rememberScrollState())
                   .padding(horizontal = 20.dp)
                   .padding(vertical = 25.dp)
    ) {
        BrowserHeader()

        Spacer(Modifier.height(24.dp))

        if (featured.isEmpty() && popular.isEmpty() && recent.isEmpty()) {
            Text(text = "No games are available right now. Please check back later.",
                 color = MaterialTheme.colorScheme.onSurfaceVariant,
                 style = MaterialTheme.typography.bodyMedium
            )
        } else {
            // Featured Game Section
            if (featured.isNotEmpty()) {
                FeaturedGamesSection(games = featured,
                                     onGameClick = onGameClick)

                Spacer(Modifier.height(24.dp))
            }

            // Popular Games Section
            if (popular.isNotEmpty()) {
                PopularGamesSection(games = popular,
                                    onGameClick = onGameClick)

                Spacer(Modifier.height(12.dp))
            }

            // Recently Added Section
            if (recent.isNotEmpty()) {
                RecentlyAddedSection(games = recent,
                                     onGameClick = onGameClick)
            }
        }
    }
}

@Composable
private fun BrowserHeader() {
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
}

@Composable
private fun FeaturedGamesSection(games: List<Game>, onGameClick: (Game) -> Unit) {
    Column {
        Text(text = "Featured Games",
             style = MaterialTheme.typography.titleMedium,
             fontWeight = FontWeight.Bold
        )
        HorizontalDivider(modifier = Modifier.width(128.dp), thickness = 2.dp)

        Spacer(Modifier.height(8.dp))

        games.forEach { game ->
            FeaturedGameDisplay(game = game,
                                onClick = { onGameClick(game) }
            )
        }
    }
}

@Composable
private fun PopularGamesSection(games: List<Game>, onGameClick: (Game) -> Unit) {
    Column {
        Text(text = "Popular Games",
             style = MaterialTheme.typography.titleMedium,
             fontWeight = FontWeight.Bold
        )
        HorizontalDivider(modifier = Modifier.width(128.dp), thickness = 2.dp)

        LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            items(games) { game ->
                GameDisplay(game = game,
                            onClick = { onGameClick(game) }
                )
            }
        }
    }
}

@Composable
fun RecentlyAddedSection(games: List<Game>, onGameClick: (Game) -> Unit) {
    Column {
        Text(text = "Recently Added",
             style = MaterialTheme.typography.titleMedium,
             fontWeight = FontWeight.Bold
        )
        HorizontalDivider(modifier = Modifier.width(128.dp), thickness = 2.dp)

        Spacer(Modifier.height(8.dp))

        games.forEach { game ->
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

        AsyncImage( // load banner
            model = game.imageUrls.firstOrNull(),   // first screenshot
            contentDescription = "${game.title} featured image",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )
        Box( // dark gradient so white text is more visible
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(Color.Transparent, Color.Black.copy(alpha = 0.65f))
                    )
                )
        )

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
                               .background(color = MaterialTheme.colorScheme.surfaceVariant,
                                           shape = RoundedCornerShape(size = 12.dp)),
            contentAlignment = Alignment.Center
        ) {
            AsyncImage( // game icon image load
                model = game.iconUrl,
                contentDescription = "${game.title} icon",
                modifier = Modifier.fillMaxSize().clip(RoundedCornerShape(12.dp)),
                contentScale = ContentScale.Crop
            )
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
            AsyncImage(
                model = game.iconUrl,
                contentDescription = "${game.title} icon",
                modifier = Modifier.fillMaxSize().clip(shape = RoundedCornerShape(8.dp)),
                contentScale = ContentScale.Crop
            )
        }

        Spacer(Modifier.width(12.dp))

        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.Center) {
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

@Composable
private fun BrowserLoadingScreen(modifier: Modifier = Modifier) {
    Column(modifier = modifier.fillMaxSize()
                              .verticalScroll(rememberScrollState())
                              .padding(horizontal = 20.dp)
                              .padding(vertical = 25.dp)
    ) {
        BrowserHeader()

        Spacer(Modifier.height(24.dp))

        // Games loading using skeleton block currently
        Text(text = "Featured Games",
             style = MaterialTheme.typography.titleMedium,
             fontWeight = FontWeight.Bold
        )
        HorizontalDivider(modifier = Modifier.width(128.dp), thickness = 2.dp)

        Spacer(Modifier.height(8.dp))
        Modifier.PlaceholderBlock(height = 180.dp)

        Spacer(Modifier.height(24.dp))

        Text(text = "Popular Games",
             style = MaterialTheme.typography.titleMedium,
             fontWeight = FontWeight.Bold
        )
        HorizontalDivider(modifier = Modifier.width(128.dp), thickness = 2.dp)

        LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            items(3) {
                Modifier.PlaceholderBlock(height = 180.dp, width = 150.dp)
            }
        }

        Spacer(Modifier.height(12.dp))

        Text(text = "Recently Added",
             style = MaterialTheme.typography.titleMedium,
             fontWeight = FontWeight.Bold
        )
        HorizontalDivider(modifier = Modifier.width(128.dp), thickness = 2.dp)

        Spacer(Modifier.height(8.dp))
        repeat(3) {
            Modifier.PlaceholderBlock(height = 60.dp)
            Spacer(Modifier.height(8.dp))
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun Page1Preview() {
    MaterialTheme {
        AppBrowserList(
            featured = SampleGames.featured,
            popular = SampleGames.popular,
            recent = SampleGames.recent,
            onGameClick = {}
        )
    }
}
