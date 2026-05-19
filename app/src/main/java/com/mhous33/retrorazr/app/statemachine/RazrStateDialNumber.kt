package com.mhous33.retrorazr.app.statemachine

import com.mhous33.retrorazr.core.extensions.logD

class RazrStateDialNumber(private val backState: RazrState, val digit: Char) : RazrStateBase() {
    override fun handleAction(action: RazrAction): RazrState =
        when (action) {
            is RazrAction.DialingMenuButtonClick -> handleDialingMenuKeyClick()
            is RazrAction.BackButtonClick -> handleBackKeyClick()
            else -> super.handleAction(action)
        }

    private fun handleDialingMenuKeyClick(): RazrState {
        logD { "Show Dialing Menu" }
        return RazrStateDialingMenu(this)
    }

    private fun handleBackKeyClick(): RazrState {
        logD { "Show $backState" }
        return backState
    }
}
