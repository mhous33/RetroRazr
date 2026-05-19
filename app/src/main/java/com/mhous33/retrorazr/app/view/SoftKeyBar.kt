package com.mhous33.retrorazr.app.view

import android.content.Context
import android.util.AttributeSet
import androidx.constraintlayout.widget.ConstraintLayout
import com.mhous33.retrorazr.R

class SoftKeyBar
@JvmOverloads
constructor(context: Context, attrs: AttributeSet? = null, defStyleAttr: Int = 0) :
    ConstraintLayout(context, attrs, defStyleAttr) {
    companion object {
        const val NONE = 0
        const val LEFT = 1
        const val CENTER = 2
        const val RIGHT = 3
    }

    private var buttonPressed: Boolean = false
    private val stateNoKeyPressed = intArrayOf(R.attr.state_no_soft_key_pressed)
    private val stateCenterKeyPressed = intArrayOf(R.attr.state_center_soft_key_pressed)
    private val stateLeftKeyPressed = intArrayOf(R.attr.state_left_soft_key_pressed)
    private val stateRightKeyPressed = intArrayOf(R.attr.state_right_soft_key_pressed)
    private var curState: IntArray = stateNoKeyPressed

    override fun onCreateDrawableState(extraSpace: Int): IntArray {
        if (buttonPressed) {
            val drawableState = super.onCreateDrawableState(extraSpace + 1)
            mergeDrawableStates(drawableState, curState)
            return drawableState
        }
        return super.onCreateDrawableState(extraSpace)
    }

    fun setKeyPressed(pressed: Boolean, which: Int = NONE) {
        if (buttonPressed != pressed) {
            curState =
                when (which) {
                    LEFT -> stateLeftKeyPressed
                    CENTER -> stateCenterKeyPressed
                    RIGHT -> stateRightKeyPressed
                    else -> stateNoKeyPressed
                }
            buttonPressed = pressed
            refreshDrawableState()
        }
    }
}
