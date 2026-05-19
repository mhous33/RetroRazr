package com.mhous33.retrorazr.app.statemachine

import com.mhous33.retrorazr.core.extensions.logD

class RazrStateMainMenu(val backState: RazrState) : RazrStateBase() {
    override fun handleAction(action: RazrAction): RazrState =
        when (action) {
            is RazrAction.OfficeToolsButtonClick -> handleOfficeToolsKeyClick()
            is RazrAction.GamesAppsButtonClick -> handleGamesAppsKeyClick()
            is RazrAction.MultimediaButtonClick -> handleMultimediaKeyClick()
            is RazrAction.SettingsButtonClick -> handleSettingsKeyClick()
            is RazrAction.BackButtonClick -> handleBackKeyClick()
            else -> super.handleAction(action)
        }

    private fun handleOfficeToolsKeyClick(): RazrState {
        logD { "Show Office Tools" }
        return RazrStateOfficeTools(this)
    }

    private fun handleGamesAppsKeyClick(): RazrState {
        logD { "Show Games & Apps" }
        return RazrStateGamesApps(this)
    }

    private fun handleMultimediaKeyClick(): RazrState {
        logD { "Show Multimedia" }
        return RazrStateMultimedia(this)
    }

    private fun handleSettingsKeyClick(): RazrState {
        logD { "Show Settings" }
        return RazrStateSettings(this)
    }

    private fun handleBackKeyClick(): RazrState {
        logD { "Show $backState" }
        return backState
    }
}
