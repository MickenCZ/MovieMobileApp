package cz.cvut.fel.zan.moviedb.data.remote.api

import cz.cvut.fel.zan.moviedb.data.remote.movie.MovieResponse
import retrofit2.http.GET

interface TrendingMovieAPI {
    @GET("trending/movie/day?language=en-US")
    suspend fun getTrendingMovies(): MovieResponse
}