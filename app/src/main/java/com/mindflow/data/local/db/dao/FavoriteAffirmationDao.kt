package com.mindflow.data.local.db.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.mindflow.data.local.db.entity.FavoriteAffirmationEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface FavoriteAffirmationDao {
    @Query("SELECT * FROM favorite_affirmations ORDER BY id DESC")
    fun observeAll(): Flow<List<FavoriteAffirmationEntity>>

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insert(entity: FavoriteAffirmationEntity): Long

    @Query("DELETE FROM favorite_affirmations WHERE text = :text")
    suspend fun deleteByText(text: String)
}

