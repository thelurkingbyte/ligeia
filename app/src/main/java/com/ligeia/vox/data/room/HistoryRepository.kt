package com.ligeia.vox.data.room

import android.content.Context
import kotlinx.coroutines.flow.Flow

class HistoryRepository(private val dao: HistoryDao) {
    fun getHistory(): Flow<List<ListeningHistory>> = dao.getAll()
    fun count(): Int = dao.count()

    suspend fun addPlayedTrack(
        title: String,
        artist: String?,
        album: String?,
        filePath: String?,
        durationMs: Long
    ) {
        dao.insert(
            ListeningHistory(
                trackTitle = title,
                artist = artist,
                album = album,
                filePath = filePath,
                durationMs = durationMs,
                playedAt = System.currentTimeMillis()
            )
        )
    }

    suspend fun clearHistory() = dao.clearAll()
}
