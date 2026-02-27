package com.mindflow.data.local.datastore

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import com.mindflow.domain.repository.PreferencesRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class PreferencesRepositoryImpl(
    private val dataStore: DataStore<Preferences>,
) : PreferencesRepository {

    override val onboardingSeen: Flow<Boolean> =
        dataStore.data.map { prefs -> prefs[PreferenceKeys.OnboardingSeen] ?: false }

    override val darkModeEnabled: Flow<Boolean?> =
        dataStore.data.map { prefs ->
            when (prefs[PreferenceKeys.DarkMode] ?: "system") {
                "on" -> true
                "off" -> false
                else -> null
            }
        }

    override val notificationsEnabled: Flow<Boolean> =
        dataStore.data.map { prefs -> prefs[PreferenceKeys.NotificationsEnabled] ?: true }

    override suspend fun setOnboardingSeen(seen: Boolean) {
        dataStore.edit { it[PreferenceKeys.OnboardingSeen] = seen }
    }

    override suspend fun setDarkModeEnabled(enabled: Boolean?) {
        dataStore.edit {
            it[PreferenceKeys.DarkMode] = when (enabled) {
                true -> "on"
                false -> "off"
                null -> "system"
            }
        }
    }

    override suspend fun setNotificationsEnabled(enabled: Boolean) {
        dataStore.edit { it[PreferenceKeys.NotificationsEnabled] = enabled }
    }
}

