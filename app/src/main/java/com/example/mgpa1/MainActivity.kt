package com.example.mgpa1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.DrawableRes
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import com.example.mgpa1.ui.theme.MGPA1Theme
import com.example.mgpa1.ui.pages.AppBrowserPage // Page 1
import com.example.mgpa1.ui.pages.AppCollectionPage // Page 2
import com.example.mgpa1.ui.pages.AccountPage // Page 3
import com.example.mgpa1.ui.pages.WishlistPage /* fix page counts later once everything done */
import androidx.activity.compose.BackHandler
import com.example.mgpa1.ui.viewmodel.AccountViewModel
import com.example.mgpa1.ui.viewmodel.AppSettingsViewModel
import com.example.mgpa1.ui.viewmodel.ThemeMode
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.mgpa1.ui.viewmodel.BrowserViewModel
import com.example.mgpa1.ui.viewmodel.CollectionViewModel
import com.example.mgpa1.ui.viewmodel.WishlistViewModel


/*
 * The four bottom tabs. An enum keeps the list in one place — add a tab here
 * and the navigation bar updates itself.
 */
enum class Tab(val label: String, @DrawableRes val icon: Int) {
    PAGE1("Discover", R.drawable.ic_home),
    PAGE2("Collection", R.drawable.ic_email),
    PAGE3("???", R.drawable.ic_list),
    PAGE4("Account", R.drawable.ic_star)
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val settingsViewModel: AppSettingsViewModel = viewModel()
            val themeMode by settingsViewModel.themeMode.collectAsState()
            val isDarkMode = when (themeMode) {
                ThemeMode.SYSTEM -> isSystemInDarkTheme()
                ThemeMode.LIGHT -> false
                ThemeMode.DARK -> true
            }

            MGPA1Theme (darkTheme = isDarkMode){
                AppScaffold(settingsViewModel = settingsViewModel)
            }
        }
    }
}


@Composable
fun AppScaffold(settingsViewModel: AppSettingsViewModel) {
    // rememberSaveable, not remember: the selected tab must survive a rotation.
    var selectedTab by rememberSaveable { mutableStateOf(Tab.PAGE1) }
    val accountViewModel: AccountViewModel = viewModel()
    val collectionViewModel: CollectionViewModel = viewModel()
    val wishlistViewModel: WishlistViewModel = viewModel()
    val browserViewModel: BrowserViewModel = viewModel()

    BackHandler(enabled = selectedTab != Tab.PAGE1) {
        selectedTab = Tab.PAGE1
    }

    Scaffold(
        bottomBar = {
            NavigationBar {
                Tab.entries.forEach { tab ->
                    NavigationBarItem(
                        selected = selectedTab == tab,
                        onClick = { selectedTab = tab },
                        icon = {
                            // Icon() tints the image with the theme colour,
                            // which is what gives you selected / unselected
                            // states for free. Use Image() instead if you
                            // want the picture's own colours.
                            Icon(
                                painter = painterResource(tab.icon),
                                contentDescription = tab.label
                            )
                        },
                        label = { Text(tab.label) }
                    )
                }
            }
        }
    ) { padding ->
        // Use the padding Scaffold gives you, or your content hides behind
        // the navigation bar.
        Box(Modifier.padding(padding).fillMaxSize()) {
            when (selectedTab) {
                Tab.PAGE1 -> AppBrowserPage(collectionViewModel = collectionViewModel,
                                            wishlistViewModel = wishlistViewModel,
                                            settingsViewModel = settingsViewModel,
                                            browserViewModel = browserViewModel)
                Tab.PAGE2 -> AppCollectionPage(browserViewModel = browserViewModel,
                                               collectionViewModel = collectionViewModel,
                                               wishlistViewModel = wishlistViewModel,
                                               settingsViewModel = settingsViewModel)
                Tab.PAGE3 -> WishlistPage(browserViewModel = browserViewModel,
                                          collectionViewModel = collectionViewModel,
                                          wishlistViewModel = wishlistViewModel,
                                          settingsViewModel = settingsViewModel)
                Tab.PAGE4 -> AccountPage(viewModel = accountViewModel,
                                         settingsViewModel = settingsViewModel)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun AppScaffoldPreview() {
    val settingsViewModel: AppSettingsViewModel = viewModel()

    MGPA1Theme {
        AppScaffold(settingsViewModel = settingsViewModel)
    }
}