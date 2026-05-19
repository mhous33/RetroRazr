package com.mhous33.retrorazr.app.listener

import android.annotation.SuppressLint
import android.os.Handler
import android.os.Looper
import android.view.MotionEvent
import android.view.View
import android.view.View.OnTouchListener

class KeyRepeatListener(
    private val initialInterval: Long,
    private val normalInterval: Long,
    private val allowRepeat: () -> Boolean = { true },
    private val clickListener: View.OnClickListener,
) : OnTouchListener {
    private val handler = Handler(Looper.getMainLooper())
    private var touchedView: View? = null

    private val handlerRunnable =
        object : Runnable {
            override fun run() {
                touchedView?.let {
                    if (it.isEnabled) {
                        if (allowRepeat()) {
                            handler.postDelayed(this, normalInterval)
                        }
                        clickListener.onClick(it)
                    } else {
                        handler.removeCallbacks(this)
                        it.isPressed = false
                        touchedView = null
                    }
                }
            }
        }

    @SuppressLint("ClickableViewAccessibility")
    override fun onTouch(view: View, motionEvent: MotionEvent): Boolean {
        when (motionEvent.action) {
            MotionEvent.ACTION_DOWN -> {
                handler.removeCallbacks(handlerRunnable)
                if (allowRepeat()) {
                    handler.postDelayed(handlerRunnable, initialInterval)
                }
                touchedView = view
                touchedView?.isPressed = true
                clickListener.onClick(view)
                return true
            }
            MotionEvent.ACTION_UP,
            MotionEvent.ACTION_CANCEL -> {
                handler.removeCallbacks(handlerRunnable)
                touchedView?.isPressed = false
                touchedView = null
                return true
            }
        }
        return false
    }

    fun stop() {
        handler.removeCallbacks(handlerRunnable)
        touchedView?.isPressed = false
        touchedView = null
    }
}
