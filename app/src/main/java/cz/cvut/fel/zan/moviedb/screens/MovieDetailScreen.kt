package cz.cvut.fel.zan.moviedb.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import cz.cvut.fel.zan.moviedb.data.remote.NetResult
import cz.cvut.fel.zan.moviedb.model.MovieDetail
import cz.cvut.fel.zan.moviedb.viewmodel.MovieDetailViewModel

@Composable
fun MovieDetailScreen(
    movieId: Long,
    viewModel: MovieDetailViewModel,
    onBackClick: () -> Unit,
    onNavigateToSimilarMovies: () -> Unit
) {
    val state by viewModel.movieDetail.collectAsState()
    val isInWatchList by viewModel.isInWatchList.collectAsState()

    val context = LocalContext.current

    LaunchedEffect(movieId) {
        viewModel.loadMovieDetails(movieId)
    }

    when (state) {
        is NetResult.Loading -> {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        }

        is NetResult.Error -> {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text(
                    "Error: ${(state as NetResult.Error).message}",
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodyLarge
                )
            }
        }

        is NetResult.Success -> {
            val detail = (state as NetResult.Success<MovieDetail>).data

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.padding(16.dp)
                ) {
                    IconButton(onClick = onBackClick) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                    Text("Movie Details", style = MaterialTheme.typography.titleLarge)
                }

                BoxWithConstraints(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp)
                ) {
                    val maxImageHeight = if (maxHeight < 300.dp) maxHeight else 250.dp

                    AsyncImage(
                        model = detail.backdropURL,
                        contentDescription = "Backdrop",
                        modifier = Modifier
                            .fillMaxWidth(0.6f)
                            .height(maxImageHeight)
                            .align(Alignment.Center)
                            .clip(RoundedCornerShape(12.dp)),
                        contentScale = ContentScale.Crop
                    )
                }

                Spacer(Modifier.height(16.dp))

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(detail.title, style = MaterialTheme.typography.headlineSmall)
                        Spacer(Modifier.height(8.dp))
                        Text("Release Date: ${detail.releaseDate}", style = MaterialTheme.typography.bodyMedium)
                        Text("Rating: ${detail.voteAverage} ⭐ (${detail.voteCount} votes)", style = MaterialTheme.typography.bodyMedium)
                        Text("Runtime: ${detail.runtime} min", style = MaterialTheme.typography.bodyMedium)

                        if (detail.revenue > 0) {
                            Text("Revenue: $${"%,d".format(detail.revenue)}", style = MaterialTheme.typography.bodyMedium)
                        }

                        Spacer(Modifier.height(12.dp))

                        DetailLabelList(label = "Languages", items = detail.spokenLanguages)
                        DetailLabelList(label = "Countries", items = detail.productionCountries)
                        DetailLabelList(label = "Companies", items = detail.productionCompanies)

                        Spacer(Modifier.height(16.dp))

                        Button(
                            onClick = {
                                viewModel.toggleWatchList(context, detail.toMovie())
                            },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                if (isInWatchList) "Remove from Watchlist" else "Add to Watchlist"
                            )
                        }

                        Button(
                            onClick = { onNavigateToSimilarMovies() },
                            modifier = Modifier.fillMaxWidth(),
                            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.secondary)
                        ) {
                            Text("See Similar Movies", color = MaterialTheme.colorScheme.onSecondary)
                        }
                    }
                }

                Spacer(Modifier.height(24.dp))
            }
        }
    }
}

@Composable
fun DetailLabelList(label: String, items: List<String>) {
    if (items.isNotEmpty()) {
        Text("$label:", style = MaterialTheme.typography.titleMedium)
        Text(
            items.joinToString(),
            style = MaterialTheme.typography.bodyMedium,
            modifier = Modifier.padding(bottom = 8.dp)
        )
    }
}
