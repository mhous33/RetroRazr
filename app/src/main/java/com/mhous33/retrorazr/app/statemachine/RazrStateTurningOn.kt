package com.mhous33.retrorazr.app.statemachine

import com.mhous33.retrorazr.core.extensions.logD

class RazrStateTurningOn : RazrStateBase() {
    override fun handleAction(action: RazrAction): RazrState =
        if (action is RazrAction.TurnOnCompleted) {
            handleBootCompleted()
        } else {
            this
        }

    private fun handleBootCompleted(): RazrState {
        logD { "Go to Idle" }
        return RazrStateIdle()
    }
}
