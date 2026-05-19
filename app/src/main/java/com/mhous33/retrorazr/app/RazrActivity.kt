package com.mhous33.retrorazr.app

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat
import androidx.core.view.doOnLayout
import androidx.databinding.DataBindingUtil
import com.mhous33.retrorazr.R
import com.mhous33.retrorazr.databinding.RazrActivityBinding

class RazrActivity : AppCompatActivity() {
    private lateinit var binding: RazrActivityBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)
        hideNavigationBar()
        binding = DataBindingUtil.setContentView(this, R.layout.razr_activity)
        scaleContent()
    }

    private fun scaleContent() {
        binding.mainContent.doOnLayout { view ->
            val bounds = windowManager.currentWindowMetrics.bounds
            val targetWidth = resources.getDimension(R.dimen.razr_width)
            val targetHeight = resources.getDimension(R.dimen.razr_height)

            view.apply {
                scaleX = bounds.width().toFloat() / targetWidth
                scaleY = bounds.height().toFloat() / targetHeight
            }
        }
    }

    private fun hideNavigationBar() {
        val windowInsetsController = WindowCompat.getInsetsController(window, window.decorView)
        windowInsetsController.apply {
            systemBarsBehavior = WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE
            hide(WindowInsetsCompat.Type.systemBars())
        }
    }
}
