package com.mhous33.retrorazr.app.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.mhous33.retrorazr.R
import com.mhous33.retrorazr.app.model.MenuItem

abstract class ListMenuViewModel : BaseObservableViewModel() {
    private val _menuItems = MutableLiveData<List<MenuItem>>()
    val menuItems: LiveData<List<MenuItem>> = _menuItems

    private val _selectedIndex = MutableLiveData(0)
    val selectedIndex: LiveData<Int> = _selectedIndex

    private val _rightSoftKeyActionRes = MutableLiveData(R.string.action_select)
    val rightSoftKeyActionRes: LiveData<Int> = _rightSoftKeyActionRes

    private fun updateRightSoftKey(index: Int?) {
        val idx = index ?: 0
        val items = _menuItems.value ?: return
        if (idx in items.indices) {
            val valueStr = items[idx].valueString
            val valueRes = items[idx].valueRes
            _rightSoftKeyActionRes.value =
                if (valueStr != null || valueRes != null) {
                    R.string.action_change
                } else {
                    R.string.action_select
                }
        }
    }

    fun resetIndex() {
        _selectedIndex.value = 0
        updateRightSoftKey(0)
    }

    fun setIndex(index: Int) {
        if (_selectedIndex.value != index) {
            _selectedIndex.value = index
            updateRightSoftKey(index)
        }
    }

    protected abstract fun initItems()

    protected fun setItems(items: List<MenuItem>) {
        _menuItems.value = items
        updateRightSoftKey(_selectedIndex.value)
    }

    fun getSelectedItem(): MenuItem? {
        val index = _selectedIndex.value ?: return null
        val items = _menuItems.value ?: return null
        if (index in items.indices) {
            return items[index]
        }
        return null
    }

    protected open fun onItemSelected(item: MenuItem) {}

    fun selectCurrentItem(): MenuItem? {
        val index = _selectedIndex.value ?: return null
        val items = _menuItems.value ?: return null
        if (index in items.indices) {
            val item = items[index]
            onItemSelected(item)
            return item
        }
        return null
    }

    fun moveUp() {
        val current = _selectedIndex.value ?: 0
        if (current > 0) {
            val newIndex = current - 1
            _selectedIndex.value = newIndex
            updateRightSoftKey(newIndex)
        } else {
            val size = _menuItems.value?.size ?: 0
            if (size > 0) {
                val newIndex = size - 1
                _selectedIndex.value = newIndex
                updateRightSoftKey(newIndex)
            }
        }
    }

    fun moveDown() {
        val current = _selectedIndex.value ?: 0
        val size = _menuItems.value?.size ?: 0
        if (size > 0) {
            if (current < size - 1) {
                val newIndex = current + 1
                _selectedIndex.value = newIndex
                updateRightSoftKey(newIndex)
            } else {
                _selectedIndex.value = 0
                updateRightSoftKey(0)
            }
        }
    }
}
