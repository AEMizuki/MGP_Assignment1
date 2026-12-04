package com.example.mgpa1.ui.pages

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.runtime.*
import androidx.compose.foundation.layout.*
import androidx.compose.ui.graphics.Color
import androidx.compose.animation.*
import com.example.mgpa1.ui.datamodel.Game
import com.example.mgpa1.ui.datamodel.SampleGames
import coil.compose.AsyncImage
import androidx.compose.ui.layout.ContentScale

@Composable
fun GameDetailPage(
    game: Game,
    onBack: () -> Unit,
    onAddToLibrary: () -> Unit,
    onRemoveFromLibrary: () -> Unit,
    onAddToWishlist: () -> Unit,
    onRemoveFromWishlist: () -> Unit,
    confirmB4Remove: Boolean,
    modifier: Modifier = Modifier,
    isInCollection: Boolean = false,
    isInWishlist: Boolean = false
) {
    var showRemovePopUp by rememberSaveable { mutableStateOf(false) }
    var showUnWishPopUp by rememberSaveable { mutableStateOf(false) }

    Column(modifier = modifier.fillMaxSize()
                              .verticalScroll(rememberScrollState())
                              .padding(horizontal = 20.dp)
                              .padding(vertical = 25.dp)
    ) {
        TextButton(onClick = onBack,
                   contentPadding = PaddingValues(0.dp)
        ) {
            Text("Back")
        }

        Spacer(Modifier.height(8.dp))

        Text(text = game.title,
             fontWeight = FontWeight.Bold,
             style = MaterialTheme.typography.titleLarge
        )

        Spacer(Modifier.height(12.dp))

        Text(text = "${game.genre}  |  ★  ${game.rating}",
             color = MaterialTheme.colorScheme.onSurfaceVariant,
             style = MaterialTheme.typography.bodySmall
        )

        Spacer(Modifier.height(5.dp))
        HorizontalDivider(thickness = 4.dp)

        Spacer(Modifier.height(24.dp))

        Button(onClick = { if (isInCollection) { // add to library / buy game button
                               if (confirmB4Remove) {
                                   showRemovePopUp = true
                               } else {
                                   onRemoveFromLibrary()
                               }
                           } else {
                               onAddToLibrary()
                           }
               },
               modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = if (isInCollection) {
                    "Remove From Library"
                } else {
                    "Add to Library - ${game.price}"
                }
            )
        }

        Spacer(Modifier.height(8.dp))

        AnimatedVisibility(visible = showRemovePopUp,
                           enter = fadeIn() + expandVertically(),
                           exit = fadeOut() + shrinkVertically()
        ) {
            Column {
                Text(
                    text = "Are you sure you want to remove this game?",
                    color = Color.Red,
                    fontWeight = FontWeight.Bold
                )

                Row {
                    TextButton(onClick = {
                        onRemoveFromLibrary()
                        showRemovePopUp = false
                    }
                    ) {
                        Text("Confirm")
                    }

                    TextButton(onClick = { showRemovePopUp = false }) {
                        Text("Cancel")
                    }
                }
            }
        }

        Spacer(Modifier.height(12.dp))

        OutlinedButton(onClick = { if (isInWishlist) { // add to wishlist
                                       if (confirmB4Remove) {
                                           showUnWishPopUp = true
                                       } else {
                                           onRemoveFromWishlist()
                                       }
                                   } else {
                                       onAddToWishlist()
                                   }
                       },
                       modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = if (isInWishlist) {
                    "Remove From Wishlist"
                } else {
                    "Add to Wishlist"
                }
            )
        }

        Spacer(Modifier.height(8.dp))

        AnimatedVisibility(visible = showUnWishPopUp,
                           enter = fadeIn() + expandVertically(),
                           exit = fadeOut() + shrinkVertically()
        ) {
            Column {
                Text(
                    text = "Remove this game from your wishlist?",
                    color = Color.Red,
                    fontWeight = FontWeight.Bold
                )

                Row {
                    TextButton(onClick = {
                        onRemoveFromWishlist()
                        showUnWishPopUp = false
                    }
                    ) {
                        Text("Confirm")
                    }

                    TextButton(onClick = { showUnWishPopUp = false }) {
                        Text("Cancel")
                    }
                }
            }
        }

        Spacer(Modifier.height(24.dp))

        if (game.imageUrls.isNotEmpty()) { // load screenshot row if there are screenshots to display
            Text(
                text = "Screenshots",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            HorizontalDivider(modifier = Modifier.width(128.dp), thickness = 2.dp)

            Spacer(Modifier.height(8.dp))

            LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                items(game.imageUrls) { url -> // for every image url in the list
                    AsyncImage(
                        model = url,
                        contentDescription = "${game.title} screenshot",
                        modifier = Modifier
                            .width(220.dp)
                            .height(124.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(MaterialTheme.colorScheme.surfaceVariant),
                        contentScale = ContentScale.Crop
                    )
                }
            }

            Spacer(Modifier.height(24.dp))
        }

        Spacer(Modifier.height(24.dp))

        Text(text = "About Game",
             style = MaterialTheme.typography.titleLarge,
             fontWeight = FontWeight.Bold
        )

        Spacer(Modifier.height(8.dp))

        Text(text = game.description,
             style = MaterialTheme.typography.bodyMedium,
             color = MaterialTheme.colorScheme.onSurface
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun GameDetailPagePreview() {
    MaterialTheme {
        GameDetailPage(
            game = SampleGames.phigros,
            onBack = {},
            onAddToLibrary = {},
            onRemoveFromLibrary = {},
            onAddToWishlist = {},
            onRemoveFromWishlist = {},
            confirmB4Remove = false
        )
    }
}