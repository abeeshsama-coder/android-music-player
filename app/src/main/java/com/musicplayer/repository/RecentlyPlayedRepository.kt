package com.musicplayer.repository

import com.musicplayer.database.RecentlyPlayedDao
import com.musicplayer.model.RecentlyPlayed
import kotlinx.coroutines.flow.Flow

class RecentlyPlayedRepository(private val recentlyPlayedDao: RecentlyPlayedDao) {

    suspend fun addRecentlyPlayed(recentlyPlayed: RecentlyPlayed) {
        recentlyPlayedDao.addRecentlyPlayed(recentlyPlayed)
    }

    fun getRecentlyPlayed(limit: Int = 20): Flow<List<RecentlyPlayed>> {
        return recentlyPlayedDao.getRecentlyPlayed(limit)
    }

    suspend fun deleteOldRecords() {
        recentlyPlayedDao.deleteOldRecords()
    }

    fun getRecentlyPlayedCount(): Flow<Int> {
        return recentlyPlayedDao.getRecentlyPlayedCount()
    }
}
