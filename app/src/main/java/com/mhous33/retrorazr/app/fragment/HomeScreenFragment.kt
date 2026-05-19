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
import com.mhous33.retrorazr.app.statemachine.RazrStateHomeScreen
import com.mhous33.retrorazr.app.viewmodel.ButtonsViewModel
import com.mhous33.retrorazr.app.viewmodel.ClockViewModel
import com.mhous33.retrorazr.app.viewmodel.HomeKeysViewModel
import com.mhous33.retrorazr.app.viewmodel.HomeScreenViewModel
import com.mhous33.retrorazr.app.viewmodel.LayoutViewModel
import com.mhous33.retrorazr.core.extensions.logD
import com.mhous33.retrorazr.databinding.ListMenuFragmentBinding
import org.koin.android.ext.android.inject
import org.koin.androidx.viewmodel.ext.android.activityViewModel

class HomeScreenFragment : BaseMenuFragment() {
    private lateinit var binding: ListMenuFragmentBinding
    private val skinManager: SkinManager by inject()
    private val buttonsViewModel: ButtonsViewModel by activityViewModel()
    private val homeScreenViewModel: HomeScreenViewModel by activityViewModel()
    private val homeKeysViewModel: HomeKeysViewModel by activityViewModel()
    private val layoutViewModel: LayoutViewModel by activityViewModel()
    private val clockViewModel: ClockViewModel by activityViewModel()
    private val adapter by lazy { PersonalizeListAdapter(skinManager) }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View {
        binding =
            ListMenuFragmentBinding.inflate(inflater, container, false).apply {
                lifecycleOwner = this@HomeScreenFragment.viewLifecycleOwner
                skinManager = this@HomeScreenFragment.skinManager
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
        val title = getString(R.string.title_home_screen)
        binding.apply {
            listMenuPhone.visibility = View.GONE
            listMenuTitle.text = title
            listMenuTitleBorder.text = title
        }
    }

    private fun createSelectionObserver() {
        homeScreenViewModel.apply {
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
            if (stateViewModel.currentState.value is RazrStateHomeScreen) {
                when (action) {
                    is RazrAction.UpButtonClick -> homeScreenViewModel.moveUp()
                    is RazrAction.DownButtonClick -> homeScreenViewModel.moveDown()
                    is RazrAction.LeftSoftKeyButtonClick -> handleLeftSoftKeyClicked()
                    is RazrAction.RightSoftKeyButtonClick,
                    is RazrAction.CenterButtonClick -> handleRightSoftKeyClicked()
                    else -> logD { "Button not mapped" }
                }
            }
        }
    }

    private fun handleRightSoftKeyClicked() {
        homeScreenViewModel.getSelectedItem()?.action?.let {
            if (it is MenuAction.StateChange) {
                when (it.action) {
                    is RazrAction.HomeKeysButtonClick -> homeKeysViewModel.resetIndex()
                    is RazrAction.LayoutButtonClick -> layoutViewModel.resetIndex()
                    is RazrAction.ClockButtonClick -> clockViewModel.resetIndex()
                    else -> Unit
                }
                executeWithDelay { stateViewModel.handleStateChangeAction(it.action) }
            }
        }
    }
}
