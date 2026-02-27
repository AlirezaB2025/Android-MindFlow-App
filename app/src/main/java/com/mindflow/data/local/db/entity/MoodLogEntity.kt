package com.mindflow.data.local.db.entity

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "mood_logs",
    indices = [Index(value = ["timestamp"], unique = false)],
)
data class MoodLogEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val moodLevel: Int,
    val note: String?,
    val timestamp: Long,
)

