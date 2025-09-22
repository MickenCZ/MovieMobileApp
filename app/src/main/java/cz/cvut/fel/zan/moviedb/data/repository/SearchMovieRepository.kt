package cz.cvut.fel.zan.moviedb.data.repository

import cz.cvut.fel.zan.moviedb.data.remote.NetResult
import cz.cvut.fel.zan.moviedb.data.remote.api.SearchMovieAPI
import cz.cvut.fel.zan.moviedb.model.MovieResults
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import retrofit2.HttpException
import javax.inject.Inject

class SearchMovieRepository @Inject constructor(private val api: SearchMovieAPI) {
    fun getSearchedMovies(title: String, year: String?, page: Int): Flow<NetResult<MovieResults>> = flow {
        emit(NetResult.Loading)
        try {
            val response = api.searchMovies(title, year, page)
            val movieResults = MovieResults(
                response.movies.map { it.toMovie() },
                response.totalPages
            )
            emit(NetResult.Success(movieResults))
        } catch (e: HttpException) {
            val errorMessage = e.response()?.errorBody()?.string() ?: "Unknown error"
            emit(NetResult.Error("HTTP ${e.code()}: $errorMessage"))
        } catch (e: Exception) {
            emit(NetResult.Error("Unexpected error: ${e.localizedMessage}"))
        }
    }
}