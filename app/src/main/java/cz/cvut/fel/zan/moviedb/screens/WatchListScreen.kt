package cz.cvut.fel.zan.moviedb.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import cz.cvut.fel.zan.moviedb.ui.composables.WatchListMovieBox
import cz.cvut.fel.zan.moviedb.viewmodel.WatchListViewModel

@Composable
fun WatchListScreen(
    viewModel: WatchListViewModel,
    onNavigateToDetail: (Long) -> Unit
) {
    val movies = viewModel.uiState.collectAsState().value

    if (movies.isEmpty()) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "Your watchlist is empty 🎬",
                style = MaterialTheme.typography.bodyLarge
            )
        }
    } else {
        WatchListMovieBox(viewModel, onNavigateToDetail)
    }
}
