package com.mhous33.retrorazr.app.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import com.mhous33.retrorazr.R
import com.mhous33.retrorazr.app.adapter.OverlayMenuAdapter
import com.mhous33.retrorazr.app.manager.SkinManager
import com.mhous33.retrorazr.app.model.MenuAction
import com.mhous33.retrorazr.app.statemachine.RazrAction
import com.mhous33.retrorazr.app.statemachine.RazrState
import com.mhous33.retrorazr.app.statemachine.RazrStateSettings
import com.mhous33.retrorazr.app.viewmodel.ButtonsViewModel
import com.mhous33.retrorazr.app.viewmodel.ConnectionViewModel
import com.mhous33.retrorazr.app.viewmodel.NotAvailableToastViewModel
import com.mhous33.retrorazr.app.viewmodel.PersonalizeViewModel
import com.mhous33.retrorazr.app.viewmodel.SettingsViewModel
import com.mhous33.retrorazr.core.extensions.logD
import com.mhous33.retrorazr.core.extensions.logE
import com.mhous33.retrorazr.databinding.OverlayMenuFragmentBinding
import org.koin.android.ext.android.inject
import org.koin.androidx.viewmodel.ext.android.activityViewModel

class SettingsFragment(backState: RazrState? = null) : BaseMenuFragment(backState) {
    private lateinit var binding: OverlayMenuFragmentBinding
    private val skinManager: SkinManager by inject()
    private val buttonsViewModel: ButtonsViewModel by activityViewModel()
    private val settingsViewModel: SettingsViewModel by activityViewModel()
    private val personalizeViewModel: PersonalizeViewModel by activityViewModel()
    private val connectionViewModel: ConnectionViewModel by activityViewModel()
    private val notAvailableToastViewModel: NotAvailableToastViewModel by activityViewModel()
    private val adapter by lazy { OverlayMenuAdapter(skinManager) }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View {
        binding =
            OverlayMenuFragmentBinding.inflate(inflater, container, false).apply {
                lifecycleOwner = this@SettingsFragment.viewLifecycleOwner
                skinManager = this@SettingsFragment.skinManager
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
        val title = R.string.title_settings
        binding.apply {
            overlayMenuIcon.setImageResource(R.drawable.icon_settings)
            overlayMenuTitle.text = getString(title)
            overlayMenuTitleBorder.text = getString(title)
        }
    }

    private fun createSelectionObserver() {
        settingsViewModel.apply {
            menuItems.observe(viewLifecycleOwner) { items -> adapter.submitList(items) }

            selectedIndex.observe(viewLifecycleOwner) { index ->
                adapter.setSelectedIndex(index)
                binding.overlayMenu.scrollToPosition(index)
            }
        }
    }

    private fun createActionObserver() {
        buttonsViewModel.action.observe(viewLifecycleOwner) { action ->
            if (stateViewModel.currentState.value is RazrStateSettings) {
                when (action) {
                    is RazrAction.UpButtonClick -> settingsViewModel.moveUp()
                    is RazrAction.DownButtonClick -> settingsViewModel.moveDown()
                    is RazrAction.LeftSoftKeyButtonClick -> handleLeftSoftKeyClicked()
                    is RazrAction.RightSoftKeyButtonClick,
                    is RazrAction.CenterButtonClick -> handleRightSoftKeyClicked()
                    else -> logD { "Button not mapped" }
                }
            }
        }
    }

    private fun handleRightSoftKeyClicked() {
        settingsViewModel.getSelectedItem()?.let { item ->
            when (val action = item.action) {
                is MenuAction.StateChange -> {
                    when (action.action) {
                        is RazrAction.PersonalizeButtonClick -> personalizeViewModel.resetIndex()
                        is RazrAction.ConnectionButtonClick -> connectionViewModel.resetIndex()
                        else -> Unit
                    }
                    executeWithDelay { stateViewModel.handleStateChangeAction(action.action) }
                }
                is MenuAction.LaunchIntent -> {
                    try {
                        startActivity(action.intent)
                    } catch (_: Exception) {
                        logE { "Failed to launch intent" }
                        notAvailableToastViewModel.labelRes = getString(item.labelRes)
                        (parentFragment as IdleBaseFragment).showNotAvailableToast()
                    }
                }
                else -> {
                    Unit
                }
            }
        }
    }
}
