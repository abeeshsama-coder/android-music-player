package com.musicplayer.repository

import com.musicplayer.database.FavoriteDao
import com.musicplayer.model.Favorite
import kotlinx.coroutines.flow.Flow

class FavoriteRepository(private val favoriteDao: FavoriteDao) {

    suspend fun addFavorite(favorite: Favorite) {
        favoriteDao.addFavorite(favorite)
    }

    suspend fun removeFavorite(favorite: Favorite) {
        favoriteDao.removeFavorite(favorite)
    }

    suspend fun removeFavoriteBySongId(songId: Long) {
        favoriteDao.removeFavoriteBySongId(songId)
    }

    fun getAllFavorites(): Flow<List<Favorite>> {
        return favoriteDao.getAllFavorites()
    }

    suspend fun isFavorite(songId: Long): Boolean {
        return favoriteDao.getFavoriteBySongId(songId) != null
    }

    fun getFavoriteCount(): Flow<Int> {
        return favoriteDao.getFavoriteCount()
    }
}
