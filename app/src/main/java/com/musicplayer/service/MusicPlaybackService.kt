package com.musicplayer.service

import android.app.Service
import android.content.Intent
import android.media.MediaPlayer
import android.os.Binder
import android.os.IBinder
import com.musicplayer.audio.DSPController
import com.musicplayer.audio.ChannelMixer
import com.musicplayer.audio.BluetoothCodecController
import com.musicplayer.visualization.AudioVisualizer

class MusicPlaybackService : Service() {

    private lateinit var mediaPlayer: MediaPlayer
    private lateinit var dspController: DSPController
    private lateinit var audioVisualizer: AudioVisualizer
    private lateinit var channelMixer: ChannelMixer
    private lateinit var bluetoothCodec: BluetoothCodecController

    private val binder = LocalBinder()

    inner class LocalBinder : Binder() {
        fun getService(): MusicPlaybackService = this@MusicPlaybackService
    }

    override fun onCreate() {
        super.onCreate()
        initializePlayer()
    }

    private fun initializePlayer() {
        mediaPlayer = MediaPlayer()
        dspController = DSPController(mediaPlayer.audioSessionId)
        audioVisualizer = AudioVisualizer(mediaPlayer.audioSessionId)
        channelMixer = ChannelMixer()
        bluetoothCodec = BluetoothCodecController(this)
    }

    fun playAudio(filePath: String) {
        try {
            mediaPlayer.apply {
                reset()
                setDataSource(filePath)
                prepare()
                start()
                audioVisualizer.startVisualization()
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    fun pause() {
        if (mediaPlayer.isPlaying) {
            mediaPlayer.pause()
            audioVisualizer.stopVisualization()
        }
    }

    fun resume() {
        if (!mediaPlayer.isPlaying) {
            mediaPlayer.start()
            audioVisualizer.startVisualization()
        }
    }

    fun stop() {
        mediaPlayer.stop()
        audioVisualizer.stopVisualization()
    }

    fun getDSPController(): DSPController = dspController

    fun getVisualizer(): AudioVisualizer = audioVisualizer

    fun getChannelMixer(): ChannelMixer = channelMixer

    fun getBluetoothCodec(): BluetoothCodecController = bluetoothCodec

    fun getCurrentPosition(): Int = mediaPlayer.currentPosition

    fun getDuration(): Int = mediaPlayer.duration

    fun seekTo(position: Int) {
        mediaPlayer.seekTo(position)
    }

    override fun onBind(intent: Intent?): IBinder = binder

    override fun onDestroy() {
        super.onDestroy()
        mediaPlayer.release()
        dspController.release()
        audioVisualizer.release()
    }
}
