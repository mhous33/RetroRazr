package com.mhous33.retrorazr.app.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.mhous33.retrorazr.R
import com.mhous33.retrorazr.app.manager.SkinManager
import com.mhous33.retrorazr.app.viewmodel.NotAvailableToastViewModel
import com.mhous33.retrorazr.databinding.NotificationToastFragmentBinding
import org.koin.android.ext.android.inject
import org.koin.androidx.viewmodel.ext.android.activityViewModel

class NotAvailableToastFragment : Fragment() {
    private lateinit var binding: NotificationToastFragmentBinding
    private val skinManager: SkinManager by inject()
    private val notAvailableToastViewModel: NotAvailableToastViewModel by activityViewModel()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View {
        binding =
            NotificationToastFragmentBinding.inflate(inflater, container, false).apply {
                lifecycleOwner = this@NotAvailableToastFragment.viewLifecycleOwner
                skinManager = this@NotAvailableToastFragment.skinManager
                executePendingBindings()
            }
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val str =
            notAvailableToastViewModel.labelRes + " " + getString(R.string.toast_not_available)
        binding.apply {
            notificationToastIcon.setImageResource(R.drawable.icon_toast_not_available)
            notificationToastText.text = str
        }
    }
}
