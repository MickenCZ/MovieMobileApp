package cz.cvut.fel.zan.moviedb.viewmodel

import android.app.AlarmManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import cz.cvut.fel.zan.moviedb.ReminderReceiver
import cz.cvut.fel.zan.moviedb.data.remote.NetResult
import cz.cvut.fel.zan.moviedb.data.repository.MovieDetailRepository
import cz.cvut.fel.zan.moviedb.data.repository.NotificationPreferencesRepository
import cz.cvut.fel.zan.moviedb.data.repository.WatchListRepository
import cz.cvut.fel.zan.moviedb.model.Movie
import cz.cvut.fel.zan.moviedb.model.MovieDetail
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MovieDetailViewModel @Inject constructor(
    private val movieDetailRepository: MovieDetailRepository,
    private val watchListRepository: WatchListRepository,
    private val notificationPreferencesRepository: NotificationPreferencesRepository
): ViewModel() {

    private val _movieDetail = MutableStateFlow<NetResult<MovieDetail>>(NetResult.Loading)
    val movieDetail: StateFlow<NetResult<MovieDetail>> = _movieDetail

    private val _isInWatchList = MutableStateFlow(false)
    val isInWatchList: StateFlow<Boolean> = _isInWatchList

    fun loadMovieDetails(movieId: Long) {
        viewModelScope.launch {
            movieDetailRepository.getMovieDetail(movieId).collect { result ->
                _movieDetail.value = result
            }
        }
        checkIfInWatchList(movieId)
    }

    private fun checkIfInWatchList(movieId: Long) {
        viewModelScope.launch {
            watchListRepository.isInWatchList(movieId).collect { isInList ->
                _isInWatchList.value = isInList
            }
        }
    }

    fun toggleWatchList(context: Context, movie: Movie) {
        viewModelScope.launch {
            if (_isInWatchList.value) {
                watchListRepository.removeFromWatchList(movie.id)
            } else {
                watchListRepository.addToWatchList(movie)
                if (notificationPreferencesRepository.notificationsEnabled.first()) {
                    scheduleReminder(context, movie)
                }
            }
            _isInWatchList.value = !_isInWatchList.value
        }
    }


    private fun scheduleReminder(context: Context, movie: Movie, delayMillis: Long = 10_000L) {
        val intent = Intent(context, ReminderReceiver::class.java).apply {
            putExtra("movie_title", movie.title)
        }

        val pendingIntent = PendingIntent.getBroadcast(
            context,
            movie.id.toInt(),
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager
        val triggerTime = System.currentTimeMillis() + delayMillis
        val windowLength: Long = 10000


        alarmManager.setWindow(
            AlarmManager.RTC_WAKEUP,
            triggerTime,
            windowLength,
            pendingIntent
        )
    }

}
