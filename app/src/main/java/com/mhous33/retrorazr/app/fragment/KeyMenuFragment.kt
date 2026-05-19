package com.mhous33.retrorazr.app.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import com.mhous33.retrorazr.app.adapter.KeyMenuAdapter
import com.mhous33.retrorazr.app.manager.SkinManager
import com.mhous33.retrorazr.app.statemachine.RazrAction
import com.mhous33.retrorazr.app.viewmodel.ButtonsViewModel
import com.mhous33.retrorazr.app.viewmodel.HomeKeysViewModel
import com.mhous33.retrorazr.app.viewmodel.KeyMenuViewModel
import com.mhous33.retrorazr.app.viewmodel.PersonalizeToastViewModel
import com.mhous33.retrorazr.core.extensions.logD
import com.mhous33.retrorazr.databinding.ListMenuFragmentBinding
import org.koin.android.ext.android.inject
import org.koin.androidx.viewmodel.ext.android.activityViewModel

class KeyMenuFragment : BaseMenuFragment() {
    private lateinit var binding: ListMenuFragmentBinding
    private val skinManager: SkinManager by inject()
    private val buttonsViewModel: ButtonsViewModel by activityViewModel()
    private val keyMenuViewModel: KeyMenuViewModel by activityViewModel()
    private val homeKeysViewModel: HomeKeysViewModel by activityViewModel()
    private val personalizeToastViewModel: PersonalizeToastViewModel by activityViewModel()
    private val adapter by lazy { KeyMenuAdapter(skinManager) }

    private var settingName: Int? = null

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View {
        binding =
            ListMenuFragmentBinding.inflate(inflater, container, false).apply {
                lifecycleOwner = this@KeyMenuFragment.viewLifecycleOwner
                skinManager = this@KeyMenuFragment.skinManager
                executePendingBindings()
            }
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupRecyclerView(binding.listMenu, adapter, LinearLayoutManager(context))
        homeKeysViewModel.getSelectedItem()?.valueId?.let { keyMenuViewModel.setSelectedValue(it) }
        updateSettingName()
        updateSoftKeyText()
        createActionObserver()
        createSelectionObserver()
    }

    private fun updateSettingName() {
        settingName = homeKeysViewModel.getSelectedItem()?.labelRes
        settingName?.let {
            binding.apply {
                listMenuPhone.visibility = View.GONE
                listMenuTitle.text = getString(it)
                listMenuTitleBorder.text = getString(it)
            }
        }
    }

    private fun createSelectionObserver() {
        keyMenuViewModel.apply {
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
                is RazrAction.UpButtonClick -> keyMenuViewModel.moveUp()
                is RazrAction.DownButtonClick -> keyMenuViewModel.moveDown()
                is RazrAction.LeftSoftKeyButtonClick -> handleLeftSoftKeyClicked()
                is RazrAction.RightSoftKeyButtonClick,
                is RazrAction.CenterButtonClick -> handleRightSoftKeyClicked()
                else -> logD { "Button not mapped" }
            }
        }
    }

    private fun handleRightSoftKeyClicked() {
        /* val selection = keyMenuViewModel.selectCurrentItem() ?: return
        val currentKey = homeKeysViewModel.getSelectedItem() ?: return
        val valueStr = selection.valueString ?: return */
        keyMenuViewModel.selectCurrentItem()?.let { selection ->
            homeKeysViewModel.getSelectedItem()?.let { currentKey ->
                selection.valueString?.let { valueStr ->
                    homeKeysViewModel.updateKeySetting(currentKey.labelRes, valueStr)
                    personalizeToastViewModel.apply {
                        settingName?.let { settingLabel = getString(it) }
                        showImageIcon = false
                        settingValue = selection.labelString ?: getString(selection.labelRes)
                    }
                    (parentFragment as IdleBaseFragment).showPersonalizeToast()
                    executeWithDelay {
                        stateViewModel.handleStateChangeAction(RazrAction.BackButtonClick)
                    }
                }
            }
        }
    }
}
