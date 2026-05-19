package com.mhous33.retrorazr.app.viewmodel

import androidx.lifecycle.Observer
import com.mhous33.retrorazr.R
import com.mhous33.retrorazr.app.model.MenuAction
import com.mhous33.retrorazr.app.model.MenuItem
import com.mhous33.retrorazr.app.repository.SettingsRepository
import com.mhous33.retrorazr.app.statemachine.RazrAction

class ScreenSaverViewModel(private val settingsRepository: SettingsRepository) :
    ListMenuViewModel() {

    private val intObserver = Observer<Int> { updateItems() }

    init {
        initItems()
    }

    override fun initItems() {
        settingsRepository.screenSaver.observeForever(intObserver)
        settingsRepository.screenSaverDelay.observeForever(intObserver)
    }

    override fun onCleared() {
        super.onCleared()
        settingsRepository.screenSaver.removeObserver(intObserver)
        settingsRepository.screenSaverDelay.removeObserver(intObserver)
    }

    private fun updateItems() {
        val screenSaverValueRes = settingsRepository.screenSaver.value
        val screenSaverDelayValueRes = settingsRepository.screenSaverDelay.value

        setItems(
            listOf(
                MenuItem(
                    labelRes = R.string.title_picture,
                    valueRes = screenSaverValueRes,
                    action = MenuAction.StateChange(RazrAction.ScreenSaverMenuButtonClick),
                ),
                MenuItem(
                    labelRes = R.string.title_delay,
                    valueRes = screenSaverDelayValueRes,
                    action = MenuAction.StateChange(RazrAction.ScreenSaverDelayButtonClick),
                ),
            )
        )
    }
}
