package cz.cvut.fel.zan.moviedb.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import cz.cvut.fel.zan.moviedb.data.remote.NetResult
import cz.cvut.fel.zan.moviedb.data.repository.TrendingMovieRepository
import cz.cvut.fel.zan.moviedb.model.TrendingMovie
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject


@HiltViewModel
class TrendingViewModel @Inject constructor(
    private val repository: TrendingMovieRepository
) : ViewModel() {

    private val _movies = MutableStateFlow<NetResult<List<TrendingMovie>>>(NetResult.Loading)
    val movies: StateFlow<NetResult<List<TrendingMovie>>> = _movies

    init {
        fetchTrendingMovies()
    }

    private fun fetchTrendingMovies() {
        viewModelScope.launch {
            repository.getTrendingMovies().collect { result ->
                _movies.value = result
            }
        }
    }
}