package com.mhous33.retrorazr.app.viewmodel

import com.mhous33.retrorazr.R
import com.mhous33.retrorazr.app.model.MenuItem
import com.mhous33.retrorazr.app.repository.SettingsRepository

class IconsViewModel(private val settingsRepository: SettingsRepository) : ListMenuViewModel() {
    init {
        initItems()
    }

    override fun initItems() {
        val hide = settingsRepository.iconsHide.value == true
        setItems(
            listOf(
                MenuItem(labelRes = R.string.value_show, isChecked = !hide),
                MenuItem(labelRes = R.string.value_hide, isChecked = hide),
            )
        )
    }

    override fun onItemSelected(item: MenuItem) {
        val hide = item.labelRes == R.string.value_hide
        settingsRepository.setIconsHide(hide)
        initItems()
    }
}
