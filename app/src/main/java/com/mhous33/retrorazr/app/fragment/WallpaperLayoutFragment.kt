package com.mhous33.retrorazr.app.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import com.mhous33.retrorazr.R
import com.mhous33.retrorazr.app.adapter.PersonalizeOverlayAdapter
import com.mhous33.retrorazr.app.manager.SkinManager
import com.mhous33.retrorazr.app.statemachine.RazrAction
import com.mhous33.retrorazr.app.viewmodel.ButtonsViewModel
import com.mhous33.retrorazr.app.viewmodel.PersonalizeToastViewModel
import com.mhous33.retrorazr.app.viewmodel.WallpaperLayoutViewModel
import com.mhous33.retrorazr.core.extensions.logD
import com.mhous33.retrorazr.databinding.OverlayMenuFragmentBinding
import org.koin.android.ext.android.inject
import org.koin.androidx.viewmodel.ext.android.activityViewModel

class WallpaperLayoutFragment : BaseMenuFragment() {
    private lateinit var binding: OverlayMenuFragmentBinding
    private val skinManager: SkinManager by inject()
    private val buttonsViewModel: ButtonsViewModel by activityViewModel()
    private val wallpaperLayoutViewModel: WallpaperLayoutViewModel by activityViewModel()
    private val personalizeToastViewModel: PersonalizeToastViewModel by activityViewModel()
    private val adapter by lazy { PersonalizeOverlayAdapter(skinManager) }
    private val settingName = R.string.title_layout

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View {
        binding =
            OverlayMenuFragmentBinding.inflate(inflater, container, false).apply {
                lifecycleOwner = this@WallpaperLayoutFragment.viewLifecycleOwner
                skinManager = this@WallpaperLayoutFragment.skinManager
                executePendingBindings()
            }
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupRecyclerView(binding.overlayMenu, adapter, LinearLayoutManager(context))
        updateTitleBar()
        updateSoftKeyText()
        createActionObserver()
        createSelectionObserver()
    }

    private fun updateTitleBar() {
        binding.apply {
            overlayMenuIcon.setImageResource(R.drawable.icon_personalize)
            overlayMenuTitle.text = getString(settingName)
            overlayMenuTitleBorder.text = getString(settingName)
        }
    }

    private fun createSelectionObserver() {
        wallpaperLayoutViewModel.apply {
            menuItems.observe(viewLifecycleOwner) { items -> adapter.submitList(items) }

            selectedIndex.observe(viewLifecycleOwner) { index ->
                adapter.setSelectedIndex(index)
                binding.overlayMenu.scrollToPosition(index)
            }
        }
    }

    private fun createActionObserver() {
        buttonsViewModel.action.observe(viewLifecycleOwner) { action ->
            when (action) {
                is RazrAction.UpButtonClick -> wallpaperLayoutViewModel.moveUp()
                is RazrAction.DownButtonClick -> wallpaperLayoutViewModel.moveDown()
                is RazrAction.LeftSoftKeyButtonClick -> handleLeftSoftKeyClicked()
                is RazrAction.RightSoftKeyButtonClick,
                is RazrAction.CenterButtonClick -> handleRightSoftKeyClicked()
                else -> logD { "Button not mapped" }
            }
        }
    }

    private fun handleRightSoftKeyClicked() {
        wallpaperLayoutViewModel.selectCurrentItem()?.let { item ->
            personalizeToastViewModel.apply {
                settingLabel = getString(settingName)
                showImageIcon = false
                settingValue = getString(item.labelRes)
            }
            (parentFragment as IdleBaseFragment).showPersonalizeToast()
            executeWithDelay { stateViewModel.handleStateChangeAction(RazrAction.BackButtonClick) }
        }
    }
}
