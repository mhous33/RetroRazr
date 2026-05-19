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
import com.mhous33.retrorazr.app.statemachine.RazrStateHomeKeys
import com.mhous33.retrorazr.app.viewmodel.ButtonsViewModel
import com.mhous33.retrorazr.app.viewmodel.HomeKeysViewModel
import com.mhous33.retrorazr.app.viewmodel.IconsViewModel
import com.mhous33.retrorazr.app.viewmodel.KeyMenuViewModel
import com.mhous33.retrorazr.core.extensions.logD
import com.mhous33.retrorazr.databinding.ListMenuFragmentBinding
import org.koin.android.ext.android.inject
import org.koin.androidx.viewmodel.ext.android.activityViewModel

class HomeKeysFragment : BaseMenuFragment() {
    private lateinit var binding: ListMenuFragmentBinding
    private val skinManager: SkinManager by inject()
    private val buttonsViewModel: ButtonsViewModel by activityViewModel()
    private val homeKeysViewModel: HomeKeysViewModel by activityViewModel()
    private val iconsViewModel: IconsViewModel by activityViewModel()
    private val keyMenuViewModel: KeyMenuViewModel by activityViewModel()
    private val adapter by lazy { PersonalizeListAdapter(skinManager) }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View {
        binding =
            ListMenuFragmentBinding.inflate(inflater, container, false).apply {
                lifecycleOwner = this@HomeKeysFragment.viewLifecycleOwner
                skinManager = this@HomeKeysFragment.skinManager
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
        val title = getString(R.string.title_home_keys)
        binding.apply {
            listMenuPhone.visibility = View.GONE
            listMenuTitle.text = title
            listMenuTitleBorder.text = title
        }
    }

    private fun createSelectionObserver() {
        homeKeysViewModel.apply {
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
            if (stateViewModel.currentState.value is RazrStateHomeKeys) {
                when (action) {
                    is RazrAction.UpButtonClick -> homeKeysViewModel.moveUp()
                    is RazrAction.DownButtonClick -> homeKeysViewModel.moveDown()
                    is RazrAction.LeftSoftKeyButtonClick -> handleLeftSoftKeyClicked()
                    is RazrAction.RightSoftKeyButtonClick,
                    is RazrAction.CenterButtonClick -> handleRightSoftKeyClicked()
                    else -> logD { "Button not mapped" }
                }
            }
        }
    }

    private fun handleRightSoftKeyClicked() {
        homeKeysViewModel.getSelectedItem()?.action?.let {
            if (it is MenuAction.StateChange) {
                when (it.action) {
                    is RazrAction.IconsButtonClick -> iconsViewModel.resetIndex()
                    is RazrAction.KeyMenuButtonClick -> keyMenuViewModel.resetIndex()
                    else -> Unit
                }
                executeWithDelay { stateViewModel.handleStateChangeAction(it.action) }
            }
        }
    }
}
