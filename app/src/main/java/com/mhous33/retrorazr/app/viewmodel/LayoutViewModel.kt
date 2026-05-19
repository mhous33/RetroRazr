package com.mhous33.retrorazr.app.viewmodel

import com.mhous33.retrorazr.R
import com.mhous33.retrorazr.app.model.MenuItem
import com.mhous33.retrorazr.app.repository.SettingsRepository

class LayoutViewModel(private val settingsRepository: SettingsRepository) : ListMenuViewModel() {
    init {
        initItems()
    }

    override fun initItems() {
        val leftJustified = settingsRepository.layoutLeftJustified.value == true
        setItems(
            listOf(
                MenuItem(labelRes = R.string.value_left_justified, isChecked = leftJustified),
                MenuItem(labelRes = R.string.value_centered, isChecked = !leftJustified),
            )
        )
    }

    override fun onItemSelected(item: MenuItem) {
        val leftJustified = item.labelRes == R.string.value_left_justified
        settingsRepository.setLayoutLeftJustified(leftJustified)
        initItems()
    }
}
