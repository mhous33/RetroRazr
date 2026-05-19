package com.mhous33.retrorazr.app.viewmodel

import androidx.lifecycle.Observer
import com.mhous33.retrorazr.R
import com.mhous33.retrorazr.app.model.MenuAction
import com.mhous33.retrorazr.app.model.MenuItem
import com.mhous33.retrorazr.app.repository.SettingsRepository
import com.mhous33.retrorazr.app.statemachine.RazrAction

class WallpaperViewModel(private val settingsRepository: SettingsRepository) : ListMenuViewModel() {

    private val anyObserver = Observer<Any> { updateItems() }

    init {
        initItems()
    }

    override fun initItems() {
        settingsRepository.wallpaper.observeForever(anyObserver as Observer<in Int>)
        settingsRepository.wallpaperLayoutFitToScreen.observeForever(
            anyObserver as Observer<in Boolean>
        )
    }

    override fun onCleared() {
        super.onCleared()
        settingsRepository.wallpaper.removeObserver(anyObserver as Observer<in Int>)
        settingsRepository.wallpaperLayoutFitToScreen.removeObserver(
            anyObserver as Observer<in Boolean>
        )
    }

    private fun updateItems() {
        val wallpaperValueRes = settingsRepository.wallpaper.value

        val fitToScreen = settingsRepository.wallpaperLayoutFitToScreen.value == true
        val layoutValueRes =
            if (fitToScreen) R.string.value_fit_to_screen else R.string.value_center

        setItems(
            listOf(
                MenuItem(
                    labelRes = R.string.title_picture,
                    valueRes = wallpaperValueRes,
                    action = MenuAction.StateChange(RazrAction.WallpaperMenuButtonClick),
                ),
                MenuItem(
                    labelRes = R.string.title_layout,
                    valueRes = layoutValueRes,
                    action = MenuAction.StateChange(RazrAction.WallpaperLayoutButtonClick),
                ),
            )
        )
    }
}
