package com.mhous33.retrorazr.app.viewmodel

import com.mhous33.retrorazr.R
import com.mhous33.retrorazr.app.model.MenuAction
import com.mhous33.retrorazr.app.model.MenuItem
import com.mhous33.retrorazr.app.statemachine.RazrAction
import com.mhous33.retrorazr.app.util.LaunchAppIntentCreator

class MainMenuGridViewModel : GridMenuViewModel(initIndex = 4) {
    init {
        initItems()
    }

    override fun initItems() {
        setItems(
            listOf(
                MenuItem(
                    labelRes = R.string.menu_item_phonebook,
                    iconRes = R.drawable.ic_phonebook,
                    highlightIconRes = R.drawable.ic_phonebook_highlighted,
                    action =
                        MenuAction.LaunchIntent(
                            LaunchAppIntentCreator.createLaunchPhonebookIntent()
                        ),
                ),
                MenuItem(
                    labelRes = R.string.menu_item_recent_calls,
                    iconRes = R.drawable.ic_recent_calls,
                    highlightIconRes = R.drawable.ic_recent_calls_highlighted,
                    action =
                        MenuAction.LaunchIntentWithContext { context ->
                            LaunchAppIntentCreator.createLaunchRecentCallsIntent(context)
                        },
                ),
                MenuItem(
                    labelRes = R.string.menu_item_messages,
                    iconRes = R.drawable.ic_messages,
                    highlightIconRes = R.drawable.ic_messages_highlighted,
                    action =
                        MenuAction.LaunchIntent(LaunchAppIntentCreator.createLaunchMessagesIntent()),
                ),
                MenuItem(
                    labelRes = R.string.menu_item_office_tools,
                    iconRes = R.drawable.ic_office_tools,
                    highlightIconRes = R.drawable.ic_office_tools_highlighted,
                    action = MenuAction.StateChange(RazrAction.OfficeToolsButtonClick),
                ),
                MenuItem(
                    labelRes = R.string.menu_item_games_apps,
                    iconRes = R.drawable.ic_games_apps,
                    highlightIconRes = R.drawable.ic_games_apps_highlighted,
                    action = MenuAction.StateChange(RazrAction.GamesAppsButtonClick),
                ),
                MenuItem(
                    labelRes = R.string.menu_item_browser,
                    iconRes = R.drawable.ic_browser,
                    highlightIconRes = R.drawable.ic_browser_highlighted,
                    action =
                        MenuAction.LaunchBrowserIntent(
                            LaunchAppIntentCreator.createLaunchBrowserIntent()
                        ),
                ),
                MenuItem(
                    labelRes = R.string.menu_item_multimedia,
                    iconRes = R.drawable.ic_multimedia,
                    highlightIconRes = R.drawable.ic_multimedia_highlighted,
                    action = MenuAction.StateChange(RazrAction.MultimediaButtonClick),
                ),
                MenuItem(
                    labelRes = R.string.menu_item_im,
                    iconRes = R.drawable.ic_im,
                    highlightIconRes = R.drawable.ic_im_highlighted,
                    action = MenuAction.LaunchIntent(LaunchAppIntentCreator.createLaunchIMIntent()),
                ),
                MenuItem(
                    labelRes = R.string.menu_item_settings,
                    iconRes = R.drawable.ic_settings,
                    highlightIconRes = R.drawable.ic_settings_highlighted,
                    action = MenuAction.StateChange(RazrAction.SettingsButtonClick),
                ),
            )
        )
    }
}
