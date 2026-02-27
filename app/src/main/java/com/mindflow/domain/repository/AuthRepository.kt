package com.mindflow.domain.repository

import com.mindflow.domain.model.AppResult
import com.mindflow.domain.model.AppUser
import kotlinx.coroutines.flow.Flow

interface AuthRepository {
    val currentUser: Flow<AppUser?>

    suspend fun login(email: String, password: String): AppResult<Unit>
    suspend fun register(name: String, email: String, password: String): AppResult<Unit>
    suspend fun logout(): AppResult<Unit>
}

