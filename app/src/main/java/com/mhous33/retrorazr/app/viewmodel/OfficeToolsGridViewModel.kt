package com.mhous33.retrorazr.app.viewmodel

import com.mhous33.retrorazr.R
import com.mhous33.retrorazr.app.model.MenuAction
import com.mhous33.retrorazr.app.model.MenuItem
import com.mhous33.retrorazr.app.util.LaunchAppIntentCreator

class OfficeToolsGridViewModel : GridMenuViewModel() {
    init {
        initItems()
    }

    override fun initItems() {
        setItems(
            listOf(
                MenuItem(
                    labelRes = R.string.menu_item_sim_applications,
                    iconRes = R.drawable.ic_sim_applications,
                    highlightIconRes = R.drawable.ic_sim_applications_highlighted,
                    action =
                        MenuAction.LaunchIntent(
                            LaunchAppIntentCreator.createLaunchSIMApplicationsIntent()
                        ),
                ),
                MenuItem(
                    labelRes = R.string.menu_item_calculator,
                    iconRes = R.drawable.ic_calculator,
                    highlightIconRes = R.drawable.ic_calculator_highlighted,
                    action =
                        MenuAction.LaunchIntent(
                            LaunchAppIntentCreator.createLaunchCalculatorIntent()
                        ),
                ),
                MenuItem(
                    labelRes = R.string.menu_item_datebook,
                    iconRes = R.drawable.ic_datebook,
                    highlightIconRes = R.drawable.ic_datebook_highlighted,
                    action =
                        MenuAction.LaunchIntent(LaunchAppIntentCreator.createLaunchDatebookIntent()),
                ),
                MenuItem(
                    labelRes = R.string.menu_item_voice_records,
                    iconRes = R.drawable.ic_voice_records,
                    highlightIconRes = R.drawable.ic_voice_records_highlighted,
                    action =
                        MenuAction.LaunchIntent(
                            LaunchAppIntentCreator.createLaunchVoiceRecordsIntent()
                        ),
                ),
                MenuItem(
                    labelRes = R.string.menu_item_alarm_clock,
                    iconRes = R.drawable.ic_alarm_clock,
                    highlightIconRes = R.drawable.ic_alarm_clock_highlighted,
                    action =
                        MenuAction.LaunchIntent(
                            LaunchAppIntentCreator.createLaunchAlarmClockIntent()
                        ),
                ),
            )
        )
    }
}
