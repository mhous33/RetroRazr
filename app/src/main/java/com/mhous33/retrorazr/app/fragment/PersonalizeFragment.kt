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
import com.mhous33.retrorazr.app.statemachine.RazrStatePersonalize
import com.mhous33.retrorazr.app.viewmodel.ButtonsViewModel
import com.mhous33.retrorazr.app.viewmodel.HomeScreenViewModel
import com.mhous33.retrorazr.app.viewmodel.PersonalizeViewModel
import com.mhous33.retrorazr.app.viewmodel.ScreenSaverViewModel
import com.mhous33.retrorazr.app.viewmodel.SkinViewModel
import com.mhous33.retrorazr.app.viewmodel.WallpaperViewModel
import com.mhous33.retrorazr.core.extensions.logD
import com.mhous33.retrorazr.databinding.ListMenuFragmentBinding
import org.koin.android.ext.android.inject
import org.koin.androidx.viewmodel.ext.android.activityViewModel

class PersonalizeFragment : BaseMenuFragment() {
    private lateinit var binding: ListMenuFragmentBinding
    private val skinManager: SkinManager by inject()
    private val buttonsViewModel: ButtonsViewModel by activityViewModel()
    private val personalizeViewModel: PersonalizeViewModel by activityViewModel()
    private val homeScreenViewModel: HomeScreenViewModel by activityViewModel()
    private val skinViewModel: SkinViewModel by activityViewModel()
    private val wallpaperViewModel: WallpaperViewModel by activityViewModel()
    private val screenSaverViewModel: ScreenSaverViewModel by activityViewModel()
    private val adapter by lazy { PersonalizeListAdapter(skinManager) }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View {
        binding =
            ListMenuFragmentBinding.inflate(inflater, container, false).apply {
                lifecycleOwner = this@PersonalizeFragment.viewLifecycleOwner
                skinManager = this@PersonalizeFragment.skinManager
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
        val title = getString(R.string.title_personalize)
        binding.apply {
            listMenuPhone.visibility = View.GONE
            listMenuTitle.text = title
            listMenuTitleBorder.text = title
        }
    }

    private fun createSelectionObserver() {
        personalizeViewModel.apply {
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
            if (stateViewModel.currentState.value is RazrStatePersonalize) {
                when (action) {
                    is RazrAction.UpButtonClick -> personalizeViewModel.moveUp()
                    is RazrAction.DownButtonClick -> personalizeViewModel.moveDown()
                    is RazrAction.LeftSoftKeyButtonClick -> handleLeftSoftKeyClicked()
                    is RazrAction.RightSoftKeyButtonClick,
                    is RazrAction.CenterButtonClick -> handleRightSoftKeyClicked()
                    else -> logD { "Button not mapped" }
                }
            }
        }
    }

    private fun handleRightSoftKeyClicked() {
        personalizeViewModel.getSelectedItem()?.let { item ->
            when (val action = item.action) {
                is MenuAction.StateChange -> {
                    when (action.action) {
                        is RazrAction.HomeScreenButtonClick -> homeScreenViewModel.resetIndex()
                        is RazrAction.SkinButtonClick -> skinViewModel.resetIndex()
                        is RazrAction.WallpaperButtonClick -> wallpaperViewModel.resetIndex()
                        is RazrAction.ScreenSaverButtonClick -> screenSaverViewModel.resetIndex()
                        else -> Unit
                    }
                    executeWithDelay { stateViewModel.handleStateChangeAction(action.action) }
                }
                is MenuAction.LaunchIntentWithContext -> {
                    context?.let { startActivity(action.intentCreator(it)) }
                }
                else -> {
                    Unit
                }
            }
        }
    }
}
