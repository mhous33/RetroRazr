package com.mhous33.retrorazr.app.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.mhous33.retrorazr.R
import com.mhous33.retrorazr.databinding.PowerOnOffFragmentBinding

class JavaToastFragment : Fragment() {
    private lateinit var binding: PowerOnOffFragmentBinding

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View {
        binding =
            PowerOnOffFragmentBinding.inflate(inflater, container, false).apply {
                lifecycleOwner = this@JavaToastFragment.viewLifecycleOwner
            }
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.animationSpinner.apply {
            setBackgroundResource(R.color.java_toast_bg)
            setImageResource(R.drawable.toast_java)
        }
    }
}
