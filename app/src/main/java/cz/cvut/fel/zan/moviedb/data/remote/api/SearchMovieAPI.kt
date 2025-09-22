package cz.cvut.fel.zan.moviedb.data.remote.api

import cz.cvut.fel.zan.moviedb.data.remote.movie.MovieResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface SearchMovieAPI {
    @GET("search/movie")
    suspend fun searchMovies(
        @Query("query") title: String,
        @Query("year") year: String?,
        @Query("page") page: Int,
        @Query("include_adult") includeAdult: Boolean = false
    ): MovieResponse
}
