package com.musicplayer.ui

import android.Manifest
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.content.ServiceConnection
import android.content.pm.PackageManager
import android.hardware.SensorManager
import android.os.Build
import android.os.Bundle
import android.os.IBinder
import android.widget.SeekBar
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.musicplayer.databinding.ActivityMainBinding
import com.musicplayer.model.Song
import com.musicplayer.repository.SongRepository
import com.musicplayer.service.MusicPlaybackService
import com.musicplayer.utils.ShakeDetector
import com.musicplayer.utils.ShakeListener
import com.musicplayer.utils.ThemeManager
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity(), ShakeListener, SongClickListener {

    private lateinit var binding: ActivityMainBinding
    private lateinit var themeManager: ThemeManager
    private lateinit var songRepository: SongRepository
    private lateinit var shakeDetector: ShakeDetector
    private lateinit var playlistAdapter: PlaylistAdapter

    private var musicService: MusicPlaybackService? = null
    private var isServiceBound = false
    private var allSongs = listOf<Song>()
    private var currentSongIndex = 0

    private val serviceConnection = object : ServiceConnection {
        override fun onServiceConnected(name: ComponentName?, service: IBinder?) {
            val binder = service as MusicPlaybackService.LocalBinder
            musicService = binder.getService()
            isServiceBound = true
        }

        override fun onServiceDisconnected(name: ComponentName?) {
            isServiceBound = false
        }
    }

    private val permissionLauncher =
        registerForActivityResult(ActivityResultContracts.RequestMultiplePermissions()) { permissions ->
            if (permissions[Manifest.permission.READ_EXTERNAL_STORAGE] == true ||
                permissions[Manifest.permission.READ_MEDIA_AUDIO] == true) {
                loadSongs()
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        themeManager = ThemeManager(this)
        songRepository = SongRepository(this)

        initializeUI()
        initializeShakeDetector()
        checkPermissionsAndLoadSongs()
        bindMusicService()
        setupListeners()
    }

    private fun initializeUI() {
        playlistAdapter = PlaylistAdapter(mutableListOf(), this, themeManager)
        binding.playlistRecyclerView.apply {
            adapter = playlistAdapter
            layoutManager = LinearLayoutManager(this@MainActivity)
        }
    }

    private fun initializeShakeDetector() {
        val sensorManager = getSystemService(Context.SENSOR_SERVICE) as SensorManager
        shakeDetector = ShakeDetector(sensorManager, this)
    }

    private fun checkPermissionsAndLoadSongs() {
        val permission = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            Manifest.permission.READ_MEDIA_AUDIO
        } else {
            Manifest.permission.READ_EXTERNAL_STORAGE
        }

        if (ContextCompat.checkSelfPermission(this, permission) == PackageManager.PERMISSION_GRANTED) {
            loadSongs()
        } else {
            permissionLauncher.launch(
                arrayOf(
                    permission,
                    Manifest.permission.BLUETOOTH_CONNECT,
                    Manifest.permission.BLUETOOTH_SCAN
                )
            )
        }
    }

    private fun loadSongs() {
        lifecycleScope.launch {
            allSongs = songRepository.getAllSongs()
            playlistAdapter.updateSongs(allSongs.toMutableList())
            binding.songCountTextView.text = "Total Songs: ${allSongs.size}"
        }
    }

    private fun bindMusicService() {
        val intent = Intent(this, MusicPlaybackService::class.java)
        startService(intent)
        bindService(intent, serviceConnection, Context.BIND_AUTO_CREATE)
    }

    private fun setupListeners() {
        binding.apply {
            playButton.setOnClickListener {
                if (allSongs.isNotEmpty()) {
                    musicService?.playAudio(allSongs[currentSongIndex].path)
                    playlistAdapter.setCurrentPlayingPosition(currentSongIndex)
                    updateNowPlayingInfo()
                }
            }

            pauseButton.setOnClickListener {
                musicService?.pause()
            }

            resumeButton.setOnClickListener {
                musicService?.resume()
            }

            nextButton.setOnClickListener {
                playNextSong()
            }

            previousButton.setOnClickListener {
                playPreviousSong()
            }

            bassBoostSeekBar.setOnSeekBarChangeListener(createSeekBarListener { progress ->
                musicService?.getDSPController()?.setBassBoostrength(progress.toShort())
                bassBoostValueTextView.text = "Bass: $progress%"
            })

            virtualizerSeekBar.setOnSeekBarChangeListener(createSeekBarListener { progress ->
                musicService?.getDSPController()?.setVirtualizerStrength(progress.toShort())
                virtualizerValueTextView.text = "3D Audio: $progress%"
            })

            amplifierSeekBar.setOnSeekBarChangeListener(createSeekBarListener { progress ->
                amplifierValueTextView.text = "Amplifier: $progress%"
            })

            themeButton.setOnClickListener {
                showThemeDialog()
            }

            accentColorButton.setOnClickListener {
                showColorDialog()
            }

            equalizerButton.setOnClickListener {
                showEqualizerDialog()
            }
        }
    }

    private fun createSeekBarListener(onProgress: (Int) -> Unit): SeekBar.OnSeekBarChangeListener {
        return object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean) {
                onProgress(progress)
            }

            override fun onStartTrackingTouch(seekBar: SeekBar?) {}
            override fun onStopTrackingTouch(seekBar: SeekBar?) {}
        }
    }

    private fun playNextSong() {
        if (allSongs.isNotEmpty()) {
            currentSongIndex = (currentSongIndex + 1) % allSongs.size
            musicService?.playAudio(allSongs[currentSongIndex].path)
            playlistAdapter.setCurrentPlayingPosition(currentSongIndex)
            updateNowPlayingInfo()
        }
    }

    private fun playPreviousSong() {
        if (allSongs.isNotEmpty()) {
            currentSongIndex = if (currentSongIndex - 1 < 0) allSongs.size - 1 else currentSongIndex - 1
            musicService?.playAudio(allSongs[currentSongIndex].path)
            playlistAdapter.setCurrentPlayingPosition(currentSongIndex)
            updateNowPlayingInfo()
        }
    }

    private fun updateNowPlayingInfo() {
        if (allSongs.isNotEmpty() && currentSongIndex in allSongs.indices) {
            val song = allSongs[currentSongIndex]
            binding.apply {
                nowPlayingTitle.text = song.title
                nowPlayingArtist.text = song.artist
                nowPlayingAlbum.text = song.album
            }
        }
    }

    private fun showThemeDialog() {
        val themes = ThemeManager.AppTheme.values().map { it.name }
        MaterialAlertDialogBuilder(this)
            .setTitle("Select Theme")
            .setItems(themes.toTypedArray()) { _, which ->
                themeManager.setTheme(ThemeManager.AppTheme.values()[which])
            }
            .show()
    }

    private fun showColorDialog() {
        val colors = ThemeManager.AccentColor.values().map { it.name }
        MaterialAlertDialogBuilder(this)
            .setTitle("Select Accent Color")
            .setItems(colors.toTypedArray()) { _, which ->
                themeManager.setAccentColor(ThemeManager.AccentColor.values()[which])
                playlistAdapter.notifyDataSetChanged()
            }
            .show()
    }

    private fun showEqualizerDialog() {
        MaterialAlertDialogBuilder(this)
            .setTitle("Equalizer")
            .setMessage("Equalizer controls available in DSP settings")
            .setPositiveButton("OK", null)
            .show()
    }

    override fun onShake() {
        playNextSong()
    }

    override fun onSongClick(song: Song, position: Int) {
        currentSongIndex = position
        musicService?.playAudio(song.path)
        playlistAdapter.setCurrentPlayingPosition(position)
        updateNowPlayingInfo()
    }

    override fun onSongLongClick(song: Song, position: Int): Boolean {
        MaterialAlertDialogBuilder(this)
            .setTitle(song.title)
            .setMessage("Artist: ${song.artist}\nAlbum: ${song.album}")
            .setPositiveButton("OK", null)
            .show()
        return true
    }

    override fun onResume() {
        super.onResume()
        shakeDetector.startListening()
    }

    override fun onPause() {
        super.onPause()
        shakeDetector.stopListening()
    }

    override fun onDestroy() {
        super.onDestroy()
        if (isServiceBound) {
            unbindService(serviceConnection)
        }
    }
}
