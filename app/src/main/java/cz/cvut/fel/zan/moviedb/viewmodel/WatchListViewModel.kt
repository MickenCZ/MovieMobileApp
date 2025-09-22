package cz.cvut.fel.zan.moviedb.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import cz.cvut.fel.zan.moviedb.data.repository.NotificationPreferencesRepository
import cz.cvut.fel.zan.moviedb.data.repository.WatchListRepository
import cz.cvut.fel.zan.moviedb.model.Movie
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class WatchListViewModel @Inject constructor(
    private val watchListRepository: WatchListRepository,
    private val preferencesRepository: NotificationPreferencesRepository
) : ViewModel() {

    val notificationsEnabled = preferencesRepository.notificationsEnabled.stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5000),
        true
    )

    private val _uiState = MutableStateFlow<List<Movie>>(emptyList())
    val uiState: StateFlow<List<Movie>> = _uiState

    init {
        fetchWatchList()
    }

    private fun fetchWatchList() {
        viewModelScope.launch {
            watchListRepository.getWatchList()
                .collect { result ->
                    _uiState.value = result
                }
        }
    }

    fun toggleNotifications(enabled: Boolean) {
        viewModelScope.launch {
            preferencesRepository.setNotificationsEnabled(enabled)
        }
    }
}
