package com.mhous33.retrorazr.app.statemachine

import com.mhous33.retrorazr.core.extensions.logD

class RazrStateIdleMain : RazrStateBase() {
    override fun handleAction(action: RazrAction): RazrState =
        when (action) {
            is RazrAction.DigitButtonClick -> handleDigitKeyClick(action.digit)
            is RazrAction.MainMenuButtonClick -> handleMainMenuKeyClick()
            is RazrAction.OfficeToolsButtonClick -> handleOfficeToolsKeyClick()
            is RazrAction.GamesAppsButtonClick -> handleGamesAppsKeyClick()
            is RazrAction.MultimediaButtonClick -> handleMultimediaKeyClick()
            is RazrAction.SettingsButtonClick -> handleSettingsKeyClick()
            is RazrAction.PersonalizeButtonClick -> handlePersonalizeKeyClick()
            is RazrAction.ConnectionButtonClick -> handleConnectionKeyClick()
            else -> super.handleAction(action)
        }

    private fun handleDigitKeyClick(digit: Char): RazrState {
        logD { "Start typing digits" }
        return RazrStateDialNumber(this, digit)
    }

    private fun handleMainMenuKeyClick(): RazrState {
        logD { "Show Main Menu" }
        return RazrStateMainMenu(this)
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

    private fun handlePersonalizeKeyClick(): RazrState {
        logD { "Show Personalize" }
        return RazrStatePersonalize(this)
    }

    private fun handleConnectionKeyClick(): RazrState {
        logD { "Show Connection" }
        return RazrStateConnection(this)
    }
}
