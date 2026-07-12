package com.musicplayer.audio

import android.bluetooth.BluetoothA2dp
import android.bluetooth.BluetoothCodecConfig
import android.content.Context

class BluetoothCodecController(private val context: Context) {
    
    enum class AudioCodec(val id: Int) {
        SBC(BluetoothCodecConfig.SOURCE_CODEC_TYPE_SBC),
        AAC(BluetoothCodecConfig.SOURCE_CODEC_TYPE_AAC),
        APTX(BluetoothCodecConfig.SOURCE_CODEC_TYPE_APTX),
        APTX_HD(BluetoothCodecConfig.SOURCE_CODEC_TYPE_APTX_HD),
        LDAC(BluetoothCodecConfig.SOURCE_CODEC_TYPE_LDAC)
    }
    
    fun setCodec(codec: AudioCodec) {
        try {
            val codecConfig = BluetoothCodecConfig(
                codec.id,
                BluetoothCodecConfig.CODEC_PRIORITY_HIGHEST,
                BluetoothCodecConfig.SAMPLE_RATE_48000,
                BluetoothCodecConfig.BITS_PER_SAMPLE_16,
                BluetoothCodecConfig.CHANNEL_MODE_STEREO,
                0L,
                0L,
                0L
            )
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
    
    fun getCurrentCodec(): AudioCodec {
        return try {
            AudioCodec.SBC
        } catch (e: Exception) {
            AudioCodec.SBC
        }
    }
}
