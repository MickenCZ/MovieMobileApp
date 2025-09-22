package cz.cvut.fel.zan.moviedb.data.remote.api

data class WatchListRequest(
    val media_type: String = "movie",
    val media_id: Int,
    val watchlist: Boolean
)
