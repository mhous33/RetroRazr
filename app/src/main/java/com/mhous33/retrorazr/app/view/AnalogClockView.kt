package com.mhous33.retrorazr.app.view

import android.content.Context
import android.graphics.Canvas
import android.graphics.Paint
import android.graphics.drawable.Drawable
import android.os.Handler
import android.os.Looper
import android.util.AttributeSet
import android.view.View
import androidx.core.content.withStyledAttributes
import androidx.core.graphics.withRotation
import com.mhous33.retrorazr.R
import java.util.Calendar

class AnalogClockView
@JvmOverloads
constructor(context: Context, attrs: AttributeSet? = null, defStyleAttr: Int = 0) :
    View(context, attrs, defStyleAttr) {
    var clockFace: Drawable? = null
        set(value) {
            if (field != value) {
                field = value
                invalidate()
            }
        }

    var clockHandsColor: Int? = null
        set(value) {
            if (field != value) {
                field = value
                invalidate()
            }
        }

    var clockHandsShadowColor: Int? = null
        set(value) {
            if (field != value) {
                field = value
                invalidate()
            }
        }

    // 1 * 4
    private var handWidth: Float = 4f
    // 12 * 4
    private var hourHandLength: Float = 48f
    // 18 * 4
    private var minuteHandLength: Float = 72f
    private var isTicking = false
    private val calendar = Calendar.getInstance()
    private val paint = Paint(Paint.ANTI_ALIAS_FLAG).apply { style = Paint.Style.STROKE }
    private val shadowPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply { style = Paint.Style.STROKE }
    private val handler = Handler(Looper.getMainLooper())

    private val invalidator =
        object : Runnable {
            override fun run() {
                invalidate()
                val now = System.currentTimeMillis()
                val delay = 60000L - (now % 60000L) + 150L
                handler.postDelayed(this, delay)
            }
        }

    init {
        if (attrs != null) {
            context.withStyledAttributes(attrs, R.styleable.AnalogClockView) {
                if (hasValue(R.styleable.AnalogClockView_clockFace)) {
                    clockFace = getDrawable(R.styleable.AnalogClockView_clockFace)
                }
                if (hasValue(R.styleable.AnalogClockView_clockHandsColor)) {
                    clockHandsColor = getColor(R.styleable.AnalogClockView_clockHandsColor, 0)
                }
                if (hasValue(R.styleable.AnalogClockView_clockHandsShadowColor)) {
                    clockHandsShadowColor =
                        getColor(R.styleable.AnalogClockView_clockHandsShadowColor, 0)
                }
                if (hasValue(R.styleable.AnalogClockView_clockHandWidth)) {
                    handWidth = getDimension(R.styleable.AnalogClockView_clockHandWidth, 4f)
                }
                if (hasValue(R.styleable.AnalogClockView_clockHourHandLength)) {
                    hourHandLength =
                        getDimension(R.styleable.AnalogClockView_clockHourHandLength, 48f)
                }
                if (hasValue(R.styleable.AnalogClockView_clockMinuteHandLength)) {
                    minuteHandLength =
                        getDimension(R.styleable.AnalogClockView_clockMinuteHandLength, 72f)
                }
            }
        }
    }

    override fun onAttachedToWindow() {
        super.onAttachedToWindow()
        updateTicker()
    }

    override fun onDetachedFromWindow() {
        super.onDetachedFromWindow()
        updateTicker()
    }

    override fun onVisibilityChanged(changedView: View, visibility: Int) {
        super.onVisibilityChanged(changedView, visibility)
        updateTicker()
    }

    override fun onWindowVisibilityChanged(visibility: Int) {
        super.onWindowVisibilityChanged(visibility)
        updateTicker()
    }

    private fun updateTicker() {
        val tick = isAttachedToWindow && isShown
        if (tick != isTicking) {
            if (tick) {
                handler.post(invalidator)
            } else {
                handler.removeCallbacks(invalidator)
            }
            isTicking = tick
        }
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
        val width = width.toFloat()
        val height = height.toFloat()
        val centerX = width / 2f
        val centerY = height / 2f
        calendar.timeInMillis = System.currentTimeMillis()
        val hour = calendar.get(Calendar.HOUR)
        val minute = calendar.get(Calendar.MINUTE)
        val hourAngle = (hour * 30f) + (minute * 0.5f)
        val minuteAngle = minute * 6f

        clockFace?.let {
            it.apply {
                setBounds(0, 0, getWidth(), getHeight())
                draw(canvas)
            }
        }

        clockHandsShadowColor?.let {
            shadowPaint.apply {
                strokeWidth = handWidth
                color = it
            }
            drawHandShadow(canvas, centerX, centerY, hourHandLength, hourAngle)
            drawHandShadow(canvas, centerX, centerY, minuteHandLength, minuteAngle)
        }

        clockHandsColor?.let {
            paint.apply {
                strokeWidth = handWidth
                color = it
            }
            drawHand(canvas, centerX, centerY, hourHandLength, hourAngle)
            drawHand(canvas, centerX, centerY, minuteHandLength, minuteAngle)
        }
    }

    private fun drawHand(
        canvas: Canvas,
        centerX: Float,
        centerY: Float,
        length: Float,
        angle: Float,
    ) {
        canvas.withRotation(angle, centerX, centerY) {
            drawLine(centerX, centerY, centerX, centerY - length, paint)
        }
    }

    private fun drawHandShadow(
        canvas: Canvas,
        centerX: Float,
        centerY: Float,
        length: Float,
        angle: Float,
    ) {
        canvas.withRotation(angle, centerX, centerY) {
            val shadowOffset = getShadowOffset(angle)
            drawLine(
                centerX + shadowOffset,
                centerY,
                centerX + shadowOffset,
                centerY - length,
                shadowPaint,
            )
        }
    }

    fun getShadowOffset(angle: Float): Float {
        val normalizedAngle = (angle % 360 + 360) % 360
        return if (normalizedAngle in 135f..315f) -handWidth else handWidth
    }
}
