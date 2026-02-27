package com.mindflow.presentation.mood

import com.mindflow.domain.model.MoodLevel
import com.mindflow.domain.model.MoodLog

data class MoodUiState(
    val selectedMood: MoodLevel? = null,
    val note: String = "",
    val todayLog: MoodLog? = null,
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val showConfirmation: Boolean = false,
) {
    val alreadyLoggedToday: Boolean get() = todayLog != null
    val canSubmit: Boolean get() = selectedMood != null && !isLoading && !alreadyLoggedToday
}

