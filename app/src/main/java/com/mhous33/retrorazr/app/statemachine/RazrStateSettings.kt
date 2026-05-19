package com.mhous33.retrorazr.app.statemachine

import com.mhous33.retrorazr.core.extensions.logD

class RazrStateSettings(val backState: RazrState) : RazrStateBase() {
    override fun handleAction(action: RazrAction): RazrState =
        when (action) {
            is RazrAction.PersonalizeButtonClick -> handlePersonalizeKeyClick()
            is RazrAction.ConnectionButtonClick -> handleConnectionKeyClick()
            is RazrAction.BackButtonClick -> handleBackKeyClick()
            else -> super.handleAction(action)
        }

    private fun handlePersonalizeKeyClick(): RazrState {
        logD { "Show Personalize" }
        return RazrStatePersonalize(this)
    }

    private fun handleConnectionKeyClick(): RazrState {
        logD { "Show Connection" }
        return RazrStateConnection(this)
    }

    private fun handleBackKeyClick(): RazrState {
        logD { "Show $backState" }
        return backState
    }
}
