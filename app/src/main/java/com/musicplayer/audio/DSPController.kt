package com.musicplayer.audio

import android.media.audiofx.Equalizer
import android.media.audiofx.BassBoost
import android.media.audiofx.Virtualizer
import android.media.audiofx.EnvironmentalReverb
import android.media.AudioManager

class DSPController(private val audioSessionId: Int) {
    
    private var equalizer: Equalizer? = null
    private var bassBoost: BassBoost? = null
    private var virtualizer: Virtualizer? = null
    private var environmentalReverb: EnvironmentalReverb? = null
    
    init {
        initializeDSP()
    }
    
    private fun initializeDSP() {
        try {
            equalizer = Equalizer(0, audioSessionId)
            bassBoost = BassBoost(0, audioSessionId)
            virtualizer = Virtualizer(0, audioSessionId)
            environmentalReverb = EnvironmentalReverb(0, audioSessionId)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
    
    // Equalizer Controls
    fun setEqualizerPreset(preset: Short) {
        try {
            equalizer?.usePreset(preset)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
    
    fun setBandLevel(band: Short, level: Short) {
        try {
            equalizer?.setBandLevel(band, level)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
    
    fun getEqualizerBands(): Short {
        return equalizer?.numberOfBands ?: 0
    }
    
    // Bass Boost Controls
    fun setBassBoostrength(strength: Short) {
        try {
            bassBoost?.setStrength(strength)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
    
    fun getBassBoostrengthLimit(): Short {
        return bassBoost?.strengthSupported ?: 0
    }
    
    // Virtualizer (3D Spatial Audio)
    fun setVirtualizerStrength(strength: Short) {
        try {
            virtualizer?.setStrength(strength)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
    
    // Environmental Reverb (Ambience)
    fun setReverbPreset(preset: Short) {
        try {
            environmentalReverb?.usePreset(preset)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
    
    fun enableDSP(enable: Boolean) {
        try {
            equalizer?.enabled = enable
            bassBoost?.enabled = enable
            virtualizer?.enabled = enable
            environmentalReverb?.enabled = enable
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
    
    fun release() {
        try {
            equalizer?.release()
            bassBoost?.release()
            virtualizer?.release()
            environmentalReverb?.release()
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
}
