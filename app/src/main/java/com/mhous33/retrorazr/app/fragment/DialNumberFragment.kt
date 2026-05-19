package com.mhous33.retrorazr.app.fragment

import android.media.AudioManager
import android.media.ToneGenerator
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.mhous33.retrorazr.R
import com.mhous33.retrorazr.app.manager.SkinManager
import com.mhous33.retrorazr.app.statemachine.RazrAction
import com.mhous33.retrorazr.app.statemachine.RazrStateDialNumber
import com.mhous33.retrorazr.app.util.LaunchAppIntentCreator
import com.mhous33.retrorazr.app.util.MediaPlayerUtil
import com.mhous33.retrorazr.app.viewmodel.ButtonsViewModel
import com.mhous33.retrorazr.app.viewmodel.DialNumberViewModel
import com.mhous33.retrorazr.app.viewmodel.DialingMenuViewModel
import com.mhous33.retrorazr.app.viewmodel.SoftKeysViewModel
import com.mhous33.retrorazr.app.viewmodel.StateViewModel
import com.mhous33.retrorazr.core.extensions.logD
import com.mhous33.retrorazr.databinding.DialNumberFragmentBinding
import org.koin.android.ext.android.inject
import org.koin.androidx.viewmodel.ext.android.activityViewModel

class DialNumberFragment : Fragment() {
    private lateinit var binding: DialNumberFragmentBinding
    private val skinManager: SkinManager by inject()
    private val buttonsViewModel: ButtonsViewModel by activityViewModel()
    private val softKeysViewModel: SoftKeysViewModel by activityViewModel()
    private val dialNumberViewModel: DialNumberViewModel by activityViewModel()
    private val dialingMenuViewModel: DialingMenuViewModel by activityViewModel()
    private val stateViewModel: StateViewModel by activityViewModel()
    private val uiHandler = Handler(Looper.getMainLooper())
    private var dtmfToneGenerator: ToneGenerator? = null
    private val cursorWatcher =
        object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}

            override fun afterTextChanged(s: Editable?) {
                binding.tvEnteringnumber.setSelection(s?.length ?: 0)
            }
        }

    companion object {
        private const val TONE_DTMF_DURATION = 120
        private const val EXTRA_DIALED_NUMBER = "dialed_number"
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View {
        binding =
            DialNumberFragmentBinding.inflate(inflater, container, false).apply {
                lifecycleOwner = this@DialNumberFragment.viewLifecycleOwner
                dialNumberViewModel = this@DialNumberFragment.dialNumberViewModel
                skinManager = this@DialNumberFragment.skinManager
                executePendingBindings()
            }
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        updateSoftKeyText()
        createActionObserver()

        dtmfToneGenerator = ToneGenerator(AudioManager.STREAM_DTMF, 100)

        binding.tvEnteringnumber.apply {
            requestFocus()
            addTextChangedListener(cursorWatcher)
        }

        if (dialNumberViewModel.dialedNumber.isEmpty()) {
            if (savedInstanceState != null) {
                dialNumberViewModel.dialedNumber =
                    savedInstanceState.getString(EXTRA_DIALED_NUMBER) ?: ""
            } else {
                val currentState = stateViewModel.currentState.value
                if (currentState is RazrStateDialNumber) {
                    addDigit(currentState.digit)
                }
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        dtmfToneGenerator?.release()
        dtmfToneGenerator = null
        binding.tvEnteringnumber.removeTextChangedListener(cursorWatcher)
        MediaPlayerUtil.releaseMediaPlayer()
    }

    override fun onSaveInstanceState(outState: Bundle) {
        outState.putString(EXTRA_DIALED_NUMBER, dialNumberViewModel.dialedNumber)
        super.onSaveInstanceState(outState)
    }

    private fun createActionObserver() {
        buttonsViewModel.action.observe(viewLifecycleOwner) { action ->
            when (action) {
                is RazrAction.CallButtonClick -> startCall()
                is RazrAction.ClearButtonClick -> clearDigit()
                is RazrAction.ClearButtonLongClick -> clearNumber()
                is RazrAction.DigitButtonClick -> addDigit(action.digit)
                is RazrAction.LeftSoftKeyButtonClick -> handleLeftSoftKeyClicked()
                is RazrAction.RightSoftKeyButtonClick -> handleRightSoftKeyClicked()
                is RazrAction.CenterSoftKeyButtonClick -> handleCenterSoftKeyClicked()
                else -> logD { "Button not handled here" }
            }
        }
    }

    private fun addDigit(digit: Char) {
        val toneType =
            when (digit) {
                '0' -> ToneGenerator.TONE_DTMF_0
                '1' -> ToneGenerator.TONE_DTMF_1
                '2' -> ToneGenerator.TONE_DTMF_2
                '3' -> ToneGenerator.TONE_DTMF_3
                '4' -> ToneGenerator.TONE_DTMF_4
                '5' -> ToneGenerator.TONE_DTMF_5
                '6' -> ToneGenerator.TONE_DTMF_6
                '7' -> ToneGenerator.TONE_DTMF_7
                '8' -> ToneGenerator.TONE_DTMF_8
                '9' -> ToneGenerator.TONE_DTMF_9
                '*' -> ToneGenerator.TONE_DTMF_S
                '#' -> ToneGenerator.TONE_DTMF_P
                else -> -1
            }
        if (toneType != -1) {
            dtmfToneGenerator?.startTone(toneType, TONE_DTMF_DURATION)
        }
        logD { "Enter digit $digit" }
        dialNumberViewModel.dialedNumber += digit
    }

    private fun clearDigit() {
        if (dialNumberViewModel.dialedNumber.isNotEmpty()) {
            dialNumberViewModel.dialedNumber = dialNumberViewModel.dialedNumber.dropLast(1)
        }
        if (dialNumberViewModel.dialedNumber.isEmpty()) {
            uiHandler.postDelayed(
                { stateViewModel.handleStateChangeAction(RazrAction.BackButtonClick) },
                150L,
            )
        }
    }

    private fun clearNumber() {
        dialNumberViewModel.dialedNumber = ""
        uiHandler.postDelayed(
            { stateViewModel.handleStateChangeAction(RazrAction.BackButtonClick) },
            150L,
        )
    }

    private fun updateSoftKeyText() {
        softKeysViewModel.apply {
            leftSoftKeyText = getString(R.string.action_delete)
            rightSoftKeyText = getString(R.string.action_store)
        }
    }

    private fun startCall() {
        context?.let { context ->
            startActivity(
                LaunchAppIntentCreator.createLaunchDialerIntent(
                    context,
                    dialNumberViewModel.dialedNumber,
                )
            )
            logD { "Start call" }
        }
    }

    private fun handleLeftSoftKeyClicked() {
        clearDigit()
    }

    private fun handleRightSoftKeyClicked() {
        startActivity(
            LaunchAppIntentCreator.createInsertContactIntent(dialNumberViewModel.dialedNumber)
        )
    }

    private fun handleCenterSoftKeyClicked() {
        dialingMenuViewModel.resetIndex()
        uiHandler.postDelayed(
            { stateViewModel.handleStateChangeAction(RazrAction.DialingMenuButtonClick) },
            150L,
        )
    }
}
