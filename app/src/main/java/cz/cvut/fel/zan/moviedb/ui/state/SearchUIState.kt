package cz.cvut.fel.zan.moviedb.ui.state

import cz.cvut.fel.zan.moviedb.model.Movie

data class SearchUIState(
    val title: String = "",
    val year: String = "",
    val page: Int = 1,
    val totalPages: Int = 0,
    val results: List<Movie> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null
) {
}