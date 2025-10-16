package com.aar.customstopwatch.presentation.ui.views


import android.R
import android.animation.ObjectAnimator
import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.util.AttributeSet
import android.view.View
import androidx.core.animation.doOnEnd
import androidx.core.content.ContextCompat

/**
 * Custom view responsible only for UI drawing and animation.
 * It displays stopwatch time and performs start/stop/reset animations.
 */
class CustomStopwatchView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null
) : View(context, attrs) {

    /** Current displayed time in milliseconds */
    var timeInMillis: Long = 0L
        set(value) {
            field = value
            invalidate() // redraw UI when time changes
        }
    fun setTime(ms: Long) {
        timeInMillis = ms
    }
    private var digitColor: Int = Color.WHITE
    private var bgColor: Int = ContextCompat.getColor(context, R.color.black)

    private val paint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = digitColor
        textSize = 90f
        textAlign = Paint.Align.CENTER
    }

    init {
        setBackgroundColor(bgColor)
    }

    /**
     * Called by ViewModel or Fragment to apply color customization.
     */
    fun setDigitColor(color: Int) {
        digitColor = color
        invalidate()
    }

    fun setBackgroundColorCustom(color: Int) {
        bgColor = color
        setBackgroundColor(bgColor)
    }

    // region Animations
    fun animateStart() {
        ObjectAnimator.ofFloat(this, "scaleX", 1f, 1.1f, 1f).apply {
            duration = 300
        }.start()
        ObjectAnimator.ofFloat(this, "scaleY", 1f, 1.1f, 1f).apply {
            duration = 300
        }.start()
    }

    fun animateStop() {
        ObjectAnimator.ofFloat(this, "alpha", 1f, 0.5f, 1f).apply {
            duration = 500
        }.start()
    }

    fun animateReset() {
        ObjectAnimator.ofFloat(this, "rotation", 0f, 360f).apply {
            duration = 500
            doOnEnd { rotation = 0f }
        }.start()
    }
    // endregion

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
        paint.color = digitColor
        val formatted = formatTime(timeInMillis)
        val x = width / 2f
        val y = height / 2f - (paint.ascent() + paint.descent()) / 2
        canvas.drawText(formatted, x, y, paint)
    }

    private fun formatTime(ms: Long): String {
        val totalSec = ms / 1000
        val min = totalSec / 60
        val sec = totalSec % 60
        val milli = (ms % 1000) / 10
        return String.format("%02d:%02d.%02d", min, sec, milli)
    }
}
