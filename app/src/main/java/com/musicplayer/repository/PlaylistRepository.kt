package com.musicplayer.repository

import com.musicplayer.database.PlaylistDao
import com.musicplayer.database.PlaylistSongDao
import com.musicplayer.model.Playlist
import com.musicplayer.model.PlaylistSong
import kotlinx.coroutines.flow.Flow

class PlaylistRepository(
    private val playlistDao: PlaylistDao,
    private val playlistSongDao: PlaylistSongDao
) {

    suspend fun createPlaylist(name: String, description: String = ""): Long {
        val playlist = Playlist(name = name, description = description)
        return playlistDao.insertPlaylist(playlist)
    }

    suspend fun updatePlaylist(playlist: Playlist) {
        playlistDao.updatePlaylist(playlist)
    }

    suspend fun deletePlaylist(playlistId: Long) {
        playlistDao.deletePlaylistById(playlistId)
    }

    fun getAllPlaylists(): Flow<List<Playlist>> {
        return playlistDao.getAllPlaylists()
    }

    suspend fun addSongToPlaylist(playlistId: Long, song: PlaylistSong) {
        playlistSongDao.addSongToPlaylist(song)
    }

    suspend fun removeSongFromPlaylist(playlistId: Long, songId: Long) {
        playlistSongDao.removeSongFromPlaylistById(playlistId, songId)
    }

    fun getSongsInPlaylist(playlistId: Long): Flow<List<PlaylistSong>> {
        return playlistSongDao.getSongsInPlaylist(playlistId)
    }

    suspend fun getPlaylistSongCount(playlistId: Long): Int {
        return playlistSongDao.getPlaylistSongCount(playlistId)
    }
}
