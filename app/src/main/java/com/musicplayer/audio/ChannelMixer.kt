package com.musicplayer.audio

class ChannelMixer {
    
    private var leftChannelGain: Float = 1.0f
    private var rightChannelGain: Float = 1.0f
    private var monoChannelGain: Float = 1.0f
    
    fun setLeftChannelGain(gain: Float) {
        leftChannelGain = gain.coerceIn(0f, 2f)
    }
    
    fun setRightChannelGain(gain: Float) {
        rightChannelGain = gain.coerceIn(0f, 2f)
    }
    
    fun setMonoChannelGain(gain: Float) {
        monoChannelGain = gain.coerceIn(0f, 2f)
    }
    
    fun getLeftChannelGain(): Float = leftChannelGain
    
    fun getRightChannelGain(): Float = rightChannelGain
    
    fun getMonoChannelGain(): Float = monoChannelGain
    
    fun mixChannels(leftData: FloatArray, rightData: FloatArray): FloatArray {
        val result = FloatArray(leftData.size + rightData.size)
        
        for (i in leftData.indices) {
            result[i] = leftData[i] * leftChannelGain
        }
        
        for (i in rightData.indices) {
            result[leftData.size + i] = rightData[i] * rightChannelGain
        }
        
        return result
    }
    
    fun toMono(leftData: FloatArray, rightData: FloatArray): FloatArray {
        val result = FloatArray(leftData.size)
        
        for (i in leftData.indices) {
            result[i] = ((leftData[i] + rightData[i]) / 2) * monoChannelGain
        }
        
        return result
    }
}
