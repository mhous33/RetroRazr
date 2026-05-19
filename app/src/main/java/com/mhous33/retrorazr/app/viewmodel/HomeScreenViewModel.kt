package com.mhous33.retrorazr.app.viewmodel

import androidx.lifecycle.Observer
import com.mhous33.retrorazr.R
import com.mhous33.retrorazr.app.model.MenuAction
import com.mhous33.retrorazr.app.model.MenuItem
import com.mhous33.retrorazr.app.repository.SettingsRepository
import com.mhous33.retrorazr.app.statemachine.RazrAction

class HomeScreenViewModel(private val settingsRepository: SettingsRepository) :
    ListMenuViewModel() {

    private val booleanObserver = Observer<Boolean> { updateItems() }

    init {
        initItems()
    }

    override fun initItems() {
        settingsRepository.layoutLeftJustified.observeForever(booleanObserver)
        settingsRepository.clockAnalog.observeForever(booleanObserver)
    }

    override fun onCleared() {
        super.onCleared()
        settingsRepository.layoutLeftJustified.removeObserver(booleanObserver)
        settingsRepository.clockAnalog.removeObserver(booleanObserver)
    }

    private fun updateItems() {
        val leftJustified = settingsRepository.layoutLeftJustified.value == true
        val layoutValueRes =
            if (leftJustified) R.string.value_left_justified else R.string.value_centered

        val analog = settingsRepository.clockAnalog.value == true
        val clockValueRes = if (analog) R.string.value_analog else R.string.value_digital

        setItems(
            listOf(
                MenuItem(
                    labelRes = R.string.title_home_keys,
                    action = MenuAction.StateChange(RazrAction.HomeKeysButtonClick),
                ),
                MenuItem(
                    labelRes = R.string.title_layout,
                    valueRes = layoutValueRes,
                    action = MenuAction.StateChange(RazrAction.LayoutButtonClick),
                ),
                MenuItem(
                    labelRes = R.string.title_clock,
                    valueRes = clockValueRes,
                    action = MenuAction.StateChange(RazrAction.ClockButtonClick),
                ),
            )
        )
    }
}
