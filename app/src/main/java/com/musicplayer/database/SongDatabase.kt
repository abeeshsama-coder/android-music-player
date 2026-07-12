package com.musicplayer.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.musicplayer.model.Favorite
import com.musicplayer.model.Playlist
import com.musicplayer.model.PlaylistSong
import com.musicplayer.model.RecentlyPlayed

@Database(
    entities = [Playlist::class, PlaylistSong::class, Favorite::class, RecentlyPlayed::class],
    version = 1,
    exportSchema = false
)
abstract class SongDatabase : RoomDatabase() {

    abstract fun playlistDao(): PlaylistDao
    abstract fun playlistSongDao(): PlaylistSongDao
    abstract fun favoriteDao(): FavoriteDao
    abstract fun recentlyPlayedDao(): RecentlyPlayedDao

    companion object {
        @Volatile
        private var INSTANCE: SongDatabase? = null

        fun getDatabase(context: Context): SongDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    SongDatabase::class.java,
                    "song_database"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}
