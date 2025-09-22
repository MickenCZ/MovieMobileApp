package cz.cvut.fel.zan.moviedb.model

data class MovieResults(
    val movies: List<Movie>,
    val totalPages: Int
) {
}