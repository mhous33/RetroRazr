package com.mhous33.retrorazr.app.statemachine

class RazrStateFinish : RazrStateBase() {
    override fun handleAction(action: RazrAction): RazrState = this
}
