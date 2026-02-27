package com.mindflow.presentation.insights

import com.mindflow.domain.model.MoodLog

data class InsightsUiState(
    val logs: List<MoodLog> = emptyList(),
) {
    val isEmpty: Boolean get() = logs.isEmpty()
    val averageMood: Double get() = logs.map { it.mood.level }.average()
    val bestMoodLabel: String? get() = logs.maxByOrNull { it.mood.level }?.mood?.label
    val totalLogs: Int get() = logs.size
}

