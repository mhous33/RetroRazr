package com.mhous33.retrorazr.app.viewmodel

import com.mhous33.retrorazr.R
import com.mhous33.retrorazr.app.model.MenuItem
import com.mhous33.retrorazr.app.repository.SettingsRepository

class ScreenSaverDelayViewModel(private val settingsRepository: SettingsRepository) :
    ListMenuViewModel() {
    init {
        initItems()
    }

    override fun initItems() {
        setItems(
            listOf(
                createItem(labelRes = R.string.value_off),
                createItem(labelRes = R.string.value_one_minute),
                createItem(labelRes = R.string.value_two_minutes),
            )
        )
    }

    private fun createItem(labelRes: Int): MenuItem =
        MenuItem(labelRes, isChecked = labelRes == settingsRepository.screenSaverDelay.value)

    override fun onItemSelected(item: MenuItem) {
        settingsRepository.setScreenSaverDelay(item.labelRes)
        initItems()
    }
}
