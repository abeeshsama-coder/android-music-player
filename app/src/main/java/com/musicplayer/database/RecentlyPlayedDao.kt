package com.musicplayer.database

import androidx.room.*
import com.musicplayer.model.RecentlyPlayed
import kotlinx.coroutines.flow.Flow

@Dao
interface RecentlyPlayedDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun addRecentlyPlayed(recentlyPlayed: RecentlyPlayed)

    @Query("SELECT * FROM recently_played ORDER BY playedAt DESC LIMIT :limit")
    fun getRecentlyPlayed(limit: Int = 20): Flow<List<RecentlyPlayed>>

    @Query("DELETE FROM recently_played WHERE playedAt < strftime('%s', 'now', '-30 days') * 1000")
    suspend fun deleteOldRecords()

    @Query("SELECT COUNT(*) FROM recently_played")
    fun getRecentlyPlayedCount(): Flow<Int>
}
