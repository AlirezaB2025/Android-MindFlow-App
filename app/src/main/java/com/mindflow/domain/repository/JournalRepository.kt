package com.mindflow.domain.repository

import com.mindflow.domain.model.AppResult
import com.mindflow.domain.model.JournalEntry
import kotlinx.coroutines.flow.Flow

interface JournalRepository {
    fun observeEntries(): Flow<List<JournalEntry>>
    suspend fun addEntry(title: String, body: String, cbtNote: String): AppResult<Unit>
    suspend fun deleteEntry(entry: JournalEntry): AppResult<Unit>
}

