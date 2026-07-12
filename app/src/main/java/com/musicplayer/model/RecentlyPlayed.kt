package com.musicplayer.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "recently_played")
data class RecentlyPlayed(
    @PrimaryKey
    val songId: Long,
    val title: String,
    val artist: String,
    val path: String,
    val albumArt: String? = null,
    val playedAt: Long = System.currentTimeMillis()
)
