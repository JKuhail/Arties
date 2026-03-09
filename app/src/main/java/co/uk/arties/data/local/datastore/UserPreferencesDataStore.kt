package co.uk.arties.data.local.datastore

import android.content.Context
import kotlinx.coroutines.flow.Flow

/**
 * User preferences DataStore for app settings and user data
 */
class UserPreferencesDataStore(context: Context) : BaseDataStore(context, "user_preferences") {

    companion object {
        private const val KEY_USER_TOKEN = "user_token"
        private const val KEY_USER_ID = "user_id"
        private const val KEY_USER_EMAIL = "user_email"
        private const val KEY_USER_NAME = "user_name"
        private const val KEY_IS_LOGGED_IN = "is_logged_in"
        private const val KEY_LAST_CACHE_TIME = "last_cache_time"
        private const val KEY_IS_DARK_MODE = "is_dark_mode"
        private const val KEY_NOTIFICATIONS_ENABLED = "notifications_enabled"
    }

    // User Session
    val userToken: Flow<String> = stringFlow(KEY_USER_TOKEN)
    val userId: Flow<Int> = intFlow(KEY_USER_ID)
    val userEmail: Flow<String> = stringFlow(KEY_USER_EMAIL)
    val userName: Flow<String> = stringFlow(KEY_USER_NAME)
    val isLoggedIn: Flow<Boolean> = booleanFlow(KEY_IS_LOGGED_IN)

    // Settings
    val isDarkMode: Flow<Boolean> = booleanFlow(KEY_IS_DARK_MODE)
    val notificationsEnabled: Flow<Boolean> = booleanFlow(KEY_NOTIFICATIONS_ENABLED, true)
    val lastCacheTime: Flow<Long> = longFlow(KEY_LAST_CACHE_TIME)

    suspend fun saveUserSession(token: String, userId: Int, email: String, name: String) {
        saveString(KEY_USER_TOKEN, token)
        saveInt(KEY_USER_ID, userId)
        saveString(KEY_USER_EMAIL, email)
        saveString(KEY_USER_NAME, name)
        saveBoolean(KEY_IS_LOGGED_IN, true)
    }

    suspend fun clearUserSession() {
        remove(KEY_USER_TOKEN)
        remove(KEY_USER_ID)
        remove(KEY_USER_EMAIL)
        remove(KEY_USER_NAME)
        saveBoolean(KEY_IS_LOGGED_IN, false)
    }

    suspend fun updateCacheTime() {
        saveLong(KEY_LAST_CACHE_TIME, System.currentTimeMillis())
    }

    suspend fun setDarkMode(enabled: Boolean) {
        saveBoolean(KEY_IS_DARK_MODE, enabled)
    }

    suspend fun setNotificationsEnabled(enabled: Boolean) {
        saveBoolean(KEY_NOTIFICATIONS_ENABLED, enabled)
    }
}
