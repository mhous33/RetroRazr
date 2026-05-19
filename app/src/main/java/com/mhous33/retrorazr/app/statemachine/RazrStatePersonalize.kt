package com.mhous33.retrorazr.app.statemachine

import com.mhous33.retrorazr.core.extensions.logD

class RazrStatePersonalize(private val backState: RazrState) : RazrStateBase() {
    override fun handleAction(action: RazrAction): RazrState =
        when (action) {
            is RazrAction.HomeScreenButtonClick -> handleHomeScreenKeyClick()
            is RazrAction.SkinButtonClick -> handleSkinKeyClick()
            is RazrAction.WallpaperButtonClick -> handleWallpaperKeyClick()
            is RazrAction.ScreenSaverButtonClick -> handleScreenSaverKeyClick()
            is RazrAction.BackButtonClick -> handleBackKeyClick()
            else -> super.handleAction(action)
        }

    private fun handleHomeScreenKeyClick(): RazrState {
        logD { "Show Home Screen" }
        return RazrStateHomeScreen(this)
    }

    private fun handleSkinKeyClick(): RazrState {
        logD { "Show Skin" }
        return RazrStateSkin(this)
    }

    private fun handleWallpaperKeyClick(): RazrState {
        logD { "Show Wallpaper" }
        return RazrStateWallpaper(this)
    }

    private fun handleScreenSaverKeyClick(): RazrState {
        logD { "Show Screen Saver" }
        return RazrStateScreenSaver(this)
    }

    private fun handleBackKeyClick(): RazrState {
        logD { "Show $backState" }
        return backState
    }
}
