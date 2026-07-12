package com.musicplayer.visualization

import android.media.audiofx.Visualizer
import android.graphics.Canvas
import android.graphics.Paint
import android.graphics.Color
import android.view.View

class AudioVisualizer(private val audioSessionId: Int) {
    
    private var visualizer: Visualizer? = null
    private var waveformData: ByteArray = ByteArray(256)
    private var fftData: ByteArray = ByteArray(256)
    
    init {
        initializeVisualizer()
    }
    
    private fun initializeVisualizer() {
        try {
            visualizer = Visualizer(audioSessionId)
            visualizer?.setCaptureSize(Visualizer.getMaxCaptureSize() / 2)
            
            visualizer?.setDataCaptureListener(
                object : Visualizer.OnDataCaptureListener {
                    override fun onWaveFormDataCapture(
                        visualizer: Visualizer,
                        waveform: ByteArray,
                        samplingRate: Int
                    ) {
                        waveformData = waveform
                    }
                    
                    override fun onFftDataCapture(
                        visualizer: Visualizer,
                        fft: ByteArray,
                        samplingRate: Int
                    ) {
                        fftData = fft
                    }
                },
                Visualizer.getMaxCaptureSize(),
                true,
                true
            )
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
    
    fun startVisualization() {
        try {
            visualizer?.enabled = true
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
    
    fun stopVisualization() {
        try {
            visualizer?.enabled = false
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
    
    fun getWaveformData(): ByteArray = waveformData
    
    fun getFftData(): ByteArray = fftData
    
    fun release() {
        try {
            visualizer?.release()
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
}

class VisualizerView(context: android.content.Context, attrs: android.util.AttributeSet? = null) :
    View(context, attrs) {
    
    private val paint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.GREEN
        strokeWidth = 2f
    }
    
    private var waveformData: ByteArray = ByteArray(256)
    
    fun setWaveformData(data: ByteArray) {
        waveformData = data
        invalidate()
    }
    
    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
        drawWaveform(canvas)
    }
    
    private fun drawWaveform(canvas: Canvas) {
        val width = width.toFloat()
        val height = height.toFloat()
        val centerY = height / 2
        
        for (i in 0 until waveformData.size - 1) {
            val x1 = (i / waveformData.size.toFloat()) * width
            val y1 = centerY - ((waveformData[i].toInt() and 0xFF) / 128f - 1) * centerY
            
            val x2 = ((i + 1) / waveformData.size.toFloat()) * width
            val y2 = centerY - ((waveformData[i + 1].toInt() and 0xFF) / 128f - 1) * centerY
            
            canvas.drawLine(x1, y1, x2, y2, paint)
        }
    }
}
