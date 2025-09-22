package cz.cvut.fel.zan.moviedb.data.local.watchlist

import androidx.room.Entity
import androidx.room.PrimaryKey
import cz.cvut.fel.zan.moviedb.model.Movie

@Entity("movie")
data class MovieEntity(
    @PrimaryKey
    val id: Long,
    val title: String,
    val posterURL: String,
    val releaseDate: String,
    val voteCount: Int,
    val voteAverage: Double,
) {
    fun toMovie() = Movie(id, title, posterURL, releaseDate, voteCount, voteAverage)
}