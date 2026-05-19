package com.mhous33.retrorazr.app.statemachine

import com.mhous33.retrorazr.core.extensions.logD

class RazrStateScreenSaver(private val backState: RazrState) : RazrStateBase() {
    override fun handleAction(action: RazrAction): RazrState =
        when (action) {
            is RazrAction.ScreenSaverMenuButtonClick -> handleScreenSaverMenuKeyClick()
            is RazrAction.ScreenSaverDelayButtonClick -> handleScreenSaverDelayKeyClick()
            is RazrAction.BackButtonClick -> handleBackKeyClick()
            else -> super.handleAction(action)
        }

    private fun handleScreenSaverMenuKeyClick(): RazrState {
        logD { "Show Screen Saver Menu" }
        return RazrStateScreenSaverMenu(this)
    }

    private fun handleScreenSaverDelayKeyClick(): RazrState {
        logD { "Show Screen Saver Delay" }
        return RazrStateScreenSaverDelay(this)
    }

    private fun handleBackKeyClick(): RazrState {
        logD { "Show $backState" }
        return backState
    }
}
