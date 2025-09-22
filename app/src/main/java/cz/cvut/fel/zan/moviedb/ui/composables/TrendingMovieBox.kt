package cz.cvut.fel.zan.moviedb.ui.composables

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import cz.cvut.fel.zan.moviedb.model.TrendingMovie

@Composable
fun TrendingMovieBox(
    movies: List<TrendingMovie>,
    onNavigateToDetail: (Long) -> Unit
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        item {
            Box( // have to wrap in box, because text in lazycolumn cannot be centered directly
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "Trending Movies 🔥",
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.onBackground,
                    modifier = Modifier
                        .align(Alignment.Center)
                        .padding(vertical = 16.dp, horizontal = 8.dp)
                )
            }
        }

        items(movies) { movie ->
            MovieItem(movie.toMovie()) { onNavigateToDetail(movie.id) }
        }
    }
}