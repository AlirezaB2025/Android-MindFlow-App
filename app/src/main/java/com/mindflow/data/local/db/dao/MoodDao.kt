package com.mindflow.data.local.db.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.mindflow.data.local.db.entity.MoodLogEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface MoodDao {
    @Query("SELECT * FROM mood_logs ORDER BY timestamp DESC")
    fun observeAll(): Flow<List<MoodLogEntity>>

    @Query("SELECT * FROM mood_logs WHERE timestamp BETWEEN :startInclusive AND :endInclusive ORDER BY timestamp ASC")
    fun observeBetween(startInclusive: Long, endInclusive: Long): Flow<List<MoodLogEntity>>

    @Query("SELECT * FROM mood_logs WHERE timestamp BETWEEN :startInclusive AND :endInclusive ORDER BY timestamp DESC LIMIT 1")
    fun observeLatestBetween(startInclusive: Long, endInclusive: Long): Flow<MoodLogEntity?>

    @Query("SELECT * FROM mood_logs WHERE timestamp BETWEEN :startInclusive AND :endInclusive ORDER BY timestamp DESC LIMIT 1")
    suspend fun getLatestBetween(startInclusive: Long, endInclusive: Long): MoodLogEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(log: MoodLogEntity): Long

    @Query("DELETE FROM mood_logs")
    suspend fun clearAll()
}

