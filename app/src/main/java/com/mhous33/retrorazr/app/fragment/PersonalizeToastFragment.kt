package com.mhous33.retrorazr.app.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.mhous33.retrorazr.app.manager.SkinManager
import com.mhous33.retrorazr.app.viewmodel.PersonalizeToastViewModel
import com.mhous33.retrorazr.databinding.PersonalizeToastFragmentBinding
import org.koin.android.ext.android.inject
import org.koin.androidx.viewmodel.ext.android.activityViewModel

class PersonalizeToastFragment : Fragment() {
    private lateinit var binding: PersonalizeToastFragmentBinding
    private val skinManager: SkinManager by inject()
    private val personalizeToastViewModel: PersonalizeToastViewModel by activityViewModel()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View {
        binding =
            PersonalizeToastFragmentBinding.inflate(inflater, container, false).apply {
                lifecycleOwner = this@PersonalizeToastFragment.viewLifecycleOwner
                skinManager = this@PersonalizeToastFragment.skinManager
                personalizeToastViewModel = this@PersonalizeToastFragment.personalizeToastViewModel
                executePendingBindings()
            }
        return binding.root
    }
}
