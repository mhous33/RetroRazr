package com.mhous33.retrorazr.app.fragment

import android.graphics.drawable.AnimationDrawable
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.mhous33.retrorazr.R
import com.mhous33.retrorazr.databinding.PowerOnOffFragmentBinding

class BrowserToastFragment : Fragment() {
    private lateinit var binding: PowerOnOffFragmentBinding

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View {
        binding =
            PowerOnOffFragmentBinding.inflate(inflater, container, false).apply {
                lifecycleOwner = this@BrowserToastFragment.viewLifecycleOwner
            }
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.animationSpinner.apply {
            setBackgroundResource(R.drawable.toast_browser)
            (background as? AnimationDrawable)?.start()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        (binding.animationSpinner.background as? AnimationDrawable)?.stop()
    }
}
