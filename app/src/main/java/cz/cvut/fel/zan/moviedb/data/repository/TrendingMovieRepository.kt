package cz.cvut.fel.zan.moviedb.data.repository

import cz.cvut.fel.zan.moviedb.data.local.getCurrentDayTimestamp
import cz.cvut.fel.zan.moviedb.data.local.trending.TrendingDAO
import cz.cvut.fel.zan.moviedb.data.remote.NetResult
import cz.cvut.fel.zan.moviedb.data.remote.api.TrendingMovieAPI
import cz.cvut.fel.zan.moviedb.model.TrendingMovie
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import retrofit2.HttpException
import javax.inject.Inject

class TrendingMovieRepository @Inject constructor(private val api: TrendingMovieAPI, private val dao: TrendingDAO) {
    fun getTrendingMovies():Flow<NetResult<List<TrendingMovie>>> = flow {
        emit(NetResult.Loading)
        val lastUpdateTime = dao.getLastUpdateTime()
        val currentDay = getCurrentDayTimestamp()

        if (lastUpdateTime != null && lastUpdateTime >= currentDay) {
            // trending movies arent outdated (have been downloaded today), return from DB
            val movieEntities = dao.getMovies()
            emit(NetResult.Success(movieEntities.map { it.toMovie() }))
        } else {
            try {
                // trending movies are outdated (or not saved at all), fetch from API
                val response = api.getTrendingMovies()
                val movies = response.movies.map { it.toTrendingMovie() }

                dao.clearMovies() // delete outdated
                dao.insertMovies(movies.map { it.toEntity() }) // insert new

                emit(NetResult.Success(movies))
            } catch (e: HttpException) {
                val errorMessage = e.response()?.errorBody()?.string() ?: "Unknown error"
                emit(NetResult.Error("HTTP ${e.code()}: $errorMessage"))
            } catch (e: Exception) {
                emit(NetResult.Error("Unexpected error: ${e.localizedMessage}"))
            }

        }
    }
}