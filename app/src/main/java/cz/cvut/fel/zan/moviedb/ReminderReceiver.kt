package cz.cvut.fel.zan.moviedb

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import cz.cvut.fel.zan.moviedb.notifications.showNotification

class ReminderReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent?) {
        val movieTitle = intent?.getStringExtra("movie_title") ?: "a movie"
        showNotification(context, "Movie Reminder", "Don't forget to watch $movieTitle!")
    }
}
