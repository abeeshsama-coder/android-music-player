# 🎵 Android Music Player

Advanced Android Music Player with professional DSP controls, Playlists, Favorites, and Shake-based Navigation.

## ✨ Features

### 🎶 Core Music Features
- ▶️ Play, Pause, Resume, Next, Previous
- 🎵 Import songs from device storage
- 📊 Real-time waveform visualization
- 🔊 Audio equalizer (10-band)
- 🎧 3D Spatial Audio (Virtualizer)
- 🌊 Environmental Reverb (Atmos-style)
- 🔈 Bass Boost control
- 📢 Amplifier controller
- 🎛️ 3-Channel Mixer

### 💾 Library Management
- ❤️ **Favorites** - Mark songs you love
- 📋 **Playlists** - Create and manage custom playlists
- 🔍 **Search** - Fast search through all songs
- 📜 **Recently Played** - Track your listening history
- 📱 **Database** - All data saved locally on device

### 🎨 UI/UX
- 🌓 Light/Dark themes
- 🎨 8 customizable accent colors
- 🌈 Edge glow color changing
- 📱 Material Design 3
- 🔄 Smooth animations

### 🎮 Controls
- 👆 Touch controls (Play, Skip, Favorite)
- 👋 **Shake Detection** - Shake phone to skip songs
- 🎛️ Slider controls for DSP effects
- 🔊 Volume control

### 🎙️ Audio Features
- 🎧 Bluetooth codec support (SBC, AAC, APTX, LDAC)
- 🔊 HD Audio control
- 🎼 Multiple audio format support
- 📊 Real-time frequency visualization

---

## 🛠️ Tech Stack

- **Language**: Kotlin
- **UI Framework**: Android Material Design 3
- **Database**: Room (SQLite)
- **Audio**: MediaPlayer + AudioFX
- **Architecture**: MVVM + Repository Pattern
- **Async**: Coroutines + Flow
- **Min SDK**: 24 (Android 7.0)
- **Target SDK**: 34 (Android 14)

---

## 📦 Project Structure

```
android-music-player/
├── app/src/main/java/com/musicplayer/
│   ├── model/
│   │   ├── Song.kt
│   │   ├── Playlist.kt
│   │   ├── PlaylistSong.kt
│   │   ├── Favorite.kt
│   │   └── RecentlyPlayed.kt
│   ├── repository/
│   │   ├── SongRepository.kt
│   │   ├── PlaylistRepository.kt
│   │   ├── FavoriteRepository.kt
│   │   └── RecentlyPlayedRepository.kt
│   ├── database/
│   │   ├── SongDatabase.kt
│   │   ├── PlaylistDao.kt
│   │   ├── PlaylistSongDao.kt
│   │   ├── FavoriteDao.kt
│   │   └── RecentlyPlayedDao.kt
│   ├── service/
│   │   └── MusicPlaybackService.kt
│   ├── audio/
│   │   ├── DSPController.kt
│   │   ├── BluetoothCodecController.kt
│   │   └── ChannelMixer.kt
│   ├── utils/
│   │   ├── ThemeManager.kt
│   │   └── ShakeDetector.kt
│   ├── visualization/
│   │   └── AudioVisualizer.kt
│   └── ui/
│       ├── MainActivity.kt
│       ├── PlaylistAdapter.kt
│       ├── PlaylistsFragment.kt
│       ├── FavoritesFragment.kt
│       └── PlaylistAdapter.kt
├── app/src/main/res/
│   ├── layout/
│   │   ├── activity_main.xml
│   │   ├── item_song.xml
│   │   ├── fragment_playlists.xml
│   │   └── fragment_favorites.xml
│   ├── drawable/
│   │   ├── ic_play.xml
│   │   ├── ic_pause.xml
│   │   ├── ic_next.xml
│   │   ├── ic_previous.xml
│   │   ├── ic_heart.xml
│   │   ├── ic_heart_outline.xml
│   │   ├── ic_search.xml
│   │   └── ic_music.xml
│   └── values/
│       ├── colors.xml
│       ├── strings.xml
│       ├── styles.xml
│       └── colors-night.xml
├── .gitignore
├── build.gradle
├── settings.gradle
└── app/build.gradle
```

