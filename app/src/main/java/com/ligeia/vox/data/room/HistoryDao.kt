package com.ligeia.vox.data.room

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface HistoryDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(history: ListeningHistory)

    @Query("SELECT * FROM listening_history ORDER BY played_at DESC")
    fun getAll(): Flow<List<ListeningHistory>>

    @Query("DELETE FROM listening_history")
    suspend fun clearAll()

    @Query("SELECT COUNT(*) FROM listening_history")
    suspend fun count(): Int
}
