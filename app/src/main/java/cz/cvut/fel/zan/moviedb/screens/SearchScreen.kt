package cz.cvut.fel.zan.moviedb.screens

import android.content.res.Configuration
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import cz.cvut.fel.zan.moviedb.ui.composables.MovieItem
import cz.cvut.fel.zan.moviedb.viewmodel.SearchViewModel

@Composable
fun SearchScreen(
    viewModel: SearchViewModel,
    onNavigateToDetail: (Long) -> Unit
) {
    val uiState = viewModel.uiState.value
    val configuration = LocalConfiguration.current
    val isLandscape = configuration.orientation == Configuration.ORIENTATION_LANDSCAPE

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        if (!isLandscape) {
            Text("Search Movies 🎬", style = MaterialTheme.typography.headlineSmall)
        }

        Spacer(Modifier.height(8.dp))

        if (isLandscape) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                OutlinedTextField(
                    value = uiState.title,
                    onValueChange = { viewModel.onTitleChange(it) },
                    label = { Text("Title") },
                    modifier = Modifier.weight(1f)
                )

                OutlinedTextField(
                    value = uiState.year,
                    onValueChange = { viewModel.onYearChange(it) },
                    label = { Text("Released Before") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    modifier = Modifier.weight(1f)
                )

                Button(
                    onClick = { viewModel.search() },
                    modifier = Modifier.align(Alignment.CenterVertically)
                ) {
                    Text("Search")
                }
            }
        } else {
            OutlinedTextField(
                value = uiState.title,
                onValueChange = { viewModel.onTitleChange(it) },
                label = { Text("Title") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(8.dp))

            OutlinedTextField(
                value = uiState.year,
                onValueChange = { viewModel.onYearChange(it) },
                label = { Text("Released Before") },
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
            )

            Spacer(Modifier.height(8.dp))

            Button(
                onClick = { viewModel.search() },
                modifier = Modifier.align(Alignment.End)
            ) {
                Text("Search")
            }
        }

        Spacer(Modifier.height(16.dp))

        if (uiState.isLoading) {
            CircularProgressIndicator(modifier = Modifier.align(Alignment.CenterHorizontally))
        } else if (uiState.error != null) {
            Text("Error: ${uiState.error}", color = MaterialTheme.colorScheme.error)
        } else {
            LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(uiState.results) { movie ->
                    MovieItem(movie, onClick = { onNavigateToDetail(movie.id) })
                }

                if (uiState.results.isNotEmpty()) {
                    item {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(top = 16.dp),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Button(onClick = { viewModel.previousPage() }, enabled = uiState.page > 1) {
                                Text("Previous")
                            }

                            Text("Page ${uiState.page}", modifier = Modifier.align(Alignment.CenterVertically))

                            Button(onClick = { viewModel.nextPage() }, enabled = uiState.page < uiState.totalPages) {
                                Text("Next")
                            }
                        }
                    }
                }
            }
        }
    }
}