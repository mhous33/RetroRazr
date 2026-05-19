package com.mhous33.retrorazr.app.viewmodel

import com.mhous33.retrorazr.R
import com.mhous33.retrorazr.app.model.MenuAction
import com.mhous33.retrorazr.app.model.MenuItem

class DialingMenuViewModel : ListMenuViewModel() {
    init {
        initItems()
    }

    override fun initItems() {
        setItems(
            listOf(
                MenuItem(
                    labelRes = R.string.title_insert_pause,
                    action = MenuAction.InsertChar(","),
                ),
                MenuItem(
                    labelRes = R.string.title_insert_wait,
                    action = MenuAction.InsertChar(";"),
                ),
                MenuItem(labelRes = R.string.title_send_message, action = MenuAction.SendMessage),
            )
        )
    }
}
