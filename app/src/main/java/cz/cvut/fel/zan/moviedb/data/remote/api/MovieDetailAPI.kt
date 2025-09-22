package cz.cvut.fel.zan.moviedb.data.remote.api

import cz.cvut.fel.zan.moviedb.data.remote.movieDetails.MovieDetailDTO
import retrofit2.http.GET
import retrofit2.http.Path

interface MovieDetailAPI {
    @GET("movie/{movie_id}")
    suspend fun getMovieDetails(
        @Path("movie_id") movieId: Long
    ): MovieDetailDTO
}