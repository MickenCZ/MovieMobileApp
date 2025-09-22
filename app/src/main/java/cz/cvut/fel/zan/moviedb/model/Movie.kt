package cz.cvut.fel.zan.moviedb.model

import cz.cvut.fel.zan.moviedb.data.local.watchlist.MovieEntity

data class Movie(
    val id: Long,
    val title: String,
    val posterURL: String,
    val releaseDate: String,
    val voteCount: Int,
    val voteAverage: Double,
) {
    fun toEntity() = MovieEntity(id, title, posterURL, releaseDate, voteCount, voteAverage)
}
