package cz.cvut.fel.zan.moviedb.viewmodel

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import cz.cvut.fel.zan.moviedb.data.remote.NetResult
import cz.cvut.fel.zan.moviedb.data.repository.SearchMovieRepository
import cz.cvut.fel.zan.moviedb.ui.state.SearchUIState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SearchViewModel @Inject constructor(
    private val repository: SearchMovieRepository
) : ViewModel() {

    private val _uiState = mutableStateOf(SearchUIState())
    val uiState: State<SearchUIState> = _uiState

    fun onTitleChange(title: String) {
        _uiState.value = _uiState.value.copy(title = title)
    }

    fun onYearChange(year: String) {
        _uiState.value = _uiState.value.copy(year = year)
    }

    fun search() {
        _uiState.value = _uiState.value.copy(page = 1)
        loadMovies()
    }

    fun nextPage() {
        val nextPage = _uiState.value.page + 1
        _uiState.value = _uiState.value.copy(page = nextPage)
        loadMovies()
    }

    fun previousPage() {
        val prevPage = (_uiState.value.page - 1).coerceAtLeast(1)
        _uiState.value = _uiState.value.copy(page = prevPage)
        loadMovies()
    }

    private fun loadMovies() {
        val state = _uiState.value
        viewModelScope.launch {
            repository.getSearchedMovies(state.title, state.year, state.page)
                .collect { result ->
                    when (result) {
                        is NetResult.Loading -> _uiState.value = state.copy(
                            isLoading = true,
                            error = null
                        )
                        is NetResult.Success ->  _uiState.value = state.copy(
                            results = result.data.movies,
                            totalPages = result.data.totalPages,
                            isLoading = false,
                            error = null
                        )
                        is NetResult.Error -> _uiState.value = state.copy(
                            isLoading = false,
                            error = result.message
                        )
                    }
                }
        }
    }

}


