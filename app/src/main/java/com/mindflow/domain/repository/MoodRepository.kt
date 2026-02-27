package com.mindflow.domain.repository

import com.mindflow.domain.model.AppResult
import com.mindflow.domain.model.MoodLog
import com.mindflow.domain.model.MoodLevel
import kotlinx.coroutines.flow.Flow

interface MoodRepository {
    fun observeTodayMood(): Flow<MoodLog?>
    fun observeRecentMoods(days: Int = 7): Flow<List<MoodLog>>

    suspend fun logTodayMood(level: MoodLevel, note: String?): AppResult<Unit>
}