---

## 🚀 Getting Started

### Prerequisites
- Android Studio (Latest)
- JDK 17+
- Android SDK 34
- Kotlin 1.9+

### Installation

1. **Clone the repository**
   ```bash
   git clone https://github.com/abeeshsama-coder/android-music-player.git
   cd android-music-player
   ```

2. **Open in Android Studio**
   - File → Open → Select project folder
   - Wait for Gradle sync to complete

3. **Build and Run**
   - Click "Run" or press `Shift + F10`
   - Select your Android device/emulator

### Required Permissions
- `READ_EXTERNAL_STORAGE` - To read music files
- `READ_MEDIA_AUDIO` - For Android 13+
- `BLUETOOTH` - For Bluetooth connectivity
- `BLUETOOTH_CONNECT` - For Bluetooth audio

---

## 📖 Usage Guide

### 🎵 Playing Music
1. Open the app
2. App automatically scans device for music files
3. Tap any song to play
4. Use controls: ▶️ Play, ⏸️ Pause, ⏭️ Next, ⏮️ Previous

### ❤️ Adding Favorites
1. Long-press any song
2. Tap "Add to Favorites" (❤️)
3. View favorites in "Favorites" tab

### 📋 Creating Playlists
1. Go to "Playlists" tab
2. Tap "+" to create new playlist
3. Enter playlist name
4. Add songs from library
5. Save and enjoy!

### 🔍 Search
1. Tap search icon
2. Type song title, artist, or album
3. Results appear in real-time

### 🎨 Customize Theme
1. Tap "Settings"
2. Choose Light/Dark/System theme
3. Select accent color (8 colors available)
4. Settings save automatically

### 🎛️ DSP Controls
1. **Bass Boost** - Enhance low frequencies (0-100%)
2. **3D Audio** - Spatial audio effect (0-100%)
3. **Amplifier** - Boost overall volume (0-100%)
4. **Equalizer** - 10-band frequency control
5. **Reverb** - Add ambience effect

### 👋 Shake Control
- **Shake phone** → Skip to next song
- **Strong shake** → Go to previous song
- Adjustable sensitivity in settings

---

## 🎯 Features in Detail

### Database Features
- **Room Database** - Local SQLite storage
- **Playlists** - Create unlimited playlists
- **Favorites** - Quick access to loved songs
- **History** - Recently played tracks
- **Auto-sync** - All changes saved instantly

### Audio Processing
- **DSP Controller** - Professional audio effects
- **Equalizer** - 10-band with presets
- **Bass Boost** - Deep subwoofer enhancement
- **Virtualizer** - 3D surround sound
- **Reverb** - Environmental ambience
- **Mixer** - Channel-level control

### Visualization
- **Real-time Waveform** - Live audio display
- **FFT Analyzer** - Frequency visualization
- **Animated Waves** - Smooth animations
- **Color Themes** - Match your theme

---

## 🐛 Known Issues
- Bluetooth codec switching requires Android 10+
- Some devices may have limited DSP support
- Shake detection works best on devices with accelerometer

---

## 🤝 Contributing

Contributions are welcome! Feel free to:
1. Fork the repository
2. Create feature branch (`git checkout -b feature/amazing-feature`)
3. Commit changes (`git commit -m 'Add amazing feature'`)
4. Push to branch (`git push origin feature/amazing-feature`)
5. Open a Pull Request

---

## 📄 License

This project is open source and available under the MIT License.

---

## 👨‍💻 Author

**abeeshsama-coder** - [GitHub Profile](https://github.com/abeeshsama-coder)

---

## 🙏 Acknowledgments

- Android team for excellent documentation
- Material Design for beautiful UI components
- Community for feedback and suggestions

---

## 📞 Support

If you encounter any issues:
1. Check existing issues on GitHub
2. Create a new issue with detailed description
3. Include device model, Android version, and error logs

---

## 🌟 Show Your Support

If you like this project, please:
- ⭐ Star the repository
- 🐛 Report bugs
- 💡 Suggest features
- 🤝 Contribute code

---

**Happy Listening! 🎵**
