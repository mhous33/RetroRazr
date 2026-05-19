package com.mhous33.retrorazr.app.viewmodel

import com.mhous33.retrorazr.app.model.MenuItem
import com.mhous33.retrorazr.app.repository.SettingsRepository
import com.mhous33.retrorazr.app.repository.WallpaperRepository

class ScreenSaverMenuViewModel(
    private val settingsRepository: SettingsRepository,
    private val wallpaperRepository: WallpaperRepository,
) : ListMenuViewModel() {
    init {
        initItems()
    }

    override fun initItems() {
        val currentScreenSaver = settingsRepository.screenSaver.value

        setItems(
            wallpaperRepository.getWallpapers().map {
                it.copy(isChecked = it.labelRes == currentScreenSaver)
            }
        )
    }

    override fun onItemSelected(item: MenuItem) {
        settingsRepository.setScreenSaver(item.labelRes)
        initItems()
    }
}
