package com.mhous33.retrorazr.app.view

import android.content.Context
import android.content.res.ColorStateList
import android.graphics.Canvas
import android.graphics.Paint
import android.util.AttributeSet
import androidx.appcompat.widget.AppCompatTextView
import androidx.core.content.withStyledAttributes
import com.mhous33.retrorazr.R

class BorderedTextView
@JvmOverloads
constructor(context: Context, attrs: AttributeSet? = null, defStyleAttr: Int = 0) :
    AppCompatTextView(context, attrs, defStyleAttr) {
    private var textBorderWidth: Float = 0f
    private var underlineHeight: Float = 0f
    private val underlinePaint = Paint()

    var underlineColor: ColorStateList? = null
        set(value) {
            if (field != value) {
                field = value
                updateUnderlineColor()
                invalidate()
            }
        }

    init {
        if (attrs != null) {
            context.withStyledAttributes(attrs, R.styleable.BorderedTextView) {
                if (hasValue(R.styleable.BorderedTextView_textBorderWidth)) {
                    textBorderWidth = getDimension(R.styleable.BorderedTextView_textBorderWidth, 0f)
                }
                if (hasValue(R.styleable.BorderedTextView_underlineHeight)) {
                    underlineHeight = getDimension(R.styleable.BorderedTextView_underlineHeight, 0f)
                }
                if (hasValue(R.styleable.BorderedTextView_underlineColor)) {
                    underlineColor = getColorStateList(R.styleable.BorderedTextView_underlineColor)
                }
            }
        }
    }

    override fun drawableStateChanged() {
        super.drawableStateChanged()
        updateUnderlineColor()
    }

    private fun updateUnderlineColor() {
        underlineColor?.let {
            val color = it.getColorForState(drawableState, 0)
            if (color != underlinePaint.color) {
                underlinePaint.color = color
                invalidate()
            }
        }
    }

    override fun onDraw(canvas: Canvas) {
        paint.apply {
            strokeWidth = textBorderWidth
            style = Paint.Style.FILL_AND_STROKE
        }
        super.onDraw(canvas)

        if (underlineHeight > 0f) {
            val width = width.toFloat()
            val bottom = baseline.toFloat() + paint.fontMetrics.descent
            val top = bottom - underlineHeight
            canvas.drawRect(0f, top, width, bottom, underlinePaint)
        }
    }
}
