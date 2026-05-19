package com.mhous33.retrorazr.app.viewmodel

import androidx.lifecycle.Observer
import com.mhous33.retrorazr.R
import com.mhous33.retrorazr.app.model.MenuAction
import com.mhous33.retrorazr.app.model.MenuItem
import com.mhous33.retrorazr.app.repository.SettingsRepository
import com.mhous33.retrorazr.app.statemachine.RazrAction
import com.mhous33.retrorazr.app.util.LaunchAppIntentCreator

class PersonalizeViewModel(private val settingsRepository: SettingsRepository) :
    ListMenuViewModel() {

    private val stringObserver = Observer<String> { updateItems() }

    init {
        initItems()
    }

    override fun initItems() {
        settingsRepository.greeting.observeForever(stringObserver)
    }

    override fun onCleared() {
        super.onCleared()
        settingsRepository.greeting.removeObserver(stringObserver)
    }

    private fun updateItems() {
        val greetingString = settingsRepository.greeting.value

        setItems(
            listOf(
                MenuItem(
                    labelRes = R.string.title_home_screen,
                    action = MenuAction.StateChange(RazrAction.HomeScreenButtonClick),
                ),
                MenuItem(
                    labelRes = R.string.title_skin,
                    action = MenuAction.StateChange(RazrAction.SkinButtonClick),
                ),
                MenuItem(
                    labelRes = R.string.title_greeting,
                    valueString = greetingString,
                    action =
                        MenuAction.LaunchIntentWithContext { context ->
                            LaunchAppIntentCreator.createLaunchGreetingInputActivityIntent(context)
                        },
                ),
                MenuItem(
                    labelRes = R.string.title_wallpaper,
                    action = MenuAction.StateChange(RazrAction.WallpaperButtonClick),
                ),
                MenuItem(
                    labelRes = R.string.title_screen_saver,
                    action = MenuAction.StateChange(RazrAction.ScreenSaverButtonClick),
                ),
            )
        )
    }
}
