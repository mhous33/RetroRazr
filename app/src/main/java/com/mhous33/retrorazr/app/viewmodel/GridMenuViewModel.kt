package com.mhous33.retrorazr.app.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.mhous33.retrorazr.app.model.MenuItem

abstract class GridMenuViewModel(private val initIndex: Int = 0, val columns: Int = 3) :
    BaseObservableViewModel() {
    private val _menuItems = MutableLiveData<List<MenuItem>>()
    val menuItems: LiveData<List<MenuItem>> = _menuItems

    private val _selectedIndex = MutableLiveData(initIndex)
    val selectedIndex: LiveData<Int> = _selectedIndex

    private val _titleRes = MutableLiveData<Int>()
    val titleRes: LiveData<Int> = _titleRes

    private fun updateTitleRes(index: Int?) {
        val idx = index ?: 0
        val items = _menuItems.value ?: return
        if (idx in items.indices) {
            _titleRes.value = items[idx].labelRes
        }
    }

    open fun resetIndex() {
        _selectedIndex.value = initIndex
        updateTitleRes(initIndex)
    }

    fun setIndex(index: Int) {
        if (_selectedIndex.value != index) {
            _selectedIndex.value = index
            updateTitleRes(index)
        }
    }

    protected abstract fun initItems()

    protected fun setItems(items: List<MenuItem>) {
        _menuItems.value = items
        updateTitleRes(_selectedIndex.value)
    }

    fun getSelectedItem(): MenuItem? {
        val index = _selectedIndex.value ?: return null
        val items = _menuItems.value ?: return null
        if (index in items.indices) {
            return items[index]
        }
        return null
    }

    private fun stepUp(current: Int, count: Int): Int {
        val col = current % columns
        if (current >= columns) {
            return current - columns
        } else {
            val prevCol = (col - 1 + columns) % columns
            for (i in (count - 1) downTo 0) {
                if (i % columns == prevCol) {
                    return i
                }
            }
            return current
        }
    }

    private fun stepDown(current: Int, count: Int): Int {
        val col = current % columns
        if (current + columns < count) {
            return current + columns
        } else {
            val nextCol = (col + 1) % columns
            if (nextCol < count) {
                return nextCol
            }
            return current
        }
    }

    fun moveUp() {
        val items = _menuItems.value ?: return
        if (items.isEmpty() || items.all { it.isPhantom }) return
        val count = items.size
        var current = _selectedIndex.value ?: 0
        var loops = 0
        do {
            val next = stepUp(current, count)
            if (next == current) break
            current = next
            loops++
        } while (items[current].isPhantom && loops <= count)

        if (!items[current].isPhantom) setIndex(current)
    }

    fun moveDown() {
        val items = _menuItems.value ?: return
        if (items.isEmpty() || items.all { it.isPhantom }) return
        val count = items.size
        var current = _selectedIndex.value ?: 0
        var loops = 0
        do {
            val next = stepDown(current, count)
            if (next == current) break
            current = next
            loops++
        } while (items[current].isPhantom && loops <= count)

        if (!items[current].isPhantom) setIndex(current)
    }

    fun moveLeft() {
        val items = _menuItems.value ?: return
        if (items.isEmpty() || items.all { it.isPhantom }) return
        val count = items.size
        var current = _selectedIndex.value ?: 0
        do {
            current = (current - 1 + count) % count
        } while (items[current].isPhantom)
        setIndex(current)
    }

    fun moveRight() {
        val items = _menuItems.value ?: return
        if (items.isEmpty() || items.all { it.isPhantom }) return
        val count = items.size
        var current = _selectedIndex.value ?: 0
        do {
            current = (current + 1) % count
        } while (items[current].isPhantom)
        setIndex(current)
    }
}
