package cz.cvut.fel.zan.moviedb.data.repository

import cz.cvut.fel.zan.moviedb.data.local.watchlist.MovieDAO
import cz.cvut.fel.zan.moviedb.model.Movie
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class WatchListRepository @Inject constructor(private val dao: MovieDAO) {
    suspend fun addToWatchList(movie: Movie) {
        dao.addToWatchList(movie.toEntity())
    }

    suspend fun removeFromWatchList(id: Long) {
        dao.removeFromWatchListById(id.toInt())
    }

    fun getWatchList(): Flow<List<Movie>> =
        dao.getWatchList().map {
            entities -> entities.map {
                it.toMovie()
            }
        }

    fun isInWatchList(movieId: Long): Flow<Boolean> {
        return dao.isInWatchList(movieId)
    }
}