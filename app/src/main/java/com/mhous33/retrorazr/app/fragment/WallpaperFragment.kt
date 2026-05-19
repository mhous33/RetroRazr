package com.mhous33.retrorazr.app.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import com.mhous33.retrorazr.R
import com.mhous33.retrorazr.app.adapter.PersonalizeListAdapter
import com.mhous33.retrorazr.app.manager.SkinManager
import com.mhous33.retrorazr.app.model.MenuAction
import com.mhous33.retrorazr.app.statemachine.RazrAction
import com.mhous33.retrorazr.app.statemachine.RazrStateWallpaper
import com.mhous33.retrorazr.app.viewmodel.ButtonsViewModel
import com.mhous33.retrorazr.app.viewmodel.WallpaperLayoutViewModel
import com.mhous33.retrorazr.app.viewmodel.WallpaperMenuViewModel
import com.mhous33.retrorazr.app.viewmodel.WallpaperViewModel
import com.mhous33.retrorazr.core.extensions.logD
import com.mhous33.retrorazr.databinding.ListMenuFragmentBinding
import org.koin.android.ext.android.inject
import org.koin.androidx.viewmodel.ext.android.activityViewModel

class WallpaperFragment : BaseMenuFragment() {
    private lateinit var binding: ListMenuFragmentBinding
    private val skinManager: SkinManager by inject()
    private val buttonsViewModel: ButtonsViewModel by activityViewModel()
    private val wallpaperViewModel: WallpaperViewModel by activityViewModel()
    private val wallpaperMenuViewModel: WallpaperMenuViewModel by activityViewModel()
    private val wallpaperLayoutViewModel: WallpaperLayoutViewModel by activityViewModel()
    private val adapter by lazy { PersonalizeListAdapter(skinManager) }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View {
        binding =
            ListMenuFragmentBinding.inflate(inflater, container, false).apply {
                lifecycleOwner = this@WallpaperFragment.viewLifecycleOwner
                skinManager = this@WallpaperFragment.skinManager
                executePendingBindings()
            }
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupRecyclerView(binding.listMenu, adapter, LinearLayoutManager(context))
        updateTitle()
        updateSoftKeyText()
        createActionObserver()
        createSelectionObserver()
    }

    private fun updateTitle() {
        val title = getString(R.string.title_wallpaper)
        binding.apply {
            listMenuTitle.text = title
            listMenuTitleBorder.text = title
        }
    }

    private fun createSelectionObserver() {
        wallpaperViewModel.apply {
            menuItems.observe(viewLifecycleOwner) { items -> adapter.submitList(items) }

            selectedIndex.observe(viewLifecycleOwner) { index ->
                adapter.setSelectedIndex(index)
                binding.listMenu.scrollToPosition(index)
            }

            rightSoftKeyActionRes.observe(viewLifecycleOwner) { actionRes ->
                softKeysViewModel.rightSoftKeyText = getString(actionRes)
            }
        }
    }

    private fun createActionObserver() {
        buttonsViewModel.action.observe(viewLifecycleOwner) { action ->
            if (stateViewModel.currentState.value is RazrStateWallpaper) {
                when (action) {
                    is RazrAction.UpButtonClick -> wallpaperViewModel.moveUp()
                    is RazrAction.DownButtonClick -> wallpaperViewModel.moveDown()
                    is RazrAction.LeftSoftKeyButtonClick -> handleLeftSoftKeyClicked()
                    is RazrAction.RightSoftKeyButtonClick,
                    is RazrAction.CenterButtonClick -> handleRightSoftKeyClicked()
                    else -> logD { "Button not mapped" }
                }
            }
        }
    }

    private fun handleRightSoftKeyClicked() {
        wallpaperViewModel.getSelectedItem()?.action?.let {
            if (it is MenuAction.StateChange) {
                when (it.action) {
                    is RazrAction.WallpaperMenuButtonClick -> {
                        wallpaperMenuViewModel.resetIndex()
                    }
                    is RazrAction.WallpaperLayoutButtonClick -> {
                        wallpaperLayoutViewModel.resetIndex()
                    }
                    else -> Unit
                }
                executeWithDelay { stateViewModel.handleStateChangeAction(it.action) }
            }
        }
    }
}
