package com.mhous33.retrorazr.app.viewmodel

import com.mhous33.retrorazr.app.model.MenuItem
import com.mhous33.retrorazr.app.repository.SettingsRepository
import com.mhous33.retrorazr.app.repository.SkinRepository
import com.mhous33.retrorazr.app.repository.WallpaperRepository

class SkinViewModel(
    private val settingsRepository: SettingsRepository,
    private val skinRepository: SkinRepository,
    private val wallpaperRepository: WallpaperRepository,
) : ListMenuViewModel() {
    init {
        initItems()
    }

    override fun initItems() {
        val currentSkin = settingsRepository.skin.value
        val items =
            skinRepository.getSkins().map {
                MenuItem(it.labelRes, isChecked = it.labelRes == currentSkin)
            }
        setItems(items)
    }

    override fun onItemSelected(item: MenuItem) {
        val skinRes = item.labelRes
        settingsRepository.setSkin(skinRes)

        // Reset wallpaper to skin default
        skinRepository.getSkin(skinRes)?.let { skin ->
            wallpaperRepository.getLabelForDrawable(skin.wallpaper)?.let { wallpaper ->
                settingsRepository.setWallpaper(wallpaper)
            }
        }
        initItems()
    }
}
