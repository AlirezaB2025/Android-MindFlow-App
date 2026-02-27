package com.mindflow.domain.repository

import com.mindflow.domain.model.AppResult
import com.mindflow.domain.model.UserProfile
import kotlinx.coroutines.flow.Flow

interface UserProfileRepository {
    val currentProfile: Flow<UserProfile?>
    suspend fun updateDisplayName(name: String): AppResult<Unit>
}

