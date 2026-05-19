package com.mhous33.retrorazr.app.statemachine

import com.mhous33.retrorazr.core.extensions.logD

class RazrStateWallpaper(private val backState: RazrState) : RazrStateBase() {
    override fun handleAction(action: RazrAction): RazrState =
        when (action) {
            is RazrAction.WallpaperMenuButtonClick -> handleWallpaperMenuKeyClick()
            is RazrAction.WallpaperLayoutButtonClick -> handleWallpaperLayoutKeyClick()
            is RazrAction.BackButtonClick -> handleBackKeyClick()
            else -> super.handleAction(action)
        }

    private fun handleWallpaperMenuKeyClick(): RazrState {
        logD { "Show Wallpaper Menu" }
        return RazrStateWallpaperMenu(this)
    }

    private fun handleWallpaperLayoutKeyClick(): RazrState {
        logD { "Show Wallpaper Layout" }
        return RazrStateWallpaperLayout(this)
    }

    private fun handleBackKeyClick(): RazrState {
        logD { "Show $backState" }
        return backState
    }
}
