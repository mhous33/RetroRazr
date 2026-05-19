package com.mhous33.retrorazr.app.fragment

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.os.BundleCompat
import androidx.fragment.app.Fragment
import com.mhous33.retrorazr.R
import com.mhous33.retrorazr.app.statemachine.RazrAction
import com.mhous33.retrorazr.app.statemachine.RazrState
import com.mhous33.retrorazr.app.statemachine.RazrStateFinish
import com.mhous33.retrorazr.app.statemachine.RazrStateIdle
import com.mhous33.retrorazr.app.statemachine.RazrStateOff
import com.mhous33.retrorazr.app.statemachine.RazrStateTurningOff
import com.mhous33.retrorazr.app.statemachine.RazrStateTurningOn
import com.mhous33.retrorazr.app.viewmodel.ButtonsViewModel
import com.mhous33.retrorazr.app.viewmodel.StateViewModel
import com.mhous33.retrorazr.core.extensions.logD
import com.mhous33.retrorazr.core.extensions.onTransaction
import com.mhous33.retrorazr.databinding.FullDisplayFragmentBinding
import org.koin.androidx.viewmodel.ext.android.activityViewModel

class FullDisplayFragment : Fragment() {
    private val buttonsViewModel: ButtonsViewModel by activityViewModel()
    private val stateViewModel: StateViewModel by activityViewModel()
    private val powerOnHandler = Handler(Looper.getMainLooper())
    private val powerOnAction = Runnable { handleStateChangeAction(RazrAction.EndButtonLongClick) }

    companion object {
        private const val POWER_ON_DELAY = 2000L
        private const val EXTRA_LAST_STATE = "last_state"
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View {
        val binding =
            FullDisplayFragmentBinding.inflate(inflater, container, false).apply {
                lifecycleOwner = this@FullDisplayFragment.viewLifecycleOwner
            }
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        createCurrentStateObserver()
        createActionObserver()

        savedInstanceState
            ?.let { BundleCompat.getSerializable(it, EXTRA_LAST_STATE, RazrState::class.java) }
            ?.let { stateViewModel.setState(it) } ?: stateViewModel.start()
    }

    override fun onSaveInstanceState(outState: Bundle) {
        outState.putSerializable(EXTRA_LAST_STATE, stateViewModel.getState())
        super.onSaveInstanceState(outState)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        powerOnHandler.removeCallbacks(powerOnAction)
    }

    private fun createActionObserver() {
        buttonsViewModel.action.observe(viewLifecycleOwner) { action ->
            handleStateChangeAction(action)
        }
    }

    private fun createCurrentStateObserver() {
        stateViewModel.currentState.observe(viewLifecycleOwner) { state -> handleState(state) }
    }

    private fun handleState(state: RazrState) {
        when (state) {
            is RazrStateOff -> handleOff()
            is RazrStateTurningOn -> handleTurnOn()
            is RazrStateTurningOff -> handleTurnOff()
            is RazrStateIdle -> goToIdle()
            is RazrStateFinish -> finishRazr()
            else -> logD { "State not observed here." }
        }
    }

    private fun handleStateChangeAction(action: RazrAction) {
        stateViewModel.handleStateChangeAction(action)
    }

    private fun handleOff() {
        logD { "Power ON RetroRazr in 2 seconds" }
        powerOnHandler.postDelayed(powerOnAction, POWER_ON_DELAY)
    }

    private fun handleTurnOn() {
        logD { "goToPowerOn" }
        goToPowerOnOff()
    }

    private fun handleTurnOff() {
        logD { "goToPowerOff" }
        goToPowerOnOff()
    }

    private fun goToPowerOnOff() {
        childFragmentManager.onTransaction {
            it.replace(R.id.display_full_content, PowerOnOffFragment())
        }
    }

    private fun goToIdle() {
        logD { "goToIdle" }
        childFragmentManager.onTransaction {
            it.replace(R.id.display_full_content, IdleBaseFragment())
        }
    }

    private fun finishRazr() {
        logD { "Finish Razr" }
        activity?.finish()
    }
}
