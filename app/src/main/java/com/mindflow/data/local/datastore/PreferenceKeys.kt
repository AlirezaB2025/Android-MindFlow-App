package com.mindflow.data.local.datastore

import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey

object PreferenceKeys {
    val OnboardingSeen = booleanPreferencesKey("onboarding_seen")
    val DarkMode = stringPreferencesKey("dark_mode") // "on" | "off" | "system"
    val NotificationsEnabled = booleanPreferencesKey("notifications_enabled")
}

