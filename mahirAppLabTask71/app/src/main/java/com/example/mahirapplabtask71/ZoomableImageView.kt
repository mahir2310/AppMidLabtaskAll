package com.example.mahirapplabtask71

import android.content.Context
import android.graphics.Matrix
import android.util.AttributeSet
import android.view.MotionEvent
import android.view.ScaleGestureDetector
import androidx.appcompat.widget.AppCompatImageView

class ZoomableImageView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null
) : AppCompatImageView(context, attrs) {

    private val zoomMatrix = Matrix()
    private val scaleDetector = ScaleGestureDetector(context, ScaleListener())
    private var scaleFactor = 1f

    init {
        scaleType = ScaleType.MATRIX
        imageMatrix = zoomMatrix
    }

    override fun onTouchEvent(event: MotionEvent): Boolean {
        scaleDetector.onTouchEvent(event)
        return true
    }

    fun resetZoom() {
        scaleFactor = 1f
        zoomMatrix.reset()
        imageMatrix = zoomMatrix
    }

    private inner class ScaleListener : ScaleGestureDetector.SimpleOnScaleGestureListener() {
        override fun onScale(detector: ScaleGestureDetector): Boolean {
            val nextScale = (scaleFactor * detector.scaleFactor).coerceIn(1f, 4f)
            val scaleDelta = nextScale / scaleFactor
            scaleFactor = nextScale
            zoomMatrix.postScale(scaleDelta, scaleDelta, detector.focusX, detector.focusY)
            imageMatrix = zoomMatrix
            return true
        }
    }
}
