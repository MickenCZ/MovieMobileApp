package cz.cvut.fel.zan.moviedb.data.remote

sealed class NetResult<out T> {
    data object Loading : NetResult<Nothing>()
    data class Success<T>(val data: T) : NetResult<T>()
    data class Error(val message: String) : NetResult<Nothing>()
}
