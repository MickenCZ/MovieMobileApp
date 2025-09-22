package cz.cvut.fel.zan.moviedb.model

import cz.cvut.fel.zan.moviedb.data.local.trending.TrendingMovieEntity

data class TrendingMovie(
    val id: Long,
    val title: String,
    val posterURL: String,
    val releaseDate: String,
    val voteCount: Int,
    val voteAverage: Double,
    val lastTrending: Long
) {
    fun toEntity() = TrendingMovieEntity(id, title, posterURL, releaseDate, voteCount, voteAverage, lastTrending)

    fun toMovie() = Movie(id, title, posterURL, releaseDate, voteCount, voteAverage)
}