package com.mhous33.retrorazr.app.manager

import androidx.lifecycle.LiveData
import androidx.lifecycle.map
import com.mhous33.retrorazr.app.model.SkinItem
import com.mhous33.retrorazr.app.repository.SettingsRepository
import com.mhous33.retrorazr.app.repository.SkinRepository
import com.mhous33.retrorazr.app.repository.WallpaperRepository

class SkinManager(
    settingsRepository: SettingsRepository,
    private val skinRepository: SkinRepository,
    private val wallpaperRepository: WallpaperRepository,
) {
    val currentSkin: LiveData<SkinItem> =
        settingsRepository.skin.map { skinId ->
            skinRepository.getSkin(skinId) ?: skinRepository.getSkins().first()
        }

    val currentWallpaperDrawable: LiveData<Int> =
        settingsRepository.wallpaper.map { wallpaperId ->
            wallpaperRepository.getDrawableForLabel(wallpaperId, false)
        }
}
