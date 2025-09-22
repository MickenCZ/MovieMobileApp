package cz.cvut.fel.zan.moviedb.notifications

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.os.Build
import androidx.core.app.NotificationCompat
import kotlin.random.Random

fun showNotification(context: Context, title: String, message: String) {
    val channelId = "movie_reminders"
    val notificationManager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager

    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
        val channel = NotificationChannel(
            channelId,
            "Movie Reminders",
            NotificationManager.IMPORTANCE_DEFAULT
        ).apply {
            description = "Reminders for movies you’ve added to your watchlist"
        }
        notificationManager.createNotificationChannel(channel)
    }

    val notification = NotificationCompat.Builder(context, channelId)
        .setPriority(NotificationCompat.PRIORITY_DEFAULT)
        .setSmallIcon(android.R.drawable.ic_dialog_info)
        .setContentText(message)
        .setContentTitle(title)
        .build()

    notificationManager.notify(Random.nextInt(), notification)
}
