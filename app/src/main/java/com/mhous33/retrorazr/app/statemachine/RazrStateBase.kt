package com.mhous33.retrorazr.app.statemachine

abstract class RazrStateBase : RazrState {
    override fun handleAction(action: RazrAction): RazrState =
        when (action) {
            is RazrAction.EndButtonClick -> RazrStateIdleMain()
            is RazrAction.EndButtonLongClick -> RazrStateTurningOff()
            is RazrAction.ScreenSaverDisplayButtonClick -> RazrStateScreenSaverDisplay(this)
            else -> this
        }
}
