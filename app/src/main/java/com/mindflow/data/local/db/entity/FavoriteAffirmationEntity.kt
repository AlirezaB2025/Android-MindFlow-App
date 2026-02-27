package com.mindflow.data.local.db.entity

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "favorite_affirmations",
    indices = [Index(value = ["text"], unique = true)],
)
data class FavoriteAffirmationEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val text: String,
)

