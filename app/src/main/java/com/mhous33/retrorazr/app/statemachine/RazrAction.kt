package com.mhous33.retrorazr.app.statemachine

sealed class RazrAction {
    object None : RazrAction()

    object TurnOnCompleted : RazrAction()

    object TurnOffCompleted : RazrAction()

    object IdleCreated : RazrAction()

    object EndButtonClick : RazrAction()

    object EndButtonLongClick : RazrAction()

    object CallButtonClick : RazrAction()

    object ClearButtonClick : RazrAction()

    object ClearButtonLongClick : RazrAction()

    object BrowserButtonClick : RazrAction()

    object LeftSoftKeyButtonClick : RazrAction()

    object CenterSoftKeyButtonClick : RazrAction()

    object RightSoftKeyButtonClick : RazrAction()

    object UpButtonClick : RazrAction()

    object DownButtonClick : RazrAction()

    object LeftButtonClick : RazrAction()

    object RightButtonClick : RazrAction()

    object CenterButtonClick : RazrAction()

    data class DigitButtonClick(val digit: Char) : RazrAction()

    object BackButtonClick : RazrAction()

    object ClockButtonClick : RazrAction()

    object ConnectionButtonClick : RazrAction()

    object DialingMenuButtonClick : RazrAction()

    object GamesAppsButtonClick : RazrAction()

    object HomeKeysButtonClick : RazrAction()

    object HomeScreenButtonClick : RazrAction()

    object IconsButtonClick : RazrAction()

    object KeyMenuButtonClick : RazrAction()

    object LayoutButtonClick : RazrAction()

    object MainMenuButtonClick : RazrAction()

    object MultimediaButtonClick : RazrAction()

    object OfficeToolsButtonClick : RazrAction()

    object PersonalizeButtonClick : RazrAction()

    object ScreenSaverButtonClick : RazrAction()

    object ScreenSaverDelayButtonClick : RazrAction()

    object ScreenSaverDisplayButtonClick : RazrAction()

    object ScreenSaverMenuButtonClick : RazrAction()

    object SettingsButtonClick : RazrAction()

    object SkinButtonClick : RazrAction()

    object WallpaperButtonClick : RazrAction()

    object WallpaperLayoutButtonClick : RazrAction()

    object WallpaperMenuButtonClick : RazrAction()
}
