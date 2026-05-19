package com.mhous33.retrorazr.app.statemachine

import com.mhous33.retrorazr.core.extensions.logD

class RazrStateHomeKeys(private val backState: RazrState) : RazrStateBase() {
    override fun handleAction(action: RazrAction): RazrState =
        when (action) {
            is RazrAction.IconsButtonClick -> handleIconsKeyClick()
            is RazrAction.KeyMenuButtonClick -> handleKeyMenuKeyClick()
            is RazrAction.BackButtonClick -> handleBackKeyClick()
            else -> super.handleAction(action)
        }

    private fun handleIconsKeyClick(): RazrState {
        logD { "Show Icons" }
        return RazrStateIcons(this)
    }

    private fun handleKeyMenuKeyClick(): RazrState {
        logD { "Show Key Menu" }
        return RazrStateKeyMenu(this)
    }

    private fun handleBackKeyClick(): RazrState {
        logD { "Show $backState" }
        return backState
    }
}
