package com.mhous33.retrorazr.app.statemachine

class RazrStateScreenSaverDisplay(private val previousState: RazrState? = null) : RazrStateBase() {
    override fun handleAction(action: RazrAction): RazrState =
        when (action) {
            is RazrAction.CallButtonClick,
            is RazrAction.ClearButtonClick,
            is RazrAction.ClearButtonLongClick,
            is RazrAction.BrowserButtonClick,
            is RazrAction.LeftSoftKeyButtonClick,
            is RazrAction.CenterSoftKeyButtonClick,
            is RazrAction.RightSoftKeyButtonClick,
            is RazrAction.UpButtonClick,
            is RazrAction.DownButtonClick,
            is RazrAction.LeftButtonClick,
            is RazrAction.RightButtonClick,
            is RazrAction.CenterButtonClick,
            is RazrAction.DigitButtonClick -> handleKeyClick()

            else -> super.handleAction(action)
        }

    private fun handleKeyClick(): RazrState = previousState ?: RazrStateIdleMain()
}
