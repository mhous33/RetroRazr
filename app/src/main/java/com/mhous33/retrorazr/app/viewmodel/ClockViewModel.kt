package com.mhous33.retrorazr.app.viewmodel

import com.mhous33.retrorazr.R
import com.mhous33.retrorazr.app.model.MenuItem
import com.mhous33.retrorazr.app.repository.SettingsRepository

class ClockViewModel(private val settingsRepository: SettingsRepository) : ListMenuViewModel() {
    init {
        initItems()
    }

    override fun initItems() {
        val analog = settingsRepository.clockAnalog.value == true
        setItems(
            listOf(
                MenuItem(labelRes = R.string.value_digital, isChecked = !analog),
                MenuItem(labelRes = R.string.value_analog, isChecked = analog),
            )
        )
    }

    override fun onItemSelected(item: MenuItem) {
        val analog = item.labelRes == R.string.value_analog
        settingsRepository.setClockAnalog(analog)
        initItems()
    }
}
