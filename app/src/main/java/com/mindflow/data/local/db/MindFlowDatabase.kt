package com.mindflow.data.local.db

import androidx.room.Database
import androidx.room.RoomDatabase
import com.mindflow.data.local.db.dao.FavoriteAffirmationDao
import com.mindflow.data.local.db.dao.JournalDao
import com.mindflow.data.local.db.dao.MoodDao
import com.mindflow.data.local.db.entity.FavoriteAffirmationEntity
import com.mindflow.data.local.db.entity.JournalEntryEntity
import com.mindflow.data.local.db.entity.MoodLogEntity

@Database(
    entities = [
        JournalEntryEntity::class,
        MoodLogEntity::class,
        FavoriteAffirmationEntity::class,
    ],
    version = 1,
    exportSchema = true,
)
abstract class MindFlowDatabase : RoomDatabase() {
    abstract fun journalDao(): JournalDao
    abstract fun moodDao(): MoodDao
    abstract fun favoriteAffirmationDao(): FavoriteAffirmationDao
}

