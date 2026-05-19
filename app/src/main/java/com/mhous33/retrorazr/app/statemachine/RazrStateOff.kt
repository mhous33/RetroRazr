package com.mhous33.retrorazr.app.statemachine

import com.mhous33.retrorazr.core.extensions.logD

class RazrStateOff : RazrStateBase() {
    override fun handleAction(action: RazrAction): RazrState =
        if (action is RazrAction.EndButtonLongClick) {
            handleEndButtonLongClick()
        } else {
            this
        }

    private fun handleEndButtonLongClick(): RazrState {
        logD { "Power ON Razr" }
        return RazrStateTurningOn()
    }
}
