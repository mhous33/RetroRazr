package com.mhous33.retrorazr.app.fragment

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.mhous33.retrorazr.R
import com.mhous33.retrorazr.app.manager.SkinManager
import com.mhous33.retrorazr.app.repository.SettingsRepository
import com.mhous33.retrorazr.databinding.NotificationToastFragmentBinding
import org.koin.android.ext.android.inject

class StartupToastFragment : Fragment() {
    private lateinit var binding: NotificationToastFragmentBinding
    private val settingsRepository: SettingsRepository by inject()
    private val skinManager: SkinManager by inject()
    private val uiHandler = Handler(Looper.getMainLooper())
    private val greeting = settingsRepository.greeting.value

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View {
        binding =
            NotificationToastFragmentBinding.inflate(inflater, container, false).apply {
                lifecycleOwner = this@StartupToastFragment.viewLifecycleOwner
                skinManager = this@StartupToastFragment.skinManager
                executePendingBindings()
            }
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        if (greeting.isNullOrEmpty()) showToast() else showGreetingAndToast()
    }

    private fun showGreetingAndToast() {
        binding.apply {
            val greetingStr = greeting + "\n"
            notificationToastIcon.setImageResource(R.drawable.icon_toast_greeting)
            notificationToastText.text = greetingStr
        }
        uiHandler.postDelayed({ showToast() }, 980L)
    }

    private fun showToast() {
        val str = getString(R.string.app_name) + "\n"
        binding.apply {
            notificationToastIcon.setImageResource(R.drawable.icon_toast_info)
            notificationToastText.text = str
        }
    }
}
