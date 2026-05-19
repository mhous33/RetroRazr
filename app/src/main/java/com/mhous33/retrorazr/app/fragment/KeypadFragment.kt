package com.mhous33.retrorazr.app.fragment

import android.annotation.SuppressLint
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.mhous33.retrorazr.app.listener.KeyRepeatListener
import com.mhous33.retrorazr.app.statemachine.RazrStateIdleMain
import com.mhous33.retrorazr.app.viewmodel.ButtonsViewModel
import com.mhous33.retrorazr.app.viewmodel.StateViewModel
import com.mhous33.retrorazr.databinding.KeypadFragmentBinding
import org.koin.androidx.viewmodel.ext.android.activityViewModel

class KeypadFragment : Fragment() {
    private lateinit var binding: KeypadFragmentBinding
    private val buttonsViewModel: ButtonsViewModel by activityViewModel()
    private val stateViewModel: StateViewModel by activityViewModel()
    private var upKeyRepeatListener: KeyRepeatListener? = null
    private var downKeyRepeatListener: KeyRepeatListener? = null
    private var leftKeyRepeatListener: KeyRepeatListener? = null
    private var rightKeyRepeatListener: KeyRepeatListener? = null

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View {
        binding =
            KeypadFragmentBinding.inflate(inflater, container, false).apply {
                lifecycleOwner = this@KeypadFragment.viewLifecycleOwner
                buttonsViewModel = this@KeypadFragment.buttonsViewModel
                executePendingBindings()
            }
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        createKeyRepeatListeners()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        removeKeyRepeatListeners()
    }

    @SuppressLint("ClickableViewAccessibility")
    private fun createKeyRepeatListeners() {
        val allowRepeat = { stateViewModel.currentState.value !is RazrStateIdleMain }

        upKeyRepeatListener =
            KeyRepeatListener(150L, 150L, allowRepeat) { buttonsViewModel.onClickUp(it) }
        downKeyRepeatListener =
            KeyRepeatListener(150L, 150L, allowRepeat) { buttonsViewModel.onClickDown(it) }
        leftKeyRepeatListener =
            KeyRepeatListener(150L, 150L, allowRepeat) { buttonsViewModel.onClickLeft(it) }
        rightKeyRepeatListener =
            KeyRepeatListener(150L, 150L, allowRepeat) { buttonsViewModel.onClickRight(it) }

        binding.apply {
            upKey.setOnTouchListener(upKeyRepeatListener)
            downKey.setOnTouchListener(downKeyRepeatListener)
            leftKey.setOnTouchListener(leftKeyRepeatListener)
            rightKey.setOnTouchListener(rightKeyRepeatListener)
        }
    }

    private fun removeKeyRepeatListeners() {
        upKeyRepeatListener?.stop()
        downKeyRepeatListener?.stop()
        leftKeyRepeatListener?.stop()
        rightKeyRepeatListener?.stop()
        upKeyRepeatListener = null
        downKeyRepeatListener = null
        leftKeyRepeatListener = null
        rightKeyRepeatListener = null
    }
}
