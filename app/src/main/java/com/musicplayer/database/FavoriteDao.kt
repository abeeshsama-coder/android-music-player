package com.musicplayer.database

import androidx.room.*
import com.musicplayer.model.Favorite
import kotlinx.coroutines.flow.Flow

@Dao
interface FavoriteDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun addFavorite(favorite: Favorite)

    @Delete
    suspend fun removeFavorite(favorite: Favorite)

    @Query("SELECT * FROM favorites ORDER BY addedAt DESC")
    fun getAllFavorites(): Flow<List<Favorite>>

    @Query("SELECT * FROM favorites WHERE songId = :songId")
    suspend fun getFavoriteBySongId(songId: Long): Favorite?

    @Query("DELETE FROM favorites WHERE songId = :songId")
    suspend fun removeFavoriteBySongId(songId: Long)

    @Query("SELECT COUNT(*) FROM favorites")
    fun getFavoriteCount(): Flow<Int>
}
