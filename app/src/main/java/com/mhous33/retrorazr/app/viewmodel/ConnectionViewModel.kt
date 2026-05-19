package com.mhous33.retrorazr.app.viewmodel

import com.mhous33.retrorazr.R
import com.mhous33.retrorazr.app.model.MenuAction
import com.mhous33.retrorazr.app.model.MenuItem
import com.mhous33.retrorazr.app.util.LaunchAppIntentCreator

class ConnectionViewModel : GridMenuViewModel() {
    init {
        initItems()
    }

    override fun initItems() {
        setItems(
            listOf(
                MenuItem(
                    labelRes = R.string.menu_item_bluetooth_link,
                    iconRes = R.drawable.ic_bluetooth_link,
                    highlightIconRes = R.drawable.ic_bluetooth_link_highlighted,
                    action =
                        MenuAction.LaunchIntent(
                            LaunchAppIntentCreator.createLaunchBluetoothLinkIntent()
                        ),
                ),
                MenuItem(labelRes = 0, isPhantom = true),
                MenuItem(
                    labelRes = R.string.menu_item_sync,
                    iconRes = R.drawable.ic_sync,
                    highlightIconRes = R.drawable.ic_sync_highlighted,
                    action =
                        MenuAction.LaunchIntent(LaunchAppIntentCreator.createLaunchSyncIntent()),
                ),
            )
        )
    }
}
