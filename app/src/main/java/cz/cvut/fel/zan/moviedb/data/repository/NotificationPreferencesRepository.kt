package cz.cvut.fel.zan.moviedb.data.repository

import android.content.Context
import androidx.datastore.preferences.core.edit
import cz.cvut.fel.zan.moviedb.notifications.NotificationPreferencesKeys
import cz.cvut.fel.zan.moviedb.notifications.dataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class NotificationPreferencesRepository @Inject constructor(
    private val context: Context
) {
    val notificationsEnabled: Flow<Boolean> = context.dataStore.data
        .map { prefs -> prefs[NotificationPreferencesKeys.NOTIFICATIONS_ENABLED] ?: true }

    suspend fun setNotificationsEnabled(enabled: Boolean) {
        context.dataStore.edit { prefs ->
            prefs[NotificationPreferencesKeys.NOTIFICATIONS_ENABLED] = enabled
        }
    }
}
