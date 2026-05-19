package com.mhous33.retrorazr.app.viewmodel

import android.app.Application
import androidx.lifecycle.Observer
import com.mhous33.retrorazr.R
import com.mhous33.retrorazr.app.model.MenuAction
import com.mhous33.retrorazr.app.model.MenuItem
import com.mhous33.retrorazr.app.repository.SettingsRepository
import com.mhous33.retrorazr.app.statemachine.RazrAction
import com.mhous33.retrorazr.app.util.ActionMapper

class HomeKeysViewModel(
    private val application: Application,
    private val settingsRepository: SettingsRepository,
) : ListMenuViewModel() {

    private val anyObserver = Observer<Any> { updateItems() }

    init {
        initItems()
    }

    override fun initItems() {
        settingsRepository.iconsHide.observeForever(anyObserver as Observer<in Boolean>)
        settingsRepository.upKey.observeForever(anyObserver as Observer<in String>)
        settingsRepository.downKey.observeForever(anyObserver as Observer<in String>)
        settingsRepository.leftKey.observeForever(anyObserver as Observer<in String>)
        settingsRepository.rightKey.observeForever(anyObserver as Observer<in String>)
        settingsRepository.leftSoftKey.observeForever(anyObserver as Observer<in String>)
        settingsRepository.rightSoftKey.observeForever(anyObserver as Observer<in String>)
    }

    override fun onCleared() {
        super.onCleared()
        settingsRepository.iconsHide.removeObserver(anyObserver as Observer<in Boolean>)
        settingsRepository.upKey.removeObserver(anyObserver as Observer<in String>)
        settingsRepository.downKey.removeObserver(anyObserver as Observer<in String>)
        settingsRepository.leftKey.removeObserver(anyObserver as Observer<in String>)
        settingsRepository.rightKey.removeObserver(anyObserver as Observer<in String>)
        settingsRepository.leftSoftKey.removeObserver(anyObserver as Observer<in String>)
        settingsRepository.rightSoftKey.removeObserver(anyObserver as Observer<in String>)
    }

    private fun updateItems() {
        val hide = settingsRepository.iconsHide.value == true
        val iconsValueRes = if (hide) R.string.value_hide else R.string.value_show

        val keyUpValueStr = resolveActionLabel(settingsRepository.upKey.value)
        val keyDownValueStr = resolveActionLabel(settingsRepository.downKey.value)
        val keyLeftValueStr = resolveActionLabel(settingsRepository.leftKey.value)
        val keyRightValueStr = resolveActionLabel(settingsRepository.rightKey.value)
        val keyLeftSoftValueStr = resolveActionLabel(settingsRepository.leftSoftKey.value)
        val keyRightSoftValueStr = resolveActionLabel(settingsRepository.rightSoftKey.value)

        setItems(
            listOf(
                MenuItem(
                    labelRes = R.string.title_icons,
                    valueRes = iconsValueRes,
                    action = MenuAction.StateChange(RazrAction.IconsButtonClick),
                ),
                MenuItem(
                    labelRes = R.string.key_up,
                    valueString = keyUpValueStr,
                    valueId = settingsRepository.upKey.value,
                    action = MenuAction.StateChange(RazrAction.KeyMenuButtonClick),
                ),
                MenuItem(
                    labelRes = R.string.key_down,
                    valueString = keyDownValueStr,
                    valueId = settingsRepository.downKey.value,
                    action = MenuAction.StateChange(RazrAction.KeyMenuButtonClick),
                ),
                MenuItem(
                    labelRes = R.string.key_left,
                    valueString = keyLeftValueStr,
                    valueId = settingsRepository.leftKey.value,
                    action = MenuAction.StateChange(RazrAction.KeyMenuButtonClick),
                ),
                MenuItem(
                    labelRes = R.string.key_right,
                    valueString = keyRightValueStr,
                    valueId = settingsRepository.rightKey.value,
                    action = MenuAction.StateChange(RazrAction.KeyMenuButtonClick),
                ),
                MenuItem(
                    labelRes = R.string.key_left_soft,
                    valueString = keyLeftSoftValueStr,
                    valueId = settingsRepository.leftSoftKey.value,
                    action = MenuAction.StateChange(RazrAction.KeyMenuButtonClick),
                ),
                MenuItem(
                    labelRes = R.string.key_right_soft,
                    valueString = keyRightSoftValueStr,
                    valueId = settingsRepository.rightSoftKey.value,
                    action = MenuAction.StateChange(RazrAction.KeyMenuButtonClick),
                ),
            )
        )
    }

    fun updateKeySetting(keyLabel: Int, valueStr: String) {
        when (keyLabel) {
            R.string.key_up -> settingsRepository.setUpKey(valueStr)
            R.string.key_down -> settingsRepository.setDownKey(valueStr)
            R.string.key_left -> settingsRepository.setLeftKey(valueStr)
            R.string.key_right -> settingsRepository.setRightKey(valueStr)
            R.string.key_left_soft -> settingsRepository.setLeftSoftKey(valueStr)
            R.string.key_right_soft -> settingsRepository.setRightSoftKey(valueStr)
        }
    }

    private fun resolveActionLabel(actionId: String?): String? =
        ActionMapper.getActionValueLabel(application, actionId)
}
