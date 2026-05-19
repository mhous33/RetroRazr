package com.mhous33.retrorazr.app.fragment

import android.graphics.drawable.AnimationDrawable
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import com.mhous33.retrorazr.R
import com.mhous33.retrorazr.app.statemachine.RazrAction
import com.mhous33.retrorazr.app.statemachine.RazrStateTurningOff
import com.mhous33.retrorazr.app.statemachine.RazrStateTurningOn
import com.mhous33.retrorazr.app.util.MediaPlayerUtil
import com.mhous33.retrorazr.app.viewmodel.StateViewModel
import com.mhous33.retrorazr.core.extensions.logD
import com.mhous33.retrorazr.core.extensions.onTransaction
import com.mhous33.retrorazr.databinding.PowerOnOffFragmentBinding
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import org.koin.androidx.viewmodel.ext.android.activityViewModel

class PowerOnOffFragment : Fragment() {
    private lateinit var binding: PowerOnOffFragmentBinding
    private val stateViewModel: StateViewModel by activityViewModel()

    data class AnimData(
        val animRes: Int,
        val animDuration: Long,
        val audioRes: Int,
        val audioDuration: Long,
        val audioStartAt: Long,
    ) {
        var remainingDuration: Long = animDuration - (audioStartAt + audioDuration)
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View {
        binding =
            PowerOnOffFragmentBinding.inflate(inflater, container, false).apply {
                lifecycleOwner = this@PowerOnOffFragment.viewLifecycleOwner
            }
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        when (stateViewModel.currentState.value) {
            is RazrStateTurningOn -> {
                runPowerOnAnimation()
            }
            is RazrStateTurningOff -> {
                runPowerOffAnimation()
            }
            else -> {
                logD { "Invalid state" }
                closeSelf()
            }
        }
    }

    private fun closeSelf() {
        parentFragmentManager.onTransaction { it.remove(this) }
    }

    private fun getAnimationDuration(framesRes: Int): Long =
        resources.getIntArray(framesRes).sum().toLong()

    private fun runPowerOnAnimation() {
        logD { "runPowerOnAnimation" }
        lifecycleScope.launch {
            val animData =
                AnimData(
                    R.drawable.spinner_on,
                    getAnimationDuration(R.array.power_on_anim_frames_duration),
                    R.raw.retromoto_powerup,
                    MediaPlayerUtil.getMediaDuration(context, R.raw.retromoto_powerup),
                    resources.getInteger(R.integer.power_on_start_sound_delay).toLong(),
                )
            runAnimation(animData)
            stateViewModel.handleStateChangeAction(RazrAction.TurnOnCompleted)
        }
    }

    private fun runPowerOffAnimation() {
        logD { "runPowerOffAnimation" }
        lifecycleScope.launch {
            val animData =
                AnimData(
                    R.drawable.spinner_off,
                    getAnimationDuration(R.array.power_off_anim_frames_duration),
                    R.raw.retromoto_powerdown,
                    MediaPlayerUtil.getMediaDuration(context, R.raw.retromoto_powerdown),
                    resources.getInteger(R.integer.power_off_start_sound_delay).toLong(),
                )
            runAnimation(animData)
            stateViewModel.handleStateChangeAction(RazrAction.TurnOffCompleted)
        }
    }

    private suspend fun runAnimation(animData: AnimData) {
        binding.animationSpinner.apply {
            setBackgroundResource(animData.animRes)
            (background as? AnimationDrawable)?.start()
        }

        delay(animData.audioStartAt)
        MediaPlayerUtil.playMedia(context, animData.audioRes)
        delay(animData.remainingDuration)
    }
}
