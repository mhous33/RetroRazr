package com.mhous33.retrorazr.app

import android.os.Bundle
import android.view.inputmethod.EditorInfo
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.updatePadding
import androidx.databinding.DataBindingUtil
import com.mhous33.retrorazr.R
import com.mhous33.retrorazr.app.manager.SkinManager
import com.mhous33.retrorazr.app.repository.SettingsRepository
import com.mhous33.retrorazr.databinding.GreetingInputActivityBinding
import org.koin.android.ext.android.inject

class GreetingInputActivity : AppCompatActivity() {
    private lateinit var binding: GreetingInputActivityBinding
    private val settingsRepository: SettingsRepository by inject()
    private val skinManager: SkinManager by inject()

    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)
        binding =
            DataBindingUtil.setContentView<GreetingInputActivityBinding>(
                    this,
                    R.layout.greeting_input_activity,
                )
                .apply {
                    lifecycleOwner = this@GreetingInputActivity
                    skinManager = this@GreetingInputActivity.skinManager
                }

        val currentGreeting = settingsRepository.greeting.value ?: ""

        binding.textInput.apply {
            requestFocus()
            setText(currentGreeting)
            setSelection(text.length)

            setOnEditorActionListener { _, actionId, _ ->
                if (actionId == EditorInfo.IME_ACTION_DONE || actionId == EditorInfo.IME_NULL) {
                    saveGreetingAndFinish()
                    true
                } else {
                    false
                }
            }
        }

        val initialPaddingBottom = binding.root.paddingBottom
        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { view, insets ->
            val types = WindowInsetsCompat.Type.ime() or WindowInsetsCompat.Type.systemBars()
            view.updatePadding(bottom = initialPaddingBottom + insets.getInsets(types).bottom)
            insets
        }
    }

    override fun onPause() {
        super.onPause()
        saveGreetingAndFinish()
    }

    private fun saveGreetingAndFinish() {
        val newGreeting = binding.textInput.text.toString()
        if (settingsRepository.greeting.value != newGreeting) {
            settingsRepository.setGreeting(newGreeting)
        }
        if (!isFinishing) {
            finish()
        }
    }
}
