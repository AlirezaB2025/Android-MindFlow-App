package com.mindflow.data.repository

import com.mindflow.data.local.db.dao.JournalDao
import com.mindflow.data.local.db.entity.JournalEntryEntity
import com.mindflow.domain.model.AppResult
import com.mindflow.domain.model.JournalEntry
import com.mindflow.domain.repository.JournalRepository
import javax.inject.Inject
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class JournalRepositoryImpl @Inject constructor(
    private val journalDao: JournalDao,
) : JournalRepository {

    override fun observeEntries(): Flow<List<JournalEntry>> =
        journalDao.observeAll().map { list -> list.map { it.toDomain() } }

    override suspend fun addEntry(title: String, body: String, cbtNote: String): AppResult<Unit> {
        val safeTitle = title.trim()
        val safeBody = body.trim()
        val safeCbt = cbtNote.trim()
        if (safeTitle.isBlank() || safeBody.isBlank()) {
            return AppResult.Error("Please add a title and some text")
        }
        return runCatching {
            journalDao.upsert(
                JournalEntryEntity(
                    title = safeTitle,
                    body = safeBody,
                    cbtNote = safeCbt,
                    timestamp = System.currentTimeMillis(),
                ),
            )
            AppResult.Success(Unit)
        }.getOrElse { t ->
            AppResult.Error(message = t.message ?: "Could not save entry", throwable = t)
        }
    }

    override suspend fun deleteEntry(entry: JournalEntry): AppResult<Unit> {
        return runCatching {
            journalDao.delete(entry.toEntity())
            AppResult.Success(Unit)
        }.getOrElse { t ->
            AppResult.Error(message = t.message ?: "Could not delete entry", throwable = t)
        }
    }
}

private fun JournalEntryEntity.toDomain() = JournalEntry(
    id = id,
    title = title,
    body = body,
    cbtNote = cbtNote,
    timestamp = timestamp,
)

private fun JournalEntry.toEntity() = JournalEntryEntity(
    id = id,
    title = title,
    body = body,
    cbtNote = cbtNote,
    timestamp = timestamp,
)

