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
import com.mhous33.retrorazr.app.util.LaunchAppIntentCreator
import com.mhous33.retrorazr.app.viewmodel.ButtonsViewModel
import com.mhous33.retrorazr.app.viewmodel.DialNumberViewModel
import com.mhous33.retrorazr.app.viewmodel.DialingMenuViewModel
import com.mhous33.retrorazr.app.viewmodel.NotAvailableToastViewModel
import com.mhous33.retrorazr.core.extensions.logD
import com.mhous33.retrorazr.core.extensions.logE
import com.mhous33.retrorazr.databinding.ListMenuFragmentBinding
import org.koin.android.ext.android.inject
import org.koin.androidx.viewmodel.ext.android.activityViewModel

class DialingMenuFragment : BaseMenuFragment() {
    private lateinit var binding: ListMenuFragmentBinding
    private val skinManager: SkinManager by inject()
    private val buttonsViewModel: ButtonsViewModel by activityViewModel()
    private val dialingMenuViewModel: DialingMenuViewModel by activityViewModel()
    private val dialNumberViewModel: DialNumberViewModel by activityViewModel()
    private val notAvailableToastViewModel: NotAvailableToastViewModel by activityViewModel()
    private val adapter by lazy { PersonalizeListAdapter(skinManager) }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View {
        binding =
            ListMenuFragmentBinding.inflate(inflater, container, false).apply {
                lifecycleOwner = this@DialingMenuFragment.viewLifecycleOwner
                skinManager = this@DialingMenuFragment.skinManager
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
        val title = getString(R.string.title_dialing_menu)
        binding.apply {
            listMenuPhone.visibility = View.GONE
            listMenuTitle.text = title
            listMenuTitleBorder.text = title
        }
    }

    private fun createSelectionObserver() {
        dialingMenuViewModel.apply {
            menuItems.observe(viewLifecycleOwner) { items -> adapter.submitList(items) }

            selectedIndex.observe(viewLifecycleOwner) { index ->
                adapter.setSelectedIndex(index)
                binding.listMenu.scrollToPosition(index)
            }
        }
    }

    private fun createActionObserver() {
        buttonsViewModel.action.observe(viewLifecycleOwner) { action ->
            when (action) {
                is RazrAction.UpButtonClick -> dialingMenuViewModel.moveUp()
                is RazrAction.DownButtonClick -> dialingMenuViewModel.moveDown()
                is RazrAction.LeftSoftKeyButtonClick -> handleLeftSoftKeyClicked()
                is RazrAction.RightSoftKeyButtonClick,
                is RazrAction.CenterButtonClick -> handleRightSoftKeyClicked()
                else -> logD { "Button not mapped" }
            }
        }
    }

    private fun handleRightSoftKeyClicked() {
        dialingMenuViewModel.getSelectedItem()?.let { item ->
            when (val action = item.action) {
                is MenuAction.InsertChar -> {
                    dialNumberViewModel.dialedNumber += action.char
                    executeWithDelay {
                        stateViewModel.handleStateChangeAction(RazrAction.BackButtonClick)
                    }
                }
                is MenuAction.SendMessage -> {
                    try {
                        startActivity(
                            LaunchAppIntentCreator.createSendSmsIntent(
                                dialNumberViewModel.dialedNumber
                            )
                        )
                    } catch (_: Exception) {
                        logE { "Failed to launch intent" }
                        notAvailableToastViewModel.labelRes = getString(item.labelRes)
                        (parentFragment as IdleBaseFragment).showNotAvailableToast()
                    }
                    executeWithDelay {
                        stateViewModel.handleStateChangeAction(RazrAction.BackButtonClick)
                    }
                }
                else -> {
                    Unit
                }
            }
        }
    }
}
