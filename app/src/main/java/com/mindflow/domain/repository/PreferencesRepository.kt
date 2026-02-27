package com.mindflow.domain.repository

import kotlinx.coroutines.flow.Flow

interface PreferencesRepository {
    val onboardingSeen: Flow<Boolean>
    val darkModeEnabled: Flow<Boolean?>
    val notificationsEnabled: Flow<Boolean>

    suspend fun setOnboardingSeen(seen: Boolean)
    suspend fun setDarkModeEnabled(enabled: Boolean?)
    suspend fun setNotificationsEnabled(enabled: Boolean)
}

