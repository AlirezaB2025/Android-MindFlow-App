package com.mindflow.data.repository

import com.google.firebase.firestore.FirebaseFirestore
import com.mindflow.data.local.db.dao.MoodDao
import com.mindflow.data.local.db.entity.MoodLogEntity
import com.mindflow.domain.model.AppResult
import com.mindflow.domain.model.MoodLevel
import com.mindflow.domain.model.MoodLog
import com.mindflow.domain.repository.AuthRepository
import com.mindflow.domain.repository.MoodRepository
import java.time.LocalDate
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import javax.inject.Inject
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.tasks.await

class MoodRepositoryImpl @Inject constructor(
    private val authRepository: AuthRepository,
    private val firestore: FirebaseFirestore,
    private val moodDao: MoodDao,
) : MoodRepository {

    override fun observeTodayMood(): Flow<MoodLog?> {
        val (start, end) = todayBounds()
        return moodDao.observeLatestBetween(start, end).map { it?.toDomain() }
    }

    override fun observeRecentMoods(days: Int): Flow<List<MoodLog>> {
        val today = LocalDate.now()
        val startDate = today.minusDays((days - 1).toLong())
        val start = startDate.atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli()
        val end = today.plusDays(1).atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli() - 1
        return moodDao.observeBetween(start, end).map { list -> list.map { it.toDomain() } }
    }

    override suspend fun logTodayMood(level: MoodLevel, note: String?): AppResult<Unit> {
        val user = authRepository.currentUser.first() ?: return AppResult.Error("Please login first")
        val (start, end) = todayBounds()
        val existing = moodDao.getLatestBetween(start, end)
        if (existing != null) return AppResult.Error("You’ve already logged a mood today")

        val now = System.currentTimeMillis()
        return runCatching {
            val dateId = LocalDate.now().format(DateTimeFormatter.ISO_DATE)
            val yesterdayId = LocalDate.now().minusDays(1).format(DateTimeFormatter.ISO_DATE)

            val userRef = firestore.collection("users").document(user.uid)
            val moodRef = userRef.collection("moods").document(dateId)

            firestore.runTransaction { tx ->
                val existingMood = tx.get(moodRef)
                if (existingMood.exists()) {
                    throw IllegalStateException("You’ve already logged a mood today")
                }

                tx.set(
                    moodRef,
                    mapOf(
                        "mood_level" to level.level,
                        "note" to note?.takeIf { it.isNotBlank() },
                        "timestamp" to now,
                    ),
                )

                val profile = tx.get(userRef)
                val prevStreak = (profile.getLong("streak") ?: 0L).toInt()
                val lastMoodDate = profile.getString("last_mood_date")

                val newStreak = when (lastMoodDate) {
                    dateId -> prevStreak
                    yesterdayId -> prevStreak + 1
                    else -> 1
                }

                val baseProfile = mapOf(
                    "name" to user.name,
                    "email" to user.email,
                )

                if (!profile.exists()) {
                    tx.set(
                        userRef,
                        baseProfile + mapOf(
                            "streak" to newStreak,
                            "created_at" to now,
                            "last_mood_date" to dateId,
                        ),
                    )
                } else {
                    tx.update(
                        userRef,
                        baseProfile + mapOf(
                            "streak" to newStreak,
                            "last_mood_date" to dateId,
                        ),
                    )
                }
            }.await()

            moodDao.insert(
                MoodLogEntity(
                    moodLevel = level.level,
                    note = note?.takeIf { it.isNotBlank() },
                    timestamp = now,
                ),
            )

            AppResult.Success(Unit)
        }.getOrElse { t ->
            AppResult.Error(message = t.message ?: "Could not save mood", throwable = t)
        }
    }
}

private fun MoodLogEntity.toDomain(): MoodLog =
    MoodLog(
        id = id,
        mood = MoodLevel.fromLevel(moodLevel),
        note = note,
        timestamp = timestamp,
    )

private fun todayBounds(): Pair<Long, Long> {
    val zone = ZoneId.systemDefault()
    val today = LocalDate.now()
    val start = today.atStartOfDay(zone).toInstant().toEpochMilli()
    val end = today.plusDays(1).atStartOfDay(zone).toInstant().toEpochMilli() - 1
    return start to end
}

