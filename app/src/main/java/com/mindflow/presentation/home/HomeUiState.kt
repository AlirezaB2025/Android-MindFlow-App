package com.mindflow.presentation.home

data class HomeUiState(
    val name: String = "",
    val dateLabel: String = "",
    val streakCount: Int = 0,
    val todayMoodLabel: String? = null,
    val todayMoodNote: String? = null,
    val dailyAffirmation: String = "You are doing your best, one step at a time.",
)

