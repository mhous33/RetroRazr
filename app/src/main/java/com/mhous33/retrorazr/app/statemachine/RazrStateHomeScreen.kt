package com.mhous33.retrorazr.app.statemachine

import com.mhous33.retrorazr.core.extensions.logD

class RazrStateHomeScreen(private val backState: RazrState) : RazrStateBase() {
    override fun handleAction(action: RazrAction): RazrState =
        when (action) {
            is RazrAction.HomeKeysButtonClick -> handleHomeKeysKeyClick()
            is RazrAction.LayoutButtonClick -> handleLayoutKeyClick()
            is RazrAction.ClockButtonClick -> handleClockKeyClick()
            is RazrAction.BackButtonClick -> handleBackKeyClick()
            else -> super.handleAction(action)
        }

    private fun handleHomeKeysKeyClick(): RazrState {
        logD { "Show Home Keys" }
        return RazrStateHomeKeys(this)
    }

    private fun handleLayoutKeyClick(): RazrState {
        logD { "Show Layout" }
        return RazrStateLayout(this)
    }

    private fun handleClockKeyClick(): RazrState {
        logD { "Show Clock" }
        return RazrStateClock(this)
    }

    private fun handleBackKeyClick(): RazrState {
        logD { "Show $backState" }
        return backState
    }
}
