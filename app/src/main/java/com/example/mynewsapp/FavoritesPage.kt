package com.example.mynewsapp

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FavoritesPage(
    newsViewModel: NewsViewModel,
    onOpen: (NewsItem) -> Unit,
    onHome: () -> Unit
) {
    val favorites by newsViewModel.favorites.observeAsState(emptyList())

    Scaffold(
        topBar = { TopAppBar(title = { Text(stringResource(R.string.favorites)) }) },
        bottomBar = {
            BottomBar(isFavoritesSelected = true, onHome = onHome, onFavorites = {})
        }
    ) { innerPadding ->
        Box(modifier = Modifier.padding(innerPadding)) {
            if (favorites.isEmpty()) {
                CenteredBox {
                    Text(
                        text = stringResource(R.string.no_favorites),
                        textAlign = TextAlign.Center
                    )
                }
            } else {
                NewsList(
                    items = favorites,
                    favorites = favorites,
                    onOpen = onOpen,
                    onToggleFavorite = newsViewModel::toggleFavorite
                )
            }
        }
    }
}
