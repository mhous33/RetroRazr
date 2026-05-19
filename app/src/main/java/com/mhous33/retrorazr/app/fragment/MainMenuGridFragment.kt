package com.mhous33.retrorazr.app.fragment

import android.graphics.drawable.AnimationDrawable
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.GridLayoutManager
import com.mhous33.retrorazr.app.adapter.GridMenuAdapter
import com.mhous33.retrorazr.app.manager.SkinManager
import com.mhous33.retrorazr.app.model.MenuAction
import com.mhous33.retrorazr.app.statemachine.RazrAction
import com.mhous33.retrorazr.app.statemachine.RazrState
import com.mhous33.retrorazr.app.statemachine.RazrStateMainMenu
import com.mhous33.retrorazr.app.viewmodel.ButtonsViewModel
import com.mhous33.retrorazr.app.viewmodel.GamesAppsViewModel
import com.mhous33.retrorazr.app.viewmodel.MainMenuGridViewModel
import com.mhous33.retrorazr.app.viewmodel.MultimediaGridViewModel
import com.mhous33.retrorazr.app.viewmodel.NotAvailableToastViewModel
import com.mhous33.retrorazr.app.viewmodel.OfficeToolsGridViewModel
import com.mhous33.retrorazr.app.viewmodel.SettingsViewModel
import com.mhous33.retrorazr.core.extensions.logD
import com.mhous33.retrorazr.core.extensions.logE
import com.mhous33.retrorazr.databinding.MainMenuGridFragmentBinding
import org.koin.android.ext.android.inject
import org.koin.androidx.viewmodel.ext.android.activityViewModel

class MainMenuGridFragment(backState: RazrState? = null) : BaseMenuFragment(backState) {
    private lateinit var binding: MainMenuGridFragmentBinding
    private val skinManager: SkinManager by inject()
    private val buttonsViewModel: ButtonsViewModel by activityViewModel()
    private val mainMenuGridViewModel: MainMenuGridViewModel by activityViewModel()
    private val officeToolsGridViewModel: OfficeToolsGridViewModel by activityViewModel()
    private val gamesAppsViewModel: GamesAppsViewModel by activityViewModel()
    private val multimediaGridViewModel: MultimediaGridViewModel by activityViewModel()
    private val settingsViewModel: SettingsViewModel by activityViewModel()
    private val notAvailableToastViewModel: NotAvailableToastViewModel by activityViewModel()
    private val adapter by lazy { GridMenuAdapter(skinManager, false) }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View {
        binding =
            MainMenuGridFragmentBinding.inflate(inflater, container, false).apply {
                lifecycleOwner = this@MainMenuGridFragment.viewLifecycleOwner
                skinManager = this@MainMenuGridFragment.skinManager
                currentItem = this@MainMenuGridFragment.mainMenuGridViewModel.getSelectedItem()
                executePendingBindings()
            }
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupRecyclerView(
            binding.mainMenuGrid,
            adapter,
            GridLayoutManager(context, mainMenuGridViewModel.columns),
        )
        updateSoftKeyText()
        createActionObserver()
        createSelectionObserver()
    }

    override fun onResume() {
        super.onResume()
        (binding.itemHighlightTechno.drawable as? AnimationDrawable)?.start()
    }

    override fun onPause() {
        super.onPause()
        (binding.itemHighlightTechno.drawable as? AnimationDrawable)?.stop()
    }

    private fun createSelectionObserver() {
        mainMenuGridViewModel.apply {
            menuItems.observe(viewLifecycleOwner) { items -> adapter.submitList(items) }

            selectedIndex.observe(viewLifecycleOwner) { index ->
                adapter.setSelectedIndex(index)

                binding.apply {
                    (itemHighlightTechno.drawable as? AnimationDrawable)?.stop()
                    currentItem = mainMenuGridViewModel.getSelectedItem()
                    executePendingBindings()
                    (itemHighlightTechno.drawable as? AnimationDrawable)?.start()
                }
            }

            titleRes.observe(viewLifecycleOwner) { labelRes ->
                binding.apply {
                    mainMenuGridTitle.setText(labelRes)
                    mainMenuGridTitleBorder.setText(labelRes)
                }
            }
        }
    }

    private fun createActionObserver() {
        buttonsViewModel.action.observe(viewLifecycleOwner) { action ->
            if (stateViewModel.currentState.value is RazrStateMainMenu) {
                when (action) {
                    is RazrAction.LeftButtonClick -> mainMenuGridViewModel.moveLeft()
                    is RazrAction.RightButtonClick -> mainMenuGridViewModel.moveRight()
                    is RazrAction.UpButtonClick -> mainMenuGridViewModel.moveUp()
                    is RazrAction.DownButtonClick -> mainMenuGridViewModel.moveDown()
                    is RazrAction.LeftSoftKeyButtonClick -> handleLeftSoftKeyClicked()
                    is RazrAction.RightSoftKeyButtonClick,
                    is RazrAction.CenterButtonClick -> handleRightSoftKeyClicked()
                    else -> logD { "Button not mapped" }
                }
            }
        }
    }

    private fun handleRightSoftKeyClicked() {
        mainMenuGridViewModel.getSelectedItem()?.let { item ->
            when (val action = item.action) {
                is MenuAction.StateChange -> {
                    when (action.action) {
                        is RazrAction.OfficeToolsButtonClick -> {
                            officeToolsGridViewModel.resetIndex()
                        }
                        is RazrAction.GamesAppsButtonClick -> {
                            gamesAppsViewModel.resetIndex()
                        }
                        is RazrAction.MultimediaButtonClick -> {
                            multimediaGridViewModel.resetIndex()
                        }
                        is RazrAction.SettingsButtonClick -> {
                            settingsViewModel.resetIndex()
                        }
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
                is MenuAction.LaunchIntentWithContext -> {
                    try {
                        context?.let { startActivity(action.intentCreator(it)) }
                    } catch (_: Exception) {
                        logE { "Failed to launch intent with context" }
                        notAvailableToastViewModel.labelRes = getString(item.labelRes)
                        (parentFragment as IdleBaseFragment).showNotAvailableToast()
                    }
                }
                is MenuAction.LaunchBrowserIntent -> {
                    (parentFragment as IdleBaseFragment).showBrowserToast {
                        startActivity(action.intent)
                    }
                }
                else -> {
                    Unit
                }
            }
        }
    }
}
