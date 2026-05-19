package com.mhous33.retrorazr.app.fragment

import android.graphics.drawable.AnimationDrawable
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.mhous33.retrorazr.app.repository.SettingsRepository
import com.mhous33.retrorazr.app.repository.WallpaperRepository
import com.mhous33.retrorazr.databinding.PowerOnOffFragmentBinding
import org.koin.android.ext.android.inject

class ScreenSaverDisplayFragment : Fragment() {
    private lateinit var binding: PowerOnOffFragmentBinding
    private val settingsRepository: SettingsRepository by inject()
    private val wallpaperRepository: WallpaperRepository by inject()
    private val uiHandler = Handler(Looper.getMainLooper())
    private val stopScreenSaverRunnable = Runnable {
        (binding.animationSpinner.background as? AnimationDrawable)?.apply {
            stop()
            selectDrawable(0)
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View {
        binding =
            PowerOnOffFragmentBinding.inflate(inflater, container, false).apply {
                lifecycleOwner = this@ScreenSaverDisplayFragment.viewLifecycleOwner
            }
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val drawableRes =
            wallpaperRepository.getDrawableForLabel(settingsRepository.screenSaver.value, true)
        binding.animationSpinner.setBackgroundResource(drawableRes)
    }

    override fun onResume() {
        super.onResume()
        (binding.animationSpinner.background as? AnimationDrawable)?.apply {
            start()
            uiHandler.postDelayed(stopScreenSaverRunnable, 60000L)
        }
    }

    override fun onPause() {
        super.onPause()
        uiHandler.removeCallbacks(stopScreenSaverRunnable)
        (binding.animationSpinner.background as? AnimationDrawable)?.stop()
    }
}
