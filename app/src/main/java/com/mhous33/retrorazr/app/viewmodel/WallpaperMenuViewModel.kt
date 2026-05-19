package com.mhous33.retrorazr.app.viewmodel

import androidx.lifecycle.Observer
import com.mhous33.retrorazr.app.model.MenuItem
import com.mhous33.retrorazr.app.repository.SettingsRepository
import com.mhous33.retrorazr.app.repository.WallpaperRepository

class WallpaperMenuViewModel(
    private val settingsRepository: SettingsRepository,
    private val wallpaperRepository: WallpaperRepository,
) : ListMenuViewModel() {

    private val intObserver = Observer<Int> { updateItems() }

    init {
        initItems()
    }

    override fun initItems() {
        // observe forever because skin change resets
        settingsRepository.wallpaper.observeForever(intObserver)
    }

    override fun onCleared() {
        super.onCleared()
        settingsRepository.wallpaper.removeObserver(intObserver)
    }

    private fun updateItems() {
        val currentWallpaper = settingsRepository.wallpaper.value

        setItems(
            wallpaperRepository.getWallpapers().map {
                it.copy(isChecked = it.labelRes == currentWallpaper)
            }
        )
    }

    override fun onItemSelected(item: MenuItem) {
        settingsRepository.setWallpaper(item.labelRes)
        // initItems()
    }
}
