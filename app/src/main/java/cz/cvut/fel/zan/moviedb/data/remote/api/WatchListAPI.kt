package cz.cvut.fel.zan.moviedb.data.remote.api

import cz.cvut.fel.zan.moviedb.data.remote.movie.MovieResponse
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Query

@Deprecated("legacy, this is done purely locally nowadays")
interface WatchListAPI {
    @POST("account/21915254/watchlist")
    suspend fun addToWatchList(
        @Body request: WatchListRequest
    )

    @POST("account/21915254/watchlist")
    suspend fun removeFromWatchList(
        @Body request: WatchListRequest
    )

    @GET("account/21915254/watchlist/movies")
    suspend fun getWatchList(@Query("page") page: Int): MovieResponse
}