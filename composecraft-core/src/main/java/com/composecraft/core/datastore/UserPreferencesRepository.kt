package com.composecraft.core.datastore

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

/** DataStore extension — add to Application Context. */
val Context.userPreferencesDataStore: DataStore<Preferences> by preferencesDataStore(
    name = "composecraft_user_prefs",
)

/**
 * User preferences repository — onboarding seen, theme, auth token.
 * Copy and customize keys for your app.
 */
class UserPreferencesRepository(private val context: Context) {

    val hasSeenOnboarding: Flow<Boolean> = context.userPreferencesDataStore.data.map { prefs ->
        prefs[KEY_ONBOARDING_DONE] ?: false
    }

    val selectedTheme: Flow<String> = context.userPreferencesDataStore.data.map { prefs ->
        prefs[KEY_THEME] ?: "DEFAULT"
    }

    val authToken: Flow<String?> = context.userPreferencesDataStore.data.map { prefs ->
        prefs[KEY_AUTH_TOKEN]
    }

    suspend fun setOnboardingDone(done: Boolean) {
        context.userPreferencesDataStore.edit { it[KEY_ONBOARDING_DONE] = done }
    }

    suspend fun setTheme(themeName: String) {
        context.userPreferencesDataStore.edit { it[KEY_THEME] = themeName }
    }

    suspend fun saveAuthToken(token: String) {
        context.userPreferencesDataStore.edit { it[KEY_AUTH_TOKEN] = token }
    }

    suspend fun clearAuthToken() {
        context.userPreferencesDataStore.edit { it.remove(KEY_AUTH_TOKEN) }
    }

    companion object {
        private val KEY_ONBOARDING_DONE = booleanPreferencesKey("onboarding_done")
        private val KEY_THEME = stringPreferencesKey("theme_preset")
        private val KEY_AUTH_TOKEN = stringPreferencesKey("auth_token")
    }
}
