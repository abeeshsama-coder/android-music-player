package com.musicplayer.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.musicplayer.databinding.ItemSongBinding
import com.musicplayer.model.Song
import com.musicplayer.utils.ThemeManager

interface SongClickListener {
    fun onSongClick(song: Song, position: Int)
    fun onSongLongClick(song: Song, position: Int): Boolean
}

class PlaylistAdapter(
    private val songs: MutableList<Song>,
    private val clickListener: SongClickListener,
    private val themeManager: ThemeManager
) : RecyclerView.Adapter<PlaylistAdapter.SongViewHolder>() {

    private var currentPlayingPosition = -1
    private val accentColor = themeManager.getAccentColorValue()

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SongViewHolder {
        return SongViewHolder(
            ItemSongBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        )
    }

    override fun onBindViewHolder(holder: SongViewHolder, position: Int) {
        holder.bind(songs[position], position)
    }

    override fun getItemCount(): Int = songs.size

    fun updateSongs(newSongs: List<Song>) {
        songs.clear()
        songs.addAll(newSongs)
        notifyDataSetChanged()
    }

    fun setCurrentPlayingPosition(position: Int) {
        val previousPosition = currentPlayingPosition
        currentPlayingPosition = position
        if (previousPosition >= 0) {
            notifyItemChanged(previousPosition)
        }
        notifyItemChanged(position)
    }

    inner class SongViewHolder(private val binding: ItemSongBinding) :
        RecyclerView.ViewHolder(binding.root) {

        init {
            binding.root.setOnClickListener {
                clickListener.onSongClick(songs[bindingAdapterPosition], bindingAdapterPosition)
            }
            binding.root.setOnLongClickListener {
                clickListener.onSongLongClick(songs[bindingAdapterPosition], bindingAdapterPosition)
            }
        }

        fun bind(song: Song, position: Int) {
            binding.apply {
                songTitle.text = song.title
                songArtist.text = song.artist
                songDuration.text = formatDuration(song.duration)

                if (position == currentPlayingPosition) {
                    root.setBackgroundColor(accentColor)
                    songTitle.setTextColor(ContextCompat.getColor(root.context, android.R.color.white))
                    songArtist.setTextColor(ContextCompat.getColor(root.context, android.R.color.white))
                    songDuration.setTextColor(ContextCompat.getColor(root.context, android.R.color.white))
                } else {
                    root.setBackgroundColor(ContextCompat.getColor(root.context, android.R.color.transparent))
                    songTitle.setTextColor(ContextCompat.getColor(root.context, android.R.color.black))
                    songArtist.setTextColor(ContextCompat.getColor(root.context, android.R.color.darker_gray))
                    songDuration.setTextColor(ContextCompat.getColor(root.context, android.R.color.darker_gray))
                }
            }
        }

        private fun formatDuration(duration: Long): String {
            val minutes = (duration / 1000) / 60
            val seconds = (duration / 1000) % 60
            return String.format("%d:%02d", minutes, seconds)
        }
    }
}
