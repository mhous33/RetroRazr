package com.mhous33.retrorazr.app.fragment

import android.graphics.drawable.AnimationDrawable
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.mhous33.retrorazr.R
import com.mhous33.retrorazr.app.manager.SkinManager
import com.mhous33.retrorazr.app.repository.SettingsRepository
import com.mhous33.retrorazr.app.statemachine.RazrAction
import com.mhous33.retrorazr.app.viewmodel.ButtonsViewModel
import com.mhous33.retrorazr.app.viewmodel.PersonalizeToastViewModel
import com.mhous33.retrorazr.app.viewmodel.ScreenSaverMenuViewModel
import com.mhous33.retrorazr.core.extensions.logD
import com.mhous33.retrorazr.databinding.ImageMenuFragmentBinding
import org.koin.android.ext.android.inject
import org.koin.androidx.viewmodel.ext.android.activityViewModel

class ScreenSaverMenuFragment : BaseMenuFragment() {
    private lateinit var binding: ImageMenuFragmentBinding
    private val settingsRepository: SettingsRepository by inject()
    private val skinManager: SkinManager by inject()
    private val buttonsViewModel: ButtonsViewModel by activityViewModel()
    private val screenSaverMenuViewModel: ScreenSaverMenuViewModel by activityViewModel()
    private val personalizeToastViewModel: PersonalizeToastViewModel by activityViewModel()
    private val uiHandler = Handler(Looper.getMainLooper())

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View {
        binding =
            ImageMenuFragmentBinding.inflate(inflater, container, false).apply {
                lifecycleOwner = this@ScreenSaverMenuFragment.viewLifecycleOwner
                settingsRepository = this@ScreenSaverMenuFragment.settingsRepository
                skinManager = this@ScreenSaverMenuFragment.skinManager
                currentItem =
                    this@ScreenSaverMenuFragment.screenSaverMenuViewModel.getSelectedItem()
                isScreenSaverMenu = true
                executePendingBindings()
            }
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        updateSoftKeyText()
        createActionObserver()
        createSelectionObserver()
    }

    override fun onResume() {
        super.onResume()
        (binding.imagePreview.drawable as? AnimationDrawable)?.start()
    }

    override fun onPause() {
        super.onPause()
        (binding.imagePreview.drawable as? AnimationDrawable)?.stop()
    }

    private fun createSelectionObserver() {
        screenSaverMenuViewModel.apply {
            selectedIndex.observe(viewLifecycleOwner) {
                binding.apply {
                    (imagePreview.drawable as? AnimationDrawable)?.stop()
                    currentItem = screenSaverMenuViewModel.getSelectedItem()
                    executePendingBindings()
                    (imagePreview.drawable as? AnimationDrawable)?.start()
                }
            }
        }
    }

    private fun createActionObserver() {
        buttonsViewModel.action.observe(viewLifecycleOwner) { action ->
            when (action) {
                is RazrAction.UpButtonClick -> handleUpKey()
                is RazrAction.DownButtonClick -> handleDownKey()
                is RazrAction.LeftSoftKeyButtonClick -> handleLeftSoftKeyClicked()
                is RazrAction.RightSoftKeyButtonClick,
                is RazrAction.CenterButtonClick -> handleRightSoftKeyClicked()
                else -> logD { "Button not mapped" }
            }
        }
    }

    private fun handleRightSoftKeyClicked() {
        screenSaverMenuViewModel.selectCurrentItem()?.let { item ->
            personalizeToastViewModel.apply {
                settingLabel = getString(R.string.title_screen_saver)
                settingValue = getString(item.labelRes)
                showImageIcon = true
                imageIcon = item.toastIconRes ?: R.drawable.icon_image_small
            }
            (parentFragment as IdleBaseFragment).showPersonalizeToast()
            executeWithDelay { stateViewModel.handleStateChangeAction(RazrAction.BackButtonClick) }
        }
    }

    private fun handleUpKey() {
        binding.imageMenuDpadUp.isPressed = true
        uiHandler.postDelayed({ binding.imageMenuDpadUp.isPressed = false }, 150L)
        screenSaverMenuViewModel.moveUp()
    }

    private fun handleDownKey() {
        binding.imageMenuDpadDown.isPressed = true
        uiHandler.postDelayed({ binding.imageMenuDpadDown.isPressed = false }, 150L)
        screenSaverMenuViewModel.moveDown()
    }
}
