package cz.cvut.fel.zan.moviedb.data.repository

import cz.cvut.fel.zan.moviedb.data.remote.NetResult
import cz.cvut.fel.zan.moviedb.data.remote.api.MovieDetailAPI
import cz.cvut.fel.zan.moviedb.model.MovieDetail
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import retrofit2.HttpException
import javax.inject.Inject

class MovieDetailRepository @Inject constructor(private val api: MovieDetailAPI) {
    fun getMovieDetail(id: Long): Flow<NetResult<MovieDetail>> = flow {
        emit(NetResult.Loading)
        try {
            val response = api.getMovieDetails(id)
            val movieDetail = response.toMovieDetail()
            emit(NetResult.Success(movieDetail))
        } catch (e: HttpException) {
            val errorMessage = e.response()?.errorBody()?.string() ?: "Unknown error"
            emit(NetResult.Error("HTTP ${e.code()}: $errorMessage"))
        } catch (e: Exception) {
            emit(NetResult.Error("Unexpected error: ${e.localizedMessage}"))
        }
    }
}