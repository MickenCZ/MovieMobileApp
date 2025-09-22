package cz.cvut.fel.zan.moviedb.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import cz.cvut.fel.zan.moviedb.data.remote.NetResult
import cz.cvut.fel.zan.moviedb.data.repository.SimilarMoviesRepository
import cz.cvut.fel.zan.moviedb.model.MovieResults
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SimilarMoviesViewModel @Inject constructor(
    private val similarMoviesRepository: SimilarMoviesRepository
): ViewModel() {
    private val _similarMovies = MutableStateFlow<NetResult<MovieResults>>(NetResult.Loading)
    val similarMovies: StateFlow<NetResult<MovieResults>> = _similarMovies

    fun loadSimilarMovies(movieId: Long) {
        viewModelScope.launch {
            similarMoviesRepository.getSimilarMovies(movieId).collect {
                _similarMovies.value = it
            }
        }
    }
}