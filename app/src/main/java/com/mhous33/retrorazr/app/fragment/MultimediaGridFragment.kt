package com.mhous33.retrorazr.app.fragment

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
import com.mhous33.retrorazr.app.viewmodel.ButtonsViewModel
import com.mhous33.retrorazr.app.viewmodel.MultimediaGridViewModel
import com.mhous33.retrorazr.app.viewmodel.NotAvailableToastViewModel
import com.mhous33.retrorazr.core.extensions.logD
import com.mhous33.retrorazr.core.extensions.logE
import com.mhous33.retrorazr.databinding.SubMenuGridFragmentBinding
import org.koin.android.ext.android.inject
import org.koin.androidx.viewmodel.ext.android.activityViewModel

class MultimediaGridFragment(backState: RazrState? = null) : BaseMenuFragment(backState) {
    private lateinit var binding: SubMenuGridFragmentBinding
    private val skinManager: SkinManager by inject()
    private val buttonsViewModel: ButtonsViewModel by activityViewModel()
    private val multimediaGridViewModel: MultimediaGridViewModel by activityViewModel()
    private val notAvailableToastViewModel: NotAvailableToastViewModel by activityViewModel()
    private val adapter by lazy { GridMenuAdapter(skinManager, true) }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View {
        binding =
            SubMenuGridFragmentBinding.inflate(inflater, container, false).apply {
                lifecycleOwner = this@MultimediaGridFragment.viewLifecycleOwner
                skinManager = this@MultimediaGridFragment.skinManager
                isSingleRowGrid = false
                isTwoColumnGrid = false
                executePendingBindings()
            }
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupRecyclerView(
            binding.subMenuGrid,
            adapter,
            GridLayoutManager(context, multimediaGridViewModel.columns),
        )
        updateSoftKeyText()
        createActionObserver()
        createSelectionObserver()
    }

    private fun createSelectionObserver() {
        multimediaGridViewModel.apply {
            menuItems.observe(viewLifecycleOwner) { items -> adapter.submitList(items) }

            selectedIndex.observe(viewLifecycleOwner) { index -> adapter.setSelectedIndex(index) }

            titleRes.observe(viewLifecycleOwner) { labelRes ->
                binding.apply {
                    subMenuGridTitle.setText(labelRes)
                    subMenuGridTitleBorder.setText(labelRes)
                }
            }
        }
    }

    private fun createActionObserver() {
        buttonsViewModel.action.observe(viewLifecycleOwner) { action ->
            when (action) {
                is RazrAction.LeftButtonClick -> multimediaGridViewModel.moveLeft()
                is RazrAction.RightButtonClick -> multimediaGridViewModel.moveRight()
                is RazrAction.UpButtonClick -> multimediaGridViewModel.moveUp()
                is RazrAction.DownButtonClick -> multimediaGridViewModel.moveDown()
                is RazrAction.LeftSoftKeyButtonClick -> handleLeftSoftKeyClicked()
                is RazrAction.RightSoftKeyButtonClick,
                is RazrAction.CenterButtonClick -> handleRightSoftKeyClicked()
                else -> logD { "Button not mapped" }
            }
        }
    }

    private fun handleRightSoftKeyClicked() {
        multimediaGridViewModel.getSelectedItem()?.let { item ->
            when (val action = item.action) {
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
                else -> {
                    Unit
                }
            }
        }
    }
}
