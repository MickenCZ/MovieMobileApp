package cz.cvut.fel.zan.moviedb.data.remote.movie

import com.google.gson.annotations.SerializedName

data class MovieResponse(
    @SerializedName("results") val movies: List<MovieDTO>,
    @SerializedName("total_pages") val totalPages: Int
)
