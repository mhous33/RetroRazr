package com.mhous33.retrorazr.app.statemachine

import com.mhous33.retrorazr.core.extensions.logD

class RazrStateIdle : RazrStateBase() {
    override fun handleAction(action: RazrAction): RazrState =
        if (action is RazrAction.IdleCreated) {
            handleIdleCreate()
        } else {
            super.handleAction(action)
        }

    private fun handleIdleCreate(): RazrState {
        logD { "Show idle menu" }
        return RazrStateIdleMain()
    }
}
