package com.mhous33.retrorazr.app.viewmodel

import androidx.lifecycle.Observer
import com.mhous33.retrorazr.R
import com.mhous33.retrorazr.app.model.MenuItem
import com.mhous33.retrorazr.app.repository.SettingsRepository

class WallpaperLayoutViewModel(private val settingsRepository: SettingsRepository) :
    ListMenuViewModel() {

    private val booleanObserver = Observer<Boolean> { updateItems() }

    init {
        initItems()
    }

    override fun initItems() {
        // observe forever because skin change resets
        settingsRepository.wallpaperLayoutFitToScreen.observeForever(booleanObserver)
    }

    override fun onCleared() {
        super.onCleared()
        settingsRepository.wallpaperLayoutFitToScreen.removeObserver(booleanObserver)
    }

    private fun updateItems() {
        val fitToScreen = settingsRepository.wallpaperLayoutFitToScreen.value == true

        setItems(
            listOf(
                MenuItem(labelRes = R.string.value_center, isChecked = !fitToScreen),
                MenuItem(labelRes = R.string.value_fit_to_screen, isChecked = fitToScreen),
            )
        )
    }

    override fun onItemSelected(item: MenuItem) {
        val fitToScreen = item.labelRes == R.string.value_fit_to_screen
        settingsRepository.setWallpaperLayoutFitToScreen(fitToScreen)
        // initItems()
    }
}
