package cz.cvut.fel.zan.moviedb.data.remote.movie

import com.google.gson.annotations.SerializedName
import cz.cvut.fel.zan.moviedb.data.local.getCurrentDayTimestamp
import cz.cvut.fel.zan.moviedb.model.Movie
import cz.cvut.fel.zan.moviedb.model.TrendingMovie

data class MovieDTO(
    @SerializedName("id") val id: Long,
    @SerializedName("title") val title: String,
    @SerializedName("backdrop_path") val backdropPath: String,
    @SerializedName("release_date") val releaseDate: String,
    @SerializedName("vote_average") val voteAverage: Double,
    @SerializedName("vote_count") val voteCount: Int,
) {
    fun toTrendingMovie(): TrendingMovie {
        return TrendingMovie(id, title, "https://image.tmdb.org/t/p/w300${backdropPath}", releaseDate, voteCount, voteAverage, getCurrentDayTimestamp() )
    }

    fun toMovie(): Movie {
        return Movie(id, title, "https://image.tmdb.org/t/p/w300${backdropPath}", releaseDate, voteCount, voteAverage)
    }

}
