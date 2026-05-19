package com.mhous33.retrorazr.app.statemachine

import com.mhous33.retrorazr.core.extensions.logD

class RazrStateScreenSaverDelay(private val backState: RazrState) : RazrStateBase() {
    override fun handleAction(action: RazrAction): RazrState =
        if (action is RazrAction.BackButtonClick) {
            handleBackKeyClick()
        } else {
            super.handleAction(action)
        }

    private fun handleBackKeyClick(): RazrState {
        logD { "Show $backState" }
        return backState
    }
}
