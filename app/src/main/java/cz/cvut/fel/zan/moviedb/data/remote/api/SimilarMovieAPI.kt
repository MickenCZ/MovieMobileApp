package cz.cvut.fel.zan.moviedb.data.remote.api

import cz.cvut.fel.zan.moviedb.data.remote.movie.MovieResponse
import retrofit2.http.GET
import retrofit2.http.Path

interface SimilarMovieAPI {
    @GET("movie/{movie_id}/similar")
    suspend fun getSimilarMovies(
        @Path("movie_id") movieId: Long
    ): MovieResponse
}