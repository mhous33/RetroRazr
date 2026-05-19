package com.mhous33.retrorazr.app.statemachine

import com.mhous33.retrorazr.core.extensions.logD

class RazrStateTurningOff : RazrStateBase() {
    override fun handleAction(action: RazrAction): RazrState =
        if (action is RazrAction.TurnOffCompleted) {
            handleTurnOffCompleted()
        } else {
            this
        }

    private fun handleTurnOffCompleted(): RazrState {
        logD { "Power OFF Razr" }
        return RazrStateFinish()
    }
}
