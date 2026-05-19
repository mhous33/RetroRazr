package com.mhous33.retrorazr.app.fragment

import android.os.Handler
import android.os.Looper
import android.view.MotionEvent
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.RecyclerView
import com.mhous33.retrorazr.R
import com.mhous33.retrorazr.app.statemachine.RazrAction
import com.mhous33.retrorazr.app.statemachine.RazrState
import com.mhous33.retrorazr.app.statemachine.RazrStateIdleMain
import com.mhous33.retrorazr.app.viewmodel.SoftKeysViewModel
import com.mhous33.retrorazr.app.viewmodel.StateViewModel
import org.koin.androidx.viewmodel.ext.android.activityViewModel

abstract class BaseMenuFragment(protected val backState: RazrState? = null) : Fragment() {
    protected val softKeysViewModel: SoftKeysViewModel by activityViewModel()
    protected val stateViewModel: StateViewModel by activityViewModel()
    private val uiHandler = Handler(Looper.getMainLooper())

    protected fun setupRecyclerView(
        recyclerView: RecyclerView,
        adapter: RecyclerView.Adapter<*>,
        layoutManager: RecyclerView.LayoutManager,
    ) {
        recyclerView.apply {
            this.adapter = adapter
            this.layoutManager = layoutManager
            this.itemAnimator = null

            addOnItemTouchListener(
                object : RecyclerView.SimpleOnItemTouchListener() {
                    override fun onInterceptTouchEvent(rv: RecyclerView, e: MotionEvent): Boolean =
                        true
                }
            )
        }
    }

    protected fun handleLeftSoftKeyClicked() {
        uiHandler.postDelayed(
            { stateViewModel.handleStateChangeAction(RazrAction.BackButtonClick) },
            150L,
        )
    }

    protected fun executeWithDelay(action: () -> Unit) {
        uiHandler.postDelayed(action, 150L)
    }

    protected fun updateSoftKeyText() {
        softKeysViewModel.apply {
            leftSoftKeyText =
                if (backState is RazrStateIdleMain) {
                    getString(R.string.action_exit)
                } else {
                    getString(R.string.action_back)
                }
            rightSoftKeyText = getString(R.string.action_select)
        }
    }
}
