package com.musicplayer.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "favorites")
data class Favorite(
    @PrimaryKey
    val songId: Long,
    val title: String,
    val artist: String,
    val path: String,
    val albumArt: String? = null,
    val addedAt: Long = System.currentTimeMillis()
)
