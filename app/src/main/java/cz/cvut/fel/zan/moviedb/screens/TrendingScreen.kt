package cz.cvut.fel.zan.moviedb.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import cz.cvut.fel.zan.moviedb.data.remote.NetResult
import cz.cvut.fel.zan.moviedb.model.TrendingMovie
import cz.cvut.fel.zan.moviedb.ui.composables.TrendingMovieBox
import cz.cvut.fel.zan.moviedb.viewmodel.TrendingViewModel

@Composable
fun TrendingScreen(
    viewModel: TrendingViewModel,
    onNavigateToDetail: (Long) -> Unit
) {
    val moviesState by viewModel.movies.collectAsState()

    when(moviesState) {
        is NetResult.Loading -> {
            Box(modifier = Modifier.fillMaxSize().padding(16.dp)) {
                CircularProgressIndicator(
                    modifier = Modifier.align(Alignment.Center)
                )
            }
        }
        is NetResult.Error -> {
            val errorMessage = (moviesState as NetResult.Error).message
            Text(text = "Error: $errorMessage", color = MaterialTheme.colorScheme.error, style = TextStyle(fontSize = 32.sp))
        }
        is NetResult.Success -> {
            val movies = (moviesState as NetResult.Success<List<TrendingMovie>>).data
            TrendingMovieBox(movies, onNavigateToDetail)
        }
    }
}