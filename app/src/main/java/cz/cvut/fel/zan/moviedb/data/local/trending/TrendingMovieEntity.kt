package cz.cvut.fel.zan.moviedb.data.local.trending

import androidx.room.Entity
import androidx.room.PrimaryKey
import cz.cvut.fel.zan.moviedb.model.TrendingMovie

/*
* At the API side, trending list changes every day.
* We want to use local cache in Room if new movies have been pulled today,
* and download new trending list of haven't done it today yet.
* That's why the lastTrending timestamp
* */
@Entity(tableName = "trending_movie")
data class TrendingMovieEntity(
    @PrimaryKey
    val id: Long,
    val title: String,
    val posterURL: String,
    val releaseDate: String,
    val voteCount: Int,
    val voteAverage: Double,
    val lastTrending: Long
) {
    fun toMovie() = TrendingMovie(id, title, posterURL, releaseDate, voteCount, voteAverage, lastTrending)
}